package tk.sherrao.bukkit.lorebooks.data;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;

import tk.sherrao.bukkit.lorebooks.LoreBooks;
import tk.sherrao.bukkit.utils.command.CommandBundle;
import tk.sherrao.bukkit.utils.plugin.SherPluginFeature;

public class PlayerLoreBooksInventoryManager extends SherPluginFeature {

	protected LoreBookManager lbmgr;
	
	protected File dataFile;
	protected YamlConfiguration data;
	
	public PlayerLoreBooksInventoryManager( LoreBooks pl ) {
		super(pl);
		
		this.lbmgr = pl.getLoreBookManager();
		
		this.dataFile = pl.createFile( "userdata.yml" );
		this.data = YamlConfiguration.loadConfiguration( dataFile );
		
	}
	
	public void addLoreBookFor( Player player, String bookname ) {
		if( lbmgr.isLoreBook( bookname ) ) {
			try {
				if( !data.contains( "books." + player.getUniqueId() ) ) {
					List<String> list = new ArrayList<>();
					list.add( bookname );
					data.set( "books." + player.getUniqueId(), list );
					data.save( dataFile );
				
				} else {
					List<String> list = data.getStringList( "books." + player.getUniqueId() );
					list.add( bookname );
					data.set( "books." + player.getUniqueId(), list );
					data.save( dataFile );
				
				}
			} catch( IOException e ) { log.severe( "Error while trying to save data for: " + player.getName(), e ); }
			
		} else 
			throw new IllegalArgumentException( "Book non-existent: " + bookname );
			
	}
	
	public boolean hasLoreBook( Player player, String bookname ) {
		if( !data.contains( "books." + player.getUniqueId() ) )
			return false;
		
		else
			return data.getStringList( "books." + player.getUniqueId() ).contains( bookname );
		
	}
	
	public List<String> getLoreBooksFor( Player player ) {
		if( !data.contains( "books." + player.getUniqueId() ) ) 
			return CommandBundle.EMPTY_LIST;
		
		else 
			return data.getStringList( "books." + player.getUniqueId() );
		
	}
	
}