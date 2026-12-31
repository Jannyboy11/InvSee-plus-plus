package com.janboerman.invsee.spigot.api.target;

import java.util.UUID;

/**
 * Target that knows the target player's unique ID.
 */
// TODO: should probably not extend Target.
// TODO: should have a similar interface for UsernameTarget (implemented by UsernameTarget and PlayerTarget).
public interface UUIDTarget extends Target {

    /** Obtain the target player's unique ID. */
    public UUID getUniqueId();
}
