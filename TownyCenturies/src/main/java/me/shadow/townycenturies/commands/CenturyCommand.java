package me.shadow.townycenturies.commands;

import com.palmergames.bukkit.towny.TownyAPI;
import me.shadow.townycenturies.TownyCenturies;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class CenturyCommand implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {

        if (!(sender instanceof Player player)) return true;

        String town;

        try {
            town = TownyAPI.getInstance()
                    .getResident(player.getUniqueId())
                    .getTown()
                    .getName();
        } catch (Exception e) {
            player.sendMessage("§cВы не состоите в городе!");
            return true;
        }

        int age = TownyCenturies.getInstance()
                .getAgeManager()
                .getTownAge(town);

        player.sendMessage("§6Текущий век города: §e" + age);

        return true;
    }
}
