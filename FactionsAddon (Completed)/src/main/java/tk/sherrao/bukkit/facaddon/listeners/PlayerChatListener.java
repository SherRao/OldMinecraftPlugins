package tk.sherrao.bukkit.facaddon.listeners;

import com.massivecraft.factions.Rel;
import com.massivecraft.factions.entity.Faction;
import com.massivecraft.factions.entity.FactionColl;
import com.massivecraft.factions.entity.MPlayer;
import com.massivecraft.massivecore.money.Money;

import org.bukkit.Bukkit;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftPlayer;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.player.AsyncPlayerChatEvent;

import java.util.List;
import java.util.StringJoiner;

import tk.sherrao.bukkit.facaddon.FactionsAddon;
import tk.sherrao.bukkit.utils.JsonBuilder;
import tk.sherrao.bukkit.utils.JsonBuilder.HoverAction;
import tk.sherrao.bukkit.utils.plugin.SherEventListener;
import tk.sherrao.bukkit.utils.plugin.SherPlugin;
import tk.sherrao.utils.strings.StringMultiJoiner;

@Deprecated
public class PlayerChatListener extends SherEventListener {
    
    protected FactionsAddon fpl;
    protected String format;
    protected List<String> truceHover, allyHover, neutralHover, enemyHover, facHover;
    
    public PlayerChatListener( SherPlugin pl ) {
        super( pl );
        this.fpl = (FactionsAddon) pl;
        this.format = config.getString( "chat.chat-format" );
        
        this.truceHover = config.getStringList( "chat.tooltips.truce" );
        this.allyHover = config.getStringList( "chat.tooltips.ally" );
        this.neutralHover = config.getStringList( "chat.tooltips.neutral" );
        this.enemyHover = config.getStringList( "chat.tooltips.enemy" );
        this.facHover = config.getStringList( "chat.tooltips.faction" );

    }
    
    @EventHandler( priority = EventPriority.HIGHEST )
    public void onPlayerChat( AsyncPlayerChatEvent event ) {
        Player player = event.getPlayer();
        MPlayer mplayer = MPlayer.get( player );
        String message = parseChat( player, mplayer, event.getMessage() );
        
        JsonBuilder truceMsg = buildJson( Rel.TRUCE, player, mplayer, message );
        JsonBuilder allyMsg = buildJson( Rel.ALLY, player, mplayer, message );
        JsonBuilder neutralMsg = buildJson( Rel.NEUTRAL, player, mplayer, message );
        JsonBuilder enemyMsg = buildJson( Rel.ENEMY, player, mplayer, message );
        JsonBuilder facMsg = buildJson( Rel.MEMBER, player, mplayer, message );
        
        event.setCancelled( true );
        for( Player p : Bukkit.getOnlinePlayers() ) {
            MPlayer mp = MPlayer.get( p );
            switch( mplayer.getRelationTo( mp ) ) {
                case TRUCE:
                    truceMsg.toPlayer( p );
                    break;
                
                case ALLY:
                    allyMsg.toPlayer( p );
                    break;
                
                case NEUTRAL:
                    neutralMsg.toPlayer( p );
                    break;
                    
                case ENEMY:
                    enemyMsg.toPlayer( p );
                    break;
                    
                default:
                    facMsg.toPlayer( p );
                    break;
                    
            }
        }
    }
    
