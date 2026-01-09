package hu.rafxor.lpdisplay.model;

public record PlayerMeta(String prefix, String nameColor, boolean fallback) {
    public static PlayerMeta fallback(String prefix, String nameColor) {
        return new PlayerMeta(prefix, nameColor, true);
    }

    public static PlayerMeta normal(String prefix, String nameColor) {
        return new PlayerMeta(prefix, nameColor, false);
    }
}
