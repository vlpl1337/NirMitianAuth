package ua.darkphantom1337.NirMitianAuth;

import java.util.UUID;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class NirMitianAuthLoginCMD implements CommandExecutor{
	
	public NirMitianAuth plugin;
	
	public NirMitianAuthLoginCMD(NirMitianAuth plugin) {
		this.plugin = plugin;
	}

	@Override
	public boolean onCommand(CommandSender sender, Command arg1, String arg2, String[] args) {
		if (sender instanceof Player) {
			UUID id = ((Player)sender).getUniqueId();
			if (NirMitianAuthEvents.in_login.contains(id)) {
				if (args.length == 1) {
					String pass = args[0];
					if (NirMitianAuthMySQL.getUserPassword(sender.getName()).equals(pass)) {
						NirMitianAuthEvents.in_login.remove(id);
						sender.sendMessage(plugin.cfg.getMsg("Message.LoginSucces"));
						return true;
					} else {
						sender.sendMessage(plugin.cfg.getMsg("Message.WrongPassword"));
						return false;
					}
				} else {
					sender.sendMessage(plugin.cfg.getMsg("Message.Login"));
					return false;
				}
			} else {
				sender.sendMessage("§aВам не нужно авторизовываться :-(");
				return false;
			}
		}
		return false;
	}

}
