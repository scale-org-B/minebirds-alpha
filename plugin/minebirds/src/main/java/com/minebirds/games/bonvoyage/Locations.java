package com.minebirds.games.bonvoyage;

import org.bson.Document;
import org.bukkit.Location;

public class Locations {

  public static final String startGameSpawnKey = "startGameSpawn";
  public static final String requirementsChestKey = "requirementsChest";
  public static final String deliveryChestKey = "deliveryChest";
  public static final String seedMonstersT1Key = "seedMonstersT1";
  public static final String seedMonstersT2Key = "seedMonstersT2";
  public static final String shipKey = "shipKey";

  public static Location startGameSpawn(Document game) {
    return Alpha.locationFromGame(game, startGameSpawnKey);
  }

  public static Location ship(Document game) {
    return Alpha.locationFromGame(game, Locations.shipKey);
  }

  public static Location deliveryChest(Document game) {
    return Alpha.locationFromGame(game, Locations.deliveryChestKey);
  }

  public static Location seedMonstersT1(Document game) {
    return Alpha.locationFromGame(game, Locations.seedMonstersT1Key);
  }

  public static Location seedMonstersT2(Document game) {
    return Alpha.locationFromGame(game, Locations.seedMonstersT2Key);
  }

  public static Location requirements(Document game) {
    return Alpha.locationFromGame(game, Locations.requirementsChestKey);
  }
}
