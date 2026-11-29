package dev.forgebound.item;

import dev.forgebound.ForgeboundMod;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.ArmorMaterial;
import net.minecraft.item.Items;
import net.minecraft.recipe.Ingredient;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

/**
 * Eigene Ruestungsmaterialien. Aurorit liegt ueber Netherit; Titanplate und Drakescale gehoeren den
 * mythischen Ruestungssets. Texturen: textures/models/armor/<name>_layer_1 und _layer_2.
 */
public final class ModArmorMaterials {
	private ModArmorMaterials() {
	}

	public static final RegistryEntry<ArmorMaterial> AURORIT = register("aurorit", defense(3, 7, 9, 4), 22, 4.0F, 0.15F,
			() -> Ingredient.ofItems(ModItems.AURORIT_INGOT));
	public static final RegistryEntry<ArmorMaterial> TITANPLATE = register("titanplate", defense(6, 9, 12, 7), 25, 2.5F, 0.10F,
			() -> Ingredient.ofItems(Items.NETHER_STAR));
	public static final RegistryEntry<ArmorMaterial> DRAKESCALE = register("drakescale", defense(4, 7, 9, 5), 25, 1.25F, 0.05F,
			() -> Ingredient.ofItems(Items.NETHER_STAR));

	private static Map<ArmorItem.Type, Integer> defense(int boots, int leggings, int chestplate, int helmet) {
		Map<ArmorItem.Type, Integer> map = new EnumMap<>(ArmorItem.Type.class);
		map.put(ArmorItem.Type.BOOTS, boots);
		map.put(ArmorItem.Type.LEGGINGS, leggings);
		map.put(ArmorItem.Type.CHESTPLATE, chestplate);
		map.put(ArmorItem.Type.HELMET, helmet);
		map.put(ArmorItem.Type.BODY, 12);
		return map;
	}

	private static RegistryEntry<ArmorMaterial> register(String name, Map<ArmorItem.Type, Integer> defense,
																 int enchantability, float toughness, float knockbackResistance,
																 Supplier<Ingredient> repair) {
		Identifier id = ForgeboundMod.id(name);
		ArmorMaterial material = new ArmorMaterial(
				defense,
				enchantability,
				SoundEvents.ITEM_ARMOR_EQUIP_NETHERITE,
				repair,
				List.of(new ArmorMaterial.Layer(id)),
				toughness,
				knockbackResistance
		);
		return Registry.registerReference(Registries.ARMOR_MATERIAL, id, material);
	}
}
