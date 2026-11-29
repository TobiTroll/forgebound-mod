package dev.forgebound.item;

import dev.forgebound.forging.MythicSword;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ToolMaterial;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.world.World;

import java.util.List;

/** Mythisches Schwert: Geschichte, Faehigkeit und Preis stehen im Tooltip; die Faehigkeit wirkt serverseitig. */
public class MythicSwordItem extends ForgedSwordItem {
	private final MythicSword definition;

	public MythicSwordItem(ToolMaterial material, Settings settings, MythicSword definition) {
		super(material, settings);
		this.definition = definition;
	}

	@Override
	public void appendTooltip(ItemStack stack, Item.TooltipContext context, List<Text> tooltip, TooltipType type) {
		super.appendTooltip(stack, context, tooltip, type);
		String key = definition.translationKey();
		for (int i = 1; i <= 4; i++) {
			tooltip.add(Text.translatable(key + ".story." + i).formatted(Formatting.DARK_GRAY, Formatting.ITALIC));
		}
		tooltip.add(Text.translatable(key + ".ability").formatted(definition.color()));
		tooltip.add(Text.translatable(key + ".trade").formatted(Formatting.RED));
	}

	@Override
	public boolean postHit(ItemStack stack, LivingEntity target, LivingEntity attacker) {
		boolean result = super.postHit(stack, target, attacker);
		if (!attacker.getWorld().isClient) {
			definition.onHit(target, attacker);
		}
		return result;
	}

	@Override
	public void inventoryTick(ItemStack stack, World world, Entity entity, int slot, boolean selected) {
		super.inventoryTick(stack, world, entity, slot, selected);
		// Preis des Blutmonds: wer ihn haelt, verliert langsam Leben (nie unter 2 Herzen).
		if (definition == MythicSword.BLOODMOON && !world.isClient && selected
				&& entity instanceof ServerPlayerEntity player
				&& world.getTime() % 60 == 0 && player.getHealth() > 4.0F) {
			player.damage(world.getDamageSources().magic(), 1.0F);
		}
	}
}
