package com.janboerman.invsee.spigot.internal.permission;

import com.janboerman.invsee.spigot.api.target.Target;
import com.janboerman.invsee.spigot.api.target.UUIDTarget;
import com.janboerman.invsee.spigot.api.target.UniqueIdTarget;
import com.janboerman.invsee.spigot.api.target.UsernameTarget;
import net.milkbowl.vault.permission.Permission;
import org.bukkit.Server;
import org.bukkit.plugin.RegisteredServiceProvider;
import org.bukkit.plugin.ServicesManager;

import java.util.Objects;
import java.util.UUID;

public final class VaultPermissions {

    // final to ensure thread visibility.
    private final Server server;
    // final to ensure thread visibility.
    private final Permission permission;

    public VaultPermissions(Server server) {
        this.server = Objects.requireNonNull(server);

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
