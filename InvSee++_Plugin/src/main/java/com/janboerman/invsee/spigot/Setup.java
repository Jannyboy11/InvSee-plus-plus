package com.janboerman.invsee.spigot;

import com.janboerman.invsee.spigot.api.OfflinePlayerProvider;
import com.janboerman.invsee.spigot.internal.InvseePlatform;
import com.janboerman.invsee.spigot.internal.proxy.LegacyProxy;
import com.janboerman.invsee.spigot.internal.proxy.Proxy;
import com.janboerman.invsee.spigot.internal.version.*;
import com.janboerman.invsee.spigot.internal.NamesAndUUIDs;
import com.janboerman.invsee.spigot.internal.OpenSpectatorsCache;
import com.janboerman.invsee.spigot.api.Scheduler;
import org.bukkit.Server;
import org.bukkit.plugin.Plugin;

public interface Setup {

    public InvseePlatform platform();

    public default OfflinePlayerProvider offlinePlayerProvider() {
        return OfflinePlayerProvider.Dummy.INSTANCE;
    }

    public NamesAndUUIDs namesAndUUIDs();

    public static Setup setup(Plugin plugin, Scheduler scheduler, OpenSpectatorsCache cache) {
        Server server = plugin.getServer();
        ServerSoftware serverSoftware = ServerSoftware.detect(server);
        plugin.getLogger().info("Detected server software: " + serverSoftware);

        if (serverSoftware == null)
            throw new RuntimeException(SupportedServerSoftware.getUnsupportedPlatformMessage(server));

        SetupProvider provider = SetupImpl.SUPPORTED.getImplementationProvider(serverSoftware);

        if (provider == null) {
            String supportedVersionsMessage = SetupImpl.SUPPORTED.getUnsupportedVersionMessage(serverSoftware.getPlatform(), server);
            String legacyVersionsMessage = LegacyVersions.getLegacyVersionMessage(serverSoftware.getVersion());

            if (legacyVersionsMessage != null) {
                plugin.getLogger().severe(legacyVersionsMessage);
            }

            throw new RuntimeException(supportedVersionsMessage);
        }

        Setup setup = provider.provide(plugin, scheduler, cache);

        return setup;
    }

}

//we use separate classes per implementation, to prevent classloading of an incorrect version.
//previously, the Setup#setup(Plugin) method tried to load all implementation classes, even before any of them was needed.

class Impl_1_8_8 {
    static SetupImpl make(Plugin plugin, Scheduler scheduler, OpenSpectatorsCache cache) {
        NamesAndUUIDs lookup = new NamesAndUUIDs(plugin, scheduler, new LegacyProxy(plugin));
        InvseePlatform platform = new com.janboerman.invsee.spigot.impl_1_8_R3.InvseeImpl(plugin, lookup, scheduler, cache);
        OfflinePlayerProvider offlinePlayerProvider = new com.janboerman.invsee.spigot.impl_1_8_R3.KnownPlayersProvider(plugin, scheduler);
        return new SetupImpl(platform, offlinePlayerProvider, lookup);
    }
}

class Impl_1_12_2 {
    static SetupImpl make(Plugin plugin, Scheduler scheduler, OpenSpectatorsCache cache) {
        NamesAndUUIDs lookup = new NamesAndUUIDs(plugin, scheduler, new LegacyProxy(plugin));
        InvseePlatform platform = new com.janboerman.invsee.spigot.impl_1_12_R1.InvseeImpl(plugin, lookup, scheduler, cache);
        OfflinePlayerProvider offlinePlayerProvider = new com.janboerman.invsee.spigot.impl_1_12_R1.KnownPlayersProvider(plugin, scheduler);
        return new SetupImpl(platform, offlinePlayerProvider, lookup);
    }
}

class Impl_1_16_5 {
    static SetupImpl make(Plugin plugin, Scheduler scheduler, OpenSpectatorsCache cache) {
        NamesAndUUIDs lookup = new NamesAndUUIDs(plugin, scheduler, new LegacyProxy(plugin));
        InvseePlatform platform = new com.janboerman.invsee.spigot.impl_1_16_R3.InvseeImpl(plugin, lookup, scheduler, cache);
        OfflinePlayerProvider offlinePlayerProvider = new com.janboerman.invsee.spigot.impl_1_16_R3.KnownPlayersProvider(plugin, scheduler);
        return new SetupImpl(platform, offlinePlayerProvider, lookup);
    }
}

