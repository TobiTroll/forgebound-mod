package dev.forgebound.forging;

/** Welches mythische Stueck ein Gegenstand ist: entweder ein Schwert (sword) oder ein Ruestungsteil (set und gear). */
public record MythicInfo(MythicSword sword, MythicSet set, Gear gear) {
}
