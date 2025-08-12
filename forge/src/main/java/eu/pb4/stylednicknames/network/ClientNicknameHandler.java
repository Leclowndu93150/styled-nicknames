package eu.pb4.stylednicknames.network;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class ClientNicknameHandler {
    private static final Map<UUID, Component> CLIENT_NICKNAMES = new HashMap<>();
    
    public static void updateNickname(UUID playerUUID, Component nickname) {
        if (nickname != null) {
            CLIENT_NICKNAMES.put(playerUUID, nickname);
        } else {
            CLIENT_NICKNAMES.remove(playerUUID);
        }

        ClientLevel level = Minecraft.getInstance().level;
        if (level != null) {
            Player player = level.getPlayerByUUID(playerUUID);
            if (player != null) {
                player.refreshDisplayName();
            }
        }
    }
    
    public static Component getNickname(UUID playerUUID) {
        return CLIENT_NICKNAMES.get(playerUUID);
    }
    
    public static boolean hasNickname(UUID playerUUID) {
        return CLIENT_NICKNAMES.containsKey(playerUUID);
    }
    
    public static void clearAll() {
        CLIENT_NICKNAMES.clear();
    }
}