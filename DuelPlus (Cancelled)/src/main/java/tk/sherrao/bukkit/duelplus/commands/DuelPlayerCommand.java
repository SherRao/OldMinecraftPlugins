package tk.sherrao.bukkit.duelplus.commands;

import java.util.ArrayList;
import java.util.List;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import tk.sherrao.bukkit.duelplus.DuelPlus;
import tk.sherrao.bukkit.duelplus.duels.DuelType;
import tk.sherrao.bukkit.duelplus.managers.DuelRequestManager;
import tk.sherrao.bukkit.utils.ItemGlowEnchantment;
import tk.sherrao.bukkit.utils.SherGUI;
import tk.sherrao.bukkit.utils.command.CommandBundle;
import tk.sherrao.bukkit.utils.command.SherSubCommand;
import tk.sherrao.bukkit.utils.config.SherConfiguration;

public class DuelPlayerCommand extends SherSubCommand {
    
    protected DuelRequestManager requests;
    protected SherConfiguration lang;
    
    protected SherGUI optionGui;
    protected ItemStack enderpearlOption, invDropsOption, gappleOption, hungerOption, potsOption, fixCmdOption, confirmOption;
    
    public DuelPlayerCommand( DuelPlus pl ) {
        super( "player", pl );
        
        this.requests = pl.getDuelRequestManager();
        this.lang = pl.getLangFile();
        initGui();
        loadGui();
        
    }
    
    private void initGui() {
        this.optionGui = new SherGUI( pl, lang.getString( "option-menu-gui-title" ), 9 );
        optionGui.setClickableItems( false );
        
        this.enderpearlOption = new ItemStack( Material.ENDER_PEARL );
        this.invDropsOption = new ItemStack( Material.CHEST );
        this.gappleOption =  new ItemStack( Material.GOLDEN_APPLE );
        this.hungerOption = new ItemStack( Material.COOKED_BEEF );
        this.potsOption = new ItemStack( Material.POTION );
        this.fixCmdOption = new ItemStack( Material.ANVIL );
        
    }
    
    private void loadGui() {
        optionGui.addItem( enderpearlOption, 1 );
        optionGui.doOnClickOf( 1, (e) -> { checkItemStatus( e.getCurrentItem() ); } );
        
        optionGui.addItem( invDropsOption, 2 );
        optionGui.doOnClickOf( 2, (e) -> { checkItemStatus( e.getCurrentItem() ); } );

        optionGui.addItem( gappleOption, 3 );
        optionGui.doOnClickOf( 3, (e) -> { checkItemStatus( e.getCurrentItem() ); } );

        optionGui.addItem( hungerOption, 4 );
        optionGui.doOnClickOf( 4, (e) -> { checkItemStatus( e.getCurrentItem() ); } );

        optionGui.addItem( potsOption, 5 );
        optionGui.doOnClickOf( 5, (e) -> { checkItemStatus( e.getCurrentItem() ); } );

        optionGui.addItem( fixCmdOption, 6 );
        optionGui.doOnClickOf( 6, (e) -> { checkItemStatus( e.getCurrentItem() ); } );

        optionGui.addItem( confirmOption, 9 );
        optionGui.doOnClickOf( 9, (e) -> { e.getWhoClicked().closeInventory(); } ); 
        
    }
    
    private void checkItemStatus( ItemStack item ) {
        switch( item.getType() ) {
            case POTION:
                if( item.getDurability() == (short) 0 ) 
                    item.setDurability( (short) 1 );
                
                else
                    item.setDurability( (short) 0 ); 
                break;
                
            case CHEST:
                item.setType( Material.ENDER_CHEST );
                break;
                
            case ENDER_CHEST:
                item.setType( Material.CHEST );
                break;
                
            case GOLDEN_APPLE:
                if( item.getDurability() == (short) 0  )
                    item.setDurability( (short) 1 );
                    
                else
                    item.setDurability( (short) 0 );
                break;
                
            default:
                if( item.containsEnchantment( ItemGlowEnchantment.getGlow() ) )
                    item = ItemGlowEnchantment.removeGlow(item);
                
                else 
                    item = ItemGlowEnchantment.addGlow(item);
                break;
            
        }
    
    }
    
    @Override
    public void onExecute( CommandBundle bundle ) {
    	Player player = (Player) bundle.sender;
    	Player target = Bukkit.getPlayer( bundle.argAt(1) );
    	optionGui.doOnInventoryClose( (e) -> { 
    		requests.onDuelRequest( player, target, DuelType.PLAYER, e.getInventory().getContents(), bundle.argAt(1) ); 
            
    	} );
        
    	optionGui.open( player );
    
    	
    }
    
    @Override
    public List<String> onTab( CommandBundle bundle ) {
        if( !bundle.argsEqualTo(1) ) 
            return CommandBundle.EMPTY_LIST;
        
        List<String> list = new ArrayList<>();
        for( Player player : Bukkit.getOnlinePlayers() ) 
            list.add( player.getName() );
        
        return list;
        
    }
    
}