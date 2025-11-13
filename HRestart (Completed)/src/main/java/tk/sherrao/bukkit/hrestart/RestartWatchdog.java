package tk.sherrao.bukkit.hrestart;

import com.mojang.authlib.minecraft.MinecraftProfileTexture;
import com.mojang.authlib.minecraft.MinecraftProfileTexture.Type;

import org.bukkit.Bukkit;

import java.io.IOException;
import java.lang.management.ManagementFactory;
import java.util.ArrayList;
import java.util.List;

@SuppressWarnings( "unused" )
@Deprecated
public class RestartWatchdog implements Runnable {
    
    private RestartWatchdog() {

        
    }
    
    public static void execute() {
        Bukkit.spigot().restart();
        //Runtime.getRuntime().addShutdownHook( new Thread( new RestartWatchdog(), "Shutdown Watchdog" ) );
    }
    
    @Override
    public void run() {
        ProcessBuilder pb = new ProcessBuilder();
        String jarFile = Bukkit.class.getResource( "" ).getFile();
        List<String> args = ManagementFactory.getRuntimeMXBean().getInputArguments();                        
        List<String> exec = new ArrayList<String>();

        if( !jarFile.contains( ".jar" ) )
            jarFile.concat( ".jar" );
        exec.add( "screen" );
        exec.add( "-S" );
        exec.add( "MinecraftServer" );
        
        exec.add( "java" );
        exec.addAll( args );
        exec.add( "-jar" );
        exec.add( jarFile );
        
        try {
            pb.command( exec );
            pb.start();
        
        } catch( IOException e ) { e.printStackTrace(); }
        
    }
}