package electroblob.wizardry.client.animation;

import electroblob.wizardry.Wizardry;
import electroblob.wizardry.item.SpellActions;
import electroblob.wizardry.util.InventoryUtils;
import electroblob.wizardry.util.JavaUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.model.ModelPlayer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderLivingBase;
import net.minecraft.client.renderer.entity.RenderPlayer;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.EnumAction;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHandSide;
import net.minecraftforge.client.ForgeHooksClient;
import net.minecraftforge.client.event.RenderPlayerEvent;
import net.minecraftforge.client.event.RenderSpecificHandEvent;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.util.EnumHand;

//Memir Zabri Tarafýndan fikslenmiþtir.

/**
 * Handles the setup and rendering events for custom player animations, as well as registering of animations.
 * Addons can also register their own animations here, see {@link PlayerAnimator#registerAnimation(Animation)}.
 */
@Mod.EventBusSubscriber(Side.CLIENT)
public class PlayerAnimator {

    private static final List<Animation> animations = new ArrayList<>();

    /** Stores all registered layer renderers for lazy-loading of armour models later. */
    private static final Map<RenderPlayer, List<LayerRenderer<? extends EntityLivingBase>>> playerLayers = new HashMap<>();
    /** Stores the main model for each renderer plus all models for registered layer renderers. */
    private static final Map<RenderPlayer, List<ModelBiped>> playerLayerModels = new HashMap<>();
    /** Reflected into {@link RenderLivingBase}{@code #layerRenderers}. */
    private static final Field layerRenderers;

    /** True if wizardry's player animations have been overridden with another mod (currently only MoBends) */
    private static boolean overridden;

    static {
        layerRenderers = ObfuscationReflectionHelper.findField(RenderLivingBase.class, "field_177097_h");
    }

    /**
     * Registers a new player animation. This method should be called from the {@code init()} phase via a client proxy.
     * @param animation The animation to register
     */
    public static void registerAnimation(Animation animation) {
        if (animations.contains(animation)) {
            Wizardry.logger.warn("Animasyon {} zaten tanimli ", animation.getName());
            Wizardry.logger.warn("Electroblobs Wizardry modu MemirZabri tarafindan modlanmistir.");
        } else {
            animations.add(animation);
        }
    }

    /** Returns true if spellcasting animations are enabled, false otherwise. */
    public static boolean areAnimationsEnabled() {
        return Wizardry.settings.spellcastingAnimations && !overridden;
    }

    public static void init() {

        if (Loader.isModLoaded("mobends")) overridden = true;

        if (!areAnimationsEnabled()) return;

        for (RenderPlayer renderer : Minecraft.getMinecraft().getRenderManager().getSkinMap().values()) {
            loadLayersForRenderer(renderer);
        }
    }

    @SuppressWarnings("unchecked")
    private static void loadLayersForRenderer(RenderPlayer renderer) {

        List<ModelBiped> models = new ArrayList<>();
        models.add(renderer.getMainModel());

        try {

            List<LayerRenderer<? extends EntityLivingBase>> layers = (List<LayerRenderer<? extends EntityLivingBase>>) layerRenderers.get(renderer);

            // Save layers for lazy-loading later (ignore other layers so iteration is faster)
            playerLayers.put(renderer, layers);

            for (LayerRenderer<?> layer : layers) {

                for (Field field : JavaUtils.getAllFields(layer.getClass())) {

                    field.setAccessible(true);

                    // If your layer model doesn't extend ModelBiped, you DESERVE to be incompatible!
                    if (field.get(layer) instanceof ModelBiped) {
                        ModelBiped model = (ModelBiped) field.get(layer);
                        models.add(model);
                    }
                }
            }

        } catch (IllegalAccessException e) {
            Wizardry.logger.error("Render katmanlarinin yansitici erisimi sirasinda hata olustu: ", e);
        }

        playerLayerModels.put(renderer, models);
    }

    private static void updateModels(EntityPlayer player, Render<?> renderer, float partialTicks, boolean firstPerson) {

        // Lazy-load models from custom renderers (some mods assign their custom renderers in postInit)
        if (renderer instanceof RenderPlayer && !playerLayerModels.containsKey(renderer)) {
            loadLayersForRenderer((RenderPlayer) renderer);
        }

        List<ModelBiped> models = playerLayerModels.get(renderer);

        // If no models were registered for the given renderer, don't do anything
        if (models != null) {

            for (Animation animation : animations) {

                if (animation.shouldDisplay(player, firstPerson)) {

                    boolean autoRotateSecondLayer = animation.autoRotateSecondLayer(player, firstPerson);

                    for (ModelBiped model : models) {
                        animation.setRotationAngles(player, model, partialTicks, firstPerson);

                        if (autoRotateSecondLayer && model instanceof ModelPlayer) {
                            alignSecondLayer((ModelPlayer) model);
                        }
                    }
                }
            }
        }
    }

    /** Rotates the second layer boxes of the given (wrapped) player model to match the first layer. */
    public static void alignSecondLayer(ModelPlayer model) {
        ((ModelRendererExtended) model.bipedBodyWear).setRotationTo((ModelRendererExtended) model.bipedBody);
        ((ModelRendererExtended) model.bipedRightArmwear).setRotationTo((ModelRendererExtended) model.bipedRightArm);
        ((ModelRendererExtended) model.bipedLeftArmwear).setRotationTo((ModelRendererExtended) model.bipedLeftArm);
        ((ModelRendererExtended) model.bipedRightLegwear).setRotationTo((ModelRendererExtended) model.bipedBody);
        ((ModelRendererExtended) model.bipedLeftLegwear).setRotationTo((ModelRendererExtended) model.bipedBody);
    }

    @SubscribeEvent
    public static void onRenderHandEvent(RenderSpecificHandEvent event) {

        if (!areAnimationsEnabled()) return;

        AbstractClientPlayer player = Minecraft.getMinecraft().player;

        EnumAction action = event.getItemStack().getItemUseAction();

        if (player.isHandActive() && player.getActiveHand() == event.getHand() && SpellActions.getSpellActions().contains(action)) {
            int i = (player.getPrimaryHand() == EnumHandSide.RIGHT) == (event.getHand() == EnumHand.MAIN_HAND) ? 1 : -1;
            GlStateManager.translate((float) i * 0.56F, -0.52F + event.getEquipProgress() * -0.6F, -0.72F);
        }

        updateModels(player, Minecraft.getMinecraft().getRenderManager().getEntityRenderObject(player), event.getPartialTicks(), true);
    }

    @SubscribeEvent
    public static void onRenderPlayerPreEvent(RenderPlayerEvent.Pre event) {

        if (!areAnimationsEnabled()) return;

        updateModels(event.getEntityPlayer(), event.getRenderer(), event.getPartialRenderTick(), false);
    }

    @SubscribeEvent
    public static void onRenderPlayerPostEvent(RenderPlayerEvent.Post event) {

        if (!areAnimationsEnabled()) return;

        List<ModelBiped> models = playerLayerModels.get(event.getRenderer());

        if (models != null) {
            for (ModelBiped model : models) {
                for (ModelRenderer box : model.boxList) {
                    if (box instanceof ModelRendererExtended) {
                        ((ModelRendererExtended) box).resetRotation();
                    }
                }
            }
        }
    }
}