class Impl_1_17_1 {
    static SetupImpl make(Plugin plugin, Scheduler scheduler, OpenSpectatorsCache cache) {
        NamesAndUUIDs lookup = new NamesAndUUIDs(plugin, scheduler, new LegacyProxy(plugin));
        InvseePlatform platform = new com.janboerman.invsee.spigot.impl_1_17_1_R1.InvseeImpl(plugin, lookup, scheduler, cache);
        OfflinePlayerProvider offlinePlayerProvider = new com.janboerman.invsee.spigot.impl_1_17_1_R1.KnownPlayersProvider(plugin, scheduler);
        return new SetupImpl(platform, offlinePlayerProvider, lookup);
    }
}

class Impl_1_18_2 {
    static SetupImpl make(Plugin plugin, Scheduler scheduler, OpenSpectatorsCache cache) {
        NamesAndUUIDs lookup = new NamesAndUUIDs(plugin, scheduler, new LegacyProxy(plugin));
        InvseePlatform platform = new com.janboerman.invsee.spigot.impl_1_18_2_R2.InvseeImpl(plugin, lookup, scheduler, cache);
        OfflinePlayerProvider offlinePlayerProvider = new com.janboerman.invsee.spigot.impl_1_18_2_R2.KnownPlayersProvider(plugin, scheduler);
        return new SetupImpl(platform, offlinePlayerProvider, lookup);
    }
}

class Impl_1_19_4 {
    static SetupImpl make(Plugin plugin, Scheduler scheduler, OpenSpectatorsCache cache) {
        NamesAndUUIDs lookup = new NamesAndUUIDs(plugin, scheduler, new LegacyProxy(plugin));
        InvseePlatform platform = new com.janboerman.invsee.spigot.impl_1_19_4_R3.InvseeImpl(plugin, lookup, scheduler, cache);
        OfflinePlayerProvider offlinePlayerProvider = new com.janboerman.invsee.spigot.impl_1_19_4_R3.KnownPlayersProvider(plugin, scheduler);
        return new SetupImpl(platform, offlinePlayerProvider, lookup);
    }
}

class Impl_1_20_1 {
    static SetupImpl make(Plugin plugin, Scheduler scheduler, OpenSpectatorsCache cache) {
        NamesAndUUIDs lookup = new NamesAndUUIDs(plugin, scheduler, new LegacyProxy(plugin));
        InvseePlatform platform = new com.janboerman.invsee.spigot.impl_1_20_1_R1.InvseeImpl(plugin, lookup, scheduler, cache);
        OfflinePlayerProvider offlinePlayerProvider = new com.janboerman.invsee.spigot.impl_1_20_1_R1.KnownPlayersProvider(plugin, scheduler);
        return new SetupImpl(platform, offlinePlayerProvider, lookup);
    }
}


class Impl_1_20_4 {
    static SetupImpl make(Plugin plugin, Scheduler scheduler, OpenSpectatorsCache cache) {
        NamesAndUUIDs lookup = new NamesAndUUIDs(plugin, scheduler, new LegacyProxy(plugin));
        InvseePlatform platform = new com.janboerman.invsee.spigot.impl_1_20_4_R3.InvseeImpl(plugin, lookup, scheduler, cache);
        OfflinePlayerProvider offlinePlayerProvider = new com.janboerman.invsee.spigot.impl_1_20_4_R3.KnownPlayersProvider(plugin, scheduler);
        return new SetupImpl(platform, offlinePlayerProvider, lookup);
    }
}

class Impl_1_20_6 {
    static SetupImpl make(Plugin plugin, Scheduler scheduler, OpenSpectatorsCache cache) {
        NamesAndUUIDs lookup = new NamesAndUUIDs(plugin, scheduler, new LegacyProxy(plugin));
        InvseePlatform platform = new com.janboerman.invsee.spigot.impl_1_20_6_R4.InvseeImpl(plugin, lookup, scheduler, cache);
        OfflinePlayerProvider offlinePlayerProvider = new com.janboerman.invsee.spigot.impl_1_20_6_R4.KnownPlayersProvider(plugin, scheduler);
        return new SetupImpl(platform, offlinePlayerProvider, lookup);
    }
}

@Deprecated
class Impl_1_21 {
    static SetupImpl make(Plugin plugin, Scheduler scheduler, OpenSpectatorsCache cache) {
        NamesAndUUIDs lookup = new NamesAndUUIDs(plugin, scheduler, new LegacyProxy(plugin));
        InvseePlatform platform = new com.janboerman.invsee.spigot.impl_1_21_R1.InvseeImpl(plugin, lookup, scheduler, cache);
        OfflinePlayerProvider offlinePlayerProvider = new com.janboerman.invsee.spigot.impl_1_21_R1.KnownPlayersProvider(plugin, scheduler);
        return new SetupImpl(platform, offlinePlayerProvider, lookup);
    }
}

