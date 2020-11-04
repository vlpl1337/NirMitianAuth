package ua.darkphantom1337.NirMitianAuth;

import java.io.File;
import java.io.IOException;
import java.util.List;

import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

public class NirMitianAuthConfig {
	
	private NirMitianAuth plugin;

	public NirMitianAuthConfig(NirMitianAuth plugin) {
		this.plugin = plugin;
		setupCfgFile();
		if (getCfgFile().isSet("NirMitianAuth"))
			saveCfgFile();
		else
			firstFill();
	}

	public FileConfiguration filecfg;
	public File file;

	public void setupCfgFile() {
		if (!plugin.getDataFolder().exists()) {
			plugin.getDataFolder().mkdir();
		}
		file = new File(plugin.getDataFolder(), "config.yml");
		if (!file.exists()) {
			try {
				file.createNewFile();
			} catch (IOException localIOException) {
			}
		}
		new YamlConfiguration();
		filecfg = YamlConfiguration.loadConfiguration(file);
	}

	public FileConfiguration getCfgFile() {
		return filecfg;
	}

	public void saveCfgFile() {
		try {
			filecfg.save(file);
		} catch (IOException localIOException) {
		}
	}

	public void reloadCfgFile() {
		new YamlConfiguration();
		filecfg = YamlConfiguration.loadConfiguration(file);
	}

	public void firstFill() {
		getCfgFile().set("NirMitianAuth", " File: config.yml || Author: DarkPhantom1337");
		getCfgFile().set("MySQL.URL", "db4free.net");
		getCfgFile().set("MySQL.DBNAME", "nirmitianauth");
		getCfgFile().set("MySQL.USER", "darkphantom1337");
		getCfgFile().set("MySQL.PASS", "nirmitianauth");
		getCfgFile().set("NextUserID", 1);

		getCfgFile().set("Message.Register", "[ｉ] Для регистрации аккаунта введите: /register <password> <password>.");
		getCfgFile().set("Message.BadPass", "[ｉ] Пароль не должен содержать символы [#@!$%^&*].");
		getCfgFile().set("Message.PassNoEquals", "[ｉ] Пароли не совпадают.");
		getCfgFile().set("Message.RegSucces", "[ｉ] Вы успешно создали аккаунт , приятной вам игры.");
		getCfgFile().set("Message.Login", "[ｉ] Для авторизации аккаунта введите: /login <password>");
		getCfgFile().set("Message.WrongPassword", "[ｉ] Вы ввели не правильный пароль.");
		getCfgFile().set("Message.LoginSucces", "[ｉ] Вы успешно авторизовались , приятной вам игры.");
		saveCfgFile();
	}

	public String getS(String path) {
		return getCfgFile().getString(path);
	}

	public List<String> getL(String path) {
		return getCfgFile().getStringList(path);
	}
	
	public String getMsg(String path) {
		return getCfgFile().getString(path).replaceAll("&", "§");
	}

	public Integer getNextId() {
		Integer id = getCfgFile().getInt("NextUserID");
		getCfgFile().set("NextUserID", id+1);
		saveCfgFile();
		return id;
	}
	
}
