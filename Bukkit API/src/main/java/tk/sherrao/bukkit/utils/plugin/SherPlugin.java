package tk.sherrao.bukkit.utils.plugin;

import static com.google.common.base.Strings.repeat;
import static java.lang.String.format;
import static org.bukkit.ChatColor.AQUA;
import static org.bukkit.ChatColor.DARK_RED;
import static org.bukkit.ChatColor.GOLD;
import static org.bukkit.ChatColor.GREEN;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.function.Consumer;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Sound;
import org.bukkit.Utility;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.permissions.Permission;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitTask;

import com.google.common.base.Strings;
import com.google.common.collect.Lists;

import tk.sherrao.bukkit.utils.command.CommandBundle;
import tk.sherrao.bukkit.utils.command.SherCommand;
import tk.sherrao.bukkit.utils.config.SherConfiguration;
import tk.sherrao.bukkit.utils.logging.ColoredLogger;
import tk.sherrao.bukkit.utils.logging.ColouredLogger;
import tk.sherrao.bukkit.utils.logging.LogLevel;
import tk.sherrao.utils.collections.CollectionUtils;

@SuppressWarnings( "all" ) 
public class SherPlugin extends JavaPlugin {
    
    public static final String API_VERSION = "1.5.2";
    
    protected ColoredLogger log;
    protected SherConfiguration config;
    
    protected HashMap<String, SherCommand> commands;
    protected HashMap<String, SherEventListener> eventListeners;
    protected HashMap<String, SherEnchantment> enchantments;
    
    protected boolean enabled, needConfig = true, verbose, logTitle = true;
    protected String name, version;
    private long start;
    
    public SherPlugin() { 
        
    }
    
    protected final void complete() {
        log.info( new StringBuilder( GREEN.getChar() ) 
                .append( name ) 
                .append( " fully loaded in " )
                .append( System.currentTimeMillis() - start )
                .append( "ms")
                .toString() );
        
    }
    
    @Override
    public void onLoad() {
    	final String version = System.getProperty( "java.version" );
    	if( !version.startsWith( "1.8" ) ) 
    		throw new RuntimeException( "Java 8 or higher is required to run this plugin! Please update from version: " + version );
    	
    	else {
    		super.onLoad();
    		this.start = System.currentTimeMillis();
    	}
    
    }
    
    @Override
    public void onEnable() { 
        super.onEnable();
        this.log = new ColoredLogger( this );
        if( needConfig ) {
            if ( !new File( super.getDataFolder(), "config.yml" ).exists() ) 
            log.info( GOLD + "Loading configuration file for first time use!" );
            super.saveDefaultConfig();
            super.reloadConfig();
            this.config = new SherConfiguration( this );
        
        }

        this.enabled = config.getBoolean( "enabled" );
        if( !enabled ) 
            super.setEnabled( false );
        
        this.verbose = config.getBoolean( "verbose" );
        if( !verbose )
            log.setLogLevel( LogLevel.WARNING );
            
        this.commands = new HashMap<String, SherCommand>();
        this.eventListeners = new HashMap<String, SherEventListener>();        
        this.enchantments = new HashMap<String, SherEnchantment>();
        
        this.name = super.getName();
        this.version = super.getDescription().getVersion();
        
        if( logTitle )
            logTitle();
        	
        try {
        	Field f = Enchantment.class.getDeclaredField( "acceptingNew" );
        	f.setAccessible( true );
        	f.set( null, true );
        	
        } catch( Exception e ) {
        	e.printStackTrace();
        			
        }
        	
    }
    
