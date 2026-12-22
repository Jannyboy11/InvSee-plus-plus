package com.janboerman.invsee.spigot.internal;

import com.janboerman.invsee.spigot.api.CreationOptions;
import com.janboerman.invsee.spigot.api.SpectatorInventory;
import com.janboerman.invsee.spigot.api.event.SpectatorInventoryOfflineCreatedEvent;
import com.janboerman.invsee.spigot.api.event.SpectatorInventoryOpenEvent;
import com.janboerman.invsee.spigot.api.event.SpectatorInventorySaveEvent;
import com.janboerman.invsee.spigot.api.target.Target;
import org.bukkit.Server;
import org.bukkit.entity.Player;

public final class EventHelper {

    private EventHelper () {
    }

    /**
     * Calls {@link SpectatorInventoryOpenEvent}.
     *
     * @param server the server
     * @param spectator the player that is spectating
     * @param target the target whose inventory is about to be opened
     * @param enderChest true if an ender chest is about to be opened instead of a main inventory
     * @param options the creation options
     * @return the event
     */
    public static SpectatorInventoryOpenEvent callSpectatorInventoryOpenEvent(Server server, Player spectator, Target target, boolean enderChest, CreationOptions<?> options) {
        SpectatorInventoryOpenEvent event = new SpectatorInventoryOpenEvent(spectator, target, enderChest, options);
        server.getPluginManager().callEvent(event);
        return event;
    }

    /**
     * Calls {@link SpectatorInventorySaveEvent}.
     *
     * @param server the server
     * @param spectatorInventory the inventory to be saved
     * @return the event
     */
    public static SpectatorInventorySaveEvent callSpectatorInventorySaveEvent(Server server, SpectatorInventory<?> spectatorInventory) {
        SpectatorInventorySaveEvent event = new SpectatorInventorySaveEvent(spectatorInventory);
        server.getPluginManager().callEvent(event);
        return event;
    }

    /**
     * Calls {@link SpectatorInventoryOfflineCreatedEvent}.
     *
     * @param server the server
     * @param spectatorInventory the inventory to b
     * @return the event
     */
    public static <SI extends SpectatorInventory<?>> SI callSpectatorInventoryOfflineCreatedEvent(Server server, SI spectatorInventory) {
        SpectatorInventoryOfflineCreatedEvent event = new SpectatorInventoryOfflineCreatedEvent(spectatorInventory);
        server.getPluginManager().callEvent(event);
        return spectatorInventory;
    }

    //TODO implement callSpectatorInventoryOfflineCreateEvent with CreationOptions, Player (spectator) and Target.
    //TODO this SpectatorInventoryOfflineCreateEvent should implement the Cancellable interface too.
}
