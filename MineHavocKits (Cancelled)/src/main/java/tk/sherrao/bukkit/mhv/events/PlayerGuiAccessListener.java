package tk.sherrao.bukkit.mhv.events;

import java.util.List;

import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

import tk.sherrao.bukkit.mhv.MineHavocKits;
import tk.sherrao.bukkit.mhv.UserDataManager;
import tk.sherrao.bukkit.utils.ItemBuilder;
import tk.sherrao.bukkit.utils.SherGUI;
import tk.sherrao.bukkit.utils.plugin.SherEventListener;

public class PlayerGuiAccessListener extends SherEventListener {

	protected UserDataManager udm;
	protected List<String> kits;
	
	protected ItemStack myKitsItem, shopItem;
	protected SherGUI kitSelectionGUI, kitShopGui;
	
	protected String kitSelectedMsg;
	protected Sound kitSelectedSound;
	
	public PlayerGuiAccessListener( MineHavocKits pl ) {
		super(pl);
		
		this.udm = pl.getUDM();
		
		this.myKitsItem = pl.getMyKitsItem();
		this.shopItem = pl.getShopItem();
		
		this.kitSelectedMsg = config.getString( "kit-selection.kit-selection-open-msg" );
		this.kitSelectedSound = config.getSound( "kit-selection.kit-selection-open-sound" );

	}
	
	@EventHandler( priority = EventPriority.HIGH )
	public void onItemRightClick( PlayerInteractEvent event ) {
		if( event.getItem() == null )
			return;
		
		Player player = event.getPlayer();
		if( event.getItem().equals( myKitsItem ) ) {
			buildMyKitsGui( player );
			kitSelectionGUI.open( player );
			event.setCancelled( true );
			
		} else if( event.getItem().equals( shopItem ) ) {
			buildKitShopGui( player );
			kitShopGui.open( player );
			event.setCancelled( true );

		} else
			return;
		
	}
	
	private void buildKitShopGui( Player player ) {
		if( kitShopGui == null ) {
			kitShopGui = new SherGUI( pl, config.getString( "kit-selection.kit-selection-title" ), 27 );
			kitShopGui.setClickableItems( false );
			
		} else 
			kitSelectionGUI.clearItems();
		
		List<String> kits = udm.getKits( player );
		kitShopGui.setSlotSize( kits.size() > 0 && kits.size() <= 9 ? 9
				: kits.size() > 9 && kits.size() <= 18 ? 18 : kits.size() > 18 && kits.size() <= 27 ? 27 : 36 );
		

	}
	
