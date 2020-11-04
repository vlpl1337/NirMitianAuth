package ua.darkphantom1337.NirMitianAuth;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerMoveEvent;

public class NirMitianAuthEvents implements Listener {

	public NirMitianAuth plugin;
	
	public NirMitianAuthEvents(NirMitianAuth plugin) {
		this.plugin = plugin;
	}
	
	public static List<UUID> in_register = new ArrayList<UUID>();
	public static List<UUID> in_login = new ArrayList<UUID>();

	@EventHandler
	public void NirMitianAuthJoin(PlayerJoinEvent e) {
		Player p = e.getPlayer();
		if(NirMitianAuthMySQL.isRegister(p.getName())) {
			in_login.add(p.getUniqueId());
			p.sendMessage(plugin.cfg.getMsg("Message.Login"));
		} else {
			in_register.add(p.getUniqueId());
			p.sendMessage(plugin.cfg.getMsg("Message.Register"));
		}
	}
	
	@EventHandler
	public void NirMitianAuthMove(PlayerMoveEvent e) {
		if (in_register.contains(e.getPlayer().getUniqueId()) || in_login.contains(e.getPlayer().getUniqueId()))
			e.setCancelled(true);
	}
	
}
