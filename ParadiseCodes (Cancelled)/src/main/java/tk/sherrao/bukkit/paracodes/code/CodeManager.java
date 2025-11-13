package tk.sherrao.bukkit.paracodes.code;

import java.util.Iterator;
import java.util.List;

import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;

import tk.sherrao.bukkit.paracodes.ParadiseCodes;
import tk.sherrao.bukkit.utils.config.SherConfiguration;
import tk.sherrao.bukkit.utils.plugin.SherTask;
import tk.sherrao.utils.TimeUtils;

public class CodeManager extends SherTask {

	private final class Lock {}
	private final Object lock = new Lock();
	
	protected SherConfiguration data;
	protected List<Code> cache;
	
	public CodeManager( ParadiseCodes pl ) {
		super(pl);
		
		pl.saveResource( "codes.yml", true );
		this.data = new SherConfiguration( pl, pl.createFile( "codes.yml" ) );
		
		data.set( "codes.test.name", "test" );
		data.set( "codes.test.code", "test1234" );
		data.set( "codes.test.expiry", 24 * 60 * 60 * 1000 );
		data.set( "codes.test.use_limit", 10 );
		data.set( "codes.test.used", 0 );
		
		data.set( "codes.test.inv.armor.helm", new ItemStack( Material.DIAMOND_HELMET ) );
		data.set( "codes.test.inv.armor.chest", new ItemStack( Material.DIAMOND_CHESTPLATE ) );
		data.set( "codes.test.inv.armor.legs", new ItemStack( Material.DIAMOND_LEGGINGS ) );
		data.set( "codes.test.inv.armor.boots", new ItemStack( Material.DIAMOND_BOOTS ) );
		data.set( "codes.test.inv.contents", new ItemStack[] { new ItemStack( Material.DIAMOND_SWORD ),
				new ItemStack( Material.BOW ), new ItemStack( Material.APPLE, 64 ), new ItemStack( Material.ARROW, 128 ) } );
		
		data.save();
		
	}

	@Override
	public void fire() {
		synchronized( lock ) {
			for( Code code : cache ) {
				if( TimeUtils.isTimedOut( code.getCreateTime(), code.getExpiry() ) ) 
					code.setInvalid();
				
				else
					continue;
				
			}
		}
	}
	
	public void loadData() {
		data.getConfigurationSection( "codes" ).getValues( true ).forEach( (s, o) -> {
			System.out.println( s + ":" + o );
			
		} );
		
	}
	
	public void dumpData() {
		synchronized( lock ) {
			for( Code code : cache ) {
				String n = code.getName();
				PlayerInventory inv = code.getInventory();

				data.set( "codes." + n + ".name", n );
				data.set( "codes." + n + ".code", code.getCode() );
				data.set( "codes." + n + ".expiry", code.getExpiry() );
				data.set( "codes." + n + ".use_limit", code.getUseLimit() );
				data.set( "codes." + n + ".used", code.getUsedAmount() );
				
				data.set( "codes." + n + ".inv.armor.helm", inv.getHelmet() );
				data.set( "codes." + n + ".inv.armor.chest", inv.getChestplate() );
				data.set( "codes." + n + ".inv.armor.legs", inv.getLeggings() );
				data.set( "codes." + n + ".inv.armor.boots", inv.getBoots() );
				data.set( "codes." + n + ".inv.contents", inv.getStorageContents() );
				data.save();
				
			}
			
			cache.clear();
			
		}
	}
	
	public void addCode( String name, String code, PlayerInventory inv, int expiry, int useLimit ) {
		synchronized( lock ) {
			cache.add( new Code( name, code, inv, expiry, useLimit ) );
			
		}
	}
	
	public void removeCode( String name ) {
		synchronized( lock ) {
			Iterator<Code> it = cache.iterator();
			for( ;it.hasNext(); ) {
				Code code = it.next();
				if( code.getName().equals( name ) ) 
					it.remove();
					
				else
					continue;
				
			}

		}
	}

	public boolean containsCode( String name ) {
		synchronized( lock ) {
			for( Code code : cache ) {
				if( code.getName().equals( name ) )
					return true;
			
				else
					continue;
				
			}
			
			return false;
			
		}
	}

	public Code updateCode( String redemtionCode ) {
		synchronized( lock ) {
			for( Code code : cache ) {
				if( code.getCode().equals( redemtionCode ) )  {
					if( code.getUsedAmount() == code.getUseLimit() ) {
						code.setInvalid();
						
					} else {
						code.incUsedAmount();
						return code;
						
					}
			
				} else
					continue;
			
			} 

			return null;

		}
	}
	
}