package com.janboerman.invsee.spigot.api.target;

import java.util.UUID;

/**
 * Target that knows the target player's unique ID.
 */
public interface UUIDTarget extends Target {

    /** Obtain the target player's unique ID. */
    public UUID getUniqueId();
}
