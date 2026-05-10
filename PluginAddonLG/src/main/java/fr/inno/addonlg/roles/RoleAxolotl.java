package fr.inno.addonlg.roles;

import fr.ph1lou.werewolfapi.annotations.Role;
import fr.ph1lou.werewolfapi.enums.Category;
import fr.ph1lou.werewolfapi.enums.RoleAttribute;
import fr.ph1lou.werewolfapi.enums.UniversalPotionEffectType;
import fr.ph1lou.werewolfapi.events.game.day_cycle.DayEvent;
import fr.ph1lou.werewolfapi.events.game.day_cycle.NightEvent;
import fr.ph1lou.werewolfapi.game.WereWolfAPI;
import fr.ph1lou.werewolfapi.player.impl.PotionModifier;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import fr.ph1lou.werewolfapi.role.impl.RoleImpl;
import fr.ph1lou.werewolfapi.role.utils.DescriptionBuilder;
import org.bukkit.event.EventHandler;
import org.jetbrains.annotations.NotNull;

@Role(
        key = "addonlg.role.axolotl.display",
        category = Category.VILLAGER,
        attribute = RoleAttribute.VILLAGER
)
public class RoleAxolotl extends RoleImpl {

    public RoleAxolotl(WereWolfAPI game, IPlayerWW playerWW) {
        super(game, playerWW);
    }

    @Override
    public @NotNull String getDescription() {
        return new DescriptionBuilder(game, this)
                .setDescription(game.translate("addonlg.role.axolotl.description"))
                .build();
    }

    @Override
    public void recoverPower() {
        // Rien de spécial
    }

    @Override
    public void recoverPotionEffect() {
        // Rien au départ, les effets sont gérés par DayEvent/NightEvent
    }

    @EventHandler
    public void onDay(DayEvent event) {
        // ✅ Le jour : Water Breathing + Résistance
        this.getPlayerWW().addPotionModifier(
                PotionModifier.add(UniversalPotionEffectType.WATER_BREATHING, this.getKey())
        );
        this.getPlayerWW().addPotionModifier(
                PotionModifier.add(UniversalPotionEffectType.RESISTANCE, this.getKey())
        );
    }

    @EventHandler
    public void onNight(NightEvent event) {
        // ❌ La nuit : on retire les effets
        this.getPlayerWW().addPotionModifier(
                PotionModifier.remove(UniversalPotionEffectType.WATER_BREATHING, this.getKey(), 0)
        );
        this.getPlayerWW().addPotionModifier(
                PotionModifier.remove(UniversalPotionEffectType.RESISTANCE, this.getKey(), 0)
        );
    }
}