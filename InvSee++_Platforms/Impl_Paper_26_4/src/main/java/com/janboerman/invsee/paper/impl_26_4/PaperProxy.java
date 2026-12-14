package com.janboerman.invsee.paper.impl_26_4;

import com.janboerman.invsee.spigot.internal.proxy.Proxy;
import io.papermc.paper.configuration.ServerConfiguration;
import org.bukkit.Server;
import org.bukkit.plugin.Plugin;

public final class PaperProxy implements Proxy {

    private ServerConfiguration serverConfiguration;

    public PaperProxy(Plugin plugin) {
        this.serverConfiguration = plugin.getServer().getServerConfig();
    }

    @Override
    public boolean isEnabled() {
        return serverConfiguration.isProxyEnabled();
    }

    @Override
    public boolean isOnlineMode() {
        return serverConfiguration.isProxyOnlineMode();
    }
}
