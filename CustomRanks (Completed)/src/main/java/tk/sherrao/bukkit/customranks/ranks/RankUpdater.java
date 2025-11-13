package tk.sherrao.bukkit.customranks.ranks;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Color;
import org.bukkit.FireworkEffect;
import org.bukkit.FireworkEffect.Type;
import org.bukkit.Sound;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Firework;
import org.bukkit.entity.Player;
import org.bukkit.inventory.meta.FireworkMeta;

import java.util.Random;

import tk.sherrao.bukkit.customranks.CustomRanks;
import tk.sherrao.bukkit.customranks.DataWatcher;
import tk.sherrao.bukkit.customranks.hooks.ChatHook;
import tk.sherrao.bukkit.customranks.hooks.PermissionsHook;
import tk.sherrao.bukkit.utils.config.SherConfiguration;
import tk.sherrao.bukkit.utils.plugin.SherPlugin;

public class RankUpdater {
    
    protected SherPlugin pl;
    protected SherConfiguration config;
    protected DataWatcher data;
    protected PermissionsHook perm;
    protected ChatHook chat;
    
    public RankUpdater( SherPlugin pl ) {
        this.pl = pl;
        this.config = pl.getCustomConfig();
        this.data = ((CustomRanks) pl).getDataWatcher();
        this.perm = ((CustomRanks) pl).getPermissions();
        this.chat = ((CustomRanks) pl).getChat();
        
    }
    
    public void updateRankFor( Player player, RankType rank ) {
        if( player == null || rank == null )
            return;
        
        if( rank.getStrength() == 5 ) {
            Bukkit.broadcastMessage( config.getString( "final-rank-upgrades.messages." + rank.getRankTree().toLowerCase() )
                    .replace( "[player]", player.getName() )
                    .replace( "[rank]", rank.getName() ) );
            
            player.playSound( player.getLocation(), Sound.valueOf( config.getString( "final-rank-upgrades.sounds." + rank.getRankTree().toLowerCase() ) ), 1.0F, 1.0F );
            generateAndSpawnFirework( player );
        
        }
            
        data.addRankFor( player, rank );   
        String tree = rank.getRankTree().toLowerCase();
        String name = rank.getName().toLowerCase();
        if( rank.getStrength() == 0 ) {
            chat.setPrefix( player, tACC( config.getString( "prefixes." + tree + ".base" ) ) );    
            player.sendMessage( config.getString( "messages.rank.rank-chosen" )
                    .replace( "[rank]", rank.getName() ) );
        
        } else {
            chat.setPrefix( player, tACC( config.getString( "prefixes." + tree + "." + name ) ) );    
            player.sendMessage( config.getString( "messages.rank.rank-upgraded" )
                    .replace( "[rank]", rank.getName() ) );
        
        }
        
        if( rank == RankType.WARLOCK ) 
            perm.addPermission( player, "essentials.warp.sell" );
        
        else
            perm.removePermission( player, "essentials.warp.sell" );
        
        
        if( rank == RankType.SORCERER )
            perm.addPermission( player, "essentials.warp.final" );

        else 
            perm.removePermission( player, "essentials.warp.final" );
        
        
        if( rank == RankType.GLADIATOR )
            perm.addPermission( player, "essentials.warp.final" );

        else
            perm.removePermission( player, "essentials.warp.final" );
        
        
        if( rank == RankType.PLANTER )
            perm.addPermission( player, "essentials.warp.cropshop" );

        else
            perm.removePermission( player, "essentials.warp.cropshop" );
        
        
        if( rank == RankType.AGRICULTURALIST ) {
            perm.addPermission( player, "essentials.warp.final" );
            ((CustomRanks) pl).getMoneyNodeItem().giveTo( player );
        
        } else
            perm.removePermission( player, "essentials.warp.final" );
        
        switch( rank ) {
            case SHAMAN:
                Bukkit.dispatchCommand( Bukkit.getConsoleSender(), "crate give " + player.getName() + " 1 standard" );
                break;
                
            case NECRO:
                Bukkit.dispatchCommand( Bukkit.getConsoleSender(), "crate give " + player.getName() + " 1 special" );
                break;
                
            case HERO:
                Bukkit.dispatchCommand( Bukkit.getConsoleSender(), "crate give " + player.getName() + " 1 regular" );
                break;
                
            case PLANTER:
                Bukkit.dispatchCommand( Bukkit.getConsoleSender(), "crate give " + player.getName() + " 1 regular" );
                break;
                
            case HARVESTER:
                Bukkit.dispatchCommand( Bukkit.getConsoleSender(), "crate give " + player.getName() + " 1 regular" );
                break;
                
            case CULTIVATOR:
                Bukkit.dispatchCommand( Bukkit.getConsoleSender(), "crate give " + player.getName() + " 1 unusual" );
                break;
                
            default:
                return;
            
        }
    }
    
    private void generateAndSpawnFirework( Player player ) {
        Firework fw = (Firework) player.getWorld().spawnEntity( player.getLocation(), EntityType.FIREWORK );
        FireworkMeta fwm = fw.getFireworkMeta();
        Random r = new Random();  
        Type type = Type.BALL;      
        int rt = r.nextInt(5);
        if ( rt == 0 ) 
            type = Type.BALL;
        
        else if ( rt == 1 ) 
            type = Type.BALL_LARGE;
        
        else if ( rt == 2 ) 
            type = Type.BURST;
        
        else if ( rt == 3 ) 
            type = Type.CREEPER;
        
        else if ( rt == 4 ) 
            type = Type.STAR;
        
        else 
            generateAndSpawnFirework( player );

        int rp = r.nextInt( 2 ) + 1;
        Color c1 = Color.fromRGB( r.nextInt( 255 ), r.nextInt( 255 ), r.nextInt( 255 ) );
        Color c2 = Color.fromRGB( r.nextInt( 255 ), r.nextInt( 255 ), r.nextInt( 255 ) );
        FireworkEffect effect = FireworkEffect.builder()
                .flicker( r.nextBoolean() )
                .withColor( c1 )
                .withFade( c2 )
                .with( type )
                .trail( r.nextBoolean() )
                .build();
        fwm.addEffect( effect );
        fwm.setPower( rp );
        fw.setFireworkMeta( fwm );          
        
    }
    
    private String tACC( String str ) {
        return ChatColor.translateAlternateColorCodes( '&', str );
        
    }
    
}