package com.minebirds.games.bonvoyage;

import com.minebirds.utils.BrazilianTokens;
import java.util.ArrayList;
import java.util.List;
import org.bson.Document;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.BookMeta;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

public class Book {

  public static ItemMeta signItem(ItemMeta item) {
    NamespacedKey key = new NamespacedKey("minebirds", "unique_id");
    item
      .getPersistentDataContainer()
      .set(key, PersistentDataType.STRING, "bv-book");
    return item;
  }

  public static ItemStack create(String... pages) {
    ItemStack book = new ItemStack(Material.WRITTEN_BOOK);
    BookMeta bookMeta = (BookMeta) book.getItemMeta();
    bookMeta.setTitle("Bon Voyage");
    bookMeta.setAuthor("Cabral Emo");
    bookMeta.addPage(pages);
    book.setItemMeta(signItem(bookMeta));
    return book;
  }
}
