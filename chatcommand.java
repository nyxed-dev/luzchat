package pl.luzcraft.chat;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public class ChatCommand implements CommandExecutor, TabCompleter {

    private final LuzChat plugin;

    public ChatCommand(LuzChat plugin) {
        this.plugin = plugin;
    }

    private String getMessage(String path) {
        String prefix = plugin.getConfig().getString("messages.prefix", "");
        String msg = plugin.getConfig().getString(path, "Brak wiadomosci w config.yml");
        return ChatColor.translateAlternateColorCodes('&', prefix + msg);
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        if (args.length == 0) {
            sender.sendMessage(getMessage("messages.usage"));
            return true;
        }

        String action = args[0].toLowerCase();

        switch (action) {
            case "clear":
                for (int i = 0; i < 100; i++) {
                    Bukkit.broadcastMessage("");
                }
                Bukkit.broadcastMessage(getMessage("messages.chat-cleared"));
                break;

            case "wylacz":
                if (!plugin.isChatEnabled()) {
                    sender.sendMessage(ChatColor.RED + "Czat jest juz wylaczony!");
                    return true;
                }
                plugin.setChatEnabled(false);
                Bukkit.broadcastMessage(getMessage("messages.chat-disabled"));
                break;

            case "wlacz":
                if (plugin.isChatEnabled()) {
                    sender.sendMessage(ChatColor.RED + "Czat jest juz wlaczony!");
                    return true;
                }
                plugin.setChatEnabled(true);
                Bukkit.broadcastMessage(getMessage("messages.chat-enabled"));
                break;

            default:
                sender.sendMessage(getMessage("messages.usage"));
                break;
        }
        return true;
    }

    @Override
    public @Nullable List<String> onTabComplete(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        List<String> completions = new ArrayList<>();

        if (args.length == 1 && sender.hasPermission("luzchat.admin")) {
            String typed = args[0].toLowerCase();

            if ("wlacz".startsWith(typed)) completions.add("wlacz");
            if ("wylacz".startsWith(typed)) completions.add("wylacz");
            if ("clear".startsWith(typed)) completions.add("clear");
        }
        return completions;
    }
}
