package me.japherwocky.portals.commands;

import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import me.japherwocky.portals.Portals;
import me.japherwocky.portals.settings.PortalsSettings;

public class InfoCommand extends PortalsCommand {
	
	public InfoCommand(String command, String args, String[] aliases, String description, String permission, boolean adminCommand) {
		super(command,args,aliases,description, permission, adminCommand);
	}
	
	@Override
	public void execute(CommandSender sender, String[] args) {
		
		if (PortalsSettings.showPortalsToPlayers) {
			// The portal browser is an inventory GUI, so only a player can open it.
			// The console (and command blocks, RCON) get the version line instead.
			if (!(sender instanceof Player)) {
				sender.sendMessage("§7[§cPortals§7] Version "+ Portals.getInstance().getDescription().getVersion()+" §7- the portal browser only opens for players in game.");
				return;
			}
			Portals.getCreatePortalManager().handle((Player) sender);
		} else {
			sender.sendMessage("§7[§cPortals§7] Version "+ Portals.getInstance().getDescription().getVersion());
		}
	}
	
	
	
	
}
