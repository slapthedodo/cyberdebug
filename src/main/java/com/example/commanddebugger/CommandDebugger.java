package com.example.commanddebugger;

import org.bukkit.plugin.java.JavaPlugin;

public class CommandDebugger extends JavaPlugin {

    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(new CommandListener(), this);
        getLogger().info("CommandDebugger has been enabled.");
    }

    @Override
    public void onDisable() {
        getLogger().info("CommandDebugger has been disabled.");
    }
}
