package eu.pb4.stylednicknames;

import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.client.event.RenderNameTagEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.eventbus.api.Event;

public class NicknameEventHandler {
    
    @SubscribeEvent
    public static void onNameFormat(PlayerEvent.NameFormat event) {
        Player player = event.getEntity();
        Component nickname = NickUtils.getStyledNickname(player);
        
        if (nickname != null && NickUtils.shouldDisplay(player)) {
            Component formatted = NickUtils.getDisplayNickName(player, event.getDisplayname());
            event.setDisplayname(formatted);
        }
    }
    
    @SubscribeEvent
    public static void onTabListNameFormat(PlayerEvent.TabListNameFormat event) {
        Player player = event.getEntity();
        Component nickname = NickUtils.getStyledNickname(player);
        
        if (nickname != null && NickUtils.shouldDisplay(player)) {
            Component formatted = NickUtils.getOutputOrVanilla(player, true);
            if (formatted != null) {
                event.setDisplayName(formatted);
            }
        }
    }
    
//    @SubscribeEvent
//    public static void onRenderNameTag(RenderNameTagEvent event) {
//        if (event.getEntity() instanceof Player player) {
//            Component nickname = NickUtils.getStyledNickname(player);
//
//            if (nickname != null && NickUtils.shouldDisplay(player)) {
//                Component formatted = NickUtils.getOutputOrVanilla(player, false);
//                if (formatted != null) {
//                    event.setContent(formatted);
//                    event.setResult(Event.Result.ALLOW);
//                }
//            }
//        }
//    }
}