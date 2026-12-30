package com.janboerman.invsee.spigot.api.target;

import java.util.Objects;
import java.util.UUID;

public class GameProfileTarget extends UniqueIdTarget {

    private final String userName;

    /** @deprecated Use {@link Target#byGameProfile(UUID, String)} instead.*/
    // make this constructor package-private in the future.
    @Deprecated
    public GameProfileTarget(UUID uniqueId, String username) {
        super(uniqueId);
        this.userName = Objects.requireNonNull(username);
    }

    public String getUserName() {
        return userName;
    }

    @Override
    public String toString() {
        return getUserName();
    }

}
