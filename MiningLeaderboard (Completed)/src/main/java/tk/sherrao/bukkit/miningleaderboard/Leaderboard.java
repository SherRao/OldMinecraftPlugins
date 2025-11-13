package tk.sherrao.bukkit.miningleaderboard;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.StringJoiner;
import java.util.stream.Collectors;

import org.bukkit.OfflinePlayer;

import me.clip.ezblocks.EZBlocks;
import tk.sherrao.bukkit.utils.plugin.SherPluginFeature;
import tk.sherrao.utils.TimeUtils;

public class Leaderboard extends SherPluginFeature {

    private Object lock = new Object();
    
    private EZBlocks blocks;
    private Map<OfflinePlayer, Integer> leaderboard;
    
    private List<String> outputFormat;
    private String dataFormat;
    private List<String> output;
    
    private long timeout;
    private long lastUpdate;
    
    public Leaderboard( MiningLeaderboard pl ) {
        super( pl );
        
        this.blocks = pl.getHook();
        this.leaderboard = new LinkedHashMap<>();
        
        this.outputFormat = config.getStringList( "output-format" );
        this.dataFormat = config.getString( "data-format" );
        this.output = new ArrayList<>();
        
        this.timeout = config.getLong( "playerdata-cooldown" );
        
    }
    
    public void update() {
        synchronized( lock ) {
            if( TimeUtils.isTimedOut( lastUpdate, timeout ) ) {
                lastUpdate = System.currentTimeMillis();
                leaderboard.clear();
                output.clear();

                Map<OfflinePlayer, Integer> map = new HashMap<>();
                for( OfflinePlayer player : pl.getServer().getOfflinePlayers() )
                    map.put( player, blocks.playerconfig.getBlocksBroken( player.getUniqueId().toString() ) );
                
                leaderboard.putAll( map.entrySet().stream()
                        .sorted( Entry.comparingByValue( Comparator.reverseOrder() ) )
                        .limit( 10 )
                        .collect( Collectors.toMap( Entry::getKey, Entry::getValue, (e1, e2) -> { return e1; }, LinkedHashMap::new ) ) );
                
                for( String str : outputFormat ) {
                    if( str.contains( "[data]" ) ) { 
                        StringJoiner sj = new StringJoiner( "\n", str.replace( "[data]", "" ), "" );
                        for( Entry<OfflinePlayer, Integer> entry : leaderboard.entrySet() )
                            sj.add( dataFormat
                                    .replace( "[player]", entry.getKey().getName() )
                                    .replace( "[blocks]", entry.getValue().toString() ) );

                        output.add( sj.toString() );
                        
                    } else output.add( str );
                    
                }
                
            } else return;
            
        }
    }
    
    public List<String> getOutput() {
        synchronized( lock ) {
            return output;
            
        }
    }
    
}