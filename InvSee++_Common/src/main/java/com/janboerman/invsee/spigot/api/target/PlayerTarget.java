package com.janboerman.invsee.spigot.api.target;

import org.bukkit.entity.HumanEntity;

import java.util.Objects;
import java.util.UUID;

public class PlayerTarget implements UUIDTarget {

    private final HumanEntity player;

    /** @deprecated Use {@link Target#byPlayer(HumanEntity)} instead. */
    @Deprecated
    public PlayerTarget(HumanEntity player) {
        this.player = Objects.requireNonNull(player);
    }

    public HumanEntity getPlayer() {
        return player;
    }

    @Override
    public String toString() {
        return getPlayer().getName();
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(player);
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) return true;
        if (!(obj instanceof PlayerTarget)) return false;

        PlayerTarget that = (PlayerTarget) obj;
        return Objects.equals(this.getPlayer(), that.getPlayer());
    }

    @Override
    public UUID getUniqueId() {
        return getPlayer().getUniqueId();
    }
}
