package tk.sherrao.bukkit.utils.command;

import java.util.Collections;
import java.util.List;

import org.bukkit.Sound;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.permissions.Permission;

/**
 * A Class that encompasses a {@link CommandSender}, {@link Command}, <code>Alias</code>, and <code>Arguements</code>
 * 
 * @author SherR
 * 
 */
public class CommandBundle {
    
    /** An empty list to return on a tab-completion */
    public static final List<String> EMPTY_LIST = Collections.emptyList();
    
    /** The executor of this command */
    public CommandSender sender;
    
    /** The command that was executed */
    public Command command;
    
    /** The alias that was used for this command */
    public String alias;
    
    /** The arguments that were used in this command, may be empty */
    public String[] args;
    
    /**
     * A CommandBundle encompasses a {@link CommandSender}, {@link Command}, <code>Alias</code>, and <code>Arguements</code>
     * 
     * @param sender The executor of this command
     * @param command The command that was executed
     * @param alias The alias that was used for this command
     * @param args The arguments that were used in this command, may be empty
     * 
     * @author SherR
     * 
     */
    public CommandBundle( CommandSender sender, Command command, String alias, String[] args ) {
        this.sender = sender;
        this.command = command;
        this.alias = alias;
        this.args = args;
    
    }
    
    /**
     * Sends a message to the {@link CommandSender}
     * 
     * @param message The message to send to the {@link CommandSender}
     * 
     * @author SherR
     * 
     */
    public void message( String message ) {
        sender.sendMessage( message );
        
    } 

    /**
     * Sends messages to the {@link CommandSender}
     * 
     * @param messages The messages to send to the {@link CommandSender}
     * 
     * @author SherR
     * 
     */
    public void message( String[] messages ) {
        sender.sendMessage( messages );
        
    }
    
    /**
     * Plays a sound to the {@link CommandSender} if applicable 
     * 
     * @param sound The sound to play to the {@link CommandSender}
     * 
     * @author SherR
     * 
     */
    public void sound( Sound sound ) {
        sound( sound, 1F );
        
    }
    
    /**
     * Plays a sound to the {@link CommandSender} if applicable 
     * 
     * @param sound The sound to play to the {@link CommandSender}
     * @param volume The volume to play the sound at (0F - 1F)
     * 
     * @author SherR
     * 
     */
    public void sound( Sound sound, float volume ) {
        sound( sound, volume, 1F );
        
    }
    
    /**
     * Plays a sound to the {@link CommandSender} if applicable 
     * 
     * @param sound The sound to play to the {@link CommandSender}
     * @param volume The volume to play the sound at (0F - 1F)
     * @param pitch The pitch to level the sound at (0F - 1F)
     * 
     * @author SherR
     * 
     */
    public void sound( Sound sound, float volume, float pitch ) {
        if( isPlayer() )
            ((Player) sender).playSound( ((Player) sender).getLocation(), sound, volume, pitch );
            
    }
    
    /**
     * Sends a message to the {@link CommandSender} alongside playing a sound if applicable 
     * 
     * @param message The message to send to the {@link CommandSender}
     * @param sound The sound to play to the {@link CommandSender}
     * 
     * @author SherR
     * 
     */
    public void messageSound( String message, Sound sound ) {
        messageSound( message, sound, 1F );
        
    }
    
    /**
     * Sends a message to the {@link CommandSender} alongside playing a sound if applicable 
     * 
     * @param message The message to send to the {@link CommandSender}
     * @param sound The sound to play to the {@link CommandSender}
     * @param volume The volume to play the sound at (0F - 1F)
     * 
     * @author SherR
     * 
     */
    public void messageSound( String message, Sound sound, float volume ) {
        messageSound( message, sound, volume, 1F );
        
    }

