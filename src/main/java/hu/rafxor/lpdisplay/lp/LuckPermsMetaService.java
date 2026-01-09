package hu.rafxor.lpdisplay.lp;

import hu.rafxor.lpdisplay.model.PlayerMeta;
import hu.rafxor.lpdisplay.util.ColorUtil;
import net.luckperms.api.LuckPerms;
import net.luckperms.api.cacheddata.CachedMetaData;
import net.luckperms.api.model.user.User;
import org.bukkit.ChatColor;

import java.util.UUID;

public class LuckPermsMetaService {

    private final LuckPerms lp;

    public LuckPermsMetaService(LuckPerms lp) {
        this.lp = lp;
    }

    public PlayerMeta getMeta(UUID uuid) {
        User user = lp.getUserManager().getUser(uuid);
        if (user == null) {
            return PlayerMeta.fallback("", ChatColor.WHITE.toString());
        }

        CachedMetaData meta = user.getCachedData().getMetaData();

        String prefix = meta.getPrefix();
        if (prefix == null) prefix = "";

        String coloredPrefix = ChatColor.translateAlternateColorCodes('&', prefix);

        String nameColor = ColorUtil.extractLastColor(coloredPrefix);
        if (nameColor == null) nameColor = ChatColor.WHITE.toString();

        return PlayerMeta.normal(coloredPrefix, nameColor);
    }
}