    @Override
    public void onDisable() {
        super.onDisable();
        
        log.info( "Clearing all memory related to this Plugin (via java.lang.reflect)" );
        try {
            for( Field field : this.getClass().getDeclaredFields() ) {
                field.setAccessible( true );
                Class<?> clazz = field.getType();
                if( Modifier.isFinal( field.getModifiers() )) 
                    continue;    
                
                else if( clazz.isAssignableFrom( String.class ) ) 
                    field.set( this, null );
                    
                else if( clazz.isAssignableFrom( Character.TYPE ) ) 
                    field.set( this, '\u0000' );
                    
                else if( clazz.isAssignableFrom( Boolean.TYPE ) ) 
                    field.set( this, false );
                    
                else if( clazz.isAssignableFrom( Short.TYPE ) ) 
                    field.set( this, (short) 0 );
                   
                else if( clazz.isAssignableFrom( Byte.TYPE ) ) 
                    field.set( this, (byte) 0 );
                    
                else if( clazz.isPrimitive() ) 
                    field.set( this, 0 );   
                    
                else 
                    field.set( this, null );
                    
            }
            
        } catch( IllegalAccessException e ) { e.printStackTrace(); } 
        
    }
    
    @Override
    public final boolean onCommand( CommandSender sender, Command command, String alias, String[] args ) {
        return true;
    
    }
    
    @Override
    public final List<String> onTabComplete( CommandSender sender, Command command, String alias, String[] args) {
        return CommandBundle.EMPTY_LIST;
        
    }
    
    @Utility
    @Deprecated
    public final void reload() {
        onDisable();
        onLoad();
        onEnable();
        
    }
    
    @Utility
    @Deprecated
    public final void injectPermission( String node ) {
        this.injectPermission( node, null );
        
    }
    
    @Utility
    @Deprecated
    public final void injectPermission( String node, String description ) {
        this.injectPermission( node, description, DefaultPermissionAccess.NOBODY );
        
    }
    
    @Utility
    @Deprecated
    public final void injectPermission( String node, String description, DefaultPermissionAccess access ) {
        this.injectPermission( node, description, access, Lists.newArrayList() );
        
    }
    
    @Utility
    @Deprecated
    public final void injectPermission( String node, String description, DefaultPermissionAccess access, 
            String... children ) {
        this.injectPermission( node, description, access, Arrays.asList( children ) );
        
    }
    
    @Utility
    @Deprecated
    public final void injectPermission( String node, String description, DefaultPermissionAccess access, 
            List<String> children  ) {
        if( node == null )
            log.severe( "Tried to inject permission node, returned null... Printing Stacktrace...", new IllegalArgumentException( "Permission node can't be null for injecting permissions" ) );
        
        List<String> keys = new ArrayList<String>();
        for( String str : children )
            keys.add( node.replace( "*", "" ) + str );
        
        List<Boolean> values = new ArrayList<Boolean>();
        for( int i = 0; i < children.size(); i++ )
            values.add( true );
        
        Permission perm;
        if( keys.isEmpty() || values.isEmpty() || keys == null || values == null )
            perm = new Permission( node, description, access.toPermissionDefault() );

        else
            perm = new Permission( node, description, access.toPermissionDefault(), CollectionUtils.newMap( keys, values ) );
                
        Bukkit.getPluginManager().addPermission( perm );
        log.info( new StringBuilder( "Injected Permission: ")
                .append( node )
                .append( " (" )
                .append( description )
                .append( ")" )
                .toString() );
        
    }
    
    @Utility
    public final File createFolder( String foldername ) {
    	return createFolder( new File( super.getDataFolder(), foldername ) );
    	
    }
    
    @Utility
    public final File createFolder( File folder ) {
        if( !folder.exists() ) {
            log.info( ChatColor.GOLD + "Trying to create folder (" + name + "/" + folder + ") for firstime use" );
            folder.mkdirs();
            log.info( ChatColor.GREEN + name + "/" + folder + " created successfully!" );
            
        } 
        
        log.info( "Folder loaded: " + folder );
        return folder;
    	
    }
    
    @Utility
    public final File createFile( String filename ) {
        File file = new File( super.getDataFolder(), filename );
        if( !file.exists() ) {
            try {
                log.info( ChatColor.GOLD + "Trying to create file (" + name + "/" + filename + ") for firstime use" );
                file.createNewFile();
                log.info( ChatColor.GREEN + name + "/" + filename + " created successfully!" );
                
            } catch ( IOException e ) {
                log.severe( "The file" + name + "/" + filename + "could not be created, printing stacktrace...", e );
                
            }
            
        } else
        	log.info( "File '" + filename + "' already exists! " );
            
        log.info( "File loaded: " + filename );
        return file;
        
    }
    
