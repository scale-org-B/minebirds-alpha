package com.minebirds.games.bonvoyage;

import com.minebirds.Schematics;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.block.Block;

public class Infra {

  public static final String BEGIN_CHEST = "1-1-9";
  public static final String PLAYER_SPAWN = "4-0-12";
  public static final String MONSTER_SPAWN_1 = "30-2-11";
  public static final String MONSTER_SPAWN_2 = "4-4-14";
  public static final String REQUIREMENTS_CHEST = "21-11-15";
  public static final String DELIVERY_CHEST = "39-12-12";

  public static boolean blockIsChest(Block block) {
    return (block.getType().toString().equals("CHEST"));
  }

  public static void buildShip(String key, Location givenLocation) {
    Bukkit.getLogger().info("Creating boat");
    Alpha.saveLocation(key, Locations.shipKey, givenLocation);
    Schematics.build(
      givenLocation,
      "spider.boat",
      (block, blockId) -> {
        if (blockId.equals(REQUIREMENTS_CHEST) && blockIsChest(block)) {
          Location chestLocation = block.getLocation();
          Alpha.saveLocation(
            key,
            Locations.requirementsChestKey,
            chestLocation
          );
        }
        if (blockId.equals(DELIVERY_CHEST) && blockIsChest(block)) {
          Location chestLocation = block.getLocation();
          Alpha.saveLocation(key, Locations.deliveryChestKey, chestLocation);
        }
        if (blockId.equals(PLAYER_SPAWN)) {
          Alpha.saveLocation(
            key,
            Locations.startGameSpawnKey,
            block.getLocation()
          );
        }
        if (blockId.equals(MONSTER_SPAWN_1)) {
          Alpha.saveLocation(
            key,
            Locations.seedMonstersT1Key,
            block.getLocation()
          );
        }
        if (blockId.equals(MONSTER_SPAWN_2)) {
          Alpha.saveLocation(
            key,
            Locations.seedMonstersT2Key,
            block.getLocation()
          );
        }
      }
    );
    Bukkit.getLogger().info("Boat created!");
  }
}
