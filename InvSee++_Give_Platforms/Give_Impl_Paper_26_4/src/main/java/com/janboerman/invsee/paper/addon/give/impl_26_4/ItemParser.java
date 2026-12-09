package com.janboerman.invsee.paper.addon.give.impl_26_4;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.item.ItemArgument;
import net.minecraft.commands.arguments.item.ItemInput;
import net.minecraft.core.HolderLookup;
import org.bukkit.craftbukkit.CraftRegistry;
import org.bukkit.craftbukkit.inventory.CraftItemFactory;

final class ItemParser {

    private ItemParser() {
    }

    static ItemInput parseItemType(String text) throws CommandSyntaxException {
        // Could be using CraftItemFactory to create an ItemStack from a string directly?
        var parser = new net.minecraft.commands.arguments.item.ItemParser(CraftRegistry.getMinecraftRegistry());
        ItemInput itemInput = parser.parse(new StringReader(text));
        return itemInput;
    }
}
