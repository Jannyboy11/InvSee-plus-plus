package com.janboerman.invsee.spigot.api;

import com.janboerman.invsee.spigot.api.target.*;
import com.janboerman.invsee.spigot.internal.permission.VaultPermissions;
import com.janboerman.invsee.spigot.internal.permission.VaultUnlockedPermissions;
import org.bukkit.Server;
import org.bukkit.plugin.Plugin;

import java.util.concurrent.CompletableFuture;

public class Exempt {

    private static final String EXEMPT_INVENTORY = "invseeplusplus.exempt.invsee";
    private static final String EXEMPT_ENDERCHEST = "invseeplusplus.exempt.endersee";
    public static final String BYPASS_EXEMPT_INVENTORY = "invseeplusplus.bypass-exempt.invsee";
    public static final String BYPASS_EXEMPT_ENDERCHEST = "invseeplusplus.bypass-exempt.endersee";

    private final Scheduler scheduler;

    private final VaultPermissions vaultPermissions;
    private final VaultUnlockedPermissions vaultUnlockedPermissions;
    // TODO ServiceIOPermissions

    Exempt(Plugin plugin, Scheduler scheduler) {
        Server server = plugin.getServer();
        this.scheduler = scheduler;
        vaultPermissions = new VaultPermissions(server);
        vaultUnlockedPermissions = new VaultUnlockedPermissions(server);

        if (vaultUnlockedPermissions.isEnabled()) {
            plugin.getLogger().info("Using VaultUnlocked PermissionUnlocked API for checking permissions of offline players.");
        } else if (vaultPermissions.isEnabled()) {
            plugin.getLogger().info("Using Vault Permission API for checking permissions of offline players.");
        } else {
            plugin.getLogger().warning("Cannot exempt permissions of offline players because neither Vault nor VaultUnlocked are installed.");
        }
    }


    // global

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

        if (vaultUnlockedPermissions.isEnabled() && target instanceof UUIDTarget) {
            Boolean res = vaultUnlockedPermissions.hasPermission(target, permission);
            if (res != null) return res;
        }

        if (vaultPermissions.isEnabled()) {
            return vaultPermissions.hasPermission(target, permission);
        }

        return false;
    }

    private CompletableFuture<Boolean> hasExemptPermissionAsync(Target target, String permission) {
        if (target instanceof UsernameTarget || !vaultUnlockedPermissions.isEnabled()) {
            return CompletableFuture.supplyAsync(() -> isExempted(target, permission), scheduler::executeAsync);
        } else {
            return vaultUnlockedPermissions.hasPermissionAsync(target, permission);
        }
    }

    public CompletableFuture<Boolean> isExemptedFromHavingMainInventorySpectatedAsync(Target target) {
        return hasExemptPermissionAsync(target, EXEMPT_INVENTORY);
    }

    public CompletableFuture<Boolean> isExemptedFromHavingEnderchestSpectatedAsync(Target target) {
        return hasExemptPermissionAsync(target, EXEMPT_ENDERCHEST);
    }


    // world-specific

    // no longer called internally, but kept around for api purposes.
    // may deprecate is once we have our own Context abstraction, see https://github.com/Jannyboy11/InvSee-plus-plus/issues/71
    public boolean isExemptedFromHavingMainInventorySpectated(Target target, String world) {
        return isExempted(target, world, EXEMPT_INVENTORY);
    }

    // no longer called internally, but kept around for api purposes.
    // may deprecate is once we have our own Context abstraction, see https://github.com/Jannyboy11/InvSee-plus-plus/issues/71
    public boolean isExemptedFromHavingEnderchestSpectated(Target target, String world) {
        return isExempted(target, world, EXEMPT_ENDERCHEST);
    }

    private boolean isExempted(Target target, String world, String permission) {
        if (target instanceof PlayerTarget) {
            return ((PlayerTarget) target).getPlayer().hasPermission(permission);
        }

        if (vaultUnlockedPermissions.isEnabled() && target instanceof UUIDTarget) {
            Boolean res = vaultUnlockedPermissions.hasPermission(target, world, permission);
            if (res != null) return res;
        }

        if (vaultPermissions.isEnabled()) {
            return vaultPermissions.hasPermission(target, world, permission);
        }

        return false;
    }

    private CompletableFuture<Boolean> hasExemptPermissionAsync(Target target, String world, String permission) {
        if (target instanceof UsernameTarget || !vaultUnlockedPermissions.isEnabled()) {
            return CompletableFuture.supplyAsync(() -> isExempted(target, world, permission), scheduler::executeAsync);
        } else {
            return vaultUnlockedPermissions.hasPermissionAsync(target, world, permission);
        }
    }

    public CompletableFuture<Boolean> isExemptedFromHavingMainInventorySpectatedAsync(Target target, String world) {
        return hasExemptPermissionAsync(target, world, EXEMPT_INVENTORY);
    }

    public CompletableFuture<Boolean> isExemptedFromHavingEnderchestSpectatedAsync(Target target, String world) {
        return hasExemptPermissionAsync(target, world, EXEMPT_ENDERCHEST);
    }

}
