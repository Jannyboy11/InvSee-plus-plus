package com.janboerman.invsee.spigot.internal.permission;

import com.janboerman.invsee.spigot.api.target.*;
import net.milkbowl.vault2.helper.TriState;
import net.milkbowl.vault2.helper.context.LookupMode;
import org.bukkit.Server;

import org.bukkit.entity.HumanEntity;
import org.bukkit.plugin.RegisteredServiceProvider;
import org.bukkit.plugin.ServicesManager;

import net.milkbowl.vault2.permission.PermissionUnlocked;
import net.milkbowl.vault2.helper.context.Context;
import net.milkbowl.vault2.helper.subject.Subject;

import java.util.concurrent.CompletableFuture;

public final class VaultUnlockedPermissions {

    // final to ensure thread visibility.
    private final PermissionUnlocked permissionUnlocked;

    public VaultUnlockedPermissions(Server server) {
        PermissionUnlocked permissionUnlocked = null;

        // VaultUnlocked still uses plugin name "Vault".
        if (server.getPluginManager().isPluginEnabled("Vault") && hasPermissionsUnlocked()) {
            ServicesManager servicesManager = server.getServicesManager();;
            RegisteredServiceProvider<PermissionUnlocked> provider = servicesManager.getRegistration(PermissionUnlocked.class);
            if (provider != null) {
                permissionUnlocked = provider.getProvider();
            }
        }
        this.permissionUnlocked = permissionUnlocked;
    }

    private static boolean hasPermissionsUnlocked() {
        try {
            Class.forName("net.milkbowl.vault2.permission.PermissionUnlocked");
            return true;
        } catch (ClassNotFoundException e) {
            return false;
        }
    }

    public boolean isEnabled() {
        return permissionUnlocked != null && permissionUnlocked.isEnabled();
    }

    public Boolean hasPermission(Target target, String permission) {
        TriState triState = this.permissionUnlocked.has(Context.GLOBAL, toSubject(target), permission);
        return asBoolean(triState);
    }

    public Boolean hasPermission(Target target, String world, String permission) {
        TriState triState = this.permissionUnlocked.has(Context.fromWorld(world, LookupMode.EXACT), toSubject(target), permission);
        return asBoolean(triState);
    }

    public CompletableFuture<Boolean> hasPermissionAsync(Target target, String permission) {
        return this.permissionUnlocked.hasAsync(Context.GLOBAL, toSubject(target), permission)
                .thenApply(VaultUnlockedPermissions::asBoolean);
    }

    public CompletableFuture<Boolean> hasPermissionAsync(Target target, String world, String permission) {
        return this.permissionUnlocked.hasAsync(Context.fromWorld(world, LookupMode.EXACT), toSubject(target), permission)
                .thenApply(VaultUnlockedPermissions::asBoolean);
    }

    private static Boolean asBoolean(TriState triState) {
        if (triState == null || triState == TriState.UNDEFINED) {
            return null;
        } else {
            return triState.asBool();
        }
    }

    private static Subject toSubject(Target target) {
        if (target instanceof PlayerTarget) {
            HumanEntity player = ((PlayerTarget) target).getPlayer();
            return Subject.player(player.getUniqueId(), player.getName());
        } else if (target instanceof GameProfileTarget) {
            GameProfileTarget gameProfileTarget = (GameProfileTarget) target;
            return Subject.player(gameProfileTarget.getUniqueId(), gameProfileTarget.getUserName());
        } else if (target instanceof UUIDTarget) {
            UUIDTarget uuidTarget = (UUIDTarget) target;
            return Subject.player(uuidTarget.getUniqueId(), null);
        } else {
            throw new UnsupportedOperationException("UsernameTarget not supported for offline permission lookup.");
        }
    }
}
