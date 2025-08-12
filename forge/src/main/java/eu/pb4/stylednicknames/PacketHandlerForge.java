package eu.pb4.stylednicknames;

import eu.pb4.stylednicknames.network.NicknameUpdatePacket;
import eu.pb4.stylednicknames.network.client.S2CModPacket;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkDirection;
import net.minecraftforge.network.NetworkEvent;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.PacketDistributor;
import net.minecraftforge.network.simple.SimpleChannel;

import java.util.function.BiConsumer;
import java.util.function.Supplier;

public class PacketHandlerForge {

    public static SimpleChannel INSTANCE =  NetworkRegistry.newSimpleChannel(StyledNicknames.id("packet"), () -> "1.0", s -> true, s -> true);
    private static int packetId = 0;

    public static void registerPackets() {
        INSTANCE.registerMessage(packetId++, NicknameUpdatePacket.class, 
            NicknameUpdatePacket::encode, 
            NicknameUpdatePacket::decode, 
            NicknameUpdatePacket::handle);
    }

    public static <MSG extends S2CModPacket> BiConsumer<MSG, Supplier<NetworkEvent.Context>> wrapS2C() {
        return (msg, contextSupplier) -> {
            contextSupplier.get().enqueueWork(msg::handleClient);
            contextSupplier.get().setPacketHandled(true);
        };
    }

    public static <MSG> void sendToClient(MSG packet, ServerPlayer player) {
        INSTANCE.sendTo(packet, player.connection.connection, NetworkDirection.PLAY_TO_CLIENT);
    }

    public static <MSG> void sendToAll(MSG packet) {
        INSTANCE.send(PacketDistributor.ALL.noArg(), packet);
    }

    public static <MSG> void sendToServer(MSG packet) {
        INSTANCE.sendToServer(packet);
    }
}
