package com.minebirds.games.bonvoyage.books;

import com.minebirds.games.bonvoyage.Book;
import org.bukkit.inventory.ItemStack;

public class StoryBook {

  public static ItemStack create(String playerName) {
    String page1 =
      """
      Olá, @Player!
      Para continuar a viagem precisamos de recursos,
      Encontre os recursos no baú que próximo ao convés do navio.
      """;
    page1 = page1.replace("@Player", playerName);
    String page2 =
      """
        Você tem apenas 3 dias para coletar todos os recursos.
        Coloque os items no baú que fica no topo do mastro.
      """;
    ItemStack book = Book.create(page1, page2);
    return book;
  }
}
