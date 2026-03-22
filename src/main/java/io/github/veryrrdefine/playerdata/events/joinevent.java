package io.github.veryrrdefine.playerdata.events;

import org.bukkit.ChatColor;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

public class joinevent implements Listener {
    @EventHandler
    public static void PlayerJoinEvent(PlayerJoinEvent event)
    {
        event.setJoinMessage(ChatColor.YELLOW + event.getPlayer().getName() + " 加入了服务器");
        event.getPlayer().sendMessage(net.md_5.bungee.api.ChatColor.RED + event.getPlayer().getName() + "");
    }
}