package dev.forgebound.item;

import dev.forgebound.forging.MythicSet;
import net.minecraft.item.ArmorMaterial;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

import java.util.List;

/** Mythisches Ruestungsteil: Geschichte, Bonus und Preis des Sets stehen im Tooltip. */
public class MythicArmorItem extends ForgedArmorItem {
	private final MythicSet set;

	public MythicArmorItem(RegistryEntry<ArmorMaterial> material, Type type, Settings settings, MythicSet set) {
		super(material, type, settings);
		this.set = set;
	}

	@Override
	public void appendTooltip(ItemStack stack, Item.TooltipContext context, List<Text> tooltip, TooltipType type) {
		super.appendTooltip(stack, context, tooltip, type);
		String key = set.translationKey();
		for (int i = 1; i <= 4; i++) {
			tooltip.add(Text.translatable(key + ".story." + i).formatted(Formatting.DARK_GRAY, Formatting.ITALIC));
		}
		tooltip.add(Text.translatable(key + ".bonus").formatted(set.color()));
		tooltip.add(Text.translatable(key + ".trade").formatted(Formatting.RED));
	}
}
