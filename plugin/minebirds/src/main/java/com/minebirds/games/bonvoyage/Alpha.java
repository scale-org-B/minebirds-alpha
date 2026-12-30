package com.minebirds.games.bonvoyage;

import com.minebirds.Database;
import com.minebirds.games.bonvoyage.books.RequirementsBook;
import com.minebirds.helpers.Anailma;
import com.minebirds.utils.Lists;
import com.minebirds.utils.Numbers;
import java.util.*;
import org.bson.Document;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.WorldCreator;
import org.bukkit.block.Chest;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public class Alpha {

  public static String createDatabaseEntry(Player player) {
    List<String> players = new ArrayList<>();
    players.add(player.getName());

    String key = String.valueOf(Numbers.gameKey());
    Database.createGame(
      new Document("key", key)
        .append("creator", player.getName())
        .append("status", "OPENED")
        .append("players", players)
        .append("survivors", players)
    );
    return key;
  }

  public static World buildWorld(String gameKey) {
    String worldFolder = "w-" + gameKey;
    Bukkit.getServer().createWorld(new WorldCreator(worldFolder));
    return Bukkit.getServer().getWorld(worldFolder);
  }

  public static Location getOcean(World givenWorld) {
    Location location = Anailma.findOcean(
      givenWorld.getSpawnLocation(),
      givenWorld
    );
    return location;
  }

  public static Location setSpawn(World givenWorld, Location givenLocation) {
    givenWorld.setSpawnLocation(givenLocation);
    return givenLocation;
  }

  public static Player choseCaptain(Document game, String key) {
    String choosen = Lists.getRandomItem(
      game.getList("survivors", String.class)
    );
    Bulk.message(playersFromGame(game), choosen + " é o novo capitão...");
    Database.updateGameProp(key, "captain", choosen);
    return Bukkit.getPlayer(choosen);
  }

  public static World getWorld(String key) {
    return Bukkit.getServer().getWorld("w-" + key);
  }

  public static void saveLocation(String key, String prop, Location location) {
    Database.updateGameProp(key, prop + "_x", String.valueOf(location.getX()));
    Database.updateGameProp(key, prop + "_y", String.valueOf(location.getY()));
    Database.updateGameProp(key, prop + "_z", String.valueOf(location.getZ()));
  }

  public static Location locationFromGame(Document game, String prop) {
    return new Location(
      getWorld(game.get("key").toString()),
      Double.parseDouble(game.get(prop + "_x").toString()),
      Double.parseDouble(game.get(prop + "_y").toString()),
      Double.parseDouble(game.get(prop + "_z").toString())
    );
  }

  public static List<String> playersFromGame(Document game) {
    return game.getList("players", String.class);
  }

  public static Boolean gameCompleted(String key) {
    String status = Database.getGameProp(key, "status").toString();
    return status.equals("VICTORY") || status.equals("LOST");
  }

  public static World getLobby() {
    return Bukkit.getWorld("lobby");
  }

  public static EntityType getRandomMonster() {
    List<EntityType> monsters = new ArrayList<>();
    monsters.add(EntityType.ZOMBIE);
    monsters.add(EntityType.SPIDER);
    monsters.add(EntityType.SKELETON);
    java.util.Collections.shuffle(monsters);
    List<EntityType> sort = new java.util.ArrayList<>(monsters.subList(0, 1));
    return sort.get(0);
  }

  public static void spawnMonsters(Document game) {
    int quantity = 5;
    String key = game.getString("key");

    for (int i = 0; i < quantity; i++) {
      getWorld(key)
        .spawnEntity(Locations.seedMonstersT1(game), getRandomMonster());
    }
    Tools.countdown(
      30,
      x -> {},
      x -> {
        for (int i = 0; i < quantity; i++) {
          getWorld(key)
            .spawnEntity(Locations.seedMonstersT1(game), getRandomMonster());
        }
      }
    );
  }

  public static void equipPlayer(Player player) {
    ItemStack ironHelmet = new ItemStack(Material.IRON_HELMET);
    ItemStack ironChestplate = new ItemStack(Material.IRON_CHESTPLATE);
    ItemStack ironLeggings = new ItemStack(Material.IRON_LEGGINGS);
    ItemStack ironBoots = new ItemStack(Material.IRON_BOOTS);
    ItemStack ironSword = new ItemStack(Material.IRON_SWORD);
    ItemStack shield = new ItemStack(Material.SHIELD);

    // Equip the player with the iron armor
    player.getInventory().setHelmet(ironHelmet);
    player.getInventory().setChestplate(ironChestplate);
    player.getInventory().setLeggings(ironLeggings);
    player.getInventory().setBoots(ironBoots);
    player.getInventory().setItemInMainHand(ironSword);
    player.getInventory().setItemInOffHand(shield);
    player.setHealth(20);
  }

  public static void fillRequirementsChest(Document game) {
    Bukkit.getLogger().info("Get requirementChest ");

    Chest requirementChest = (Chest) Alpha
      .getWorld(game.getString("key"))
      .getBlockAt(Locations.requirements(game));
    // Bukkit.getLogger().info("Get requirementChest ");

    // Bukkit.getLogger().info("Start requirement chest fulfilment");
    // requirementChest
    //   .getInventory()
    //   .addItem(
    //     RequirementsBook.create(Document.parse(game.getString("requirements")))
    //   );

    // Bukkit.getLogger().info("Completed requirement chest fulfilment");
  }
}