    @Utility
    public final File createFile( File parent, String filename ) {
    	File folder = createFolder( parent.getName() );
    	File file = new File( folder, filename );
    	if( !file.exists() ) {
            try {
                log.info( ChatColor.GOLD + "Trying to create file (" + name + "/" + filename + ") for firstime use" );
                file.createNewFile();
                log.info( ChatColor.GREEN + name + "/" + filename + " created successfully!" );
                
            } catch ( IOException e ) {
                log.severe( "The file" + name + "/" + filename + "could not be created, printing stacktrace...", e );
                
            }
            
        } 
    	
        log.info( "File loaded: " + parent + "/" + filename );
    	return file;
    	
    }
    
    @Utility
    public void createPlaceholderFile( Consumer< List<String> > writeToFile ) 
            throws IOException {
        File file = createFile( "placeholders.txt" );
        if( file.exists() )
            return;
        
        List<String> list = new ArrayList<>();
        writeToFile.accept( list );
        
        try ( BufferedWriter out = new BufferedWriter( new FileWriter( file ) ) ) {
            for( String str : list )
                out.append( str );
        
        }
    }
    
    @Utility
    public final void registerEnchantment( SherEnchantment enchantment ) {
		try {
			Field byIdField = Enchantment.class.getDeclaredField( "byId" );
			Field byNameField = Enchantment.class.getDeclaredField( "byName" );
			byIdField.setAccessible( true );
			byNameField.setAccessible( true );
			 
			@SuppressWarnings( "unchecked" )
			HashMap<Integer, Enchantment> byId = (HashMap<Integer, Enchantment>) byIdField.get( null );
			@SuppressWarnings( "unchecked" )
			HashMap<String, Enchantment> byName = (HashMap<String, Enchantment>) byNameField.get( null );
			 
			if( byId.containsKey( enchantment.getId() ) )
				byId.remove( enchantment.getId() );
			 
			if(	byName.containsKey( enchantment.getName() ) )
				byName.remove( enchantment.getName() );
			
		} catch( Exception e ) {}
    	
    	try {
    		Enchantment.registerEnchantment( enchantment.enchant );
    		registerEventListener( "EnchantmentListener-" + enchantment.getClass().getSimpleName(), enchantment, true );
    		enchantments.put( enchantment.getName(), enchantment );
    		log.info( "Successfully registered Enchantment: " + enchantment.getName() + " with ID: " + enchantment.getId() );
    		
    	} catch( IllegalArgumentException e ) {
    		log.warning( "ID: " + enchantment.getId() + " for Enchantment: " + enchantment.getName() + " is already taken... Skipping Enchantment registeration" , e );
    		
    	}
    }
    
    @Utility
    public final void registerCommand( String name, SherCommand command ) {
        super.getCommand( name ).setExecutor( command );
        super.getCommand( name ).setTabCompleter( command );
        commands.put( name, command );
        log.info( "Registered command " + name + " with the executor and tab-completer" );
        
    }

    @Utility
    public final void registerEventListener( SherEventListener listener ) {
        registerEventListener( listener.getClass().getSimpleName(), listener );
        
    }
    
    @Utility
    public final void registerEventListener( String name, SherEventListener listener ) {
        registerEventListener( name, listener, false );
    	
    } 
    
    @Utility
    public final void registerEventListener( String name, SherEventListener listener, boolean silent ) {
        super.getServer().getPluginManager().registerEvents( listener, this );        
        eventListeners.put( name, listener );
        if( !silent )
        	log.info( "Registered " + name + " with the Bukkit Plugin Manager" );
    	
        else
        	return;
        
    }
    
