package hu.rafxor.lpdisplay.listener;

import hu.rafxor.lpdisplay.lp.LuckPermsMetaService;
import hu.rafxor.lpdisplay.model.PlayerMeta;
import io.papermc.paper.event.player.AsyncChatEvent;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

public class ChatListener implements Listener {

    private final LuckPermsMetaService metaService;
    private final LegacyComponentSerializer legacySerializer = LegacyComponentSerializer.legacySection();


    public ChatListener(LuckPermsMetaService metaService) {
        this.metaService = metaService;
    }

    @EventHandler
    public void onChat(AsyncChatEvent event) {
        Player player = event.getPlayer();
        PlayerMeta meta = metaService.getMeta(player.getUniqueId());
        Component prefixComponent = legacySerializer.deserialize(meta.prefix());
        Component nameColorComponent = legacySerializer.deserialize(meta.nameColor());
        Component playerNameComponent = Component.text(player.getName());

        Component formattedName = prefixComponent
                .append(nameColorComponent)
                .append(playerNameComponent);

        Component chatFormat = formattedName
                .append(Component.text(": ", NamedTextColor.GRAY))
                .append(Component.text("", NamedTextColor.WHITE))
                .append(event.message());

        event.renderer((source, sourceDisplayName, message, viewer) -> chatFormat);
    }
}
