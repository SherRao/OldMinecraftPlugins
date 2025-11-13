package tk.sherrao.bukkit.siege;

import java.io.File;
import java.io.IOException;

import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;

import com.sk89q.worldedit.CuboidClipboard;
import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.EmptyClipboardException;
import com.sk89q.worldedit.LocalPlayer;
import com.sk89q.worldedit.LocalSession;
import com.sk89q.worldedit.MaxChangedBlocksException;
import com.sk89q.worldedit.Vector;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldedit.bukkit.BukkitUtil;
import com.sk89q.worldedit.bukkit.BukkitWorld;
import com.sk89q.worldedit.bukkit.WorldEditPlugin;
import com.sk89q.worldedit.data.DataException;
import com.sk89q.worldedit.schematic.SchematicFormat;
import com.sk89q.worldedit.session.ClipboardHolder;

import tk.sherrao.bukkit.utils.plugin.SherPluginFeature;

@SuppressWarnings( "deprecation" )
public class SchematicManipulator extends SherPluginFeature {

	protected WorldEditPlugin wePl;
	protected WorldEdit we;
	
	public SchematicManipulator( Siege pl ) {
		super( pl );
		
		this.wePl = pl.getWorldEditPlugin();
		this.we = pl.getWorldEdit();
        File dir = new File( pl.getDataFolder(), "/schematics/" );
        if( !dir.exists() )
            dir.mkdirs();
		
	}

	public boolean save( Player player, String schematicName ) {
        try {
        	File schematic = new File( pl.getDataFolder(), "/schematics/" + schematicName );

            LocalPlayer localPlayer = wePl.wrapPlayer( player );
            LocalSession localSession = we.getSession( localPlayer );
            ClipboardHolder selection = localSession.getClipboard();
            EditSession editSession = localSession.createEditSession( localPlayer );

            Vector min = selection.getClipboard().getMinimumPoint();
            Vector max = selection.getClipboard().getMaximumPoint();

            editSession.enableQueue();
            CuboidClipboard clipboard = new CuboidClipboard( max.subtract( min ).add( new Vector( 1, 1, 1 ) ), min );
            clipboard.copy( editSession );
            SchematicFormat.MCEDIT.save( clipboard, schematic );
            editSession.flushQueue();
            return true;
            
        } catch ( IOException | DataException | EmptyClipboardException e ) { return false; }

	}

	
	public void paste( String schematicName, Location pasteLoc ) {
        try {
            File schematic = new File( pl.getDataFolder(), "/schematics/" + schematicName );

            EditSession editSession = new EditSession( new BukkitWorld( pasteLoc.getWorld() ), 999999999 );
            editSession.enableQueue();

            SchematicFormat schematicFormat = SchematicFormat.getFormat( schematic );
            CuboidClipboard clipboard = schematicFormat.load( schematic ); /***/

            clipboard.paste( editSession, BukkitUtil.toVector( pasteLoc ), true );
            editSession.flushQueue();
            
        } catch ( DataException | IOException | MaxChangedBlocksException e ) { e.printStackTrace(); }
    }
	

	public void destroy( String schematicName, Location destroyLoc ) {
		try {
			File schematic = new File( pl.getDataFolder(), "/schematics/" + schematicName );

			EditSession editSession = new EditSession( new BukkitWorld( destroyLoc.getWorld() ), 999999999 );
			editSession.enableQueue();

			SchematicFormat schematicFormat = SchematicFormat.getFormat( schematic );
			CuboidClipboard clipboard = schematicFormat.load( schematic );

			for( int x = 0; x < clipboard.getWidth(); x++ ) {
				for( int y = 0; y < clipboard.getHeight(); y++ ) {
					for( int z = 0; z < clipboard.getLength(); z++ ) {
						Block block = destroyLoc.getWorld().getBlockAt( destroyLoc.add( x, y, z ) );
						block.setType( Material.AIR );

					}
				}
			}

			editSession.flushQueue();
			
		} catch ( DataException | IOException e ) { e.printStackTrace(); }
	}
	
}