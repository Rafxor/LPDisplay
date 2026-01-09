package hu.rafxor.lpdisplay.tag;

import hu.rafxor.lpdisplay.lp.LuckPermsMetaService;
import hu.rafxor.lpdisplay.model.PlayerMeta;
import hu.rafxor.lpdisplay.util.ColorUtil;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.bukkit.scoreboard.Scoreboard;
import org.bukkit.scoreboard.Team;

public class NametagService {

    private final Scoreboard scoreboard;
    private final LuckPermsMetaService metaService;
    private final Plugin plugin;
    private final LegacyComponentSerializer legacySerializer = LegacyComponentSerializer.legacySection();


    public NametagService(Scoreboard scoreboard, LuckPermsMetaService metaService, Plugin plugin) {
        this.scoreboard = scoreboard;
        this.metaService = metaService;
        this.plugin = plugin;
    }

    public void apply(Player player) {
        apply(player, 0);
    }

    public void apply(Player player, int attempt) {
        remove(player);

        PlayerMeta meta = metaService.getMeta(player.getUniqueId());

        player.setPlayerListName(meta.prefix() + meta.nameColor() + player.getName() + ChatColor.RESET);

        Team team = getOrCreateTeam(meta);
        team.addEntry(player.getName());

        player.setScoreboard(scoreboard);

        if (meta.fallback() && attempt < 3) {
            long delayTicks = 20L * (attempt + 1);
            Bukkit.getScheduler().runTaskLater(plugin, () -> {
                if (player.isOnline()) apply(player, attempt + 1);
            }, delayTicks);
        }
    }

    public void remove(Player player) {
        for (Team t : scoreboard.getTeams()) {
            if (t.getName().startsWith("pt_") && t.hasEntry(player.getName())) {
                t.removeEntry(player.getName());
            }
        }
    }

    public Team getOrCreateTeam(PlayerMeta meta) {
        String key = "pt_" + Integer.toHexString(meta.prefix().hashCode());

        Team team = scoreboard.getTeam(key);
        if (team == null) {
            team = scoreboard.registerNewTeam(key);
        }

        Component prefixComponent = legacySerializer.deserialize(meta.prefix());
        team.prefix(prefixComponent);

        team.suffix(Component.empty());

        TextColor teamColor = ColorUtil.toTextColor(meta.nameColor());
        if (teamColor != null) {
            try {
                team.color(net.kyori.adventure.text.format.NamedTextColor.nearestTo(teamColor));
            } catch (NoSuchMethodError ignored) {
                ChatColor chatColor = ColorUtil.toChatColor(meta.nameColor());
                if (chatColor != null) {
                    try { team.setColor(chatColor); } catch (NoSuchMethodError ignored2) {}
                }
            }
        }

        return team;
    }
}
