package com.example.diamondrod;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GiveCommand implements CommandExecutor, TabCompleter {

    private final DiamondRodPlugin plugin;

    public GiveCommand(DiamondRodPlugin plugin) {
        this.plugin = plugin;
    }

    /** Only players listed in config.yml under allowed-players may use the command. */
    private boolean isAllowed(CommandSender sender) {
        if (!(sender instanceof Player player)) {
            return false;
        }
        for (String name : plugin.getConfig().getStringList("allowed-players")) {
            if (name.equalsIgnoreCase(player.getName())) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!isAllowed(sender)) {
            sender.sendMessage(Component.text("You can't use this command.", NamedTextColor.RED));
            return true;
        }

        if (args.length == 0) {
            return false;
        }

        switch (args[0].toLowerCase(Locale.ROOT)) {
            case "give" -> {
                Player target;
                if (args.length >= 2) {
                    target = Bukkit.getPlayerExact(args[1]);
                    if (target == null) {
                        sender.sendMessage(Component.text("Player not found: " + args[1], NamedTextColor.RED));
                        return true;
                    }
                } else {
                    target = (Player) sender;
                }
                ItemStack rod = plugin.rod().create();
                var leftover = target.getInventory().addItem(rod);
                leftover.values().forEach(i -> target.getWorld().dropItemNaturally(target.getLocation(), i));
                sender.sendMessage(Component.text("Gave a Diamond Rod to " + target.getName() + ".", NamedTextColor.AQUA));
                return true;
            }
            case "reload" -> {
                plugin.reloadConfig();
                sender.sendMessage(Component.text("DiamondRod config reloaded.", NamedTextColor.GREEN));
                return true;
            }
            default -> {
                return false;
            }
        }
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        List<String> out = new ArrayList<>();
        if (!isAllowed(sender)) {
            return out;
        }
        if (args.length == 1) {
            out.add("give");
            out.add("reload");
        } else if (args.length == 2 && args[0].equalsIgnoreCase("give")) {
            Bukkit.getOnlinePlayers().forEach(p -> out.add(p.getName()));
        }
        String prefix = args[args.length - 1].toLowerCase(Locale.ROOT);
        out.removeIf(s -> !s.toLowerCase(Locale.ROOT).startsWith(prefix));
        return out;
    }
}
