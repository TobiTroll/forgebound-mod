package dev.forgebound.item;

import dev.forgebound.ForgeboundMod;
import dev.forgebound.block.ModBlocks;
import dev.forgebound.forging.ForgeMaterial;
import dev.forgebound.forging.Gear;
import dev.forgebound.forging.GearInfo;
import dev.forgebound.forging.MythicInfo;
import dev.forgebound.forging.MythicSet;
import dev.forgebound.forging.MythicSword;
import dev.forgebound.quality.ItemQuality;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.UnbreakableComponent;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.SwordItem;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Rarity;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;

public final class ModItems {
	private ModItems() {
	}

	private static final Map<ForgeMaterial, Map<Gear, Item>> GEAR = new EnumMap<>(ForgeMaterial.class);
	private static final Map<Item, GearInfo> INFO = new HashMap<>();
	private static final Map<MythicSword, Item> MYTHIC_SWORDS = new EnumMap<>(MythicSword.class);
	private static final Map<MythicSet, Map<Gear, Item>> MYTHIC_ARMOR = new EnumMap<>(MythicSet.class);
	private static final Map<Item, MythicInfo> MYTHIC_INFO = new HashMap<>();

	public static final Item FORGING_STATION = Registry.register(
			Registries.ITEM,
			ForgeboundMod.id("forging_station"),
			new BlockItem(ModBlocks.FORGING_STATION, new Item.Settings())
	);

	public static final Item AURORIT_ORE = Registry.register(
			Registries.ITEM,
			ForgeboundMod.id("aurorit_ore"),
			new BlockItem(ModBlocks.AURORIT_ORE, new Item.Settings())
	);

	public static final Item DEEPSLATE_AURORIT_ORE = Registry.register(
			Registries.ITEM,
			ForgeboundMod.id("deepslate_aurorit_ore"),
			new BlockItem(ModBlocks.DEEPSLATE_AURORIT_ORE, new Item.Settings())
	);

	public static final Item RAW_AURORIT = Registry.register(
			Registries.ITEM,
			ForgeboundMod.id("raw_aurorit"),
			new Item(new Item.Settings())
	);

	public static final Item AURORIT_INGOT = Registry.register(
			Registries.ITEM,
			ForgeboundMod.id("aurorit_ingot"),
			new Item(new Item.Settings())
	);

	public static final Item AWAKENING_STONE = Registry.register(
			Registries.ITEM,
			ForgeboundMod.id("awakening_stone"),
			new AwakeningStoneItem(new Item.Settings().maxCount(16))
	);

