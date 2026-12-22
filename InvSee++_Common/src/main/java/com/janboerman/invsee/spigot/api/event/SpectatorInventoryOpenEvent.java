package com.janboerman.invsee.spigot.api.event;

import com.janboerman.invsee.spigot.api.CreationOptions;
import com.janboerman.invsee.spigot.api.target.Target;
import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

import java.util.Objects;

/**
 * Called when a {@link com.janboerman.invsee.spigot.api.SpectatorInventory} is about to be opened for a player.
 * <br>
 * This event is fired for {@code /invsee} and {@code /endersee}, as well as for
 * {@link com.janboerman.invsee.spigot.api.InvseeAPI#spectateInventory} and
 * {@link com.janboerman.invsee.spigot.api.InvseeAPI#spectateEnderChest}.
 * <br>
 * Cancelling this event has the effect of the spectator inventory not being opened.
 * The plugin that cancels this event is responsible for informing the spectator.
 */
public class SpectatorInventoryOpenEvent extends Event implements Cancellable {

    private static final HandlerList handlers = new HandlerList();

    private boolean cancelled;
    private final Player spectator;
    private final Target target;
    private final boolean enderChest;
    private final CreationOptions<?> creationOptions;

    public SpectatorInventoryOpenEvent(Player spectator, Target target, boolean enderChest, CreationOptions<?> creationOptions) {
        this.spectator = Objects.requireNonNull(spectator, "spectator cannot be null");
        this.target = Objects.requireNonNull(target, "target cannot be null");
        this.enderChest = enderChest;
        this.creationOptions = Objects.requireNonNull(creationOptions, "creationOptions cannot be null");
    }

    public static HandlerList getHandlerList() {
        return handlers;
    }

    @Override
    public HandlerList getHandlers() {
        return handlers;
    }

    /** Get the player that is spectating. */
    public Player getSpectator() {
        return spectator;
    }

    /** Get the target whose inventory or ender chest is about to be opened. */
    public Target getTarget() {
        return target;
    }

    /** Get whether an ender chest is about to be opened instead of a main inventory. */
    public boolean isEnderChest() {
        return enderChest;
    }

    /** Get the creation options used to create the spectator inventory. */
    public CreationOptions<?> getCreationOptions() {
        return creationOptions;
    }

    /** Check whether opening the spectator inventory is cancelled. */
    @Override
    public boolean isCancelled() {
        return cancelled;
    }

    /** Set whether opening the spectator inventory should be cancelled. */
    @Override
    public void setCancelled(boolean cancel) {
        this.cancelled = cancel;
    }
}
