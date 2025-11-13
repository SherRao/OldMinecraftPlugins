package tk.sherrao.bukkit.utils.config;

import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.configuration.InvalidConfigurationException;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import tk.sherrao.bukkit.utils.plugin.SherPlugin;

public class SherConfiguration extends FileConfiguration {
    
    protected SherPlugin pl;
    protected File file;
    protected FileConfiguration config;
        
    public SherConfiguration( SherPlugin pl ) {
        this( pl, pl.createFile( "config.yml" ) );

    }
    
    public SherConfiguration( SherPlugin pl, File file ) {
        super();     
        
        this.pl = pl;
        this.file = file;
        this.config = YamlConfiguration.loadConfiguration( file );
        
        super.setDefaults( config );
        
    }
    
    public String getRawString( String path ) {
    	return config.getString( path );
    	
    }
    
    public String getRawString( String path, String def ) {
    	return config.getString( path, def );
    	
    }
    
    public List<String> getRawStringList( String path ) {
    	return config.getStringList( path );
    	
    }

    @Override
    public String getString( String path ) {
        return ChatColor.translateAlternateColorCodes( '&', config.getString( path ) );
        
    }
    
    @Override
    public String getString( String path, String def ) {
        return ChatColor.translateAlternateColorCodes( '&', config.getString( path, def ) );
        
    }
    
    @Override
    public List<String> getStringList( String path ) {
        List<String> list = new ArrayList< String >();
        for( String str : config.getStringList( path ) )
            list.add( ChatColor.translateAlternateColorCodes( '&', str ) );

        return list;
        
    }

    @Override
    public String saveToString() {
        return config.saveToString();
    
    }


    @Override
    public void loadFromString( String contents ) 
            throws InvalidConfigurationException {
        config.loadFromString( contents );
    
    }

    @Override
    protected String buildHeader() {
        return null;
    
    }
    
    public Material getMaterial( String path ) {
        String str = config.getString( path );
        Material m = Material.matchMaterial( str );
        if( m == null )
            m = Material.valueOf( str );
        
        if( m == null ) 
            m = Material.getMaterial( str );
        
        return m;
        
    }
    
    public Sound getSound( String path ) {
    	try {
    		return Sound.valueOf( config.getString( path ) );
    	
    	} catch( Exception e ) {
    		return null;
    		
    	}
    }
    
    public void save() {
        try {
        	config.save( file );
        	
        } catch ( IOException e ) { e.printStackTrace(); }
        
    }
    
    public File file() { 
    	return file;
    	
    }
    
}