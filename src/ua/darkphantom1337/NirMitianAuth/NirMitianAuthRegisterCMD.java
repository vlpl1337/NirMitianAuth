package ua.darkphantom1337.NirMitianAuth;

import java.util.Arrays;
import java.util.List;
import java.util.UUID;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class NirMitianAuthRegisterCMD implements CommandExecutor{
	
	public NirMitianAuth plugin;
	
	public NirMitianAuthRegisterCMD(NirMitianAuth plugin) {
		this.plugin = plugin;
	}

	public List<String> bad_chars = Arrays.asList(new String[] {"#",";","@","%","?","!",":","(",")", "$", "*", "^"});
	@Override
	public boolean onCommand(CommandSender sender, Command arg1, String arg2, String[] args) {
		if (sender instanceof Player) {
			UUID id = ((Player)sender).getUniqueId();
			if (NirMitianAuthEvents.in_register.contains(id)) {
				if (args.length == 2) {
					String pass = args[0], ppass = args[1];
					if (pass.equals(ppass)) {
						for(String s : bad_chars) {
							if (pass.contains(s)) {
								sender.sendMessage(plugin.cfg.getMsg("Message.BadPass"));
								return false;
							}
						}
						NirMitianAuthMySQL.registerUser(plugin.cfg.getNextId(), sender.getName(), pass);
						NirMitianAuthEvents.in_register.remove(id);
						sender.sendMessage(plugin.cfg.getMsg("Message.RegSucces"));
						return false;
					} else {
						sender.sendMessage(plugin.cfg.getMsg("Message.PassNoEquals"));
						return false;
					}
				} else {
					sender.sendMessage(plugin.cfg.getMsg("Message.Register"));
					return false;
				}
			} else {
				sender.sendMessage("§aВам не нужно проходить регистрацию!");
				return false;
			}
		}
		return false;
	}

}
