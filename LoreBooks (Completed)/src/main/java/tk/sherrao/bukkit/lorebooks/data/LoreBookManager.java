package tk.sherrao.bukkit.lorebooks.data;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.BookMeta;
import org.bukkit.permissions.Permission;

import tk.sherrao.bukkit.lorebooks.LoreBooks;
import tk.sherrao.bukkit.utils.plugin.SherPluginFeature;

public class LoreBookManager extends SherPluginFeature {

	protected File lorebooksFile;
	protected FileConfiguration lorebooks;
	
	public LoreBookManager( LoreBooks pl ) {
		super(pl);
		
		this.lorebooksFile = pl.createFile( "lorebooks.yml" );
		this.lorebooks = YamlConfiguration.loadConfiguration( lorebooksFile );
		
	}
	
	public void saveLoreBook( Player player, ItemStack is, String id ) {
		BookMeta meta = (BookMeta) is.getItemMeta();
		String saveDir = "lorebooks." + id + ".";
		try {
			lorebooks.set( saveDir + "name", meta.getDisplayName() );
			lorebooks.set( saveDir + "title", meta.getTitle() );
			lorebooks.set( saveDir + "author", meta.getAuthor() );
			lorebooks.set( saveDir + "lore", meta.getLore() );
			lorebooks.set( saveDir + "pages", meta.getPages() );
			lorebooks.save( lorebooksFile );
			
			Permission perm = new Permission( "lorebooks.redeem." + id, "Allows redemtion of lorebook with ID: " + id );
			if( !Bukkit.getPluginManager().getPermissions().contains( perm ) )
				Bukkit.getPluginManager().addPermission( perm );
			
		} catch( IOException e ) { log.severe( "Failed to save book: " + meta.getDisplayName(), e ); }
	}
	
	public boolean isLoreBook( String id ) {
		return lorebooks.contains( "lorebooks." + id );
	
	}
	
	public ItemStack getLoreBook( String id ) {
		if( !lorebooks.contains( "lorebooks." + id ) )
			return null;
		
		else {
			ItemStack is = new ItemStack( Material.WRITTEN_BOOK );
			BookMeta meta = (BookMeta) is.getItemMeta();
			String saveDir = "lorebooks." + id + ".";

			meta.setDisplayName( lorebooks.getString( saveDir + "name" ) );
			meta.setTitle( lorebooks.getString( saveDir + "title" ) );
			meta.setAuthor( lorebooks.getString( saveDir + "author" ) );
			meta.setLore( lorebooks.getStringList( saveDir + "lore" ) );
			meta.setPages( lorebooks.getStringList( saveDir + ".pages" ) );
			is.setItemMeta( meta );
			return is;
			
		}
	}
	
	public List<String> getAllLoreBooks() {
		List<String> list = new ArrayList<>();
		Set<String> books = lorebooks.getConfigurationSection( "lorebooks" ).getKeys( false );
		if( books.isEmpty() )
			return null;
		else {
			for( String str : books )
				list.add( str );
		
			return list;
	
		}
	}
	
}