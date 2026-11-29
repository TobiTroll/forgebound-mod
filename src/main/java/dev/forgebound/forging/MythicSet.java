package dev.forgebound.forging;

import dev.forgebound.ForgeboundMod;
import dev.forgebound.item.ModArmorMaterials;
import net.minecraft.component.type.AttributeModifierSlot;
import net.minecraft.component.type.AttributeModifiersComponent;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.item.ArmorMaterial;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Formatting;

/**
 * Die zwei mythischen Ruestungssets. Sie entstehen beim Schmieden mit jedem Rohstoff, wenn die
 * Stufe Mythisch gewuerfelt wird, sind unzerbrechlich und haben extreme Werte mit einem Preis
 * ("Trade"). Ruestungswerte je Teil, Reihenfolge: Helm, Brustplatte, Hose, Stiefel.
 */
public enum MythicSet {
	TITANPLATE("titanplate", Formatting.GOLD, new double[]{7.0, 12.0, 9.0, 6.0}, 2.5, 0.10),
	DRAKESCALE("drakescale", Formatting.GREEN, new double[]{5.0, 9.0, 7.0, 4.0}, 1.25, 0.05);

	private final String id;
	private final Formatting color;
	private final double[] armor;
	private final double toughness;
	private final double knockbackResistance;

	MythicSet(String id, Formatting color, double[] armor, double toughness, double knockbackResistance) {
		this.id = id;
		this.color = color;
		this.armor = armor;
		this.toughness = toughness;
		this.knockbackResistance = knockbackResistance;
	}

	public String id() {
		return id;
	}

	public Formatting color() {
		return color;
	}

	public String translationKey() {
		return "mythic.forgebound." + id;
	}

	public RegistryEntry<ArmorMaterial> armorMaterial() {
		return this == TITANPLATE ? ModArmorMaterials.TITANPLATE : ModArmorMaterials.DRAKESCALE;
	}

	public static MythicSet byId(String id) {
		for (MythicSet set : values()) {
			if (set.id.equals(id)) {
				return set;
			}
		}
		return null;
	}

	/** Haengt alle Modifikatoren eines Teils an: Ruestung, Zaehigkeit, Rueckstoss und den Preis des Sets. */
	public void addModifiers(AttributeModifiersComponent.Builder builder, AttributeModifierSlot slot, String slotName, Gear gear) {
		builder.add(EntityAttributes.GENERIC_ARMOR, mod("armor", slotName, armor[gear.ordinal() - 1], EntityAttributeModifier.Operation.ADD_VALUE), slot);
		builder.add(EntityAttributes.GENERIC_ARMOR_TOUGHNESS, mod("toughness", slotName, toughness, EntityAttributeModifier.Operation.ADD_VALUE), slot);
		builder.add(EntityAttributes.GENERIC_KNOCKBACK_RESISTANCE, mod("knockback", slotName, knockbackResistance, EntityAttributeModifier.Operation.ADD_VALUE), slot);
		if (this == TITANPLATE) {
			// Preis: schwer und traege (4 Teile: -24 % Lauftempo, -16 % Angriffstempo)
			builder.add(EntityAttributes.GENERIC_MOVEMENT_SPEED, mod("move", slotName, -0.06, EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE), slot);
			builder.add(EntityAttributes.GENERIC_ATTACK_SPEED, mod("attack_speed", slotName, -0.04, EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE), slot);
		} else {
			// Staerke: viel Leben und fast feuerfest. Preis: weniger Schaden und langsamer (4 Teile: -3 Schaden, -12 % Lauftempo)
			builder.add(EntityAttributes.GENERIC_MAX_HEALTH, mod("health", slotName, 4.0, EntityAttributeModifier.Operation.ADD_VALUE), slot);
			builder.add(EntityAttributes.GENERIC_BURNING_TIME, mod("burning", slotName, -0.25, EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE), slot);
			builder.add(EntityAttributes.GENERIC_ATTACK_DAMAGE, mod("damage", slotName, -0.75, EntityAttributeModifier.Operation.ADD_VALUE), slot);
			builder.add(EntityAttributes.GENERIC_MOVEMENT_SPEED, mod("move", slotName, -0.03, EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE), slot);
		}
	}

	private EntityAttributeModifier mod(String what, String slotName, double value, EntityAttributeModifier.Operation operation) {
		return new EntityAttributeModifier(ForgeboundMod.id("mythic_" + id + "_" + what + "_" + slotName), value, operation);
	}
}
