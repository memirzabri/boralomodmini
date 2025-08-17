package net.mcreator.newzabri;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.ByteBufUtils;

import net.minecraft.world.storage.WorldSavedData;
import net.minecraft.world.World;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.client.Minecraft;

public class NewzabriModVariables {
	public static String bobbybotname = "";
	public static double fallenyaw = 0;
	public static double fallenpitch = 0;
	public static boolean intheparadox = false;
	public static class MapVariables extends WorldSavedData {
		public static final String DATA_NAME = "newzabri_mapvars";
		public String gecicifallen = "";
		public String fallenname = "";
		public double paradoxplayerx = 0;
		public double paradoxplayery = 0;
		public double paradoxplayerz = 0;
		public String gecicistone = "";
		public String stonedname = "";
		public double stonepitch = 0;
		public double stoneyaw = 0;
		public double stonex = 0;
		public double stoney = 0;
		public double stonez = 0;
		public MapVariables() {
			super(DATA_NAME);
		}

		public MapVariables(String s) {
			super(s);
		}

		@Override
		public void readFromNBT(NBTTagCompound nbt) {
			gecicifallen = nbt.getString("gecicifallen");
			fallenname = nbt.getString("fallenname");
			paradoxplayerx = nbt.getDouble("paradoxplayerx");
			paradoxplayery = nbt.getDouble("paradoxplayery");
			paradoxplayerz = nbt.getDouble("paradoxplayerz");
			gecicistone = nbt.getString("gecicistone");
			stonedname = nbt.getString("stonedname");
			stonepitch = nbt.getDouble("stonepitch");
			stoneyaw = nbt.getDouble("stoneyaw");
			stonex = nbt.getDouble("stonex");
			stoney = nbt.getDouble("stoney");
			stonez = nbt.getDouble("stonez");
		}

		@Override
		public NBTTagCompound writeToNBT(NBTTagCompound nbt) {
			nbt.setString("gecicifallen", gecicifallen);
			nbt.setString("fallenname", fallenname);
			nbt.setDouble("paradoxplayerx", paradoxplayerx);
			nbt.setDouble("paradoxplayery", paradoxplayery);
			nbt.setDouble("paradoxplayerz", paradoxplayerz);
			nbt.setString("gecicistone", gecicistone);
			nbt.setString("stonedname", stonedname);
			nbt.setDouble("stonepitch", stonepitch);
			nbt.setDouble("stoneyaw", stoneyaw);
			nbt.setDouble("stonex", stonex);
			nbt.setDouble("stoney", stoney);
			nbt.setDouble("stonez", stonez);
			return nbt;
		}

		public void syncData(World world) {
			this.markDirty();
			if (world.isRemote) {
				NewzabriMod.PACKET_HANDLER.sendToServer(new WorldSavedDataSyncMessage(0, this));
			} else {
				NewzabriMod.PACKET_HANDLER.sendToAll(new WorldSavedDataSyncMessage(0, this));
			}
		}

		public static MapVariables get(World world) {
			MapVariables instance = (MapVariables) world.getMapStorage().getOrLoadData(MapVariables.class, DATA_NAME);
			if (instance == null) {
				instance = new MapVariables();
				world.getMapStorage().setData(DATA_NAME, instance);
			}
			return instance;
		}
	}

	public static class WorldVariables extends WorldSavedData {
		public static final String DATA_NAME = "newzabri_worldvars";
		public String harkosplayername = "";
		public String stoneuuid = "";
		public WorldVariables() {
			super(DATA_NAME);
		}

		public WorldVariables(String s) {
			super(s);
		}

		@Override
		public void readFromNBT(NBTTagCompound nbt) {
			harkosplayername = nbt.getString("harkosplayername");
			stoneuuid = nbt.getString("stoneuuid");
		}

		@Override
		public NBTTagCompound writeToNBT(NBTTagCompound nbt) {
			nbt.setString("harkosplayername", harkosplayername);
			nbt.setString("stoneuuid", stoneuuid);
			return nbt;
		}

		public void syncData(World world) {
			this.markDirty();
			if (world.isRemote) {
				NewzabriMod.PACKET_HANDLER.sendToServer(new WorldSavedDataSyncMessage(1, this));
			} else {
				NewzabriMod.PACKET_HANDLER.sendToDimension(new WorldSavedDataSyncMessage(1, this), world.provider.getDimension());
			}
		}

		public static WorldVariables get(World world) {
			WorldVariables instance = (WorldVariables) world.getPerWorldStorage().getOrLoadData(WorldVariables.class, DATA_NAME);
			if (instance == null) {
				instance = new WorldVariables();
				world.getPerWorldStorage().setData(DATA_NAME, instance);
			}
			return instance;
		}
	}

	public static class WorldSavedDataSyncMessageHandler implements IMessageHandler<WorldSavedDataSyncMessage, IMessage> {
		@Override
		public IMessage onMessage(WorldSavedDataSyncMessage message, MessageContext context) {
			if (context.side == Side.SERVER)
				context.getServerHandler().player.getServerWorld()
						.addScheduledTask(() -> syncData(message, context, context.getServerHandler().player.world));
			else
				Minecraft.getMinecraft().addScheduledTask(() -> syncData(message, context, Minecraft.getMinecraft().player.world));
			return null;
		}

		private void syncData(WorldSavedDataSyncMessage message, MessageContext context, World world) {
			if (context.side == Side.SERVER) {
				message.data.markDirty();
				if (message.type == 0)
					NewzabriMod.PACKET_HANDLER.sendToAll(message);
				else
					NewzabriMod.PACKET_HANDLER.sendToDimension(message, world.provider.getDimension());
			}
			if (message.type == 0) {
				world.getMapStorage().setData(MapVariables.DATA_NAME, message.data);
			} else {
				world.getPerWorldStorage().setData(WorldVariables.DATA_NAME, message.data);
			}
		}
	}

	public static class WorldSavedDataSyncMessage implements IMessage {
		public int type;
		public WorldSavedData data;
		public WorldSavedDataSyncMessage() {
		}

		public WorldSavedDataSyncMessage(int type, WorldSavedData data) {
			this.type = type;
			this.data = data;
		}

		@Override
		public void toBytes(io.netty.buffer.ByteBuf buf) {
			buf.writeInt(this.type);
			ByteBufUtils.writeTag(buf, this.data.writeToNBT(new NBTTagCompound()));
		}

		@Override
		public void fromBytes(io.netty.buffer.ByteBuf buf) {
			this.type = buf.readInt();
			if (this.type == 0)
				this.data = new MapVariables();
			else
				this.data = new WorldVariables();
			this.data.readFromNBT(ByteBufUtils.readTag(buf));
		}
	}
}
