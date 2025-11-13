package tk.sherrao.bukkit.miningleaderboard;

import me.clip.ezblocks.EZBlocks;
import tk.sherrao.bukkit.utils.plugin.SherPlugin;

public class MiningLeaderboard extends SherPlugin {

    private EZBlocks hook;
    private Leaderboard leaderboard;
    
    @Override
    public void onEnable() {
        super.onEnable();
        
        hook = EZBlocks.getEZBlocks();
        leaderboard = new Leaderboard( this );
        
        super.registerCommand( "miningleaderboard", new BlocksTopCommand( this ) );
        super.complete();
        
    }
    
    public EZBlocks getHook() {
        return hook;
        
    }
    
    public Leaderboard getLeaderboard() {
        return leaderboard;
        
    }
    
}