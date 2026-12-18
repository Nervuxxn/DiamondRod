package com.example.diamondrod;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.TextDecoration;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

import java.util.ArrayList;
import java.util.List;

/** Creates and identifies the special fishing rod. */
public final class RodItem {

    private final DiamondRodPlugin plugin;
    private final NamespacedKey key;
    private final MiniMessage mm = MiniMessage.miniMessage();

    public RodItem(DiamondRodPlugin plugin) {
        this.plugin = plugin;
        this.key = new NamespacedKey(plugin, "diamond_rod");
    }

    public ItemStack create() {
        FileConfiguration cfg = plugin.getConfig();
        ItemStack stack = new ItemStack(Material.FISHING_ROD);
        ItemMeta meta = stack.getItemMeta();

        meta.displayName(noItalic(mm.deserialize(cfg.getString("rod-name", "<aqua><bold>Diamond Rod"))));

        List<Component> lore = new ArrayList<>();
        for (String line : cfg.getStringList("rod-lore")) {
            lore.add(noItalic(mm.deserialize(line)));
        }
        meta.lore(lore);

        meta.setUnbreakable(cfg.getBoolean("unbreakable", true));
        meta.setEnchantmentGlintOverride(true);
        meta.getPersistentDataContainer().set(key, PersistentDataType.BYTE, (byte) 1);

        stack.setItemMeta(meta);
        return stack;
    }

    public boolean isDiamondRod(ItemStack stack) {
        if (stack == null || stack.getType() != Material.FISHING_ROD || !stack.hasItemMeta()) {
            return false;
        }
        return stack.getItemMeta().getPersistentDataContainer().has(key, PersistentDataType.BYTE);
    }

    private static Component noItalic(Component c) {
        return c.decorationIfAbsent(TextDecoration.ITALIC, TextDecoration.State.FALSE);
    }
}
