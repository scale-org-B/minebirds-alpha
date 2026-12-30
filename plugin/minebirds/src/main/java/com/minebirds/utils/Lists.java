package com.minebirds.utils;

import com.sk89q.worldedit.world.entity.EntityType;
import java.util.*;

public class Lists {

  public static String getRandomItem(List<String> originalList) {
    return getRandomItems(originalList, 1).get(0);
  }

  public static List<String> getRandomItems(
    List<String> originalList,
    int numberOfItems
  ) {
    java.util.Collections.shuffle(originalList);
    return new java.util.ArrayList<>(originalList.subList(0, numberOfItems));
  }
}
