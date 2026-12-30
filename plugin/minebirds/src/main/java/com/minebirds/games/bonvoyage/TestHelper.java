package com.minebirds.games.bonvoyage;

import com.minebirds.Schematics;
import org.bson.Document;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.data.BlockData;
import org.bukkit.block.data.FaceAttachable.AttachedFace;
import org.bukkit.block.data.type.Switch;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public class TestHelper {

  public static void fillPlayerWithResources(
    Player player,
    Document resources
  ) {
    resources
      .keySet()
      .forEach(k -> {
        Bukkit.getLogger().info("Parse item" + k);
        int count = (int) resources.get(k);
        ItemStack item = new ItemStack(Material.matchMaterial(k), count);
        player.getInventory().addItem(item);
      });
  }

  public static void fillPlayer(Player player) {
    for (int i = 0; i < 36; i++) {
      ItemStack item = new ItemStack(Material.LAVA_BUCKET, 64);
      player.getInventory().addItem(item);
    }
  }

  public static Document craftRequirementsList() {
    return new Document("SAND", 1);
  }

  public static void buildHouse(Player player) {
    Bukkit.getLogger().info("Start to build the place");
    Location place = player.getLocation().clone().add(10, 0, 0);
    Schematics.build(place, "house", (a, b) -> {});
  }

  public static void buildLever(Player player) {
    Bukkit.getLogger().info("Start to build a lever");
    Location location = player.getLocation().clone().add(10, 0, 0);

    Block block = player.getWorld().getBlockAt(location);
    block.setType(Material.LEVER);

    BlockData blockData = block.getBlockData();
    Switch lever = (Switch) blockData;
    lever.setAttachedFace(AttachedFace.FLOOR);
    lever.setFacing(org.bukkit.block.BlockFace.NORTH);
    block.setBlockData(lever);
  }

  public static void span(org.bukkit.World world, String message) {
    world
      .getPlayers()
      .forEach(p -> {
        p.sendMessage(message);
      });
  }
}