class Impl_1_21_1 {
    static SetupImpl make(Plugin plugin, Scheduler scheduler, OpenSpectatorsCache cache) {
        NamesAndUUIDs lookup = new NamesAndUUIDs(plugin, scheduler, new LegacyProxy(plugin));
        InvseePlatform platform = new com.janboerman.invsee.spigot.impl_1_21_1_R1.InvseeImpl(plugin, lookup, scheduler, cache);
        OfflinePlayerProvider offlinePlayerProvider = new com.janboerman.invsee.spigot.impl_1_21_1_R1.KnownPlayersProvider(plugin, scheduler);
        return new SetupImpl(platform, offlinePlayerProvider, lookup);
    }
}

class Impl_1_21_4 {
    static SetupImpl make(Plugin plugin, Scheduler scheduler, OpenSpectatorsCache cache) {
        NamesAndUUIDs lookup = new NamesAndUUIDs(plugin, scheduler, new LegacyProxy(plugin));
        InvseePlatform platform = new com.janboerman.invsee.spigot.impl_1_21_4_R3.InvseeImpl(plugin, lookup, scheduler, cache);
        OfflinePlayerProvider offlinePlayerProvider = new com.janboerman.invsee.spigot.impl_1_21_4_R3.KnownPlayersProvider(plugin, scheduler);
        return new SetupImpl(platform, offlinePlayerProvider, lookup);
    }
}

class Impl_1_21_5 {
    static SetupImpl make(Plugin plugin, Scheduler scheduler, OpenSpectatorsCache cache) {
        NamesAndUUIDs lookup = new NamesAndUUIDs(plugin, scheduler, new LegacyProxy(plugin));
        InvseePlatform platform = new com.janboerman.invsee.spigot.impl_1_21_5_R4.InvseeImpl(plugin, lookup, scheduler, cache);
        OfflinePlayerProvider offlinePlayerProvider = new com.janboerman.invsee.spigot.impl_1_21_5_R4.KnownPlayersProvider(plugin, scheduler);
        return new SetupImpl(platform, offlinePlayerProvider, lookup);
    }
}

class Impl_1_21_7 {
    static SetupImpl make(Plugin plugin, Scheduler scheduler, OpenSpectatorsCache cache) {
        NamesAndUUIDs lookup = new NamesAndUUIDs(plugin, scheduler, new LegacyProxy(plugin));
        InvseePlatform platform = new com.janboerman.invsee.spigot.impl_1_21_7_R5.InvseeImpl(plugin, lookup, scheduler, cache);
        OfflinePlayerProvider offlinePlayerProvider = new com.janboerman.invsee.spigot.impl_1_21_7_R5.KnownPlayersProvider(plugin, scheduler);
        return new SetupImpl(platform, offlinePlayerProvider, lookup);
    }
}

class Impl_1_21_9 {
    static SetupImpl make(Plugin plugin, Scheduler scheduler, OpenSpectatorsCache cache) {
        NamesAndUUIDs lookup = new NamesAndUUIDs(plugin, scheduler, new LegacyProxy(plugin));
        InvseePlatform platform = new com.janboerman.invsee.spigot.impl_1_21_9_R6.InvseeImpl(plugin, lookup, scheduler, cache);
        OfflinePlayerProvider offlinePlayerProvider = new com.janboerman.invsee.spigot.impl_1_21_9_R6.KnownPlayersProvider(plugin, scheduler);
        return new SetupImpl(platform, offlinePlayerProvider, lookup);
    }
}

class Impl_1_21_11 {
    static SetupImpl make(Plugin plugin, Scheduler scheduler, OpenSpectatorsCache cache) {
        NamesAndUUIDs lookup = new NamesAndUUIDs(plugin, scheduler, new LegacyProxy(plugin));
        InvseePlatform platform = new com.janboerman.invsee.spigot.impl_1_21_11_R7.InvseeImpl(plugin, lookup, scheduler, cache);
        OfflinePlayerProvider offlinePlayerProvider = new com.janboerman.invsee.spigot.impl_1_21_11_R7.KnownPlayersProvider(plugin, scheduler);
        return new SetupImpl(platform, offlinePlayerProvider, lookup);
    }
}

