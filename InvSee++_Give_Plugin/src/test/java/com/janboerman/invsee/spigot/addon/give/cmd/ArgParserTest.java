package com.janboerman.invsee.spigot.addon.give.cmd;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ArgParserTest {

    private static String itemType(String... args) {
        return ArgParser.splitArguments(ArgParser.determineFormat(args).get(), args).get(ArgType.ITEM_TYPE);
    }

    @Test
    public void itemTypeWithoutAmountKeepsAllArguments() {
        assertEquals("diamond", itemType("Bob", "diamond"));
        assertEquals("stick[custom_name='My Stick']", itemType("Bob", "stick[custom_name='My", "Stick']"));
        assertEquals("diamond lots", itemType("Bob", "diamond", "lots"));
    }
}