	private void buildMyKitsGui( Player player ) {
		if( kitSelectionGUI == null ) {
			kitSelectionGUI = new SherGUI( pl, config.getString( "kit-selection.kit-selection-title" ), 27 );
			kitSelectionGUI.setClickableItems( false );
			
		} else 
			kitSelectionGUI.clearItems();
		
		List<String> kits = udm.getKits( player );
		kitSelectionGUI.setSlotSize( kits.size() > 0 && kits.size() <= 9 ? 9
				: kits.size() > 9 && kits.size() <= 18 ? 18 : kits.size() > 18 && kits.size() <= 27 ? 27 : 36 );

		int iteration = 0;
		for( String kit : kits ) {
			switch ( kit.toLowerCase() ) {
				case "pvp":
					kitSelectionGUI
							.addItem( new ItemBuilder( config.getMaterial( "kit-selection.kit-displays.pvp" ), 1 )
									.setName( config.getString( "kit-selection.kit-names.pvp" ) )
									.setLore( config.getStringList( "kit-selection.kit-lores.pvp" ) ).toItemStack(),
									iteration )
							.doOnClickOf( iteration, event -> {
								selectKit( (Player) event.getInventory().getHolder(), "Pvp" );

							} );

					break;

				case "ghost":
					kitSelectionGUI
							.addItem( new ItemBuilder( config.getMaterial( "kit-selection.kit-displays.ghost" ), 1 )
									.setName( config.getString( "kit-selection.kit-names.ghost" ) )
									.setLore( config.getStringList( "kit-selection.kit-lores.ghost" ) ).toItemStack(),
									iteration )

							.doOnClickOf( iteration, event -> {
								selectKit( (Player) event.getInventory().getHolder(), "ghost" );

							} );

					break;

				case "cactus":
					kitSelectionGUI
							.addItem( new ItemBuilder( config.getMaterial( "kit-selection.kit-displays.cactus" ), 1 )
									.setName( config.getString( "kit-selection.kit-names.cactus" ) )
									.setLore( config.getStringList( "kit-selection.kit-lores.cactus" ) ).toItemStack(),
									iteration )

							.doOnClickOf( iteration, event -> {
								selectKit( (Player) event.getInventory().getHolder(), "cactus" );

							} );

					break;

				case "assassin":
					kitSelectionGUI
							.addItem( new ItemBuilder( config.getMaterial( "kit-selection.kit-displays.assassin" ), 1 )
									.setName( config.getString( "kit-selection.kit-names.assassin" ) )
									.setLore( config.getStringList( "kit-selection.kit-lores.assassin" ) )
									.toItemStack(), iteration )

							.doOnClickOf( iteration, event -> {
								selectKit( (Player) event.getInventory().getHolder(), "assassin" );

							} );

					break;

				case "miner":
					kitSelectionGUI
							.addItem( new ItemBuilder( config.getMaterial( "kit-selection.kit-displays.miner" ), 1 )
									.setName( config.getString( "kit-selection.kit-names.miner" ) )
									.setLore( config.getStringList( "kit-selection.kit-lores.miner" ) ).toItemStack(),
									iteration )

							.doOnClickOf( iteration, event -> {
								selectKit( (Player) event.getInventory().getHolder(), "miner" );

							} );

					break;

				case "pyro":
					kitSelectionGUI
							.addItem( new ItemBuilder( config.getMaterial( "kit-selection.kit-displays.pyro" ), 1 )
									.setName( config.getString( "kit-selection.kit-names.pyro" ) )
									.setLore( config.getStringList( "kit-selection.kit-lores.pyro" ) ).toItemStack(),
									iteration )

							.doOnClickOf( iteration, event -> {
								selectKit( (Player) event.getInventory().getHolder(), "pyro" );

							} );

					break;

				case "tank":
					kitSelectionGUI
							.addItem( new ItemBuilder( config.getMaterial( "kit-selection.kit-displays.tank" ), 1 )
									.setName( config.getString( "kit-selection.kit-names.tank" ) )
									.setLore( config.getStringList( "kit-selection.kit-lores.tank" ) ).toItemStack(),
									iteration )

							.doOnClickOf( iteration, event -> {
								selectKit( (Player) event.getInventory().getHolder(), "tank" );

							} );

					break;

				case "archer":
					kitSelectionGUI
							.addItem( new ItemBuilder( config.getMaterial( "kit-selection.kit-displays.archer" ), 1 )
									.setName( config.getString( "kit-selection.kit-names.archer" ) )
									.setLore( config.getStringList( "kit-selection.kit-lores.archer" ) ).toItemStack(),
									iteration )

							.doOnClickOf( iteration, event -> {
								selectKit( (Player) event.getInventory().getHolder(), "archer" );

							} );

					break;

				case "viking":
					kitSelectionGUI
							.addItem( new ItemBuilder( config.getMaterial( "kit-selection.kit-displays.viking" ), 1 )
									.setName( config.getString( "kit-selection.kit-names.viking" ) )
									.setLore( config.getStringList( "kit-selection.kit-lores.viking" ) ).toItemStack(),
									iteration )

							.doOnClickOf( iteration, event -> {
								selectKit( (Player) event.getInventory().getHolder(), "viking" );

							} );

					break;

				case "ninja":
					kitSelectionGUI
							.addItem( new ItemBuilder( config.getMaterial( "kit-selection.kit-displays.ninja" ), 1 )
									.setName( config.getString( "kit-selection.kit-names.ninja" ) )
									.setLore( config.getStringList( "kit-selection.kit-lores.ninja" ) ).toItemStack(),
									iteration )

							.doOnClickOf( iteration, event -> {
								selectKit( (Player) event.getInventory().getHolder(), "ninja" );

							} );

					break;

				default:
					throw new IllegalAccessError( "If you see this, you fucked up somewhere" );

			}

			iteration++;

		}
	}

