package com.janboerman.invsee.spigot.addon.give.impl_26_4;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.CommandSyntaxException;

import net.minecraft.commands.arguments.item.ItemInput;

final class ItemParser {

    private ItemParser() {
    }

    static ItemInput parseItemType(String text) throws CommandSyntaxException {
        // Could be using CraftItemFactory to create an ItemStack from a string directly?
        var parser = new net.minecraft.commands.arguments.item.ItemParser(PaperSupport.getDefaultRegistry());
        ItemInput itemInput = parser.parse(new StringReader(text));
        return itemInput;
    }
}
