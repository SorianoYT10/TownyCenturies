package me.shadow.townycenturies;

import me.shadow.townycenturies.commands.CenturyCommand;
import me.shadow.townycenturies.listeners.CraftListener;
import me.shadow.townycenturies.managers.AgeManager;
import org.bukkit.plugin.java.JavaPlugin;

public class TownyCenturies extends JavaPlugin {

    private static TownyCenturies instance;
    private AgeManager ageManager;

    @Override
    public void onEnable() {
        instance = this;

        saveDefaultConfig();

        ageManager = new AgeManager(this);

        getCommand("century").setExecutor(new CenturyCommand());

        getServer().getPluginManager().registerEvents(new CraftListener(), this);

        getLogger().info("TownyCenturies enabled!");
    }

    public static TownyCenturies getInstance() {
        return instance;
    }

    public AgeManager getAgeManager() {
        return ageManager;
    }
}