    /**
     * Sends a message to the {@link CommandSender} alongside playing a sound if applicable 
     * 
     * @param message The message to send to the {@link CommandSender}
     * @param sound The sound to play to the {@link CommandSender}
     * @param volume The volume to play the sound at (0F - 1F)
     * @param pitch The pitch to level the sound at (0F - 1F)
     * 
     * @author SherR
     * 
     */
    public void messageSound( String message, Sound sound, float volume, float pitch ) {
        message( message );
        sound( sound, volume, pitch );
        
    }
    
    /**
     * Checks to see if the {@link CommandSender} is a {@link Player}
     * 
     * @return Whether or not the {@link CommandSender} is a player
     * 
     * @author SherR
     * 
     */
    public boolean isPlayer() {
        return sender instanceof Player;
        
    }
    
    /**
     * Checks to see if the {@link CommandSender} has the specified {@link Permission}
     * 
     * @return Whether or not the {@link CommandSender} has the specified {@link Permission}
     * 
     * @author SherR
     * 
     */
    public boolean hasPermission( String perm ) {
        return sender.hasPermission( perm );
        
    }
    
    /**
     * Checks to see if the {@link CommandSender} is an Operator (OP)
     * 
     * @return Whether or not the {@link CommandSender} is an Operator (OP) 
     * 
     * @author SherR
     * 
     */
    public boolean isOp() {
    	return sender.isOp();
    	
    }

    /**
     * Checks to see if the {@link CommandSender} has the specified {@link Permission} or is an Operator (OP) 
     * 
     * @return Whether or not the {@link CommandSender} has the specified {@link Permission} or is an Operator (OP) 
     * 
     * @author SherR
     * 
     */
    public boolean hasOpPermission( String perm ) {
    	return hasPermission( perm ) || isOp();
    	
    }
    
    /**
     * Checks to see if the command is equal to the specified command (Not CaSe SeNsItIvE)
     * 
     * @return Whether or not the command is equal to the specified command
     * 
     * @author SherR
     * 
     */
    public boolean commandEqualTo( String command ) {
        return this.command.getName().equalsIgnoreCase( command );
     
    }
    
    /**
     * Checks to see if the command and it's case is equal to the specified command (Not CaSe SeNsItIvE)
     * 
     * @return Whether or not the command is equal to the specified command
     * 
     * @author SherR
     * 
     */
    public boolean commandCaseEqualTo( String command ) {
        return this.command.getName().equals( command );
     
    }
    
    /**
     * Checks to see if the command-alias is equal to the specified command-alias (Not CaSe SeNsItIvE)
     * 
     * @return Whether or not the command-alias is equal to the specified command-alias
     * 
     * @author SherR
     * 
     */
    public boolean aliasEqualTo( String alias ) {
        return this.alias.equalsIgnoreCase( alias );
        
    }
    
    /**
     * Checks to see if the command-alias and it's case is equal to the specified command-alias (Not CaSe SeNsItIvE)
     * 
     * @return Whether or not the command-alias is equal to the specified command-alias
     * 
     * @author SherR
     * 
     */
    public boolean aliasCaseEqualTo( String alias ) {
        return this.alias.equalsIgnoreCase( alias );
        
    }
    
    /**
     * Checks to see if the command has any arguments
     * 
     * @return Whether or not the command has any arguments
     * 
     * @author SherR
     * 
     */
    public boolean hasArgs() {
        return args.length > 0;
        
    }
    
    /**
     * Checks to see whether or not the amount of arguments used is equal to the length specified
     * 
     * @return Whether or not the amount of arguments used is equal to the length specified
     * 
     * @author SherR
     *
     */
    public boolean argsEqualTo( int length ) {
        return args.length == length;
        
    }
    
    /**
     * Checks to see whether or not the amount of arguments used is more than the length specified
     * 
     * @return Whether or not the amount of arguments used is more than the length specified
     * 
     * @author SherR
     *
     */
    public boolean argsMoreThan( int moreThan ) {
        return args.length > moreThan;
        
    }
    
    /**
     * Checks to see whether or not the amount of arguments used is less than the length specified
     * 
     * @return Whether or not the amount of arguments used is less than the length specified
     * 
     * @author SherR
     *
     */
    public boolean argsLessThan( int lessThan ) {
        return args.length < lessThan;
        
    }
    
