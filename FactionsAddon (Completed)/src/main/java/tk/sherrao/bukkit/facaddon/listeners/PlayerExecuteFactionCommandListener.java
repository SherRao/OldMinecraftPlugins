package tk.sherrao.bukkit.facaddon.listeners;

import com.massivecraft.factions.Rel;
import com.massivecraft.factions.entity.Faction;
import com.massivecraft.factions.entity.FactionColl;
import com.massivecraft.factions.entity.MPlayer;
import com.massivecraft.factions.event.EventFactionsFactionShowAsync;
import com.massivecraft.massivecore.money.Money;
import com.massivecraft.massivecore.store.SenderColl;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;

import java.sql.Date;
import java.text.SimpleDateFormat;
import java.util.List;

import tk.sherrao.bukkit.facaddon.FactionsAddon;
import tk.sherrao.bukkit.utils.JsonBuilder;
import tk.sherrao.bukkit.utils.JsonBuilder.HoverAction;
import tk.sherrao.bukkit.utils.plugin.SherEventListener;
import tk.sherrao.bukkit.utils.plugin.SherPlugin;
import tk.sherrao.utils.strings.StringMultiJoiner;

@SuppressWarnings( "all") 
public class PlayerExecuteFactionCommandListener extends SherEventListener {

    protected FactionsAddon fpl;
    
    protected List<String> entries;
    protected List<String> factionTooltip_truced, factionTooltip_ally, factionTooltip_enemy;
    protected List<String> playerTooltip_online, playerTooltip_offline;
   
    protected String emptyProperty;
    protected JsonBuilder menu;
    
    public PlayerExecuteFactionCommandListener( SherPlugin pl ) {
        super( pl );
      
        this.fpl = (FactionsAddon) pl;
        
        this.entries = config.getStringList( "chat.fwho.menu" );
        this.factionTooltip_truced = config.getStringList( "chat.fwho.tooltips.factions.truce" );
        this.factionTooltip_ally = config.getStringList( "chat.fwho.tooltips.factions.ally" );
        this.factionTooltip_enemy = config.getStringList( "chat.fwho.tooltips.factions.enemy" );
        this.playerTooltip_online = config.getStringList( "chat.fwho.tooltips.players.online" );
        this.playerTooltip_offline = config.getStringList( "chat.fwho.tooltips.players.offline" );
      
        this.emptyProperty = config.getString( "chat.fwho.empty-property" );
        this.menu = new JsonBuilder();
        
    }

    @EventHandler( priority = EventPriority.HIGHEST )
    public void onPlayerExecteFactionCommand( EventFactionsFactionShowAsync event ) {
        if( !(event.getSender() instanceof Player ) ) {
            event.getSender().sendMessage( config.getString( "messages.command.sender-is-console" ) );
            return;
        }
        
        Player player = (Player) event.getSender();
        Faction faction = event.getFaction() != null ? event.getFaction() : event.getMPlayer() != null ? event.getMPlayer().getFaction() : FactionColl.get().getNone();
        for( String str : entries ) {
            if( str.contains( "[faction-truced]" ) ) {                
                menu.parse( str.replace( "[faction-truced]", " " ) );
                
                boolean bool = false;
                for( Faction f : FactionColl.get().getAll() ) {
                    StringMultiJoiner smj = new StringMultiJoiner( "\n" );
                    if( f.getRelationTo( faction ) == Rel.TRUCE ) {
                        bool = true;                      
                        for( String s : factionTooltip_truced )
                            smj.add( parseFaction( s, f ) );
                            
                        menu.parse( f.getName() + ", " );
                        menu.hoverEvent( HoverAction.SHOW_TEXT, smj.toString() );
                    }
                }
                
                if( !bool )
                    menu.parse( emptyProperty );
                
            } else if( str.contains( "[faction-allies]" ) ){
                menu.parse( str.replace( "[faction-allies]", " " ) );

                boolean bool = false;
                for( Faction f : FactionColl.get().getAll() ) {
                    StringMultiJoiner smj = new StringMultiJoiner( "\n" );
                    if( f.getRelationTo( faction ) == Rel.ALLY ) {
                        bool = true;                      
                        for( String s : factionTooltip_ally )
                            smj.add( parseFaction( s, f ) );
                            
                        menu.parse( f.getName() + ", " );
                        menu.hoverEvent( HoverAction.SHOW_TEXT, smj.toString() );
                    }
                } 
                
                if( !bool ) 
                    menu.parse( emptyProperty );
            
            } else if( str.contains( "[faction-enemies]" )) {
                menu.parse( str.replace( "[faction-enemies]", " " ) );

                boolean bool = false;
                for( Faction f : FactionColl.get().getAll() ) {
                    StringMultiJoiner smj = new StringMultiJoiner( "\n" );
                    if( f.getRelationTo( faction ) == Rel.ENEMY ) {
                        bool = true;
                        for( String s : factionTooltip_enemy )
                            smj.add( parseFaction( s, f ) );
                            
                        menu.parse( f.getName() + ", " );
                        menu.hoverEvent( HoverAction.SHOW_TEXT, smj.toString() );
                    }
                }
                
                if( !bool )
                    menu.parse( emptyProperty );
                
            } else if( str.contains( "[faction-online-players]" ) ) {
                menu.parse( str.replace( "[faction-online-players]", " " ) );

                boolean bool = false;
                for( MPlayer mp : faction.getMPlayersWhere( SenderColl.PREDICATE_ONLINE ) ) {
                    bool = true;
                    StringMultiJoiner smj = new StringMultiJoiner( "\n" );
                    for( String s : playerTooltip_online )
                        smj.add( parseOnlinePlayer( s, mp ) );
                        
                    menu.parse( mp.getPlayer().getDisplayName() + ", " );
                    menu.hoverEvent( HoverAction.SHOW_TEXT, smj.toString() );
                }
                
                if( !bool )
                    menu.parse( emptyProperty );
                
            } else if( str.contains( "[faction-offline-players]" ) ) {
                menu.parse( str.replace( "[faction-offline-players]", " " ) );

                boolean bool = false;
                for( MPlayer mp : faction.getMPlayers() ) {
                    if( mp.isOnline() )
                        continue;
                    
                    StringMultiJoiner smj = new StringMultiJoiner( "\n" );
                    bool = true;
                    for( String s : playerTooltip_offline )
                        smj.add( parseOfflinePlayer( s, mp ) );
                        
                    menu.parse( mp.getName() + ", " );
                    menu.hoverEvent( HoverAction.SHOW_TEXT, smj.toString() );
                
                }
                
                if( !bool )
                    menu.parse( emptyProperty );
                
            } else if( str.contains( "[faction-leader]" ) ) {
                StringMultiJoiner smj = new StringMultiJoiner( "\n" );
                for( MPlayer mp : faction.getMPlayers() ) {
                    if( mp.getRole() == Rel.LEADER ) {
                        menu.parse( str.replace( "[faction-leader]", mp.getName() ) );
                        if( mp.isOnline() ) {
                            for( String s : playerTooltip_online )
                                smj.add( parseOnlinePlayer( s, mp ) );
                            
                        } else
                            for( String s : playerTooltip_offline )
                                smj.add( parseOfflinePlayer( s, mp ) );

                        
                    }                    
                }
               
                menu.hoverEvent( HoverAction.SHOW_TEXT, smj.toString() );

            } else
                menu.parse( parseFaction( str, faction ) );

            if( entries.indexOf( str ) != entries.size() )
                menu.parse( "\n" );
            
        }
        
        event.setCancelled( true );
        menu.toPlayer( player );
        menu.empty();
        
    }
    