    @Utility
    public final BukkitTask registerRepeatingTask( SherTask task, long secStartDelay, long secLoopDelay ) {
        log.info( "Repeating repeating-task scheduled with TaskID: " + task.getTaskId() );
    	return task.runTaskTimer( this, secStartDelay * 20, secLoopDelay * 20 );

    }
    
    @Utility
    public final BukkitTask registerAsyncRepeatingTask( SherTask task, long secStartDelay, long secLoopDelay ) {
        log.info( "Repeating asynchronous repeating-task scheduled with TaskID: " + task.getTaskId() );
    	return task.runTaskTimerAsynchronously( this, secStartDelay * 20, secLoopDelay * 20 );

    }
    
    @Utility
    public final BukkitTask registerFutureTask( SherTask task, long secStartDelay ) {
        log.info( "Repeating future-task scheduled with TaskID: " + task.getTaskId() );
        return task.runTaskLater( this, secStartDelay * 20 );
        
    }
    
    @Utility
    public final BukkitTask registerAsyncFutureTask( SherTask task, long secStartDelay ) {
        log.info( "Repeating asynchronous future-task scheduled with TaskID: " + task.getTaskId() );
    	return task.runTaskLaterAsynchronously( this, secStartDelay * 20 );

    }
    
    @Utility
    public final void playSound( Player player, Sound sound ) {
        playSound( player, sound, 1F );
        
    } 

    @Utility
    public final void playSound( Player player, Sound sound, float volume ) {
        playSound( player, sound, volume, 1F );
        
    }
    
    @Utility
    public final void playSound( Player player, Sound sound, float volume, float pitch ) {
    	if( sound == null )
    		return;
    		
    	else
    		player.playSound( player.getLocation(), sound, volume, pitch );
        
    }
    
    @SuppressWarnings( "all" )
    protected final void logTitle2() {
        String title = Strings.repeat( "", 1 );
        String header = Strings.repeat( "", 1 );
        StringBuilder sb = new StringBuilder( "#  " );
        
        log.special( sb.toString() );
        
    }
        
    private final void logTitle() {
        String info = format( "#      %s - Version %s      #", name, version ), 
                header = format( "%s%s", DARK_RED, repeat( "#", info.length() ) ),
                blank = format( "%s#%s#", DARK_RED, repeat( " ", info.length() - 2 ) ),
                
                disabled = DARK_RED + "Plugin has been disabled through the config file, no features for this plugin will work", 
                devSher = AQUA + "Developed by SherRao",
                api = AQUA + "Implementing SherBukkitAPI " + API_VERSION,
                system = format( "%sRunning on %s%s %s", AQUA, ChatColor.RED, 
                    super.getServer().getName(), super.getServer().getBukkitVersion() );
        
        info = format( "%s#      %s%s - Version %s      %s#", DARK_RED, AQUA, name, version, DARK_RED );
        log.special( "" );
        log.special( header );
        log.special( blank );
        log.special( info );
        log.special( blank );
        log.special( header );
        log.special( "" );
        log.special( devSher );
        log.special( api );
        if( !enabled ) 
            log.info( disabled );
        log.special( system );
        log.special( "" );
        
    }

    /** @Deprecated Use variable */
    @Deprecated
    protected final void needConfig( boolean needConfig ) { this.needConfig = needConfig; }

    public final ColoredLogger getColoredLogger() { return log; }
    
    public final ColouredLogger getColouredLogger() { return (ColouredLogger) log; }
    
    public final SherConfiguration getCustomConfig() { return config; }
    
    public final SherCommand asCommand( String name ) { return commands.get( name ); }
    
    public final SherEventListener asEventListener( String name ) { return eventListeners.get( name ); }

    public final SherEnchantment asEnchantment( String name ) { return enchantments.get( name ); }
    
    public final HashMap<String, SherCommand> getRegisteredCommands() { return commands; }
    
    public final HashMap<String, SherEventListener> getRegisteredEventListeners() { return eventListeners; }
    
    public final HashMap<String, SherEnchantment> getRegisteredEnchantments() { return enchantments; }

}