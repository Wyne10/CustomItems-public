package me.wyne.customitems.activator.condition

import me.wyne.customitems.item.CustomItem
import org.bukkit.Material
import org.bukkit.entity.Player
import org.bukkit.event.Event
import org.bukkit.event.block.BlockEvent
import org.bukkit.inventory.ItemStack

class BlockTypeCondition(key: String, types: Set<Material>) : ActivatorCondition<Set<Material>>(key, types) {
    override fun appliesTo(event: Event) = event is BlockEvent

    override fun isApplicable(event: Event, player: Player, customItem: CustomItem, item: ItemStack): Boolean {
        event as BlockEvent
        return event.block.type in value
    }
}

class BlockMetaCondition(key: String, meta: Set<String>) : ActivatorCondition<Set<String>>(key, meta) {
    override fun appliesTo(event: Event) = event is BlockEvent

    override fun isApplicable(event: Event, player: Player, customItem: CustomItem, item: ItemStack): Boolean {
        event as BlockEvent
        return value.any { event.block.hasMetadata(it) }
    }
}
