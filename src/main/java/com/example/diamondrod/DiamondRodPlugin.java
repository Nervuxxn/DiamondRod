package com.example.diamondrod;

import org.bukkit.command.PluginCommand;
import org.bukkit.plugin.java.JavaPlugin;

public final class DiamondRodPlugin extends JavaPlugin {

    private RodItem rod;

    @Override
    public void onEnable() {
        saveDefaultConfig();
        this.rod = new RodItem(this);

        getServer().getPluginManager().registerEvents(new FishListener(this), this);

        PluginCommand cmd = getCommand("diamondrod");
        if (cmd != null) {
            GiveCommand handler = new GiveCommand(this);
            cmd.setExecutor(handler);
            cmd.setTabCompleter(handler);
        }
    }

    public RodItem rod() {
        return rod;
    }
}
