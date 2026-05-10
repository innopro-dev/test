package fr.inno.addonlg.commands;

import fr.inno.addonlg.gui.GuiRoles;
import fr.inno.addonlg.gui.GuiColorPlayers;
import fr.inno.addonlg.roles.RoleLoupAlerteur;
import fr.ph1lou.werewolfapi.game.WereWolfAPI;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.Optional;

public class AddonCommand implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {

        if (!(sender instanceof Player player)) {
            sender.sendMessage("§cCommande réservée aux joueurs.");
            return true;
        }

        if (args.length == 0) {
            player.sendMessage("§cUtilisation : /lg rolesinfos | /lg color | /lg alerte <pseudo>");
            return true;
        }

        // 📖 /lg rolesinfos
        if (args[0].equalsIgnoreCase("rolesinfos")) {
            GuiRoles.open(player);
            return true;
        }

        // 🎨 /lg color
        if (args[0].equalsIgnoreCase("color")) {
            GuiColorPlayers.open(player);
            return true;
        }

        // 🐺 /lg alerte <pseudo>
        if (args[0].equalsIgnoreCase("alerte")) {

            if (args.length < 2) {
                player.sendMessage("§cUtilisation : /lg alerte <pseudo>");
                return true;
            }

            WereWolfAPI api = (WereWolfAPI) Bukkit.getPluginManager().getPlugin("WereWolfPlugin");
            if (api == null) {
                player.sendMessage("§cLe plugin WereWolf n'est pas actif.");
                return true;
            }

            Optional<? extends IPlayerWW> playerWWOpt = api.getPlayerWW(player.getUniqueId());
            if (playerWWOpt.isEmpty()) {
                player.sendMessage("§cVous n'êtes pas dans la partie.");
                return true;
            }

            IPlayerWW playerWW = playerWWOpt.get();

            if (!(playerWW.getRole() instanceof RoleLoupAlerteur alerteur)) {
                player.sendMessage("§cVous n'êtes pas Loup Alerteur.");
                return true;
            }

            alerteur.alerte(player, args[1]);
            return true;
        }

        player.sendMessage("§cSous-commande inconnue.");
        return true;
    }
}