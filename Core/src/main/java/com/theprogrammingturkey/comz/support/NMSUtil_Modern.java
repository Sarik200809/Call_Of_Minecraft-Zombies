package com.theprogrammingturkey.comz.support;

import com.theprogrammingturkey.comz.api.INMSUtil;
import org.bukkit.Location;
import org.bukkit.block.Block;
import org.bukkit.block.BlockState;
import org.bukkit.block.Lidded;
import org.bukkit.entity.Player;

import java.util.List;

public class NMSUtil_Modern implements INMSUtil
{
	@Override
	public void playChestAction(Location location, boolean open)
	{
		if(location.getWorld() == null)
			return;
		BlockState bs = location.getWorld().getBlockState(location);
		if(bs instanceof Lidded)
		{
			if(open)
				((Lidded) bs).open();
			else
				((Lidded) bs).close();
		}
	}

	@Override
	public void playBlockBreakAction(List<Player> players, int damage, Block block)
	{
		// Vanilla block break animation uses stage 0..9 (or negative/10+ to clear)
		float progress = (damage < 0 || damage > 9) ? 0.0f : Math.min(1.0f, damage / 9.0f);
		Location loc = block.getLocation();
		for(Player player : players)
			player.sendBlockDamage(loc, progress);
	}
}
