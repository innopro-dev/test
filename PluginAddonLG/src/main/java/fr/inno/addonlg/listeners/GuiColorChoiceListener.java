package fr.inno.addonlg.listeners;

import fr.inno.addonlg.manager.ColorManager;
import fr.ph1lou.werewolfapi.events.UpdateNameTagEvent;
import fr.ph1lou.werewolfapi.game.WereWolfAPI;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;

public class GuiColorChoiceListener implements Listener {

    @EventHandler
    public void onClick(InventoryClickEvent event) {

        String title = event.getView().getTitle();
        if (title == null || !title.startsWith("§4Choix couleur")) return;

        event.setCancelled(true);

        Player viewer = (Player) event.getWhoClicked();
        ItemStack item = event.getCurrentItem();
        if (item == null || !item.hasItemMeta()) return;

        String display = item.getItemMeta().getDisplayName();
        String targetName = title.replace("§4Choix couleur : ", "");
        Player target = Bukkit.getPlayerExact(targetName);

        if (target == null) {
            viewer.sendMessage("§cJoueur introuvable.");
            return;
        }

        ChatColor color = convert(display);

        if (color == null) {
            viewer.sendMessage("§cCouleur invalide.");
            return;
        }

        // 💾 Sauvegarde dans ColorManager (backup)
        ColorManager.setColor(target.getUniqueId(), color);

        // ✅ Utilise l'API LG si une partie est en cours
        WereWolfAPI api = (WereWolfAPI) Bukkit.getPluginManager().getPlugin("WereWolfPlugin");
        if (api != null) {
            api.getPlayerWW(viewer.getUniqueId()).ifPresent(viewerWW -> {
                api.getPlayerWW(target.getUniqueId()).ifPresent(targetWW -> {
                    targetWW.setColor(viewerWW, color);
                    // ✅ fire avec le TARGET pour refresh son nametag
                    Bukkit.getPluginManager().callEvent(new UpdateNameTagEvent(target));
                });
            });
        }
    }

    private ChatColor convert(String name) {
        if (name == null) return null;
        String clean = ChatColor.stripColor(name).toLowerCase();
        return switch (clean) {
            case "noir" -> ChatColor.BLACK;
            case "rouge" -> ChatColor.RED;
            case "vert" -> ChatColor.GREEN;
            case "vert clair" -> ChatColor.GREEN;
            case "bleu" -> ChatColor.BLUE;
            case "violet" -> ChatColor.DARK_PURPLE;
            case "cyan" -> ChatColor.DARK_AQUA;
            case "gris clair" -> ChatColor.GRAY;
            case "gris" -> ChatColor.DARK_GRAY;
            case "rose" -> ChatColor.LIGHT_PURPLE;
            case "jaune" -> ChatColor.YELLOW;
            case "bleu clair" -> ChatColor.AQUA;
            case "orange" -> ChatColor.GOLD;
            case "blanc" -> ChatColor.WHITE;
            case "marron" -> ChatColor.DARK_RED;
            case "magenta" -> ChatColor.LIGHT_PURPLE;
            default -> null;
        };
    }
}