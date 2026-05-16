package pl.luzcraft.chat;

import org.bukkit.plugin.java.JavaPlugin;

public final class LuzChat extends JavaPlugin {

    // Zmienna przechowująca stan czatu (domyślnie włączony)
    private boolean chatEnabled = true;

    @Override
    public void onEnable() {
        saveDefaultConfig(); // Ładuje plik config.yml, jeśli go nie ma

        // Rejestracja nasłuchiwacza czatu
        getServer().getPluginManager().registerEvents(new ChatListener(this), this);

        // Rejestracja komendy i podpowiedzi z Tab
        ChatCommand chatCommand = new ChatCommand(this);
        if (getCommand("luzchat") != null) {
            getCommand("luzchat").setExecutor(chatCommand);
            getCommand("luzchat").setTabCompleter(chatCommand);
        }

        getLogger().info("Plugin LuzChat zostal wlaczony!");
    }

    public boolean isChatEnabled() {
        return chatEnabled;
    }

    public void setChatEnabled(boolean chatEnabled) {
        this.chatEnabled = chatEnabled;
    }
}