class Impl_Paper_1_21_11 {
    static SetupImpl make(Plugin plugin, Scheduler scheduler, OpenSpectatorsCache cache) {
        NamesAndUUIDs lookup = new NamesAndUUIDs(plugin, scheduler, new LegacyProxy(plugin));
        InvseePlatform platform = new com.janboerman.invsee.paper.impl_1_21_11.InvseeImpl(plugin, lookup, scheduler, cache);
        OfflinePlayerProvider offlinePlayerProvider = new com.janboerman.invsee.paper.impl_1_21_11.KnownPlayersProvider(plugin, scheduler);
        return new SetupImpl(platform, offlinePlayerProvider, lookup);
    }
}

class Impl_26_1_1 {
    static SetupImpl make(Plugin plugin, Scheduler scheduler, OpenSpectatorsCache cache) {
        NamesAndUUIDs lookup = new NamesAndUUIDs(plugin, scheduler, new LegacyProxy(plugin));
        InvseePlatform platform = new com.janboerman.invsee.spigot.impl_26_1_1.InvseeImpl(plugin, lookup, scheduler, cache);
        OfflinePlayerProvider offlinePlayerProvider = new com.janboerman.invsee.spigot.impl_26_1_1.KnownPlayersProvider(plugin, scheduler);
        return new SetupImpl(platform, offlinePlayerProvider, lookup);
    }
}

class Impl_Paper_26_1_1 {
    static SetupImpl make(Plugin plugin, Scheduler scheduler, OpenSpectatorsCache cache) {
        NamesAndUUIDs lookup = new NamesAndUUIDs(plugin, scheduler, new LegacyProxy(plugin));
        InvseePlatform platform = new com.janboerman.invsee.paper.impl_26_1_1.InvseeImpl(plugin, lookup, scheduler, cache);
        OfflinePlayerProvider offlinePlayerProvider = new com.janboerman.invsee.paper.impl_26_1_1.KnownPlayersProvider(plugin, scheduler);
        return new SetupImpl(platform, offlinePlayerProvider, lookup);
    }
}

class Impl_26_2 {
    static SetupImpl make(Plugin plugin, Scheduler scheduler, OpenSpectatorsCache cache) {
        NamesAndUUIDs lookup = new NamesAndUUIDs(plugin, scheduler, new LegacyProxy(plugin));
        InvseePlatform platform = new com.janboerman.invsee.spigot.impl_26_2.InvseeImpl(plugin, lookup, scheduler, cache);
        OfflinePlayerProvider offlinePlayerProvider = new com.janboerman.invsee.spigot.impl_26_2.KnownPlayersProvider(plugin, scheduler);
        return new SetupImpl(platform, offlinePlayerProvider, lookup);
    }
}

class Impl_Paper_26_2 {
    static SetupImpl make(Plugin plugin, Scheduler scheduler, OpenSpectatorsCache cache) {
        NamesAndUUIDs lookup = new NamesAndUUIDs(plugin, scheduler, new LegacyProxy(plugin));
        InvseePlatform platform = new com.janboerman.invsee.paper.impl_26_2.InvseeImpl(plugin, lookup, scheduler, cache);
        OfflinePlayerProvider offlinePlayerProvider = new com.janboerman.invsee.paper.impl_26_2.KnownPlayersProvider(plugin, scheduler);
        return new SetupImpl(platform, offlinePlayerProvider, lookup);
    }
}

class Impl_26_3 {
    static SetupImpl make(Plugin plugin, Scheduler scheduler, OpenSpectatorsCache cache) {
        NamesAndUUIDs lookup = new NamesAndUUIDs(plugin, scheduler, new LegacyProxy(plugin));
        InvseePlatform platform = new com.janboerman.invsee.spigot.impl_26_3.InvseeImpl(plugin, lookup, scheduler, cache);
        OfflinePlayerProvider offlinePlayerProvider = new com.janboerman.invsee.spigot.impl_26_3.KnownPlayersProvider(plugin, scheduler);
        return new SetupImpl(platform, offlinePlayerProvider, lookup);
    }
}

class Impl_Paper_26_3 {
    static SetupImpl make(Plugin plugin, Scheduler scheduler, OpenSpectatorsCache cache) {
        NamesAndUUIDs lookup = new NamesAndUUIDs(plugin, scheduler, new LegacyProxy(plugin));
        InvseePlatform platform = new com.janboerman.invsee.paper.impl_26_3.InvseeImpl(plugin, lookup, scheduler, cache);
        OfflinePlayerProvider offlinePlayerProvider = new com.janboerman.invsee.paper.impl_26_3.KnownPlayersProvider(plugin, scheduler);
        return new SetupImpl(platform, offlinePlayerProvider, lookup);
    }
}

