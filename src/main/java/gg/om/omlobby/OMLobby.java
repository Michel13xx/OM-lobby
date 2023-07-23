package gg.om.omlobby;

import gg.om.omlobby.Commands.Spawn;
import gg.om.omlobby.Commands.setspawn;
import gg.om.omlobby.listner.BlockedEventListner;
import gg.om.omlobby.listner.ConcentenListner;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.ArrayList;

public final class OMLobby extends JavaPlugin {

    public static String prefix  = "§3[Lobby]§f ";
    public static String noperm = OMLobby.prefix + "§cJa Klar,als ob du das könntest 0,o";
    public static String console = OMLobby.prefix + "$cDu must ein Spieler sein";
    public static String use  = "§3[Lobby]§f &cBitte benutze  ";




    @Override
    public void onEnable() {
        Bukkit.getConsoleSender().sendMessage(OMLobby.prefix + "");
        System.out.println(" §2Dieses tolle Plugin wurde jetzt gestartet! ");
        Bukkit.getConsoleSender().sendMessage(OMLobby.prefix + "§aDas Plugin wurde erfolgreich gestartet!");
        Bukkit.getConsoleSender().sendMessage(OMLobby.prefix + "§1Build by Michel");
        Bukkit.getConsoleSender().sendMessage(OMLobby.prefix + "");

        Bukkit.getPluginManager().registerEvents(new ConcentenListner(), this);
        Bukkit.getPluginManager().registerEvents(new BlockedEventListner(), this);
        this.getCommand("spawn").setExecutor(new Spawn());
        this.getCommand("setspawn").setExecutor(new setspawn());

    }

    @Override
    public void onDisable() {
        Bukkit.getConsoleSender().sendMessage(ChatColor.DARK_AQUA + OMLobby.prefix +  "Das Lobby System wurde gestop  O&M Dein Minecraft server");
    }
}
