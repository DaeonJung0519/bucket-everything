package io.github.daeonjung0519.bucketeverything;

import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.util.Rarity;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.ItemGroups;

public class ModItems {
    public static void initialize() {
        // Initializer
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.TOOLS)
                .register(entries -> entries.add(NULL_ITEM));
    }

    public static final Item NULL_ITEM = registerItem(
            "null_item",
            new Item(new Item.Settings()
                    .maxCount(1)
                    .rarity(Rarity.COMMON))
    );

    private static Item registerItem(String name, Item item) {
        return Registry.register(
                Registries.ITEM,
                Identifier.of(BucketEverything.MOD_ID, name),
                item
        );
    }
}