	static {
		for (ForgeMaterial material : ForgeMaterial.values()) {
			Map<Gear, Item> items = new EnumMap<>(Gear.class);
			for (Gear gear : Gear.values()) {
				if (!material.supports(gear)) {
					continue;
				}
				Item.Settings settings = new Item.Settings().component(ModComponents.QUALITY, ItemQuality.COMMON);
				if (material == ForgeMaterial.NETHERITE || material == ForgeMaterial.AURORIT) {
					settings.fireproof();
				}
				Item item;
				if (gear.isArmor()) {
					settings.maxDamage(gear.armorType().getMaxDamage(material.armorDurability()));
					item = new ForgedArmorItem(material.armorMaterial(), gear.armorType(), settings);
				} else {
					settings.attributeModifiers(SwordItem.createAttributeModifiers(material.toolMaterial(), 3, -2.4F));
					item = new ForgedSwordItem(material.toolMaterial(), settings);
				}
				Item registered = Registry.register(
						Registries.ITEM,
						ForgeboundMod.id("forged_" + material.id() + "_" + gear.id()),
						item
				);
				items.put(gear, registered);
				INFO.put(registered, new GearInfo(material, gear));
			}
			GEAR.put(material, items);
		}

		// Mythische Schwerter (nur durch Schmieden zu bekommen, unzerbrechlich)
		for (MythicSword sword : MythicSword.values()) {
			Item.Settings settings = new Item.Settings()
					.rarity(Rarity.EPIC)
					.fireproof()
					.component(ModComponents.QUALITY, ItemQuality.MYTHIC)
					.component(DataComponentTypes.UNBREAKABLE, new UnbreakableComponent(true))
					.attributeModifiers(sword.buildModifiers());
			Item registered = Registry.register(
					Registries.ITEM,
					ForgeboundMod.id("mythic_" + sword.id()),
					new MythicSwordItem(ModToolMaterials.MYTHIC, settings, sword)
			);
			MYTHIC_SWORDS.put(sword, registered);
			MYTHIC_INFO.put(registered, new MythicInfo(sword, null, Gear.SWORD));
		}

		// Mythische Ruestungssets
		for (MythicSet set : MythicSet.values()) {
			Map<Gear, Item> pieces = new EnumMap<>(Gear.class);
			for (Gear gear : Gear.values()) {
				if (!gear.isArmor()) {
					continue;
				}
				Item.Settings settings = new Item.Settings()
						.rarity(Rarity.EPIC)
						.fireproof()
						.component(ModComponents.QUALITY, ItemQuality.MYTHIC)
						.component(DataComponentTypes.UNBREAKABLE, new UnbreakableComponent(true));
				Item registered = Registry.register(
						Registries.ITEM,
						ForgeboundMod.id("mythic_" + set.id() + "_" + gear.id()),
						new MythicArmorItem(set.armorMaterial(), gear.armorType(), settings, set)
				);
				pieces.put(gear, registered);
				MYTHIC_INFO.put(registered, new MythicInfo(null, set, gear));
			}
			MYTHIC_ARMOR.put(set, pieces);
		}
	}

	/** Gibt null zurueck, wenn es die Kombination nicht gibt (z. B. Stein-Ruestung). */
	public static Item gear(ForgeMaterial material, Gear gear) {
		Map<Gear, Item> items = GEAR.get(material);
		return items == null ? null : items.get(gear);
	}

	public static Item sword(ForgeMaterial material) {
		return gear(material, Gear.SWORD);
	}

	public static Item mythicSword(MythicSword sword) {
		return MYTHIC_SWORDS.get(sword);
	}

	public static Item mythicArmor(MythicSet set, Gear gear) {
		return MYTHIC_ARMOR.get(set).get(gear);
	}

	/** Gibt null zurueck, wenn der Gegenstand kein geschmiedetes Stueck ist. */
	public static GearInfo info(Item item) {
		return INFO.get(item);
	}

	/** Gibt null zurueck, wenn der Gegenstand kein mythisches Stueck ist. */
	public static MythicInfo mythicInfo(Item item) {
		return MYTHIC_INFO.get(item);
	}

	public static void register() {
		ItemGroupEvents.modifyEntriesEvent(ItemGroups.FUNCTIONAL).register(entries -> entries.add(FORGING_STATION));
		ItemGroupEvents.modifyEntriesEvent(ItemGroups.TOOLS).register(entries -> entries.add(AWAKENING_STONE));
		ItemGroupEvents.modifyEntriesEvent(ItemGroups.NATURAL).register(entries -> {
			entries.add(AURORIT_ORE);
			entries.add(DEEPSLATE_AURORIT_ORE);
		});
		ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(entries -> {
			entries.add(RAW_AURORIT);
			entries.add(AURORIT_INGOT);
		});
		ItemGroupEvents.modifyEntriesEvent(ItemGroups.COMBAT).register(entries -> {
			for (Map<Gear, Item> items : GEAR.values()) {
				for (Item item : items.values()) {
					entries.add(item);
				}
			}
			for (Item item : MYTHIC_SWORDS.values()) {
				entries.add(item);
			}
			for (Map<Gear, Item> pieces : MYTHIC_ARMOR.values()) {
				for (Item item : pieces.values()) {
					entries.add(item);
				}
			}
		});
	}
}
