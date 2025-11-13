package tk.sherrao.bukkit.siege.loot;

import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

import tk.sherrao.bukkit.utils.ItemBuilder;

public class DefaultLootData extends LootData {
	
	public DefaultLootData() {
		super();
		
		ItemStack item1 = new ItemBuilder( Material.DIAMOND, 32 ).toItemStack();
		ItemStack item2 = new ItemBuilder( Material.DIAMOND_SWORD, 1 ).toItemStack();
		ItemStack item3 = new ItemBuilder( Material.GOLD_AXE, 12 ).toItemStack();

		super.add( new LootItem( item1, .5D, item1.getItemMeta().getDisplayName() ) );
		super.add( new LootItem( item2, .25D, item2.getItemMeta().getDisplayName() ) );
		super.add( new LootItem( item3, .25D, item3.getItemMeta().getDisplayName() ) );

	}	
	
}