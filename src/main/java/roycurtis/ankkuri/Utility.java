package roycurtis.ankkuri;

import com.google.common.collect.ImmutableMap;
import org.bukkit.Material;
import org.bukkit.entity.Boat;
import org.bukkit.inventory.ItemStack;

import java.util.EnumSet;
import java.util.Map;
import java.util.Set;

/** Static class for utility methods */
public class Utility
{
    /** Maps boat variants to their boat item equivalents */
    private final static Map<Boat.Type, Material> BOATS = ImmutableMap
        .<Boat.Type, Material> builder()
        .put(Boat.Type.OAK,      Material.OAK_BOAT)
        .put(Boat.Type.SPRUCE,   Material.SPRUCE_BOAT)
        .put(Boat.Type.BIRCH,    Material.BIRCH_BOAT)
        .put(Boat.Type.JUNGLE,   Material.JUNGLE_BOAT)
        .put(Boat.Type.ACACIA,   Material.ACACIA_BOAT)
        .put(Boat.Type.DARK_OAK, Material.DARK_OAK_BOAT)
        .put(Boat.Type.MANGROVE, Material.MANGROVE_BOAT)
        .put(Boat.Type.CHERRY,   Material.CHERRY_BOAT)
        .put(Boat.Type.BAMBOO,   Material.BAMBOO_RAFT)
        .build();

    /** All item materials that count as boats (incl. chest boats and bamboo rafts) */
    private final static Set<Material> BOAT_ITEMS = EnumSet.of(
        Material.OAK_BOAT, Material.SPRUCE_BOAT, Material.BIRCH_BOAT,
        Material.JUNGLE_BOAT, Material.ACACIA_BOAT, Material.DARK_OAK_BOAT,
        Material.MANGROVE_BOAT, Material.CHERRY_BOAT, Material.BAMBOO_RAFT,
        Material.OAK_CHEST_BOAT, Material.SPRUCE_CHEST_BOAT, Material.BIRCH_CHEST_BOAT,
        Material.JUNGLE_CHEST_BOAT, Material.ACACIA_CHEST_BOAT, Material.DARK_OAK_CHEST_BOAT,
        Material.MANGROVE_CHEST_BOAT, Material.CHERRY_CHEST_BOAT, Material.BAMBOO_CHEST_RAFT
    );

    /** Gets a single boat item matching the given boat */
    public static ItemStack boatToItemStack(Boat boat)
    {
        return new ItemStack( BOATS.get( boat.getBoatType() ), 1 );
    }

    /** Returns true if item is a boat, false if not or if null */
    public static boolean isBoatItem(ItemStack item)
    {
        return item != null && BOAT_ITEMS.contains( item.getType() );
    }

    /** Checks if given block type is valid for boats; allows air to compensate for waterfalls */
    public static boolean isSailableBlock(Material material)
    {
        return material == Material.WATER
            || material == Material.AIR;
    }

    /** Checks if given block type is icy */
    public static boolean isIcyBlock(Material material)
    {
        return material == Material.ICE
            || material == Material.PACKED_ICE
            || material == Material.BLUE_ICE
            || material == Material.FROSTED_ICE;
    }
}
