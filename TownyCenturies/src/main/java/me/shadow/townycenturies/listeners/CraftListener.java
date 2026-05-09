package me.shadow.townycenturies.listeners;

import com.palmergames.bukkit.towny.TownyAPI;
import me.shadow.townycenturies.TownyCenturies;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.CraftItemEvent;

public class CraftListener implements Listener {

    @EventHandler
    public void onCraft(CraftItemEvent event) {

        if (!(event.getWhoClicked() instanceof Player player)) return;

        String townName;

        try {
            townName = TownyAPI.getInstance()
                    .getResident(player.getUniqueId())
                    .getTown()
                    .getName();
        } catch (Exception e) {
            return;
        }

        int age = TownyCenturies.getInstance()
                .getAgeManager()
                .getTownAge(townName);

        Material result = event.getRecipe().getResult().getType();

        if (age == 1) {
            if (result == Material.IRON_PICKAXE ||
                result == Material.HOPPER ||
                result == Material.REDSTONE) {

                event.setCancelled(true);

                player.sendMessage("§cВаш город ещё не открыл эту технологию!");
            }
        }
    }
}
