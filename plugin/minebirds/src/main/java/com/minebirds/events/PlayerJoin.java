package com.minebirds.events;

import com.minebirds.games.bonvoyage.PowerCheck;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.block.data.type.Switch;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.entity.SpawnCategory;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockRedstoneEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerRespawnEvent;
import org.bukkit.inventory.ItemStack;

public class PlayerJoin implements Listener {

  @EventHandler
  public void onPlayerJoin(PlayerJoinEvent event) {
    event.getPlayer().sendTitle("", "", 0, 20, 0);
    ItemStack ores = new ItemStack(Material.REDSTONE, 64);
    ItemStack torchs = new ItemStack(Material.REDSTONE_TORCH, 64);
    ItemStack levers = new ItemStack(Material.LEVER, 64);
    event.getPlayer().getInventory().addItem(ores);
    event.getPlayer().getInventory().addItem(torchs);
    event.getPlayer().getInventory().addItem(levers);
    World world = event.getPlayer().getWorld();
    String worldName = world.getName();
    if (worldName == null)
      return;
    if (worldName.equals("lobby")) {
      world.setTime(7000);
      world.setStorm(false);
      world.setThundering(false);
      world.setWeatherDuration(0);
      world.setSpawnLimit(SpawnCategory.MONSTER, 0);
      removeNearbyAnimalsAndMobs(world.getSpawnLocation(), 200);
    }
  }

  public void removeNearbyAnimalsAndMobs(Location center, int radius) {
    World world = center.getWorld();
    if (world == null)
      return;
    for (Entity entity : world.getEntities()) {
      if (entity instanceof LivingEntity && !(entity instanceof Player)) {
        if (center.distance(entity.getLocation()) <= radius) {
          Bukkit.getLogger().info("killing mob " + entity.getType());
          entity.remove(); // Remove the entity
        }
      }
    }
  }

  @EventHandler
  public void onPlayerRespawn(PlayerRespawnEvent event) {
  }

  @EventHandler
  public void onRedstoneChange(BlockRedstoneEvent event) {
    Block block = event.getBlock();
    if (block.getType() == Material.LEVER) {
      Switch lever = (Switch) block.getBlockData();

      if (!lever.isPowered()) {
        if (PowerCheck.leverPowered(block.getLocation())) {
          block.getWorld().getPlayers().forEach(p -> {
            p.sendMessage("motor ligado");
          });
        }
      } else {
      }
    }
  }
}
