package pl.luzcraft.chat;

import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerChatEvent;

public class ChatListener implements Listener {

    private final LuzChat plugin;

    public ChatListener(LuzChat plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onPlayerChat(AsyncPlayerChatEvent event) {
        Player player = event.getPlayer();

        if (!plugin.isChatEnabled() && !player.hasPermission("luzchat.admin")) {
            event.setCancelled(true);

            String prefix = plugin.getConfig().getString("messages.prefix", "&8[&bLuzChat&8] &7");
            String msg = plugin.getConfig().getString("messages.chat-is-muted", "&cPrzykro mi, czat jest wylaczony!");

            String finalMessage = ChatColor.translateAlternateColorCodes('&', prefix + msg);
            player.sendMessage(finalMessage);
        }
    }
}