class Impl_26_4 {
    static SetupImpl make(Plugin plugin, Scheduler scheduler, OpenSpectatorsCache cache) {
        Proxy proxy = new LegacyProxy(plugin);
        NamesAndUUIDs lookup = new NamesAndUUIDs(plugin, scheduler, proxy);
        InvseePlatform platform = new com.janboerman.invsee.spigot.impl_26_4.InvseeImpl(plugin, lookup, scheduler, cache);
        OfflinePlayerProvider offlinePlayerProvider = new com.janboerman.invsee.spigot.impl_26_4.KnownPlayersProvider(plugin, scheduler);
        return new SetupImpl(platform, offlinePlayerProvider, lookup);
    }
}

class Impl_Paper_26_4 {
    static SetupImpl make(Plugin plugin, Scheduler scheduler, OpenSpectatorsCache cache) {
        Proxy proxy = new com.janboerman.invsee.paper.impl_26_4.PaperProxy(plugin);
        NamesAndUUIDs lookup = new NamesAndUUIDs(plugin, scheduler, proxy);
        InvseePlatform platform = new com.janboerman.invsee.paper.impl_26_4.InvseeImpl(plugin, lookup, scheduler, cache);
        OfflinePlayerProvider offlinePlayerProvider = new com.janboerman.invsee.paper.impl_26_4.KnownPlayersProvider(plugin, scheduler);
        return new SetupImpl(platform, offlinePlayerProvider, lookup);
    }
}

class Impl_Glowstone {
    static SetupImpl make(Plugin plugin, Scheduler scheduler, OpenSpectatorsCache cache) {
        Proxy proxy = new LegacyProxy(plugin);
        NamesAndUUIDs lookup = new NamesAndUUIDs(plugin, scheduler, proxy);
        InvseePlatform platform = new com.janboerman.invsee.glowstone.InvseeImpl(plugin, lookup, scheduler, cache);
        OfflinePlayerProvider offlinePlayerProvider = new com.janboerman.invsee.glowstone.KnownPlayersProvider(plugin, scheduler);
        return new SetupImpl(platform, offlinePlayerProvider, lookup);
    }
}

//

class SetupImpl implements Setup {

