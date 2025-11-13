package tk.sherrao.bukkit.utils.config;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.configuration.file.YamlConfiguration;

public class SherConfigurationAlt extends YamlConfiguration {
    
	protected File file;
        
	public SherConfigurationAlt( File file ) {
		this.file = file;
		try {
			super.load( file );
		
		} catch( Exception e ) { e.printStackTrace(); }
			
		
	}
	
    public String getRawString( String path ) {
    	return super.getString( path );
    	
    }
    
    public String getRawString( String path, String def ) {
    	return super.getString( path, def );
    	
    }
    
    public List<String> getRawStringList( String path ) {
    	return super.getStringList( path );
    	
    }

    @Override
    public String getString( String path ) {
        return ChatColor.translateAlternateColorCodes( '&', super.getString( path ) );
        
    }
    
    @Override
    public String getString( String path, String def ) {
        return ChatColor.translateAlternateColorCodes( '&', super.getString( path, def ) );
        
    }
    
    @Override
    public List<String> getStringList( String path ) {
        List<String> list = new ArrayList< String >();
        for( String str : super.getStringList( path ) )
            list.add( ChatColor.translateAlternateColorCodes( '&', str ) );

        return list;
        
    }
    
    public short getShort( String path ) {
    	return (short) getInt( path );
    	
    }
    
    public short getShort( String path, short def ) {
    	return (short) getInt( path, def );
    	
    }
    
    public short getShort( String path, int def ) {
    	return (short) getInt( path, def );
    	
    }

    public Material getMaterial( String path ) {
        return Material.matchMaterial( super.getString( path ) );
        
    }
    
    public Sound getSound( String path ) {
    	try {
    		return Sound.valueOf( super.getString( path ) );
    	
    	} catch( Exception e ) { return null; }
    }
    
    public void save() {
    	if( file == null )
    		throw new IllegalAccessError( "Can't save configuration until the destination file has been specified! Use setFile( File )!" );
    		
    	try {
        	super.save( file );

        } catch ( IOException e ) { e.printStackTrace(); }
    }
    
    public File getFile() { 
    	return file;
    
    }
    
}