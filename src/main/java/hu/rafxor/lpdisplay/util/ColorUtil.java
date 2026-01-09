package hu.rafxor.lpdisplay.util;

import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import org.bukkit.ChatColor;

public class ColorUtil {
    private ColorUtil() {}

    private static final LegacyComponentSerializer LEGACY_SERIALIZER = LegacyComponentSerializer.legacySection();

    public static String extractLastColor(String s) {
        ChatColor last = null;
        for (int i = 0; i < s.length() - 1; i++) {
            if (s.charAt(i) == ChatColor.COLOR_CHAR) {
                ChatColor c = ChatColor.getByChar(s.charAt(i + 1));
                if (c != null && c.isColor()) last = c;
            }
        }
        return last != null ? last.toString() : null;
    }

    public static TextColor chatColorToTextColor(ChatColor chatColor) {
        if (chatColor == null) return NamedTextColor.WHITE;

        return switch (chatColor) {
            case BLACK -> NamedTextColor.BLACK;
            case DARK_BLUE -> NamedTextColor.DARK_BLUE;
            case DARK_GREEN -> NamedTextColor.DARK_GREEN;
            case DARK_AQUA -> NamedTextColor.DARK_AQUA;
            case DARK_RED -> NamedTextColor.DARK_RED;
            case DARK_PURPLE -> NamedTextColor.DARK_PURPLE;
            case GOLD -> NamedTextColor.GOLD;
            case GRAY -> NamedTextColor.GRAY;
            case DARK_GRAY -> NamedTextColor.DARK_GRAY;
            case BLUE -> NamedTextColor.BLUE;
            case GREEN -> NamedTextColor.GREEN;
            case AQUA -> NamedTextColor.AQUA;
            case RED -> NamedTextColor.RED;
            case LIGHT_PURPLE -> NamedTextColor.LIGHT_PURPLE;
            case YELLOW -> NamedTextColor.YELLOW;
            case WHITE -> NamedTextColor.WHITE;
            default -> NamedTextColor.WHITE;
        };
    }

    public static TextColor toTextColor(String colorCode) {
        if (colorCode == null || colorCode.length() < 2) return null;
        if (colorCode.charAt(0) != ChatColor.COLOR_CHAR) return null;

        ChatColor chatColor = ChatColor.getByChar(colorCode.charAt(1));
        if (chatColor == null || !chatColor.isColor()) return null;

        return chatColorToTextColor(chatColor);
    }

    public static ChatColor toChatColor(String colorCode) {
        if (colorCode == null || colorCode.length() < 2) return null;
        if (colorCode.charAt(0) != ChatColor.COLOR_CHAR) return null;
        ChatColor c = ChatColor.getByChar(colorCode.charAt(1));
        return (c != null && c.isColor()) ? c : null;
    }
}
