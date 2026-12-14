package com.janboerman.invsee.spigot.internal.proxy;

import org.bukkit.Server;

/** Information about the attached proxy server. */
public interface Proxy {

    /** Is there a proxy server enabled? return true if yes, false if no. */
    public boolean isEnabled();

    /** Is the proxy server in online mode? returns true if yes, false if no. */
    public boolean isOnlineMode();
}
