package fr.inno.addonlg;

import fr.inno.addonlg.commands.AddonCommand;
import fr.inno.addonlg.listeners.*;
import fr.ph1lou.werewolfapi.annotations.Author;
import fr.ph1lou.werewolfapi.annotations.ModuleWerewolf;
import fr.ph1lou.werewolfapi.enums.UniversalMaterial;
import org.bukkit.plugin.java.JavaPlugin;

@ModuleWerewolf(key = "addonlg.addon.main",
        loreKeys = {},
        item = UniversalMaterial.CARROT,
        defaultLanguage = "fr",
        authors = @Author(uuid = "00000000-0000-0000-0000-000000000000", name = "Inno"))
public class Main extends JavaPlugin {

    private static Main instance;
    private static boolean gameRunning = false;

    @Override
    public void onEnable() {

        instance = this;

        getLogger().info("§aAddon LG activé !");

        if (getCommand("lg") != null) {
            getCommand("lg").setExecutor(new AddonCommand());
        }

        getServer().getPluginManager().registerEvents(new PlayerJoinListener(), this);
        getServer().getPluginManager().registerEvents(new CompassProtectionListener(), this);
        getServer().getPluginManager().registerEvents(new CompassClickListener(), this);
        getServer().getPluginManager().registerEvents(new GuiProtectionListener(), this);
        getServer().getPluginManager().registerEvents(new GuiPrincipalListener(), this);
        getServer().getPluginManager().registerEvents(new BookProtectionListener(), this);

        // ROLES GUI
        getServer().getPluginManager().registerEvents(new GuiRolesListener(), this);
        getServer().getPluginManager().registerEvents(new GuiVillageoisListener(), this);
        getServer().getPluginManager().registerEvents(new GuiLoupGarouListener(), this);
        getServer().getPluginManager().registerEvents(new GuiNeutresListener(), this);

        // NAVIGATION
        getServer().getPluginManager().registerEvents(new GuiNavigationListener(), this);

        // COLOR SYSTEM
        getServer().getPluginManager().registerEvents(new GuiColorPlayersListener(), this);
        getServer().getPluginManager().registerEvents(new GuiColorChoiceListener(), this);

        // GAME START
        getServer().getPluginManager().registerEvents(new GameStartListener(), this);
    }

    @Override
    public void onDisable() {
        getLogger().info("§cAddon LG désactivé !");
    }

    public static Main getInstance() {
        return instance;
    }

    public static boolean isGameRunning() {
        return gameRunning;
    }

    public static void setGameRunning(boolean value) {
        gameRunning = value;
    }
}