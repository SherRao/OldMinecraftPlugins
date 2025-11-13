package tk.sherrao.bukkit.mhv;

import org.bukkit.inventory.ItemStack;

import tk.sherrao.bukkit.mhv.commands.CoinsCommand;
import tk.sherrao.bukkit.mhv.events.PlayerDeathListener;
import tk.sherrao.bukkit.mhv.events.PlayerGuiAccessListener;
import tk.sherrao.bukkit.mhv.events.PlayerJoinListener;
import tk.sherrao.bukkit.mhv.events.PlayerPvPListener;
import tk.sherrao.bukkit.utils.ItemBuilder;
import tk.sherrao.bukkit.utils.plugin.SherPlugin;

public class MineHavocKits extends SherPlugin {

	protected ItemStack myKitsItem, shopItem;
	protected UserDataManager udm;
	
	@Override
	public void onLoad() {
		super.onLoad();
		
	}
	
	@Override
	public void onEnable() {
		super.onEnable();
		myKitsItem = new ItemBuilder( config.getMaterial( "gui.acquired-kits.item-icon" ), 1 )
				.setName( config.getString( "gui.acquired-kits.item-name" ) )
				.setLore( config.getStringList( "gui.acquired-kits.item-lore" ) )
				.toItemStack();
		
		shopItem = new ItemBuilder( config.getMaterial( "gui.kit-shop.item-icon" ), 1 ) 
				.setName( config.getString( "gui.kit-shop.item-name" ) )
				.setLore( config.getStringList( "gui.kit-shop.item-lore" ) )
				.toItemStack();
		
		udm = new UserDataManager( this );
		super.registerEventListener( new PlayerDeathListener( this ) );
		super.registerEventListener( new PlayerJoinListener( this ) );
		super.registerEventListener( new PlayerPvPListener( this ) );
		super.registerEventListener( new PlayerGuiAccessListener( this ) );
		super.registerCommand( "coins", new CoinsCommand( this ) );
		super.complete();

	}
	
	@Override
	public void onDisable() {
		super.onDisable();
		
	}
	
	public UserDataManager getUDM() {
		return udm;
		
	}
	
	public ItemStack getMyKitsItem() {
		return myKitsItem;
		
	}
	
	public ItemStack getShopItem() {
		return shopItem;
		
	}
	
	public boolean isKit( String kit ) {
		return kit.equalsIgnoreCase( "Pvp" ) 
				|| kit.equalsIgnoreCase( "Ghost" )
				|| kit.equalsIgnoreCase( "Dragon" )
				|| kit.equalsIgnoreCase( "Zen" )
				|| kit.equalsIgnoreCase( "Climber" )
				|| kit.equalsIgnoreCase( "Suicidal" )
				|| kit.equalsIgnoreCase( "Cactus" )
				|| kit.equalsIgnoreCase( "Assassin" )
				|| kit.equalsIgnoreCase( "Viper" )
				|| kit.equalsIgnoreCase( "Miner" )
				|| kit.equalsIgnoreCase( "Pyro" )
				|| kit.equalsIgnoreCase( "Tank" )
				|| kit.equalsIgnoreCase( "Archer" )
				|| kit.equalsIgnoreCase( "Viking" )
				|| kit.equalsIgnoreCase( "Thor" )
				|| kit.equalsIgnoreCase( "Phantom" )
				|| kit.equalsIgnoreCase( "Rider" )
				|| kit.equalsIgnoreCase( "Switcher" )
				|| kit.equalsIgnoreCase( "Spiderman" )
				|| kit.equalsIgnoreCase( "Zombie" )
				|| kit.equalsIgnoreCase( "Summoner" )
				|| kit.equalsIgnoreCase( "Hades" )
				|| kit.equalsIgnoreCase( "Monk" )
				|| kit.equalsIgnoreCase( "Ninja" )
				|| kit.equalsIgnoreCase( "Fisherman" )
				|| kit.equalsIgnoreCase( "Hulk" );
		
	}
	
}