package tk.sherrao.bukkit.utils.plugin;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map.Entry;

import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.enchantments.EnchantmentTarget;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import com.google.common.collect.Lists;

import net.md_5.bungee.api.ChatColor;

public abstract class SherEnchantment extends SherEventListener {

	protected Enchant enchant;
	
	public enum EnchantmentLevel {
		
		ONE( "I" ), TWO( "II" ), THREE( "III" ), FOUR( "IV" ), FIVE( "V" );
		
		private String numeral;
		
		private EnchantmentLevel( String numeral ) {
			this.numeral = numeral;
			
		}
		
		public String numeral() { return numeral; }
		
	}
	
	public SherEnchantment( SherPlugin pl, String name, int id, int maxLevel ) {
		this( pl, name, id, maxLevel, Lists.newArrayList() );
		
	}
	
	public SherEnchantment( SherPlugin pl, String name, int id, int maxLevel, Material... enchantable ) {
		this( pl, name, id, maxLevel, Arrays.asList( enchantable ) );
		
	}
	
	public SherEnchantment( SherPlugin pl, String name, int id, int maxLevel, List<Material> enchantable ) {
		this( pl, name, id, maxLevel, enchantable, Lists.newArrayList() );
		
	}

	public SherEnchantment( SherPlugin pl, String name, int id, int maxLevel, List<Material> enchantable, Enchantment... conflicts ) {
		this( pl, name, id, maxLevel, enchantable, Arrays.asList( conflicts ) );

	}
	
	public SherEnchantment( SherPlugin pl, String name, int id, int maxLevel, List<Material> enchantable, List<Enchantment> conflicts ) {
		super(pl);
		
		this.enchant = new Enchant( name, id, maxLevel, enchantable, conflicts );
		
	}
	
	public void addEnchantment( ItemStack item, EnchantmentLevel level ) {
		List<String> lore = new ArrayList<>();
		ItemMeta meta = item.getItemMeta();
		lore.add( ChatColor.BLUE + enchant.getName() + " " + level.numeral() );
		if( item.hasItemMeta() && item.getItemMeta().hasLore() )
			lore.addAll( item.getItemMeta().getLore() );

		meta.setLore( lore );
		item.setItemMeta( meta );
		item.addEnchantment( enchant, level.ordinal() );

	}
	
	public String getName() {
		return enchant.getName();
	
	}
	
	public int getId() {
		return enchant.getId();
		
	}
	
	public int getMaxLevel() {
		return enchant.getMaxLevel();
	
	}
	
	public boolean conflictsWith( Enchantment other ) {
		return enchant.conflictsWith( other );
	
	}

	public boolean canEnchantItem( ItemStack item ) {
		return enchant.canEnchantItem( item );
		
	}	
	
	public boolean hasEnchant( ItemStack item ) {
		for( Entry<Enchantment, Integer> entry : item.getEnchantments().entrySet() ) {
			if( entry.getKey().getName().equalsIgnoreCase( getName() ) )
				return true;
			
			else
				continue;
			
		}
		
		return false;
		
	}
	
	public static EnchantmentLevel toEnchLevel( int level ) {
		switch( level ) {
			case 1:
				return EnchantmentLevel.ONE;
				
			case 2:
				return EnchantmentLevel.TWO;
				
			case 3:
				return EnchantmentLevel.THREE;
				
			case 4:
				return EnchantmentLevel.FOUR;
				
			case 5:
				return EnchantmentLevel.FIVE;
		
			default:
				return null;
				
		}		
	}


	private class Enchant extends Enchantment {

		private String name;
		private int id;
		private int maxLevel;
		private List<Material> enchantable;
		private List<Enchantment> conflicts;
		
		public Enchant( String name, int id, int maxLevel, List<Material> enchantable, List<Enchantment> conflicts ) {
			super(id);
		
			this.name = name;
			this.id = id;
			this.maxLevel = maxLevel;
			this.enchantable = enchantable;
			this.conflicts = conflicts;
			
		}
		
		@Override
		public String getName() {
			return name;
		
		}
		
		@Override
		public int getId() {
			return id;
			
		}
		
		@Override
		public int getMaxLevel() {
			return maxLevel;
		
		}

		@Override
		public int getStartLevel() {
			return 0;
			
		}

		@Override
		public EnchantmentTarget getItemTarget() {
			return EnchantmentTarget.ALL;
		
		}

		@Override
		public boolean conflictsWith( Enchantment other ) {
			return conflicts.contains( other );
		
		}

		@Override
		public boolean canEnchantItem( ItemStack item ) {
			return enchantable.contains( item.getType() );
		
		}
	
	}
	
}