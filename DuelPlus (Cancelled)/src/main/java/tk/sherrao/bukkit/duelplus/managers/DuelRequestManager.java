package tk.sherrao.bukkit.duelplus.managers;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import tk.sherrao.bukkit.duelplus.DuelPlus;
import tk.sherrao.bukkit.duelplus.duels.DuelRequest;
import tk.sherrao.bukkit.duelplus.duels.DuelType;
import tk.sherrao.bukkit.duelplus.duels.OptionSet;
import tk.sherrao.bukkit.duelplus.map.Map;
import tk.sherrao.bukkit.duelplus.map.MapCache;
import tk.sherrao.bukkit.utils.config.SherConfiguration;
import tk.sherrao.bukkit.utils.plugin.SherPlugin;
import tk.sherrao.bukkit.utils.plugin.SherTask;

public class DuelRequestManager extends SherTask {
    
    private final class Lock {}
    private final Object lock = new Lock();
    
    protected List<DuelRequest> requests;
    protected ActiveDuelManager duels;
    protected MapCache maps;
    protected long timeout;

    protected SherConfiguration lang, sounds;
    
    protected String timeoutMsgDueler, timeoutMsgDuelee;
    protected Sound timeoutSoundDueler, timeoutSoundDuelee;
    
    protected String alreadyAreRequestingMsg, alreadyHasRequestMsg;
    protected Sound alreadyAreRequestingSound, alreadyHasRequestSound;

    protected String duelSentMsg, duelRecievedMsg;
    protected Sound duelSentSound, duelRecievedSound;
    
    protected String invalidDuelMsg;
    protected Sound invalidDuelSound;
    
    protected String duelAcceptedDuelerMsg, duelAcceptedDueleeMsg;
    protected Sound duelAcceptedDuelerSound, duelAcceptedDueleeSound;
   
    protected String duelDeniedDuelerMsg, duelDeniedDueleeMsg;
    protected Sound duelDeniedDuelerSound, duelDeniedDueleeSound;
    
    protected String mapUnavailableMsg;
    protected Sound mapUnavailableSound;
    
    public DuelRequestManager( SherPlugin pl ) {
        super(pl);
        
        this.requests = Collections.synchronizedList( new ArrayList<>() );
        this.duels = ((DuelPlus) pl).getActiveDuelManager();
        this.maps = ((DuelPlus) pl).getMapCache();
        this.timeout = config.getInt( "duel-request-timeout" ) * 1000L; 
        
        this.lang = ((DuelPlus) pl).getLangFile();
        this.sounds = ((DuelPlus) pl).getSoundFile();

        /** When a duel times-out */
        this.timeoutMsgDueler = lang.getString( "requests.timeout.to-dueler" );
        this.timeoutMsgDuelee = lang.getString( "requests.timeout.to-duelee" );
        this.timeoutSoundDueler = sounds.getSound( "requests.timeout.to-dueler" );
        this.timeoutSoundDuelee = sounds.getSound( "requests.timeout.to-duelee" );
        
        /** When a duel is requested but... */
        this.alreadyAreRequestingMsg = lang.getString( "requests.sender-already-has-request" );
        this.alreadyHasRequestMsg = lang.getString( "requests.target-already-has-request" );
        this.alreadyAreRequestingSound = sounds.getSound( "requests.sender-already-has-request" );
        this.alreadyHasRequestSound = sounds.getSound( "requests.target-already-has-request" );
        
        /** When a duel is sent & received */
        this.duelSentMsg = lang.getString( "requests.sent" );
        this.duelRecievedMsg = lang.getString( "requests.recieved" );
        this.duelSentSound = sounds.getSound( "requests.sent" );
        this.duelRecievedSound = sounds.getSound( "requests.recieved" );
        
        /** When we can't verify duel properties */
        this.invalidDuelMsg = lang.getString( "requests.error.invalid-request" );
        this.invalidDuelSound = sounds.getSound( "requests.invalid-request" );
        
        /** When a duel gets accepted */
        this.duelAcceptedDuelerMsg = lang.getString( "requests.accepted.to-dueler" );
        this.duelAcceptedDueleeMsg = lang.getString( "requests.accepted.to-duelee" );
        this.duelAcceptedDuelerSound = sounds.getSound( "requests.accepted.to-dueler" );
        this.duelAcceptedDueleeSound = sounds.getSound( "requests.accepted.to-duelee" );

        /** When a duel gets denied */
        this.duelDeniedDuelerMsg = lang.getString( "requests.denied.to-dueler" );
        this.duelDeniedDueleeMsg = lang.getString( "requests.denied.to-duelee" );
        this.duelDeniedDuelerSound = sounds.getSound( "requests.denied.to-dueler" );
        this.duelDeniedDueleeSound = sounds.getSound( "requests.denied.to-duelee" );
    
        /** When a map is unavailable */
        this.mapUnavailableMsg = lang.getString( "requests.error.map-unavailable" );
        this.mapUnavailableSound = sounds.getSound( "requests.map-unavailable" );

    }
    
