package com.janboerman.invsee.spigot.api.response;

import com.janboerman.invsee.spigot.api.event.SpectatorInventoryOpenEvent;

import java.util.Objects;

/**
 * The {@link com.janboerman.invsee.spigot.api.SpectatorInventory} could not be opened,
 * because the {@link SpectatorInventoryOpenEvent} was cancelled.
 */
public class SpectatorInventoryOpenEventCancelled implements NotOpenedReason {

    private final SpectatorInventoryOpenEvent event;

    SpectatorInventoryOpenEventCancelled(SpectatorInventoryOpenEvent event) {
        this.event = Objects.requireNonNull(event);
    }

    @Override
    public String toString() {
        return "Spectator inventory open event was cancelled";
    }

    /**
     * Get the event which was cancelled.
     * @return the event
     */
    public SpectatorInventoryOpenEvent getEvent() {
        return event;
    }

    @Override
    public boolean equals(Object o) {
        if (o == this) return true;
        if (!(o instanceof SpectatorInventoryOpenEventCancelled)) return false;

        SpectatorInventoryOpenEventCancelled that = (SpectatorInventoryOpenEventCancelled) o;
        return Objects.equals(this.getEvent(), that.getEvent());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getEvent());
    }
}
