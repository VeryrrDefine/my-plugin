package io.github.veryrrdefine.playerdata;

import io.github.veryrrdefine.playerdata.commands.CommandBaixie;
import io.github.veryrrdefine.playerdata.commands.CommandKillme;
import org.bukkit.plugin.java.JavaPlugin;

public final class Playerdata extends JavaPlugin {

    @Override
    public void onEnable() {
        getLogger().info("Plugin Playerdata loaded");

        getCommand("killme").setExecutor(new CommandKillme());
        getCommand("bx").setExecutor(new CommandBaixie());
    }

    @Override
    public void onDisable() {
        getLogger().info("Plugin Playerdata unloaded");
        // Plugin shutdown logic
    }
}