    private String parseFaction( String str, Faction faction ) {  
        return str.replace( "[faction-name]", faction.getName() )
                .replace( "[faction-description]", faction.getDescription() )
                .replace( "[faction-motd]", faction.getMotd() )
                .replace( "[faction-power]", Double.toString( faction.getPowerRounded() ) )
                .replace( "[faction-land]", Double.toString( faction.getLandCount() ) )
                .replace( "[faction-max-power]", Double.toString( faction.getPowerMaxRounded() ) )
                .replace( "[faction-player-count]", Integer.toString( faction.getMPlayers().size() ) )
                .replace( "[faction-id]", faction.getId() )
                .replace( "[faction-balance]", Double.toString( Money.get( faction ) ));
                
    }
    
    private String parseOnlinePlayer( String str, MPlayer player ) {
        str = parseFaction( str, player.getFaction() )
                .replace( "[displayname]", player.getName() )
                .replace( "[balance]", Double.toString( fpl.getEconomy().getBalanceOf( player.getPlayer() ) ))
                .replace( "[health]", Double.toString( player.getPlayer().getHealth() ))
                .replace( "[power]", Integer.toString( player.getPowerRounded() ))
                .replace( "[max-power]", Integer.toString( player.getPowerMaxRounded() ))
                .replace( "[xp]", Integer.toString( player.getPlayer().getTotalExperience() ));
    
        if( str.contains( "[faction-players]" ) ) {
            StringMultiJoiner sj = new StringMultiJoiner( ", " );
            for( MPlayer mp : player.getFaction().getMPlayers() )
                sj.add( mp.getName() );
            str.replace( "[faction-players]", sj.toString() );
            
        }
        
        if( str.contains( "[faction-players-online]" ) ) {
            StringMultiJoiner sj = new StringMultiJoiner( ", " );
            for( MPlayer mp : player.getFaction().getMPlayers() ) 
                if( mp.isOnline() )
                    sj.add( mp.getName() );
            str.replace( "[faction-players-online]", sj.toString() );
            
        }
        
        if( str.contains( "[faction-players-offline]" ) ) {
            StringMultiJoiner sj = new StringMultiJoiner( ", " );
            for( MPlayer mp : player.getFaction().getMPlayers() )
                if( !mp.isOnline() )
                    sj.add( mp.getName() );
            str.replace( "[faction-players-offline]", sj.toString() );

        }
        
        return str;
        
    }
    
    private String parseOfflinePlayer( String str, MPlayer player ) {
        if( str.contains( "[last-played]" ) ) {
            Date date = new Date( player.getLastActivityMillis() );
            SimpleDateFormat format = new SimpleDateFormat( "dd-MM-yyyy (HH:mm:ss)" );
            str = str.replace( "[last-played]", format.format( date ) );
            
        }
        
        return parseFaction( str, player.getFaction() )
                .replace( "[displayname]", player.getName() )
                .replace( "[power]", Integer.toString( player.getPowerRounded() ))
                .replace( "[max-power]", Integer.toString( player.getPowerMaxRounded() ));
                
    }
    
}