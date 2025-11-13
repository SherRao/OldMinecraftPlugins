package tk.sherrao.bukkit.duelplus.managers;

import java.util.ArrayList;
import java.util.List;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Sound;
import org.bukkit.entity.Player;

import net.md_5.bungee.api.ChatColor;
import tk.sherrao.bukkit.duelplus.DuelPlus;
import tk.sherrao.bukkit.duelplus.duels.ActiveDuel;
import tk.sherrao.bukkit.duelplus.duels.DuelRequest;
import tk.sherrao.bukkit.duelplus.duels.DuelType;
import tk.sherrao.bukkit.duelplus.map.Map;
import tk.sherrao.bukkit.duelplus.map.MapCache;
import tk.sherrao.bukkit.utils.config.SherConfiguration;
import tk.sherrao.bukkit.utils.plugin.SherPluginFeature;
import tk.sherrao.utils.Random;

public class ActiveDuelManager extends SherPluginFeature {

	private final class Lock {}
	private final Object lock = new Lock();
	
	protected SherConfiguration lang, sounds;
	protected String deathMsg, killerMsg, announceMsg;
	protected Sound deathSound = Sound.BAT_DEATH, killerSound = Sound.BAT_DEATH, announceSound = Sound.BLAZE_DEATH;
	
    protected List<ActiveDuel> activePlayerDuels;
    protected Location main;
    protected MapCache maps;
    
    public ActiveDuelManager( DuelPlus pl ) {
        super(pl);
        
        this.lang = pl.getLangFile();
        this.sounds = pl.getSoundFile();
        
        this.deathMsg = lang.getString( "duels.death" );
        this.killerMsg = lang.getString( "duels.kill" );
        this.announceMsg = lang.getString( "duels.announce-kill" );
        this.deathSound = Sound.AMBIENCE_CAVE; //sounds.getSound( "" );
        this.killerSound = Sound.AMBIENCE_CAVE; //sounds.getSound( "" );
        this.announceSound = Sound.AMBIENCE_CAVE; //sounds.getSound( "" );
        
        this.activePlayerDuels = new ArrayList<>();
        this.maps = pl.getMapCache();
        
        
        
    }

    public void endDuel( Player killer, Player target ) {
    	ActiveDuel duel = null;
    	synchronized( lock ) {
    		for( ActiveDuel d : activePlayerDuels ) {
    			if( d.getDueler().equals( killer ) && d.getDueler().equals( target ) ) {
    				duel = d;
    				
    			} else if( d.getDueler().equals( target ) && d.getDuelee().equals( killer ) ) { 
    				duel = d;
    				
    			} else
    				return;
    			
    		}
    	}
    	
    	switch( duel.getDuelType() ) {
    		case PLAYER:
    			maps.returnMapToCache( duel.getMap() ); 
    	    	
    	    	target.sendMessage( deathMsg );
    	    	target.playSound( target.getLocation(), deathSound, 1F, 1F );
    	    	
    	    	killer.sendMessage( killerMsg );
    	    	killer.playSound( killer.getLocation(), killerSound, 1F, 1F );
    	    	
    	    	Bukkit.broadcastMessage( announceMsg );
    	    	for( Player p : Bukkit.getOnlinePlayers() ) {
    	        	p.playSound( p.getLocation(), announceSound, 1F, 1F );
    	    		
    	    	}
    	    	
    	    	activePlayerDuels.remove( duel );
    			break;
    			
    		default:
    			break;
    		
    	}
    	
    }
    
    public void startDuel( DuelRequest request, Map map ) {
        Player dueler = request.getDueler();
        Player duelee = request.getDuelee();
        DuelType type = request.getType();
        switch( type ) {
            case PLAYER:
                activePlayerDuels.add( new ActiveDuel( dueler, duelee, type, map, null, Random.genInt(0) ) );
                dueler.teleport( map.getFirstSpawnLocation() );
                duelee.teleport( map.getSecondSpawnLocation() );
                break;
            
            case TEAM:
                dueler.sendMessage( ChatColor.RED + "Not supported!" );
                break;
                
            case FACTION:
                dueler.sendMessage( ChatColor.RED + "Not supported!" );
                break;
                
        }
    }
    
    public ActiveDuel searchDueler( Player player ) {
        for( ActiveDuel duel : getDuels() ) {
            if( duel.getDueler().equals( player ) )
                return duel;
            
            else
                continue;
            
        }
        
        return null;
        
    }
    
    public ActiveDuel searchDuelee( Player player ) {
        for( ActiveDuel duel : getDuels() ) {
            if( duel.getDuelee().equals( player ) )
                return duel;
            
            else
                continue;
            
        }
        
        return null;        
    
    }
    
    public List<ActiveDuel> getDuels() { 
    	return activePlayerDuels; 
    	
    }
    
}