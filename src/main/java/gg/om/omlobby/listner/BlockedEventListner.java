package gg.om.omlobby.listner;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.FoodLevelChangeEvent;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryMoveItemEvent;
import org.bukkit.event.weather.WeatherChangeEvent;

public class BlockedEventListner implements Listener {



    @EventHandler
    public void onBlockBreak(BlockBreakEvent event){
        event.setCancelled(true);
    }


  @EventHandler
  public void onBlockPlace(BlockPlaceEvent event){
        event.setCancelled(true);

  }


  @EventHandler
    public void OnHungerChange(FoodLevelChangeEvent event){
        event.setCancelled(true);
  }

  @EventHandler
    public void onretherChange(WeatherChangeEvent event){
        event.setCancelled(true);
  }

  @EventHandler
    public void onInventoryChangeSlot(InventoryMoveItemEvent event){
        event.setCancelled(true);
  }

  @EventHandler
    public void onClickImventory(InventoryClickEvent event){
        event.setCancelled(true);
  }

}