    static SupportedServerSoftware<SetupProvider> SUPPORTED = new SupportedServerSoftware<>();
    static {
        SUPPORTED.registerSupportedVersion(ServerSoftware.CRAFTBUKKIT_1_8_8, Impl_1_8_8::make);
        SUPPORTED.registerSupportedVersion(ServerSoftware.CRAFTBUKKIT_1_12_2, Impl_1_12_2::make);
        SUPPORTED.registerSupportedVersion(ServerSoftware.CRAFTBUKKIT_1_16_5, Impl_1_16_5::make);
        SUPPORTED.registerSupportedVersion(ServerSoftware.CRAFTBUKKIT_1_17_1, Impl_1_17_1::make);
        SUPPORTED.registerSupportedVersion(ServerSoftware.CRAFTBUKKIT_1_18_2, Impl_1_18_2::make);
        SUPPORTED.registerSupportedVersion(ServerSoftware.CRAFTBUKKIT_1_19_4, Impl_1_19_4::make);
        SUPPORTED.registerSupportedVersion(Impl_1_20_1::make, ServerSoftware.CRAFTBUKKIT_1_20_1, new ServerSoftware(MinecraftPlatform.PAPER, MinecraftVersion._1_20_1));
        SUPPORTED.registerSupportedVersion(Impl_1_20_4::make, ServerSoftware.CRAFTBUKKIT_1_20_4, new ServerSoftware(MinecraftPlatform.PAPER, MinecraftVersion._1_20_4));
        SUPPORTED.registerSupportedVersion(Impl_1_20_6::make, ServerSoftware.CRAFTBUKKIT_1_20_6, new ServerSoftware(MinecraftPlatform.PAPER, MinecraftVersion._1_20_6));
        SUPPORTED.registerSupportedVersion(Impl_1_21::make, new ServerSoftware(MinecraftPlatform.CRAFTBUKKIT, MinecraftVersion._1_21), new ServerSoftware(MinecraftPlatform.PAPER, MinecraftVersion._1_21));
        SUPPORTED.registerSupportedVersion(Impl_1_21_1::make, ServerSoftware.CRAFTBUKKIT_1_21_1, new ServerSoftware(MinecraftPlatform.PAPER, MinecraftVersion._1_21_1));
        SUPPORTED.registerSupportedVersion(Impl_1_21_4::make, ServerSoftware.CRAFTBUKKIT_1_21_4, new ServerSoftware(MinecraftPlatform.PAPER, MinecraftVersion._1_21_4));
        SUPPORTED.registerSupportedVersion(Impl_1_21_5::make, ServerSoftware.CRAFTBUKKIT_1_21_5, new ServerSoftware(MinecraftPlatform.PAPER, MinecraftVersion._1_21_5));
        SUPPORTED.registerSupportedVersion(Impl_1_21_7::make, ServerSoftware.CRAFTBUKKIT_1_21_7, ServerSoftware.CRAFTBUKKIT_1_21_8, new ServerSoftware(MinecraftPlatform.PAPER, MinecraftVersion._1_21_7), new ServerSoftware(MinecraftPlatform.PAPER, MinecraftVersion._1_21_8));
        SUPPORTED.registerSupportedVersion(Impl_1_21_9::make, ServerSoftware.CRAFTBUKKIT_1_21_9, ServerSoftware.CRAFTBUKKIT_1_21_10, new ServerSoftware(MinecraftPlatform.PAPER, MinecraftVersion._1_21_9), new ServerSoftware(MinecraftPlatform.PAPER, MinecraftVersion._1_21_10));
        SUPPORTED.registerSupportedVersion(Impl_1_21_11::make, ServerSoftware.CRAFTBUKKIT_1_21_11);
        SUPPORTED.registerSupportedVersion(Impl_Paper_1_21_11::make, ServerSoftware.PAPER_1_21_11);
        SUPPORTED.registerSupportedVersion(Impl_26_1_1::make, ServerSoftware.CRAFTBUKKIT_26_1_1, ServerSoftware.CRAFTBUKKIT_26_1_2, ServerSoftware.CRAFTBUKKIT_26_1);
        SUPPORTED.registerSupportedVersion(Impl_Paper_26_1_1::make, ServerSoftware.PAPER_26_1_1, ServerSoftware.PAPER_26_1_2);
        SUPPORTED.registerSupportedVersion(Impl_26_2::make, ServerSoftware.CRAFTBUKKIT_26_2);
        SUPPORTED.registerSupportedVersion(Impl_Paper_26_2::make, ServerSoftware.PAPER_26_2);
        SUPPORTED.registerSupportedVersion(Impl_26_3::make, ServerSoftware.CRAFTBUKKIT_26_3);
        SUPPORTED.registerSupportedVersion(Impl_Paper_26_3::make, ServerSoftware.PAPER_26_3);
        SUPPORTED.registerSupportedVersion(Impl_26_4::make, ServerSoftware.CRAFTBUKKIT_26_4, ServerSoftware.CRAFTBUKKIT_26_4_1);
        SUPPORTED.registerSupportedVersion(Impl_Paper_26_4::make, ServerSoftware.PAPER_26_4, ServerSoftware.PAPER_26_4_1);

        final SetupProvider glowstoneProver = Impl_Glowstone::make;
        final MinecraftVersion[] minecraftVersions = MinecraftVersion.values();
        for (int idx = MinecraftVersion._1_8.ordinal(); idx < MinecraftVersion._1_12_2.ordinal(); idx ++) {
            SUPPORTED.registerSupportedVersion(new ServerSoftware(MinecraftPlatform.GLOWSTONE, minecraftVersions[idx]), glowstoneProver);
        }
    }

    private final InvseePlatform platform;
    private final OfflinePlayerProvider offlinePlayerProvider;
    private final NamesAndUUIDs namesAndUUIDs;

    SetupImpl(InvseePlatform platform, OfflinePlayerProvider offlinePlayerProvider, NamesAndUUIDs namesAndUUIDs) {
        this.platform = platform;
        this.offlinePlayerProvider = offlinePlayerProvider;
        this.namesAndUUIDs = namesAndUUIDs;
    }

    @Override
    public InvseePlatform platform() {
        return platform;
    }

    @Override
    public OfflinePlayerProvider offlinePlayerProvider() {
        return offlinePlayerProvider;
    }

    @Override
    public NamesAndUUIDs namesAndUUIDs() {
        return namesAndUUIDs;
    }
}

interface SetupProvider {
    public Setup provide(Plugin plugin, Scheduler scheduler, OpenSpectatorsCache cache);
}