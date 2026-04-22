package dev.jack4444.DreamCurseReversal;

import org.bukkit.plugin.java.JavaPlugin;

public final class DreamCurseReversal extends JavaPlugin {

    @Override
    public void onEnable() {
        // Plugin startup logic
        this.getLogger().info("DreamCurseReversal Enabled");
        this.getServer().getPluginManager().registerEvents(new AnvilListener(), this);
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}
