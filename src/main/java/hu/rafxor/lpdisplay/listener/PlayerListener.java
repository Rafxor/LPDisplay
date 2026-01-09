package hu.rafxor.lpdisplay.listener;

import hu.rafxor.lpdisplay.tag.NametagService;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;

public class PlayerListener implements Listener {

    private final NametagService nametagService;

    public PlayerListener(NametagService nametagService) {
        this.nametagService = nametagService;
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        nametagService.apply(event.getPlayer());
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        nametagService.remove(event.getPlayer());
    }
}
