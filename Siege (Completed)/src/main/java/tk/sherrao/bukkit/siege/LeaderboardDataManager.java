package tk.sherrao.bukkit.siege;

import java.io.File;
import java.io.IOException;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Map.Entry;

import org.bukkit.configuration.file.FileConfiguration;

import com.massivecraft.factions.Faction;
import com.massivecraft.factions.Factions;

import tk.sherrao.bukkit.utils.plugin.SherPluginFeature;

public class LeaderboardDataManager extends SherPluginFeature {

	private class Lock {}
	private final Object lock = new Lock();
	
	protected File dataFile;
	protected FileConfiguration data;
	protected Map<Faction, Integer> top;
	protected List< Entry<Faction, Integer> > factions;
	
	public LeaderboardDataManager( Siege pl ) {
		super( pl );
		
		this.dataFile = pl.getLeaderboardDataFile();
		this.data = pl.getLeaderboardData();
		this.top = new HashMap<>();
		this.factions = new ArrayList<>();
		
	
	}

	public void load() {
		synchronized( lock ) {
			for( String key : data.getKeys( false ) ) {
				Faction faction = Factions.getInstance().getBestTagMatch( key );
				int wins = data.getInt( key );
				factions.add( new AbstractMap.SimpleEntry<>( faction, wins ) );
				
			}

			log.info( "Loaded leaderboard with " + factions.size() + " entries!" );
			
		}
	}
	
	public void updateData( Faction faction ) {
		synchronized( lock ) {
			try {
				for( ListIterator< Entry<Faction, Integer> > it = factions.listIterator(); it.hasNext(); ) {
					Entry<Faction, Integer> entry = it.next();
					if( entry.getKey().getComparisonTag().equals( faction.getComparisonTag() ) ) {
						int wins = entry.getValue() + 1;
						
						entry.setValue( wins );
						it.set( entry );
						
						data.set( faction.getComparisonTag(), wins );
						data.save( dataFile );
						return;
						
					} else
						continue;
					
				}
				
				factions.add( new AbstractMap.SimpleEntry<>( faction, 1 ) );
				data.set( faction.getComparisonTag(), 1 );
				data.save( dataFile );
				
			} catch( IOException e ) { log.severe( "Failed to save data for faction '" + faction.getTag() + "'", e ); }
			
		}
	}
	
	public Map<Faction, Integer> getTopTen() {
		synchronized( lock ) {
			top.clear();
			Collections.sort( factions, (e1, e2) -> { return e2.getValue().compareTo( e1.getValue() ); } );
			for( int i = 0; i < 10; i++ ) {
				Entry<Faction, Integer> entry = factions.get(i);
				top.put( entry.getKey(), entry.getValue() );
				
			}
			
			return top;
			
		}
	}
	
}