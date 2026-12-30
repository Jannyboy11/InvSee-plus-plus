package com.janboerman.invsee.spigot.api;

import com.janboerman.invsee.spigot.api.target.PlayerTarget;
import com.janboerman.invsee.spigot.api.target.Target;
import com.janboerman.invsee.spigot.api.target.UniqueIdTarget;
import com.janboerman.invsee.spigot.api.target.UsernameTarget;
import com.janboerman.invsee.spigot.internal.permission.VaultPermissions;
import com.janboerman.invsee.spigot.internal.permission.VaultUnlockedPermissions;
import org.bukkit.Server;

public class Exempt {

    private static final String EXEMPT_INVENTORY = "invseeplusplus.exempt.invsee";
    private static final String EXEMPT_ENDERCHEST = "invseeplusplus.exempt.endersee";
    public static final String BYPASS_EXEMPT_INVENTORY = "invseeplusplus.bypass-exempt.invsee";
    public static final String BYPASS_EXEMPT_ENDERCHEST = "invseeplusplus.bypass-exempt.endersee";

    private VaultPermissions vaultPermissions;
    private VaultUnlockedPermissions vaultUnlockedPermissions;
    // TODO ServiceIOPermissions

    Exempt(Server server) {
        vaultPermissions = new VaultPermissions(server);
        vaultUnlockedPermissions = new VaultUnlockedPermissions(server);
    }

    public boolean isExemptedFromHavingMainInventorySpectated(Target target) {
        return isExempted(target, EXEMPT_INVENTORY);
    }

    public boolean isExemptedFromHavingEnderchestSpectated(Target target) {
        return isExempted(target, EXEMPT_ENDERCHEST);
    }

    private boolean isExempted(Target target, String permission) {
        if (target instanceof PlayerTarget) {
            return ((PlayerTarget) target).getPlayer().hasPermission(permission);
        }

        if (vaultUnlockedPermissions.isEnabled() && target instanceof UniqueIdTarget) {
            Boolean res = vaultUnlockedPermissions.hasPermission(target, permission);
            if (res != null) return res;
        }

        if (vaultPermissions.isEnabled()) {
            return vaultPermissions.hasPermission(target, permission);
        }

        return false;
    }


    public boolean isExemptedFromHavingMainInventorySpectated(Target target, String world) {
        return isExempted(target, world, EXEMPT_INVENTORY);
    }

    public boolean isExemptedFromHavingEnderchestSpectated(Target target, String world) {
        return isExempted(target, world, EXEMPT_ENDERCHEST);
    }

    private boolean isExempted(Target target, String world, String permission) {
        if (target instanceof PlayerTarget) {
            return ((PlayerTarget) target).getPlayer().hasPermission(permission);
        }

        if (vaultUnlockedPermissions.isEnabled() && target instanceof UniqueIdTarget) {
            Boolean res = vaultUnlockedPermissions.hasPermission(target, world, permission);
            if (res != null) return res;
        }

        if (vaultPermissions.isEnabled()) {
            return vaultPermissions.hasPermission(target, world, permission);
        }

        return false;
    }

}
