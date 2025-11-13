package tk.sherrao.bukkit.siege.loot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import tk.sherrao.bukkit.utils.ItemBuilder;

public class LootItem {

	protected ItemStack item;
	protected double chance;
	protected String name;
	
	public LootItem( ItemStack item, double chance, String name ) {
		this.item = item;
		this.chance = chance;
		this.name = name;
		
	}
	
	public ItemStack getItem() {
		return item;
		
	}
	
	public double getChance() {
		return chance;
		
	}
	
	public String getName() {
		return name;
		
	}

	
	private static JsonParser parser = new JsonParser();
	
	public static String serialize( LootItem deserialised ) {
		ItemStack is = deserialised.getItem();
		ItemMeta im = is.getItemMeta();
		List<String> lr = (im != null && im.hasLore()) ? im.getLore() : new ArrayList<>();
		Map<Enchantment, Integer> en = (im != null && im.hasEnchants()) ? im.getEnchants() : new HashMap<>();
		
		JsonArray lore = new JsonArray();
		for( String str : lr )
			lore.add( str );
		
		JsonArray ench = new JsonArray();
		for( Entry<Enchantment, Integer> entry : en.entrySet() )
			ench.add( entry.getKey().getName() + ":" + entry.getValue() );
			
		JsonObject json = new JsonObject();
		json.addProperty( "chance", deserialised.getChance() );
		json.addProperty( "type", is.getType().toString() );
		json.addProperty( "name", im != null && im.hasDisplayName() ? im.getDisplayName() : "" );
		json.addProperty( "dura", (short) is.getDurability() );
		json.add( "lore", lore );
		json.add( "ench", ench );

		return json.toString();
		
	}
	
	public static LootItem deserialize( String serialised ) {
		JsonObject json = parser.parse( serialised ).getAsJsonObject();
		
		double chance = json.get( "chance" ).getAsDouble();
		Material type = Material.getMaterial( json.get( "type" ).getAsString() );
 		String name = json.get( "name" ).getAsString();
		short dura = json.get( "dura" ).getAsShort();
 		List<String> lore = new ArrayList<>();
 		Map<Enchantment, Integer> ench = new HashMap<>();
 		
 		for( JsonElement element : json.get( "lore" ).getAsJsonArray() )
 			lore.add( element.getAsString() );
 		
 		for( JsonElement element : json.get( "ench" ).getAsJsonArray() ) {
 			String[] str = element.getAsString().split( ":" );
 			ench.put( Enchantment.getByName( str[0] ), Integer.valueOf( str[1] ) );
 			
 		}
 			
		ItemBuilder item = new ItemBuilder( type )
				.setName( name )
				.setDurability( dura )
				.setLore( lore );
		
 		for( Entry<Enchantment, Integer> entry : ench.entrySet() )
 			item.addEnchant( entry.getKey(), entry.getValue() );
		
		return new LootItem( item.toItemStack(), chance, name );
		
	}
	
}