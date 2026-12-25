package dev.chickentab;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.Locale;

public class ChickenTab extends JavaPlugin {
    @Override
    public void onEnable() {
        // Refresh every second
        getServer().getScheduler().runTaskTimer(this, this::update, 1L, 20L);
    }

    private void update() {
        Component header = Component.text("EntropyMC", NamedTextColor.LIGHT_PURPLE, TextDecoration.BOLD)
                .append(Component.newline());
        String tps = String.format(Locale.US, "%.2f", Math.min(20.0, getServer().getTPS()[0]));
        int online = getServer().getOnlinePlayers().size();

        for (Player p : getServer().getOnlinePlayers()) {
            Component footer = Component.newline().append(Component.text(
                    tps + " tps \u2014 " + online + " players online \u2014 " + p.getPing() + " ping",
                    NamedTextColor.DARK_GRAY));
            p.sendPlayerListHeaderAndFooter(header, footer);
        }
    }
}
