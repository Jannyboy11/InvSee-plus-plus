package com.janboerman.invsee.spigot.internal.permission;

import com.janboerman.invsee.spigot.api.target.Target;
import com.janboerman.invsee.spigot.api.target.UUIDTarget;
import com.janboerman.invsee.spigot.api.target.UsernameTarget;

import dev.nonswag.effect.Effect;

import net.kyori.adventure.util.TriState;
import net.thenextlvl.service.Services;
import net.thenextlvl.service.permission.PermissionController;
import net.thenextlvl.service.permission.User;

import org.bukkit.OfflinePlayer;
import org.bukkit.Server;
import org.bukkit.World;
import org.bukkit.plugin.Plugin;

import java.time.Duration;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.logging.Level;
import java.util.logging.Logger;

public final class ServiceIOPermissions {

    // final to ensure thread visibility.
    private final Logger logger;
    // final to ensure thread visibility.
    private final Server server;
    // final to ensure thread visibility.
    private final PermissionController permissionController;

    public ServiceIOPermissions(Plugin plugin) {
        this.logger = plugin.getLogger();
        this.server = plugin.getServer();

        PermissionController permissionController = null;
        if (server.getPluginManager().isPluginEnabled("ServiceIO")) {
            Optional<PermissionController> maybeController = Services.find(PermissionController.class);
            if (maybeController.isPresent()) {
                permissionController = maybeController.get();
            }
        }
        this.permissionController = permissionController;
    }

    public boolean isEnabled() {
        return permissionController != null;
    }


    public CompletableFuture<Boolean> hasPermissionAsync(Target target, String permission) {
        User user = getUser(target);
        if (user == null) return CompletableFuture.completedFuture(null);

        return hasPermissionAsync(user, permission);
    }

    public Boolean hasPermission(Target target, String permission) {
        User user = getUser(target);
        if (user == null) return null;

        return hasPermission(user, permission);
    }

    public CompletableFuture<Boolean> hasPermissionAsync(Target target, String world, String permission) {
        User user = getUser(target);
        if (user == null) return CompletableFuture.completedFuture(null);

        World bukkitWorld = server.getWorld(world);
        if (bukkitWorld != null) user = user.in(bukkitWorld);

        return hasPermissionAsync(user, permission);
    }


    public Boolean hasPermission(Target target, String world, String permission) {
        User user = getUser(target);
        if (user == null) return null;

        World bukkitWorld = server.getWorld(world);
        if (bukkitWorld != null) user = user.in(bukkitWorld);

        return hasPermission(user, permission);
    }

    private static CompletableFuture<Boolean> hasPermissionAsync(User user, String permission) {
        return user.checkPermission(permission)
                .map(ServiceIOPermissions::asBoolean)
                .toFuture();
    }


    private Boolean hasPermission(User user, String permission) {
        Effect<TriState> check = user.checkPermission(permission);
        try {
            TriState triState = check.await(Duration.ofSeconds(10)); // take at most 10 seconds for synchronous permission check. This is already exceptionally long.
            return asBoolean(triState);
        } catch (/*Effect*/Exception ex) {
            logger.log(Level.WARNING, "Checking permission of user " + user.getUniqueId() + " using ServiceIO took longer than 10 seconds, falling back to 'not-configured'.", ex);
            return null;
        }
    }


    private static Boolean asBoolean(TriState triState) {
        return triState == null ? null : triState.toBoolean();
    }

    private User getUser(Target target) {
        if (target instanceof UUIDTarget) {
           return permissionController.getUser(((UUIDTarget) target).getUniqueId());
        } else if (target instanceof UsernameTarget) {
            String userName = ((UsernameTarget) target).getUsername();
            OfflinePlayer offlinePlayer = server.getOfflinePlayer(userName);
            return permissionController.getUser(offlinePlayer);
        } else {
            return null;
        }
    }
}
