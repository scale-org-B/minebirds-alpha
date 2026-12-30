package com.minebirds.games.bonvoyage.books;

import com.minebirds.games.bonvoyage.Book;
import com.minebirds.utils.BrazilianTokens;
import java.util.*;
import org.bson.Document;
import org.bukkit.inventory.ItemStack;

public class RequirementsBook {

  public static ItemStack create(Document resources) {
    List<String> all = new ArrayList<>();
    all.add("Itens necessários para seguir viagem: \n");
    resources
      .keySet()
      .forEach(key -> {
        all.add(BrazilianTokens.translate(key) + " = " + resources.get(key));
      });
    String page = String.join("\n", all);
    return Book.create(page);
  }
}
