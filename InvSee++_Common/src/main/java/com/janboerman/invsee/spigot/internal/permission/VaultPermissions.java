package com.janboerman.invsee.spigot.internal.permission;

import net.milkbowl.vault.permission.Permission;
import org.bukkit.Server;
import org.bukkit.plugin.RegisteredServiceProvider;
import org.bukkit.plugin.ServicesManager;

import java.util.Objects;
import java.util.UUID;

public final class VaultPermissions {

    private Server server;

    private Permission permission;

    public VaultPermissions(Server server) {
        this.server = Objects.requireNonNull(server);

        if (server.getPluginManager().isPluginEnabled("Vault")) {
            ServicesManager servicesManager = server.getServicesManager();
            RegisteredServiceProvider<Permission> provider = servicesManager.getRegistration(Permission.class);
            if (provider != null) {
                permission = provider.getProvider();
            }
        }
    }


    public boolean vaultPermissionEnabled() {
        return permission != null && permission.isEnabled();
    }

    public boolean vaultHasPermission(UUID uniqueId, String permission) {
        return this.permission.playerHas(server.getWorlds().get(0).getName(), server.getOfflinePlayer(uniqueId), permission);
    }

    @Deprecated
    public boolean vaultHasPermission(String username, String permission) {
        return this.permission.playerHas(server.getWorlds().get(0).getName(), username, permission);
    }

    public boolean vaultHasPermission(UUID uniqueId, String world, String permission) {
        return this.permission.playerHas(world, server.getOfflinePlayer(uniqueId), permission);
    }

    @Deprecated
    public boolean vaultHasPermission(String username, String world, String permission) {
        return this.permission.playerHas(world, username, permission);
    }
}
