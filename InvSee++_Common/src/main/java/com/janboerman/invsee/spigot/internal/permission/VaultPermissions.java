package com.janboerman.invsee.spigot.internal.permission;

import com.janboerman.invsee.spigot.api.Scheduler;
import com.janboerman.invsee.spigot.api.target.Target;
import com.janboerman.invsee.spigot.api.target.UUIDTarget;
import com.janboerman.invsee.spigot.api.target.UniqueIdTarget;
import com.janboerman.invsee.spigot.api.target.UsernameTarget;
import com.janboerman.invsee.utils.CompletableFutureHelper;
import net.milkbowl.vault.permission.Permission;
import org.bukkit.Server;
import org.bukkit.plugin.RegisteredServiceProvider;
import org.bukkit.plugin.ServicesManager;

import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

public final class VaultPermissions {

    // final to ensure thread visibility.
    private final Server server;
    // final to ensure thread visibility.
    private final Scheduler scheduler;
    // final to ensure thread visibility.
    private final Permission permission;

    public VaultPermissions(Server server, Scheduler scheduler) {
        this.server = Objects.requireNonNull(server);
        this.scheduler = Objects.requireNonNull(scheduler);

        Permission permission = null;
        if (server.getPluginManager().isPluginEnabled("Vault")) {
            ServicesManager servicesManager = server.getServicesManager();
            RegisteredServiceProvider<Permission> provider = servicesManager.getRegistration(Permission.class);
            if (provider != null) {
                permission = provider.getProvider();
            }
        }
        this.permission = permission;
    }

    public boolean isEnabled() {
        return permission != null && permission.isEnabled();
    }


    public CompletableFuture<Boolean> hasPermissionAsync(Target target, String permission) {
        return CompletableFuture.supplyAsync(() -> hasPermission(target, permission), scheduler::executeAsync);
    }

    public boolean hasPermission(Target target, String permission) {
        if (target instanceof UUIDTarget) {
            return hasPermission(((UUIDTarget) target).getUniqueId(), permission);
        } else if (target instanceof UsernameTarget) {
            return hasPermission(((UsernameTarget) target).getUsername(), permission);
        } else {
            return false;
        }
    }

    private boolean hasPermission(UUID uniqueId, String permission) {
        return this.permission.playerHas(server.getWorlds().get(0).getName(), server.getOfflinePlayer(uniqueId), permission);
    }

    @Deprecated
    private boolean hasPermission(String username, String permission) {
        return this.permission.playerHas(server.getWorlds().get(0).getName(), username, permission);
    }


    public CompletableFuture<Boolean> hasPermissionAsync(Target target, String world, String permission) {
        return CompletableFuture.supplyAsync(() -> hasPermission(target, world, permission), scheduler::executeAsync);
    }

    public boolean hasPermission(Target target, String world, String permission) {
        if (target instanceof UUIDTarget) {
            return hasPermission(((UUIDTarget) target).getUniqueId(), world, permission);
        } else if (target instanceof UsernameTarget) {
            return hasPermission(((UsernameTarget) target).getUsername(), world, permission);
        } else {
            return false;
        }
    }

    private boolean hasPermission(UUID uniqueId, String world, String permission) {
        return this.permission.playerHas(world, server.getOfflinePlayer(uniqueId), permission);
    }

    @Deprecated
    private boolean hasPermission(String username, String world, String permission) {
        return this.permission.playerHas(world, username, permission);
    }
}