    private JsonBuilder buildJson( Rel rel, Player player, MPlayer mplayer, String message ) {
        switch( rel ) {
            case TRUCE:
                StringJoiner truceJoiner = new StringJoiner( "\n" );
                for( String str : truceHover )
                    truceJoiner.add( this.parseHover( player, mplayer, str ) );
                    
                JsonBuilder jb = new JsonBuilder();
                for( String str : message.split( "\\s" ) ) {
                    jb.parse( str + " " );
                    if( str.contains( player.getDisplayName() ) )
                        jb.hoverEvent( HoverAction.SHOW_TEXT, truceJoiner.toString() );
                    
                }
                
                return jb;
                
            case ALLY:
                StringJoiner allyJoiner = new StringJoiner( "\n" );
                for( String str : allyHover )
                    allyJoiner.add( this.parseHover( player, mplayer, str ) );
                    
                JsonBuilder jb1 = new JsonBuilder();
                for( String str : message.split( "\\s" ) ) {
                    jb1.parse( str + " " );
                    if( str.contains( player.getDisplayName() ) )
                        jb1.hoverEvent( HoverAction.SHOW_TEXT, allyJoiner.toString() );
                    
                }
                
                return jb1;
                
            case NEUTRAL:
                StringJoiner neutralJoiner = new StringJoiner( "\n" );
                for( String str : neutralHover )
                    neutralJoiner.add( this.parseHover( player, mplayer, str ) );
                    
                JsonBuilder jb2 = new JsonBuilder();
                for( String str : message.split( "\\s" ) ) {
                    jb2.parse( str + " " );
                    if( str.contains( player.getDisplayName() ) )
                        jb2.hoverEvent( HoverAction.SHOW_TEXT, neutralJoiner.toString() );
                    
                }
                
                return jb2;
                
            case ENEMY:
                StringJoiner enemyJoiner = new StringJoiner( "\n" );
                for( String str : enemyHover )
                    enemyJoiner.add( this.parseHover( player, mplayer, str ) );
                    
                JsonBuilder jb3 = new JsonBuilder();
                for( String str : message.split( "\\s" ) ) {
                    jb3.parse( str + " " );
                    if( str.contains( player.getDisplayName() ) )
                        jb3.hoverEvent( HoverAction.SHOW_TEXT, enemyJoiner.toString() );
                    
                }
                
                return jb3;
                
            default:
                StringJoiner facJoiner = new StringJoiner( "\n" );
                for( String str : facHover )
                    facJoiner.add( this.parseHover( player, mplayer, str ) );
                    
                JsonBuilder jb4 = new JsonBuilder();
                for( String str : message.split( "\\s" ) ) {
                    jb4.parse( str + " " );
                    if( str.contains( player.getDisplayName() ) )
                        jb4.hoverEvent( HoverAction.SHOW_TEXT, facJoiner.toString() );
                    
                }
                
                return jb4;           
        }
    }
    
    private String parseChat( Player player, MPlayer fac, String msg ) {
        return this.parseHover( player, fac, format )
                .replace( "[message]", msg );
        
    }
    
    private String parseHover( Player player, MPlayer fac, String str ) {
        Faction faction = fac.getFaction() != null ? fac.getFaction() : fac != null ? fac.getFaction() : FactionColl.get().getNone();
        if( str.contains( "[faction-players]" ) ) {
            StringMultiJoiner sj = new StringMultiJoiner( ", " );
            for( MPlayer mp : faction.getMPlayers() )
                sj.add( mp.getName() );
            str.replace( "[faction-players]", sj.toString() );
            
        }
        
        if( str.contains( "[faction-players-online]" ) ) {
            StringMultiJoiner sj = new StringMultiJoiner( ", " );
            for( MPlayer mp : faction.getMPlayers() ) 
                if( mp.isOnline() )
                    sj.add( mp.getName() );
            str.replace( "[faction-players-online]", sj.toString() );
            
        }
        
        if( str.contains( "[faction-players-offline]" ) ) {
            StringMultiJoiner sj = new StringMultiJoiner( ", " );
            for( MPlayer mp : faction.getMPlayers() )
                if( !mp.isOnline() )
                    sj.add( mp.getName() );
            str.replace( "[faction-players-offline]", sj.toString() );

        }
        
        if( str.contains( "[faction-position]" ) ) {
            if( faction == FactionColl.get().getNone() ) 
                str.replace( "[faction-position]", "" );
            
            else
                str.replace( "[faction-position]", fac.getRole().getPrefix() );
            
        }
        
        return str.replace( "[displayname]", player.getDisplayName() )
                .replace( "[ping]", Integer.toString( ((CraftPlayer) player).getHandle().ping ) )
                .replace( "[health]", Double.toString( player.getHealth() ) )
                .replace( "[balance]", Double.toString( fpl.getEconomy().getBalanceOf( player ) ) )
                .replace( "[power]", Double.toString( fac.getPower() ) )
                .replace( "[max-power]", Double.toString( fac.getPowerMax() ) )
                .replace( "[faction-name]", faction.getName() )
                .replace( "[faction-description]", faction.getDescription() )
                .replace( "[faction-motd]", faction.getMotd() )
                .replace( "[faction-id]", faction.getId() )
                .replace( "[faction-land]", Integer.toString( faction.getLandCount() ))
                .replace( "[faction-power]", Double.toString( faction.getPower() ) )
                .replace( "[faction-max-power]", Double.toString( faction.getPowerMax() ) )
                .replace( "[faction-player-size]", Integer.toString( faction.getLandCount() ) )
                .replace( "[faction-balance]", Double.toString( Money.get( faction ) ))
                .replace( "[faction-leader]", faction.getLeader().getName() );
        
    }
    
}