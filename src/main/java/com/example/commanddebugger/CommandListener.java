package com.example.commanddebugger;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.block.Block;
import org.bukkit.command.BlockCommandSender;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.server.ServerCommandEvent;

public class CommandListener implements Listener {

    @EventHandler
    public void onServerCommand(ServerCommandEvent event) {
        CommandSender sender = event.getSender();
        String command = event.getCommand();

        String sourceName;
        if (sender instanceof BlockCommandSender) {
            BlockCommandSender blockSender = (BlockCommandSender) sender;
            Block block = blockSender.getBlock();
            sourceName = "Command Block at " + block.getX() + ", " + block.getY() + ", " + block.getZ();
        } else if (sender.getName().startsWith("@")) { // Functions are executed by a sender with name @...
            sourceName = "Function '" + sender.getName() + "'";
        }
        else {
            return; // Not a command block or function, so we don't need to debug it.
        }

        String message = ChatColor.GRAY + "[CommandDebugger] " +
                ChatColor.YELLOW + sourceName +
                ChatColor.WHITE + " ran command: " +
                ChatColor.AQUA + command;

        Bukkit.getLogger().info(ChatColor.stripColor(message));

        for (Player player : Bukkit.getOnlinePlayers()) {
            if (player.isOp()) {
                player.sendMessage(message);
            }
        }
    }
}
