package dev.forgebound.forging;

import dev.forgebound.ForgeboundMod;
import net.minecraft.component.type.AttributeModifierSlot;
import net.minecraft.component.type.AttributeModifiersComponent;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LightningEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.mob.Monster;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Formatting;
import net.minecraft.util.math.Vec3d;

/**
 * Die drei mythischen Schwerter. Sie entstehen beim Schmieden mit jedem Rohstoff, wenn die Stufe
 * Mythisch gewuerfelt wird, sind unzerbrechlich und haben sehr hohen Schaden mit einem
 * deutlichen Preis ("Trade"). Namen, Geschichten und Faehigkeiten sind eigene Erfindungen;
 * die Texte stehen in den Sprachdateien (mythic.forgebound.<id>.story.1 bis 4, .ability, .trade).
 */
public enum MythicSword {
	WORLDBREAKER("worldbreaker", 20.0, -3.4, Formatting.GOLD),
	BLOODMOON("bloodmoon", 16.0, -2.0, Formatting.DARK_RED),
	STARSHARD("starshard", 18.0, -2.8, Formatting.AQUA);

	private final String id;
	private final double damage;
	private final double attackSpeed;
	private final Formatting color;

	MythicSword(String id, double damage, double attackSpeed, Formatting color) {
		this.id = id;
		this.damage = damage;
		this.attackSpeed = attackSpeed;
		this.color = color;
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

	public static MythicSword byId(String id) {
		for (MythicSword sword : values()) {
			if (sword.id.equals(id)) {
				return sword;
			}
		}
		return null;
	}

	/** Attribut-Modifikatoren in der Haupthand: Schaden, Tempo und der Preis (Trade) der Klinge. */
	public AttributeModifiersComponent buildModifiers() {
		AttributeModifiersComponent.Builder builder = AttributeModifiersComponent.builder();
		AttributeModifierSlot hand = AttributeModifierSlot.MAINHAND;
		builder.add(EntityAttributes.GENERIC_ATTACK_DAMAGE, new EntityAttributeModifier(
				ForgeboundMod.id("mythic_damage_" + id), damage, EntityAttributeModifier.Operation.ADD_VALUE), hand);
		builder.add(EntityAttributes.GENERIC_ATTACK_SPEED, new EntityAttributeModifier(
				ForgeboundMod.id("mythic_speed_" + id), attackSpeed, EntityAttributeModifier.Operation.ADD_VALUE), hand);
		if (this == WORLDBREAKER) {
			builder.add(EntityAttributes.GENERIC_MAX_HEALTH, new EntityAttributeModifier(
					ForgeboundMod.id("mythic_health_" + id), -6.0, EntityAttributeModifier.Operation.ADD_VALUE), hand);
			builder.add(EntityAttributes.GENERIC_MOVEMENT_SPEED, new EntityAttributeModifier(
					ForgeboundMod.id("mythic_move_" + id), -0.10, EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE), hand);
		}
		return builder.build();
	}

	/** Faehigkeit bei einem Treffer (nur serverseitig). */
	public void onHit(LivingEntity target, LivingEntity attacker) {
		if (!(target.getWorld() instanceof ServerWorld world)) {
			return;
		}
		switch (this) {
			case WORLDBREAKER -> {
				world.spawnParticles(ParticleTypes.EXPLOSION, target.getX(), target.getY() + 0.2, target.getZ(), 3, 0.8, 0.1, 0.8, 0.0);
				world.playSound(null, target.getBlockPos(), SoundEvents.ENTITY_IRON_GOLEM_ATTACK, SoundCategory.PLAYERS, 1.0F, 0.6F);
				for (LivingEntity near : world.getEntitiesByClass(LivingEntity.class, target.getBoundingBox().expand(4.0),
						entity -> entity != attacker && entity != target && entity.isAlive() && entity instanceof Monster)) {
					extraDamage(world, attacker, near, 8.0F);
					near.takeKnockback(0.8, attacker.getX() - near.getX(), attacker.getZ() - near.getZ());
				}
			}
			case BLOODMOON -> {
				attacker.heal(3.0F);
				world.spawnParticles(ParticleTypes.DAMAGE_INDICATOR, target.getX(), target.getBodyY(0.6), target.getZ(), 8, 0.3, 0.5, 0.3, 0.1);
			}
			case STARSHARD -> {
				if (attacker.getRandom().nextFloat() < 0.25F) {
					LightningEntity bolt = EntityType.LIGHTNING_BOLT.create(world);
					if (bolt != null) {
						bolt.refreshPositionAfterTeleport(Vec3d.ofBottomCenter(target.getBlockPos()));
						bolt.setCosmetic(true);
						world.spawnEntity(bolt);
					}
					extraDamage(world, attacker, target, 10.0F);
				}
				if (attacker instanceof PlayerEntity player) {
					player.addExhaustion(3.0F);
				}
			}
		}
	}

	/** Zusatzschaden direkt nach dem Treffer; setzt die Schutzzeit des Ziels kurz zurueck, damit er ankommt. */
	private static void extraDamage(ServerWorld world, LivingEntity attacker, LivingEntity target, float amount) {
		target.timeUntilRegen = 0;
		target.damage(world.getDamageSources().indirectMagic(attacker, attacker), amount);
	}
}
