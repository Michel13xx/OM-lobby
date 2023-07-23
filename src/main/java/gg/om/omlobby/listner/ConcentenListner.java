package gg.om.omlobby.listner;

import gg.om.omlobby.OMLobby;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;

public class ConcentenListner implements Listener {

    @EventHandler
    public void onJoin(PlayerJoinEvent event){
        event.setJoinMessage(null);
        event.getPlayer().sendMessage(OMLobby.prefix + "§7.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-");
        event.getPlayer().sendMessage("§7Wilkommen auf §bO §7 & §b M  §7Community Minecraft Server");
        event.getPlayer().sendMessage("");
        event.getPlayer().sendMessage("§5Instagram: §5https://www.instagram.com/om_gaming_com/");
        event.getPlayer().sendMessage("§3Discord: §3discord.gg/gqxraMuhNU");
        event.getPlayer().sendMessage("§3witter.com/om_server");
        event.getPlayer().sendMessage("§6deinserverhost.de/store/?m=cashbox&user=24704&hash=907042dd74");
        event.getPlayer().sendMessage(OMLobby.prefix + "§7.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-.-");
        event.getPlayer().performCommand("spawn");
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event){
        event.setQuitMessage(null);
    }

}
