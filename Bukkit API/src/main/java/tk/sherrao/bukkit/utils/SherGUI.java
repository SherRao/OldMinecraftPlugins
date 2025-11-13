package tk.sherrao.bukkit.utils;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;

import tk.sherrao.bukkit.utils.plugin.SherEventListener;
import tk.sherrao.bukkit.utils.plugin.SherPlugin;

public class SherGUI extends SherEventListener {
    
    private final Object lock = new Object();
    
    protected String title;
    protected int slots;
    protected Map<Integer, ItemStack> items;
    protected ItemStack emptySlotType;
    
    protected String openMessage, closeMessage;
    protected Sound openSound, closeSound;
    
    protected Map< Integer, Consumer<InventoryClickEvent> > actionOnClick;
    protected Consumer<InventoryCloseEvent> actionOnClose;
    protected boolean clickableItems;
    
    public SherGUI( SherPlugin pl ) {
        this( pl, "Inventory" );
        
    }
    
    public SherGUI( SherPlugin pl, String title ) {
        this( pl, title, 18 );
        
    }
    
    public SherGUI( SherPlugin pl, String title, int slots ) {
        super(pl);
        
        this.title = title;
        this.slots = slots;
        this.items = Collections.synchronizedMap( new HashMap<Integer, ItemStack>() );
        this.emptySlotType = new ItemStack( Material.AIR );
        
        this.actionOnClick = Collections.synchronizedMap( new HashMap< Integer, Consumer<InventoryClickEvent> >() );
        
        pl.registerEventListener( "inventory_" + title, this, true );
        
    }
    
    @EventHandler( priority = EventPriority.HIGH )
    public void onInventoryItemClick( InventoryClickEvent event ) {
        if( !event.getInventory().getTitle().equals( this.title ) )
            return;

        if( !actionOnClick.isEmpty() && actionOnClick.containsKey( event.getRawSlot() ) ) 
            actionOnClick.get( event.getRawSlot() ).accept( event );
        
        else if( !clickableItems )
            event.setCancelled( true );
        
    }
    
    @EventHandler( priority = EventPriority.HIGH ) 
    public void onInventoryClose( InventoryCloseEvent event ) {
        if( !event.getInventory().getTitle().equals( this.title ) )
            return;
        
        Player player = (Player) event.getPlayer();
        if( closeMessage != null )
            player.sendMessage( closeMessage );
        
        if( closeSound != null )
            player.playSound( player.getLocation(), closeSound, 1F, 1F );
        
        if( actionOnClose != null )
            actionOnClose.accept( event );
            
    }
    
    public void open( Player player ) {
        synchronized( lock ) { 
            Inventory inv = Bukkit.createInventory( player, slots, title );
            for( int index = 0; index < slots; index++ ) {
                if( items.containsKey(index) )
                    inv.setItem( index, items.get(index) );
                    
                else
                    inv.setItem( index, emptySlotType );
                
            }
            
            player.openInventory( inv );
            if( openMessage != null )
                player.sendMessage( openMessage );
            
            if( openSound != null )
                player.playSound( player.getLocation(), openSound, 1F, 1F );
            
        }
    }
    
    public void clearItems() {
    	synchronized( lock ) { 
    		items.clear(); 
    		actionOnClick.clear();
    		
    	}
    	
    }
    
    public void doOnClickOf( int position, Consumer<InventoryClickEvent> action ) {
        synchronized( lock ) { actionOnClick.put( position, action ); }
        
    }
    
    public void doOnInventoryClose( Consumer<InventoryCloseEvent> action ) {
        synchronized( lock ) { actionOnClose = action; }
        
    }

    public SherGUI addItem( Material material, int position ) {
        return addItem( material, position, (short) 1 );
            
    }
    
    public SherGUI addItem( Material material, int position, short durability ) {
        return addItem( new ItemStack( material, durability), position ); 

    }
    
    public SherGUI addItems( Material material, int positions ) {
        return addItems( material, (short) 0, positions );
        
    }
    
    public SherGUI addItems( Material material, short durability, int... positions ) {
        return addItems( new ItemStack( material, durability ), positions );
        
    }
    
    public SherGUI addItem( ItemStack item, int position ) { 
        synchronized( lock ) { 
            items.put( position, item ); 
            return this;
            
        }
    }
    
    public SherGUI addItems( ItemStack item, int... positions ) {
        for( Integer position : positions ) 
            addItem( item, position );
        
        return this;
        
    }
    
    public SherGUI removeItem( int position ) { 
        synchronized( lock ) { 
            items.remove( position ); 
            return this;
            
        }
    }
    
    public SherGUI setEmptySlotType( Material material ) {
        return setEmptySlotType( material, (short) 1 );
        
    }
    
    public SherGUI setEmptySlotType( Material material, short durability ) {
        return setEmptySlotType( new ItemStack( material, durability ) );
        
    }
    
    public SherGUI setEmptySlotType( ItemStack emptySlotType ) {
        synchronized( lock ) {
            this.emptySlotType = emptySlotType;
            return this;
        
        }
    }
    
    public SherGUI setTitle( String title ) { 
        synchronized( lock ) { 
            this.title = title;
            return this;
            
        }
    }
    
    public SherGUI setSlotSize( int slots ) { 
        synchronized( lock ) { 
            this.slots = slots; 
            return this;

        }
    }
    
    public SherGUI setOpenMessage( String openMessage ) {
        synchronized( lock ) { 
            this.openMessage = openMessage; 
            return this;
            
        }
    }
    
    public SherGUI setCloseMessage( String closeMessage ) {
        synchronized( lock ) { 
            this.closeMessage = closeMessage; 
            return this;
            
        }
    }
    
    public SherGUI setOpenSound( Sound openSound ) {
        synchronized( lock ) { 
            this.openSound = openSound; 
            return this;

        }
    }
    
    public SherGUI setCloseSound( Sound closeSound ) {
        synchronized( lock ) {
            this.closeSound = closeSound; 
            return this;

        }
    }
    
    public SherGUI setClickableItems( boolean clickableItems ) {
        synchronized( lock ) {
            this.clickableItems = clickableItems;
            return this;
            
        }
    }
    
}