	private void selectKit( Player player, String kitname ) {
		player.getInventory().clear();
		switch( kitname.toLowerCase() ) {
			case "pvp":
				pl.getServer().dispatchCommand( player, "essentials:kit PvP" );
				player.sendMessage( kitSelectedMsg.replace( "[kit]", "PvP" ) );
				player.playSound( player.getLocation(), kitSelectedSound, 1F, 1F );
				break;
				
			case "ghost":
				pl.getServer().dispatchCommand( player, "essentials:kit Ghost" );
				player.addPotionEffect( new PotionEffect( PotionEffectType.INVISIBILITY, Integer.MAX_VALUE, 0 ) );
				player.sendMessage( kitSelectedMsg.replace( "[kit]", "Ghost" ) );
				player.playSound( player.getLocation(), kitSelectedSound, 1F, 1F );
				break;
				
			case "cactus":
				pl.getServer().dispatchCommand( player, "essentials:kit Cactus" );
				player.sendMessage( kitSelectedMsg.replace( "[kit]", "Cactus" ) );
				player.playSound( player.getLocation(), kitSelectedSound, 1F, 1F );
				break;
				
			case "assassin":
				pl.getServer().dispatchCommand( player, "essentials:kit Assassin" );
				player.sendMessage( kitSelectedMsg.replace( "[kit]", "Assassin" ) );
				player.playSound( player.getLocation(), kitSelectedSound, 1F, 1F );
				break;
				
			case "miner":
				pl.getServer().dispatchCommand( player, "essentials:kit Miner" );
				player.addPotionEffect( new PotionEffect( PotionEffectType.NIGHT_VISION, Integer.MAX_VALUE, 0 ) );
				player.addPotionEffect( new PotionEffect( PotionEffectType.SPEED, Integer.MAX_VALUE, 0 ) );
				player.addPotionEffect( new PotionEffect( PotionEffectType.INCREASE_DAMAGE, Integer.MAX_VALUE, 0 ) );

				player.sendMessage( kitSelectedMsg.replace( "[kit]", "Miner" ) );
				player.playSound( player.getLocation(), kitSelectedSound, 1F, 1F );
				break;
				
			case "pyro":
				pl.getServer().dispatchCommand( player, "essentials:kit Pyro" );
				player.sendMessage( kitSelectedMsg.replace( "[kit]", "Pyro" ) );
				player.playSound( player.getLocation(), kitSelectedSound, 1F, 1F );
				break;
				
			case "tank":
				pl.getServer().dispatchCommand( player, "essentials:kit Tank" );
				player.addPotionEffect( new PotionEffect( PotionEffectType.SLOW, Integer.MAX_VALUE, 1 ) );
				player.sendMessage( kitSelectedMsg.replace( "[kit]", "Tank" ) );
				player.playSound( player.getLocation(), kitSelectedSound, 1F, 1F );
				break;
				
			case "archer":
				pl.getServer().dispatchCommand( player, "essentials:kit Archer" );
				player.sendMessage( kitSelectedMsg.replace( "[kit]", "Archer" ) );
				player.playSound( player.getLocation(), kitSelectedSound, 1F, 1F );
				break;
				
			case "viking":
				pl.getServer().dispatchCommand( player, "essentials:kit Viking" );
				player.sendMessage( kitSelectedMsg.replace( "[kit]", "Viking" ) );
				player.playSound( player.getLocation(), kitSelectedSound, 1F, 1F );
				break;
				
			case "ninja":
				pl.getServer().dispatchCommand( player, "essentials:kit Ninja" );
				player.addPotionEffect( new PotionEffect( PotionEffectType.SPEED, Integer.MAX_VALUE, 1 ) );
				player.sendMessage( kitSelectedMsg.replace( "[kit]", "Ninja" ) );
				player.playSound( player.getLocation(), kitSelectedSound, 1F, 1F );
				break;
				
			default: 
				throw new IllegalArgumentException( "Invalid Kitname: " + kitname );
			
		}
	}
	
}