package com.example.diamondrod;

import org.bukkit.Material;
import org.bukkit.entity.FishHook;
import org.bukkit.entity.Item;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerFishEvent;
import org.bukkit.inventory.ItemStack;

import java.util.concurrent.ThreadLocalRandom;

public final class FishListener implements Listener {

    private final DiamondRodPlugin plugin;

    public FishListener(DiamondRodPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onFish(PlayerFishEvent event) {
        PlayerFishEvent.State state = event.getState();
        if (state != PlayerFishEvent.State.FISHING && state != PlayerFishEvent.State.CAUGHT_FISH) {
            return;
        }

        Player player = event.getPlayer();
        if (!player.hasPermission("diamondrod.use")) {
            return;
        }

        // Vanilla uses the main-hand rod if there is one, otherwise the off-hand rod.
        ItemStack main = player.getInventory().getItemInMainHand();
        ItemStack off = player.getInventory().getItemInOffHand();
        ItemStack used = main.getType() == Material.FISHING_ROD ? main : off;

        if (!plugin.rod().isDiamondRod(used)) {
            return;
        }

        if (state == PlayerFishEvent.State.FISHING) {
            applyInstantLure(event.getHook());
            return;
        }

        // CAUGHT_FISH: replace whatever was caught (fish, junk, treasure) with diamonds.
        if (!(event.getCaught() instanceof Item item)) {
            return;
        }

        int min = Math.max(1, plugin.getConfig().getInt("min-amount", 1));
        int max = Math.max(min, plugin.getConfig().getInt("max-amount", 1));
        int amount = ThreadLocalRandom.current().nextInt(min, max + 1);

        item.setItemStack(new ItemStack(Material.DIAMOND, amount));
    }

    private void applyInstantLure(FishHook hook) {
        if (!plugin.getConfig().getBoolean("instant-lure", true)) {
            return;
        }

        // Kept within 1-20 so the min/max values never conflict with vanilla defaults.
        int delay = Math.max(1, Math.min(20, plugin.getConfig().getInt("bite-delay-ticks", 3)));

        hook.setApplyLure(false);
        hook.setMinWaitTime(delay);
        hook.setMaxWaitTime(delay);
        hook.setMinLureTime(delay);
        hook.setMaxLureTime(delay);
    }
}
