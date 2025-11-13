package tk.sherrao.bukkit.ctl;

import org.bukkit.Bukkit;
import org.bukkit.permissions.Permission;
import org.bukkit.permissions.PermissionDefault;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

import tk.sherrao.bukkit.ctl.data.DispenserChunkManager;
import tk.sherrao.bukkit.ctl.data.TNTChunkManager;
import tk.sherrao.bukkit.ctl.listeners.DispenserDestroyListener;
import tk.sherrao.bukkit.ctl.listeners.DispenserPlaceListener;
import tk.sherrao.bukkit.ctl.listeners.TNTDespawnListener;
import tk.sherrao.bukkit.ctl.listeners.TNTSpawnListener;
import tk.sherrao.bukkit.utils.plugin.SherPlugin;

public class ChunkTNTLimiter extends SherPlugin {
    
    protected Permission warnTnt, warnDisp;
    
    public ChunkTNTLimiter() {
        super();
    
    }
    
    private void genFile() throws IOException {
        File file = super.createFile( "placeholder.txt" );
        try( BufferedWriter w = new BufferedWriter( new FileWriter( file ) ) ) {
            w.write( "Placeholder file for messages" );
            w.newLine();
            w.write( "All messages can have placeholders that get replaced with information: " );
            w.newLine();
            w.newLine();

            w.write( " Placeholders for all messages:" );
            w.newLine();
            w.write( "\t '[x]' -> Displays the x-axis coordinate of the TNT/Dispenser involved" );
            w.newLine();
            w.write( "\t '[y]' -> Displays the x-axis coordinate of the TNT/Dispenser involved" );
            w.newLine();
            w.write( "\t '[z]' -> Displays the x-axis coordinate of the TNT/Dispenser involved" );
            w.newLine();
            w.write( "\t '[executor]' -> Displays the player involvd with a warnings (only for OP messages)" );
            w.newLine();
            w.newLine();
            
            w.write( " Placeholders for tnt-warning messages" );
            w.newLine();
            w.write( "\t '[tnt-amount]' -> Displays the amount of tnt in the involved chunk" );
            w.newLine();
            w.write( "\t '[tnt-max]' -> Displays the max amount of tnt allowed per chunk" );
            w.newLine();
            w.newLine();
            
            w.write( " Placeholders for dispenser-warning messages" );
            w.newLine();
            w.write( "\t '[tnt-amount]' -> Displays the amount of tnt in the involved chunk" );
            w.newLine();
            w.write( "\t '[tnt-max]' -> Displays the max amount of tnt allowed per chunk" );
            
        } 
        
    }
    
    @Override
    public void onLoad() {
        super.onLoad();
        
    }
    
    @Override
    public void onEnable() {
        super.onEnable();
        
        warnTnt = new Permission( "ctl.tnt.warn-op", "Allows warning messages from TnT limiter", PermissionDefault.OP );
        warnDisp = new Permission( "ctl.dispenser.warn-op", "Allows warning messages from TnT limiter", PermissionDefault.OP );
      
        Bukkit.getPluginManager().addPermission( warnTnt );
        Bukkit.getPluginManager().addPermission( warnDisp );

        new TNTChunkManager( this );
        new DispenserChunkManager( this );
        
        super.registerEventListener( new TNTSpawnListener( this ) );
        super.registerEventListener( new TNTDespawnListener( this ) );
        super.registerEventListener( new DispenserPlaceListener( this ) );
        super.registerEventListener( new DispenserDestroyListener( this ) );

        try { 
            genFile();
        
        } catch( IOException e ) { log.warning( "Couldn't generate 'placeholders.tnt', printing stacktrace...", e );} 
        
        super.complete();
        
    }
    
    @Override
    public void onDisable() {
        super.onDisable();
        
        Bukkit.getPluginManager().removePermission( warnTnt );
        Bukkit.getPluginManager().removePermission( warnDisp );
        
    }
    
}