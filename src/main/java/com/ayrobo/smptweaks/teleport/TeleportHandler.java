package com.ayrobo.smptweaks.teleport;

import org.bukkit.entity.Player;

import java.util.Dictionary;
import java.util.Hashtable;

public class TeleportHandler {
    public static Dictionary<Player, TeleportRequest> teleportRequests = new Hashtable<>();
}
