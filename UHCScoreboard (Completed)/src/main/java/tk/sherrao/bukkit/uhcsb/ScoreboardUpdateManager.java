package tk.sherrao.bukkit.uhcsb;

import com.google.common.collect.Lists;

import org.bukkit.Bukkit;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftPlayer;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.scoreboard.DisplaySlot;
import org.bukkit.scoreboard.Objective;
import org.bukkit.scoreboard.Scoreboard;

import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.UUID;

import tk.sherrao.bukkit.utils.plugin.SherEventListener;
import tk.sherrao.bukkit.utils.plugin.SherPlugin;

public class ScoreboardUpdateManager extends SherEventListener {

    protected String title;
    protected List<String> entries;
    protected Map<UUID, Objective> playerObjectives;
    protected Map< Player, Integer> unorderedPlayerKills, orderedPlayerKills;
    protected int pveKills;
    
    public ScoreboardUpdateManager( SherPlugin pl ) {
        super( pl );

        this.title = config.getString( "scoreboard.title" );
        this.entries = Lists.newArrayList( config.getStringList( "scoreboard.entries" ) );
        this.playerObjectives = new HashMap< UUID, Objective >();
        this.unorderedPlayerKills = new HashMap<Player, Integer>();
        this.orderedPlayerKills = new LinkedHashMap<Player, Integer>();

    }

    @EventHandler( priority = EventPriority.HIGHEST )
    public void onPlayerDeath( PlayerDeathEvent event ) {
        Player player = event.getEntity();
        
        if( player.getKiller() == null && !( player.getKiller() instanceof Player ) )
            pveKills++;
            
        else if( player.getKiller() instanceof Player ) {
            if( !unorderedPlayerKills.containsKey( player ) )
                unorderedPlayerKills.put( player.getKiller(), unorderedPlayerKills.get( player ) + 1 );
            
        }
            
        updateKillOrder();
        
    }
    
    
    public void updateScoreboard() {           
        for( Player iteratePlayer : Bukkit.getOnlinePlayers() ) {
            if( !playerObjectives.containsKey( iteratePlayer.getUniqueId() ) ) {
                Scoreboard scoreboard = pl.getServer().getScoreboardManager().getNewScoreboard();
                Objective objective = scoreboard.registerNewObjective( title, "dummy" );
                objective.setDisplayName( title );
                objective.setDisplaySlot( DisplaySlot.SIDEBAR );
                int index = entries.size();
                
                for( String entry : entries ) {
                    entry = this.parsePlaceholders( iteratePlayer, entry );
                    objective.getScore( entry ).setScore( index );
                    index--;
                    
                }
                
                iteratePlayer.setScoreboard( scoreboard );
            
            }
            
            Objective objective = playerObjectives.get( iteratePlayer.getUniqueId() );
            int index = entries.size();
            
            for( String entry : entries ) {
                entry = this.parsePlaceholders( iteratePlayer, entry );
                objective.getScore( entry ).setScore( index );
                index--;
            
            }
                        
        }
    }
    
    private void updateKillOrder() {
        List< Entry<Player, Integer> > list = new LinkedList< Entry<Player, Integer> >( unorderedPlayerKills.entrySet() );
        Collections.sort( list, new Comparator< Entry<Player, Integer> >() {
            
            @Override
            public int compare( Entry<Player, Integer> o1, Entry<Player, Integer> o2 ) {
                return o1.getValue().compareTo( o2.getValue() );
                
            }
        
        } );
        
        for ( Entry<Player, Integer> entry : list )
            orderedPlayerKills.put( entry.getKey(), entry.getValue() );
        
    }
    
    private String parsePlaceholders( Player player, String str ) {
        str = str.replace( "[ping]", Integer.toString( ((CraftPlayer) player).getHandle().ping ))
                .replace( "[name]", player.getName() )
                .replace( "[display-name]", player.getDisplayName() )
                .replace( "[ip]", player.getAddress().getHostString() )
                .replace( "[health]", Double.toString( player.getHealth() ))
                .replace( "[player-count]", Integer.toString( pl.getServer().getOnlinePlayers().size() ))
                .replace( "[player-max-count]", Integer.toString( pl.getServer().getMaxPlayers() ))
                .replace( "[world]", player.getWorld().toString() )
                .replace( "[pve]", Integer.toString( pveKills ) );

        Iterator<Player> iter = orderedPlayerKills.keySet().iterator();
        for( int i = 0; i < orderedPlayerKills.size(); i++ ) {
            while( iter.hasNext() ) {
                Player iteratePlayer = iter.next();
                int kills = orderedPlayerKills.get( iteratePlayer );
                
                str = str.replace( "[player-kill-" + i + "]", iteratePlayer.getName() + ": " + kills );
            
            }
            
        }
        
        return str;
    }
    
}