    /**
     * Fetches the argument at the specified index
     * 
     * @return The argument used at the specified 
     * @throws IllegalArgumentException If the index specified is less than 0 or more than the length of arguments
     * 
     * @author SherR
     * 
     */
    public String argAt( int at ) {
        if( at > args.length )
            throw new IllegalArgumentException( "The index of " + at + " is larger than the argument array!" );
        
        if( at < 0 )
            throw new IllegalArgumentException( "The index cannot be negated!" );
        
        return args[at];
        
    }

    /**
     * 
     * @deprecated Naming
     * @see #message(String)
     * 
     * @author SherR
     * 
     */
    @Deprecated
    public void sendMessage( String msg ) { 
        message( msg );
        
    }
    
    /**
     * 
     * @deprecated Naming
     * @see #sound(Sound)
     * 
     * @author SherR
     * 
     */
    @Deprecated
    public void playSound( Sound sound ) { 
        sound( sound );
        
    }
   
    /**
     * 
     * @deprecated Naming
     * @see #sound(Sound, float)
     * 
     * @author SherR
     * 
     */
    @Deprecated
    public void playSound( Sound sound, float volume ) { 
        sound( sound, volume );
        
    }
    
    /**
     * 
     * @deprecated Naming
     * @see #sound(Sound, float, float)
     * 
     * @author SherR
     * 
     */
    @Deprecated
    public void playSound( Sound sound, float volume, float pitch ) {
        sound( sound, volume, pitch );
        
    }
    
    /**
     * 
     * @deprecated Naming
     * @see #isPlayer()
     * 
     * @author SherR
     * 
     */
    @Deprecated
    public boolean isSenderPlayer() {
        return isPlayer();
        
    }
    
    /**
     * 
     * @deprecated Naming
     * @see #commandEqualTo(String)
     * 
     * @author SherR
     * 
     */
    @Deprecated
    public boolean isCommand( String command ) {
        return commandEqualTo( command );
        
    }
    
    /**
     * 
     * @deprecated Naming
     * @see #aliasEqualTo(String)
     * 
     * @author SherR
     * 
     */
    @Deprecated
    public boolean isAlias( String alias ) {
        return aliasEqualTo( alias );
        
    }
    
    /**
     * 
     * @deprecated Naming
     * @see #argsEqualTo(int)
     * 
     * @author SherR
     * 
     */
    @Deprecated
    public boolean isArgsLength( int length ) {
        return argsEqualTo( length );
        
    }
    
    /**
     * 
     * @deprecated Naming
     * @see #argsMoreThan(int)
     * 
     * @author SherR
     * 
     */
    @Deprecated
    public boolean isArgsMoreThan( int moreThan ) {
        return argsMoreThan( moreThan );
        
    }
    
    /**
     * 
     * @deprecated Naming
     * @see #argsLessThan(int)
     * 
     * @author SherR
     * 
     */
    @Deprecated
    public boolean isArgsLessThan( int lessThan ) {
        return argsLessThan( lessThan );
        
    }
    
    /**
     * 
     * @deprecated Public Variable 
     * @see #sender
     * 
     * @author SherR
     * 
     */
    @Deprecated
    public CommandSender sender() { return sender; }
    
    /**
     * 
     * @deprecated Unsafe  
     * @see #sender
     * 
     * @author SherR
     * 
     */
    @Deprecated
    public Player player() { return (Player) sender; }
    
    /**
     * 
     * @deprecated Public Variable 
     * @see #command
     * 
     * @author SherR
     * 
     */
    @Deprecated
    public Command command() { return command; }
    
    /**
     * 
     * @deprecated Public Variable 
     * @see #alias
     * 
     * @author SherR
     * 
     */
    @Deprecated
    public String alias() { return alias; }
    
    /**
     * 
     * @deprecated Public Variable 
     * @see #args
     * 
     * @author SherR
     * 
     */
    @Deprecated
    public String[] args() { return args; }
    
}