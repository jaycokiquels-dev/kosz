package pl.kosz;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.plugin.java.JavaPlugin;

public class Kosz extends JavaPlugin implements Listener {

    // Holder służy do rozpoznania naszego okna (bez porównywania tytułu)
    private static class KoszHolder implements InventoryHolder {
        private Inventory inv;

        @Override
        public Inventory getInventory() {
            return inv;
        }
    }

    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(this, this);
        getCommand("kosz").setExecutor(this);
    }

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage("Tylko dla graczy.");
            return true;
        }
        Player p = (Player) sender;
        KoszHolder holder = new KoszHolder();
        Inventory inv = Bukkit.createInventory(holder, 54, ChatColor.DARK_RED + "Kosz");
        holder.inv = inv;
        p.openInventory(inv);
        return true;
    }

    @EventHandler
    public void onClose(InventoryCloseEvent e) {
        if (e.getInventory().getHolder() instanceof KoszHolder) {
            // Czyścimy zawartość - itemy znikają i nigdzie się nie zapisują
            e.getInventory().clear();
        }
    }
}
