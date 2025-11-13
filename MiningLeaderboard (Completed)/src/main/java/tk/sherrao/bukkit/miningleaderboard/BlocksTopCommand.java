package tk.sherrao.bukkit.miningleaderboard;

import tk.sherrao.bukkit.utils.command.CommandBundle;
import tk.sherrao.bukkit.utils.command.SherCommand;

public class BlocksTopCommand extends SherCommand {

    private Leaderboard leaderboard;
    private String noPermsMsg;
    
    public BlocksTopCommand( MiningLeaderboard pl ) {
        super( "miningleaderboard", pl );
        
        this.leaderboard = pl.getLeaderboard();
        this.noPermsMsg = config.getString( "no-perms-message" );
        
    }

    @Override
    protected void onExecute( CommandBundle bundle ) {
        if( bundle.hasOpPermission( "miningleaderboard.see" ) ) {
            leaderboard.update();
            for( String str : leaderboard.getOutput() )
                bundle.message( str );
            
        } else bundle.message( noPermsMsg );
        
    }
    
}