package com.minebirds.games.bonvoyage;

import java.util.ArrayList;
import java.util.List;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.data.type.Switch;

public class PowerCheck {

  public static Boolean leverPowered(Location location) {
    List<Boolean> levers = new ArrayList<>();

    int[] numeros = { 1, 2, -1, -2 };

    for (int i : numeros) {
      Block currentBlock = location.clone().add(i, 0, 0).getBlock();
      Boolean status = leverIsPowered(currentBlock);

      if (status) {
        levers.add(status);
      }
    }
    return levers.size() == 2;
  }

  private static boolean leverIsPowered(Block block) {
    if (block.getType() != Material.LEVER) {
      return false;
    }
    Switch lever = (Switch) block.getBlockData();
    return lever.isPowered();
  }
}
