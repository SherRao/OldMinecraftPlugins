package tk.sherrao.bukkit.fishingplus;

import java.util.ArrayList;
import java.util.List;
import java.util.Map.Entry;
import java.util.Set;
import java.util.StringJoiner;

import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import tk.sherrao.bukkit.utils.ItemBuilder;

public class RewardItem {

	protected ItemStack item;
	protected double chance;
	protected String name;
	
	public RewardItem( ItemStack item, double chance, String name ) {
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
	
	
	
	public static String serializeReward( RewardItem item ) {
		ItemStack is = item.getItem();
		ItemMeta meta = is.getItemMeta();
		String name = item.getName();
		String title = is.hasItemMeta() && meta.hasDisplayName() ? meta.getDisplayName() : "";
		List<String> lore = is.hasItemMeta() && meta.hasLore() ? meta.getLore() : new ArrayList<>();
		Set< Entry<Enchantment, Integer> > enchantments = is.getEnchantments().entrySet(); 
		
		StringJoiner loreStr = new StringJoiner( ", ", "[", "]" )
				.add( (lore.size() < 1 ? "" : lore.get(0)) )
				.add( (lore.size() < 2 ? "" : lore.get(1)) )
				.add( (lore.size() < 3 ? "" : lore.get(2)) )
				.add( (lore.size() < 4 ? "" : lore.get(3)) );
				
		StringJoiner enchStr = new StringJoiner( ", ", "[", "]" ).setEmptyValue( "[]" );
		for( Entry<Enchantment, Integer> entry : enchantments ) 
			enchStr.add( entry.getKey().getName() + "=" + entry.getValue().intValue() );
		
		return new StringBuilder()
				.append( "name=" )
				.append( name )
				.append( ", type=" )
				.append( is.getType() )
				.append( ", title=" )
				.append( title )
				.append( ", chance=" )
				.append( item.getChance() )
				.append( ", lore=" )
				.append( loreStr.toString() )
				.append( ", ench=" )
				.append( enchStr.toString() )
				.toString();
		
	}
	
	public static String serializeStack( ItemStack item ) {
		ItemMeta meta = item.getItemMeta();
		String name = item.hasItemMeta() && meta.hasDisplayName() ? meta.getDisplayName() : "";
		List<String> lore = item.hasItemMeta() && meta.hasLore() ? meta.getLore() : new ArrayList<>();
		Set< Entry<Enchantment, Integer> > enchantments = item.getEnchantments().entrySet(); 
		
		StringJoiner loreStr = new StringJoiner( ", ", "[", "]" )
				.add( (lore.size() < 1 ? "" : lore.get(0)) )
				.add( (lore.size() < 2 ? "" : lore.get(1)) )
				.add( (lore.size() < 3 ? "" : lore.get(2)) )
				.add( (lore.size() < 4 ? "" : lore.get(3)) );
				
		StringJoiner enchStr = new StringJoiner( ", ", "[", "]" ).setEmptyValue( "[]" );
		for( Entry<Enchantment, Integer> entry : enchantments ) 
			enchStr.add( entry.getKey().getName() + "=" + entry.getValue().intValue() );
		
		return new StringBuilder()
				.append( "type=" )
				.append( item.getType() )
				.append( ", title=" )
				.append( name )
				.append( ", lore=" )
				.append( loreStr.toString() )
				.append( ", ench=" )
				.append( enchStr.toString() )
				.toString();
		
	}
	
	public static RewardItem deserializeReward( String str ) {
		String[] strs = str.split( ", " );
		strs[0] = strs[0].replace( "name=", "" );
		strs[1] = strs[1].replace( "type=", "" );
		strs[2] = strs[2].replace( "title=", "" );
		strs[3] = strs[3].replace( "chance=", "" );
		strs[4] = strs[4].replace( "lore=[", "" );
		strs[7] = strs[7].replace( "]", "" );
		strs[8] = strs[8].replace( "ench=[", "" );
		strs[ strs.length - 1] = strs[ strs.length - 1 ].replace( "]", "" );
		
		String name = strs[0];
		Material type = Material.matchMaterial( strs[1] );
		String title = strs[2];
		double chance = Double.valueOf( strs[3] );
		List<String> lore = new ArrayList<>();
		for( int i = 4; i <= 7; i++ ) {
			if( strs[i].length() > 0  ) 
				lore.add( strs[i] );
		
			else continue;
		}
		
		ItemBuilder ib = new ItemBuilder( type )
				.setName( title )
				.setLore( lore );
		
		if( !strs[8].isEmpty() ) {
			for( int i = 8; i < strs.length; i++ ) {
				String[] split = strs[i].split( "=" );
				ib.addEnchant( Enchantment.getByName( split[0] ), Integer.valueOf( split[1] ) );
		
			}
		}
		
		return new RewardItem( ib.toItemStack(), chance, name );
		
	}
	
	public static ItemStack deserializeStack( String str ) {
		String[] strs = str.split( ", " );
		strs[0] = strs[0].replace( "type=", "" );
		strs[1] = strs[1].replace( "title=", "" );
		strs[2] = strs[2].replace( "lore=[", "" );
		strs[5] = strs[0].replace( "]", "" );
		strs[6] = strs[6].replace( "ench=[", "" );
		strs[ strs.length - 1] = strs[ strs.length - 1 ].replace( "]", "" );
		
		Material type = Material.matchMaterial( strs[0] );
		String name = strs[1];
		List<String> lore = new ArrayList<>();
		for( int i = 2; i < 5; i++ ) {
			if( strs[i].length() > 0  ) 
				lore.add( strs[i] );
		
			else continue;
		}
		
		ItemBuilder ib = new ItemBuilder( type )
				.setName( name )
				.setLore( lore );
		
		if( !strs[6].isEmpty() ) {
			for( int i = 6; i < strs.length; i++ ) {
				String[] split = strs[i].split( "=" );
				ib.addEnchant( Enchantment.getByName( split[0] ), Integer.valueOf( split[1] ) );
		
			}
		}
		
		return ib.toItemStack();
		
	}
	
}