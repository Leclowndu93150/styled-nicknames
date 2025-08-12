package eu.pb4.stylednicknames.network;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraftforge.network.NetworkEvent;

import java.util.UUID;
import java.util.function.Supplier;

public class NicknameUpdatePacket {
    private final UUID playerUUID;
    private final Component nickname; // null means clear nickname
    
    public NicknameUpdatePacket(UUID playerUUID, Component nickname) {
        this.playerUUID = playerUUID;
        this.nickname = nickname;
    }
    
    public static void encode(NicknameUpdatePacket packet, FriendlyByteBuf buffer) {
        buffer.writeUUID(packet.playerUUID);
        buffer.writeBoolean(packet.nickname != null);
        if (packet.nickname != null) {
            buffer.writeComponent(packet.nickname);
        }
    }
    
    public static NicknameUpdatePacket decode(FriendlyByteBuf buffer) {
        UUID playerUUID = buffer.readUUID();
        Component nickname = null;
        if (buffer.readBoolean()) {
            nickname = buffer.readComponent();
        }
        return new NicknameUpdatePacket(playerUUID, nickname);
    }
    
    public static void handle(NicknameUpdatePacket packet, Supplier<NetworkEvent.Context> contextSupplier) {
        NetworkEvent.Context context = contextSupplier.get();
        context.enqueueWork(() -> {
            ClientNicknameHandler.updateNickname(packet.playerUUID, packet.nickname);
        });
        context.setPacketHandled(true);
    }
    
    public UUID getPlayerUUID() {
        return playerUUID;
    }
    
    public Component getNickname() {
        return nickname;
    }
}