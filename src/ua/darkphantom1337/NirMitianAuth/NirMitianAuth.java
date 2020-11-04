package ua.darkphantom1337.NirMitianAuth;

import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

public class NirMitianAuth extends JavaPlugin {

	public NirMitianAuthMySQL database;
	public NirMitianAuthConfig cfg;

	public void onEnable() {
		try {
			cfg = new NirMitianAuthConfig(this);
			getCommand("login").setExecutor(new NirMitianAuthLoginCMD(this));
			getCommand("register").setExecutor(new NirMitianAuthRegisterCMD(this));
			Bukkit.getPluginManager().registerEvents(new NirMitianAuthEvents(this), this);
			NirMitianAuthMySQL.connectToBase(cfg.getMsg("MySQL.URL"), cfg.getMsg("MySQL.DBNAME"), cfg.getMsg("MySQL.USER"), cfg.getMsg("MySQL.PASS"));
			getLogger().info("Plugin succesfully enabled!");
		} catch (Exception e) {
			e.printStackTrace();
			this.setEnabled(false);
		}
	}

	public void onDisable() {
		getLogger().info("Plugin disabled!");
	}

}
