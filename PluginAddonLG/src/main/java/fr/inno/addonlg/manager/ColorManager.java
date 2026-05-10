package fr.inno.addonlg.manager;

import org.bukkit.ChatColor;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class ColorManager {

    public static Map<UUID, ChatColor> colors = new HashMap<>();

    public static void setColor(UUID uuid, ChatColor color) {
        colors.put(uuid, color);
    }

    public static ChatColor getColor(UUID uuid) {
        return colors.getOrDefault(uuid, ChatColor.WHITE);
    }
}