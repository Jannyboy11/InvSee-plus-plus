package com.janboerman.invsee.spigot.api;

import com.janboerman.invsee.spigot.api.target.PlayerTarget;
import com.janboerman.invsee.spigot.api.target.Target;
import com.janboerman.invsee.spigot.api.target.UniqueIdTarget;
import com.janboerman.invsee.spigot.api.target.UsernameTarget;
import com.janboerman.invsee.spigot.internal.permission.VaultPermissions;
import com.janboerman.invsee.spigot.internal.permission.VaultUnlockedPermissions;
import net.milkbowl.vault.permission.Permission;
import org.bukkit.Server;
import org.bukkit.plugin.RegisteredServiceProvider;
import org.bukkit.plugin.ServicesManager;

import java.util.Objects;
import java.util.UUID;

public class Exempt {

    private static final String EXEMPT_INVENTORY = "invseeplusplus.exempt.invsee";
    private static final String EXEMPT_ENDERCHEST = "invseeplusplus.exempt.endersee";
    public static final String BYPASS_EXEMPT_INVENTORY = "invseeplusplus.bypass-exempt.invsee";
    public static final String BYPASS_EXEMPT_ENDERCHEST = "invseeplusplus.bypass-exempt.endersee";

    private VaultPermissions vaultPermissions;
    private VaultUnlockedPermissions vaultUnlockedPermissions;

    Exempt(Server server) {
        // TODO implement logic to decide between the two implementations..
        vaultPermissions = new VaultPermissions(server);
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

        if (vaultPermissions.vaultPermissionEnabled()) {
            if (target instanceof UniqueIdTarget) {
                return vaultPermissions.vaultHasPermission(((UniqueIdTarget) target).getUniqueId(), permission);
            } else if (target instanceof UsernameTarget) {
                return vaultPermissions.vaultHasPermission(((UsernameTarget) target).getUsername(), permission);
            }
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

        if (vaultPermissions.vaultPermissionEnabled()) {
            if (target instanceof UniqueIdTarget) {
                return vaultPermissions.vaultHasPermission(((UniqueIdTarget) target).getUniqueId(), world, permission);
            } else if (target instanceof UsernameTarget) {
                return vaultPermissions.vaultHasPermission(((UsernameTarget) target).getUsername(), world, permission);
            }
        }

        return false;
    }

}
