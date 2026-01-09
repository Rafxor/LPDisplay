package hu.rafxor.lpdisplay;

import hu.rafxor.lpdisplay.listener.ChatListener;
import hu.rafxor.lpdisplay.listener.PlayerListener;
import hu.rafxor.lpdisplay.lp.LuckPermsMetaService;
import hu.rafxor.lpdisplay.tag.NametagService;
import net.luckperms.api.LuckPerms;
import net.luckperms.api.LuckPermsProvider;
import net.luckperms.api.event.EventBus;
import net.luckperms.api.event.user.UserDataRecalculateEvent;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scoreboard.Scoreboard;

import java.util.UUID;

public final class LPDisplay extends JavaPlugin {

    private LuckPerms lp;
    private LuckPermsMetaService metaService;
    private NametagService nametagService;

    @Override
    public void onEnable() {
        try {
            lp = LuckPermsProvider.get();
        } catch (IllegalStateException e) {
            getLogger().severe("LuckPerms not found! Disabling plugin.");
            getServer().getPluginManager().disablePlugin(this);
            return;
        }

        Scoreboard scoreboard = Bukkit.getScoreboardManager().getMainScoreboard();

        metaService = new LuckPermsMetaService(lp);
        nametagService = new NametagService(scoreboard, metaService, this);

        getServer().getPluginManager().registerEvents(new PlayerListener(nametagService), this);
        getServer().getPluginManager().registerEvents(new ChatListener(metaService), this);

        for (Player player : Bukkit.getOnlinePlayers()) {
            nametagService.apply(player);
        }

        EventBus bus = lp.getEventBus();
        bus.subscribe(this, UserDataRecalculateEvent.class, this::onUserRecalc);

        getLogger().info("LPDisplay enabled with Adventure API support.");
    }

    @Override
    public void onDisable() {
        for (Player player : Bukkit.getOnlinePlayers()) {
            nametagService.remove(player);
        }
    }

    private void onUserRecalc(UserDataRecalculateEvent event) {
        UUID uuid = event.getUser().getUniqueId();
        Player player = Bukkit.getPlayer(uuid);
        if (player == null) return;

        Bukkit.getScheduler().runTask(this, () -> nametagService.apply(player));
    }
}
