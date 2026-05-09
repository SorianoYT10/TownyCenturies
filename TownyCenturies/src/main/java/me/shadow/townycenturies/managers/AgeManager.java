package me.shadow.townycenturies.managers;

import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.HashMap;
import java.util.Map;

public class AgeManager {

    private final JavaPlugin plugin;
    private final Map<String, Integer> townAges = new HashMap<>();

    public AgeManager(JavaPlugin plugin) {
        this.plugin = plugin;
    }

    public int getTownAge(String town) {
        return townAges.getOrDefault(town, 1);
    }

    public void setTownAge(String town, int age) {
        townAges.put(town, age);
    }

    public double getUpgradePrice(int nextAge) {
        ConfigurationSection section = plugin.getConfig().getConfigurationSection("ages");

        for (String key : section.getKeys(false)) {
            if (section.getInt(key + ".id") == nextAge) {
                return section.getDouble(key + ".price");
            }
        }

        return 0;
    }
}