    /** Checks if any requests have timed-out and alerts the players */
    @Override
    public void fire() {
        synchronized( lock ) {
            Iterator<DuelRequest> it = requests.iterator();
        	for( ;it.hasNext(); ) {
        		DuelRequest req = it.next();
                if( req.getWhenInitiated() <= System.currentTimeMillis() - timeout ) { //TODO: FIX MATHS
                    Player dueler = req.getDueler();
                    Player duelee = req.getDuelee();
                    dueler.sendMessage( timeoutMsgDueler.replace( "[player]", duelee.getName() ) );
                    dueler.playSound( dueler.getLocation(), timeoutSoundDueler, 1F, 1F );
                    duelee.sendMessage( timeoutMsgDuelee.replace( "[player]", dueler.getName() ) );
                    duelee.playSound( dueler.getLocation(), timeoutSoundDuelee, 1F, 1F );
                    it.remove();
                    
                }
            }                
        }
    }
    
    /** Called when a player requests a duel */
    public void onDuelRequest( Player dueler, Player duelee, DuelType type, ItemStack[] items, String requestedUsername ) {
        synchronized( lock ) { 
            /** If Bukkit couldn't match the duelee player */
            if( duelee == null ) {
                dueler.sendMessage( invalidDuelMsg.replace( "[player]", requestedUsername ) );
                dueler.playSound( dueler.getLocation(), invalidDuelSound, 1F, 1F );
                return;
                
            }
            
            if( "lol".equals( "lmao" ) ) {
            for( DuelRequest req : requests ) {

                /** If the dueler has a request or has already sent a request to somebody else */
                if( req.getDueler().getName().equals( dueler.getName() ) 
                        || req.getDuelee().getName().equals( dueler.getName() )  ) {
                    dueler.sendMessage( alreadyAreRequestingMsg );
                    dueler.playSound( dueler.getLocation(), alreadyAreRequestingSound, 1F, 1F );
                    return;
                    
                }
                
                /** If the duelee has a request or has already sent a request to somebody else */
                if( req.getDuelee().getName().equals( duelee.getName() ) 
                        || req.getDueler().getName().equals( duelee.getName() ) ) {
                    dueler.sendMessage( alreadyHasRequestMsg );
                    dueler.playSound( dueler.getLocation(), alreadyHasRequestSound, 1F, 1F );
                    return;
                    
                } 
                
            }
            }
            
            OptionSet optionSet = new OptionSet(  
                    items[1].getItemMeta().hasEnchants(),
                    items[2].getType() == Material.ENDER_CHEST,
                    items[3].getDurability() == 1,
                    items[4].getItemMeta().hasEnchants(),
                    items[5].getDurability() == 1,
                    items[6].getItemMeta().hasEnchants()

                    );
            
            dueler.sendMessage( duelSentMsg.replace( "[player]", duelee.getName() ) );
            dueler.playSound( dueler.getLocation(), duelSentSound, 1F, 1F );
            duelee.sendMessage( duelRecievedMsg.replace( "[player]", dueler.getName() ) );
            duelee.playSound( dueler.getLocation(), duelRecievedSound, 1F, 1F );
            
            requests.add( new DuelRequest( dueler, duelee, type, System.currentTimeMillis(), optionSet ) );
        
        }
    }
    
    /** Called when a player accepts a duel */
    public void onDuelAccept( Player dueler, Player duelee ) {
        synchronized( lock ) {
        	Iterator<DuelRequest> it = requests.iterator();
            for( ;it.hasNext(); ) {
                DuelRequest req = it.next();
            	
            	if( req.getDueler().getName().equals( dueler.getName() ) 
                        && req.getDuelee().getName().equals( duelee.getName() ) ) {
                    
            		it.remove();
                	Map map = maps.getMapFromCache();
                	if( map == null ) {
                		dueler.sendMessage( mapUnavailableMsg );
                		dueler.playSound( dueler.getLocation(), mapUnavailableSound, 1F, 1F );
                		duelee.sendMessage( mapUnavailableMsg );
                		duelee.playSound( dueler.getLocation(), mapUnavailableSound, 1F, 1F );
                		
                	} else {
                		dueler.sendMessage( duelAcceptedDuelerMsg );
                    	dueler.playSound( dueler.getLocation(), duelAcceptedDuelerSound, 1F, 1F );
                    	duelee.sendMessage( duelAcceptedDueleeMsg );
                    	duelee.playSound( dueler.getLocation(), duelAcceptedDueleeSound, 1F, 1F );

                    	duels.startDuel( req, map );
                	
                	}                
                }
            } 
            
            /** Bukkit couldn't find the player specified */
            duelee.sendMessage( invalidDuelMsg );
            duelee.playSound( duelee.getLocation(), duelSentSound, 1F, 1F );
        
        }        
    }
    
    /** Called when a player denies a duel */
    public void onDuelDeny( Player dueler, Player duelee ) {
        synchronized( lock ) {
            for( DuelRequest req : requests ) {
                if( req.getDueler().getName().equals( dueler.getName() ) 
                        && req.getDuelee().getName().equals( duelee.getName() ) ) {
                    
                    dueler.sendMessage( duelDeniedDuelerMsg );
                    dueler.playSound( dueler.getLocation(), duelDeniedDuelerSound, 1F, 1F );
                    duelee.sendMessage( duelDeniedDueleeMsg );
                    duelee.playSound( dueler.getLocation(), duelDeniedDueleeSound, 1F, 1F );
                    requests.remove( req );
                    return;
                
                }
            } 

            /** Bukkit couldn't find the player specified */
            duelee.sendMessage( invalidDuelMsg );
            duelee.playSound( duelee.getLocation(), duelSentSound, 1F, 1F );
            
        }
    }
    
}