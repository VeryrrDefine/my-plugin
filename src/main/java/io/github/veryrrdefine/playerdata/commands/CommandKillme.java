package io.github.veryrrdefine.playerdata.commands;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.damage.DamageSource;
import org.bukkit.damage.DamageType;
import org.bukkit.entity.Player;

public class CommandKillme implements CommandExecutor {
    @Override
    public boolean onCommand(CommandSender sender, Command command, String s, String[] strings) {
        if (sender instanceof Player player) {
            player.damage(131072d, DamageSource.builder(DamageType.OUT_OF_WORLD).build());
            return true;
        }

        return false;
    }
}
