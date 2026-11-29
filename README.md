# Forgebound

Fabric-Mod fuer **Minecraft 1.21.1** rund ums Schmieden, einzigartige Ausruestung, Klassen, Skills und Quests. Eigenstaendige, von Schmiede-MMORPGs inspirierte Umsetzung mit eigenen Namen, Texten und Werten.

**Status:** Entwurf, Phase 8 (Prototyp).

## Download

Fertige Jar-Dateien liegen unter [Releases](../../releases). Voraussetzungen: Minecraft 1.21.1, Fabric Loader ab 0.16.14, Fabric API, Java 21.

## Spielablauf

1. **Schmiedestation** herstellen (Handwerkstisch: oben `III` Eisenbarren, Mitte `_S_`, unten `SSS`, S = glatter Stein). Sie sieht aus wie ein Amboss und wird wie einer gedreht.
2. Rechtsklick oeffnet das Schmiedemenue.
3. **Material waehlen:** Stein (nur Schwert), Eisen, Gold, Diamant, Netherit oder Aurorit.
4. **Ausruestungsart waehlen:** Schwert, Helm, Brustplatte, Hose oder Stiefel (Symbole unter dem Minigame). Kosten stehen am Materialknopf; das Schwert braucht zusaetzlich 1 Stock.
5. **Minigame:** 5 Hammerschlaege. Ein Marker wandert ueber die Leiste, schlage zu (Knopf oder Leertaste), wenn er in der Zielzone ist. Perfekt 3, Gut 2, Okay 1, Daneben 0 Punkte.
6. Rechts stehen die **Chancen** auf Normal, Selten, Episch, Legendaer, Einzigartig und Mythisch. Sie steigen mit Treffern, Schmiedelevel, **Glueck** und Material.
7. **Enthuellung:** Nach dem Minigame kommt das Stueck nicht ins Inventar. Auf dem Amboss laeuft eine Animation, die mit der Seltenheit groesser wird (Funken, farbige Lichtstrahlen, Blitze, bei Mythisch ein Strahl bis in den Himmel mit Drachengebruell und Server-Nachricht). Danach schwebt das Stueck ueber dem Amboss. Rechtsklick sammelt es ein.
8. Jedes Schmieden gibt **Schmiede-Erfahrung**. Mit steigendem Level (bis 20) werden die Zielzonen breiter und die Chancen besser.

## Glueck

Das **Glueck**-Attribut (aus dem Glueck-Stat, der Klasse Bergmann oder anderen Quellen) verbessert die Chancen auf hoehere Seltenheiten beim Schmieden. Es zaehlt wie ein Qualitaetsbonus, den du im Menue an den Chancen siehst. Auf **Mythisch** hat es keinen Einfluss.

## Mythische Stuecke

Die hoechste Stufe **Mythisch** hat eine feste Chance von **0,5 %** pro Schmiedevorgang, egal welches Glueck oder Schmiedelevel du hast, und ist erst **ab Schmiedelevel 10** moeglich. Sie funktioniert mit **jedem Rohstoff**; es gibt dafuer keine eigenen Erze. Es kommt immer ein Stueck der gewaehlten Ausruestungsart heraus:

- **Schwerter** (unzerbrechlich, alle mit eigener Geschichte, Faehigkeit und Preis):
  - **Weltenspalter:** 20 Angriffsschaden, sehr langsam, Druckwelle auf feindliche Mobs; Preis: -6 max. Leben und -10 % Tempo in der Hand.
  - **Blutmond:** 16 Angriffsschaden, heilt 3 Leben pro Treffer; Preis: langsamer Lebensverlust in der Hand.
  - **Sternensplitter:** 18 Angriffsschaden, 25 % Blitz mit 10 Zusatzschaden; Preis: jeder Schlag macht hungrig.
- **Ruestungssets** (unzerbrechlich, vier Teile, eigene Geschichte):
  - **Titanpanzer:** extreme Ruestung und Zaehigkeit; Preis: -24 % Lauftempo, -16 % Angriffstempo.
  - **Drachenschuppe:** hohe Ruestung, +16 max. Leben, kaum noch Brennen; Preis: -3 Angriffsschaden, -12 % Lauftempo.

Mythische Stuecke haben die maximale Trait-Anzahl (5 Traits, Stufe V). Ihre Geschichte, Faehigkeit und ihr Preis stehen im Tooltip.

## Reparieren, Verbessern und Traits neu wuerfeln

**Schleichen + Rechtsklick** auf die Schmiedestation mit einem geschmiedeten oder mythischen Stueck in der Hand oeffnet das Menue (mit Knopf zurueck zum Schmieden). Mit der Maus ueber dem Symbol siehst du den vollen Tooltip.

- **Reparieren:** stellt die volle Haltbarkeit her. Kosten: Anteil des Schadens mal Herstellungskosten (mindestens 1 Stueck des Materials). Nur normal geschmiedete Stuecke.
- **Verbessern:** bis zu 3 Stufen, jede gibt +1 Angriffsschaden (Schwert) bzw. +1 Ruestung (Ruestung). Stufe n braucht Schmiedelevel 4 mal n und halbe Herstellungskosten mal n. Nur normal geschmiedete Stuecke.
- **Traits neu wuerfeln:** wuerfelt die Traits des Stuecks neu (gleiche Anzahl und Stufe, neue Auswahl). Kostet Erfahrungslevel nach Seltenheit: Normal 3, Selten 5, Episch 8, Legendaer 12, Einzigartig 16, Mythisch 25. Funktioniert auch bei mythischen Stuecken.
- **Klassenrabatt** auf Reparieren und Verbessern: Schmied 25 %, Schmiedemeister und Essenhueter 50 %.

## Benannte Relikt-Waffen

Geschmiedete **Schwerter** koennen zu einem benannten Relikt mit eigener Geschichte und besonderer Faehigkeit werden: Einzigartige Schwerter immer, legendaere mit 20 % Chance. Es gibt sieben (alle selbst erfunden): Aschenfeder, Donnerzahn, Nebelspalter, Seelendurst, Frostzunge, Koenigsfall und Windschneide.

## Charakter und Stats

Taste **K** oeffnet das Charaktermenue. Du bekommst **Charakter-Erfahrung** fuer das Toeten feindlicher Mobs (Tiere zaehlen nicht, Bosse geben viel) und fuers Schmieden. Pro Level (bis 50) gibt es 2 **Stat-Punkte**, die du frei verteilst (je Stat maximal 100):

| Stat | Wirkung pro Punkt |
|---|---|
| Staerke | +0,05 Angriffsschaden |
| Durability | +0,3 max. Leben, +0,05 Ruestung |
| Speed | +0,3 % Lauftempo |
| Mana | +5 max. Mana, +0,05 Mana pro Sekunde |
| Geschick | +0,3 % Angriffstempo |
| Widerstand | +0,5 % Rueckstossresistenz |
| Regeneration | +0,01 Leben pro Sekunde |
| Glueck | +0,1 Glueck (Beute und Schmieden) |

**Mana** (Grundwert 30, +1 pro Sekunde) wird als blaue Leiste ueber der Hungeranzeige gezeigt. Es ist fuer die spaeteren Skills vorbereitet; Skills gibt es noch nicht.

## Klassen

Mit dem **Erweckungsstein** (Handwerkstisch: `_L_` / `GDG` / `_L_` mit L = Lapislazuli, G = Goldbarren, D = Diamant) erweckst du eine zufaellige Klasse. Wer schon eine Klasse hat, muss den Stein innerhalb von 10 Sekunden ein zweites Mal benutzen; die alte Klasse geht verloren, die neue ist garantiert eine andere. Keine Klasse ist eine reine Verbesserung: jede hat Staerken und Schwaechen und teils einen eigenen Passiv-Effekt.

| Seltenheit | Chance | Klassen |
|---|---|---|
| Normal | 46 % | Krieger, Bergmann, Spaeher, Schmied |
| Selten | 28 % | Waechter, Assassine, Entdecker |
| Episch | 16 % | Berserker, Duellant |
| Legendaer | 7 % | Titan, Phoenix, Schmiedemeister |
| Einzigartig | 3 % | Essenhueter, Leerenwandler |

Die Chance gilt pro Stufe, innerhalb der Stufe sind alle Klassen gleich wahrscheinlich. Phoenix und Essenhueter sind immun gegen Feuer- und Lavaschaden (serverseitig durchgesetzt).

Befehle: `/forgeclass` (deine Klasse), `/forgeclass list` (alle Klassen mit Chance), fuer Operatoren `/forgeclass set <Spieler> <Klasse>` und `/forgeclass reset <Spieler>`.

## Operator-Menue

`/forge` (Berechtigungsstufe 2, z. B. `/op`) oeffnet ein Menue, in dem du Klasse, Schmiedelevel, Charakter-Level, freie Punkte, alle acht Stats und Mana aendern oder alles zuruecksetzen kannst (Umschalttaste: Stats um 10). Der Server prueft die Berechtigung bei jeder Aktion. Das Menue wirkt auf den eigenen Spieler.

## Traits

**Waffen** (wirken bei jedem Treffer): Glut, Lebensraub, Frostbiss, Verfall, Wucht, Schwung, Schutzschild.

**Ruestung** (dauerhafte Attributboni): Vitalitaet, Flinkheit, Bollwerk, Zaehigkeit, Kraft.

Anzahl und Stufe richten sich nach der Seltenheit: Normal 1x Stufe I, Selten 1x II, Episch 2x III, Legendaer 3x IV, Einzigartig 4x V, Mythisch 5x V.

## Aurorit

Eigenes Erz in der Overworld, tief unter der Erde (Y -64 bis -8) und deutlich seltener als Diamanten. Es braucht mindestens eine Diamantspitzhacke. Rohes Aurorit wird im Ofen oder Schmelzofen zum Barren. Daraus entstehen im Schmiedemenue das **Aurorit-Schwert** und die **Aurorit-Ruestung**, beides ueber Netherit. Das Erz erscheint nur in neu generierten Chunks.

## Technik

- Menue, Treffer, Seltenheit, Traits, Relikte, Mythisches, Reparatur, Gegenstand, Erfahrung, Klassen, Charakter und Mana werden nur auf dem Server berechnet; der Client bekommt Anzeigedaten per Netzwerknachricht und schickt nur Wuensche (Stat-Punkte, Operator-Aktionen).
- Klasse, Schmiedelevel und Charakterdaten pro Spieler als Welt-Zustand (ueberlebt Tod, Dimensionswechsel und Neustart).
- Alle Zahlen zum Balancing stehen in `BalanceConfig`, die Klassen in `ForgeClass`, die Relikte in `Relic`, mythische Schwerter und Sets in `MythicSword` und `MythicSet`.
- Die Phoenix-Abklingzeit wird nur im Speicher gehalten (setzt sich beim Serverneustart zurueck).
- Texturen (16x16 und Ruestungsebenen) sind selbst gezeichnet.

## Selbst bauen

```
gradle build
```

Java 21 und Gradle 8.12. Die Jar liegt unter `build/libs/`. Auf GitHub baut der Workflow `build` bei jedem Push; ein Tag wie `v0.8.0` erzeugt zusaetzlich ein Release mit Jar.

## Lizenz

Vorerst `All-Rights-Reserved` (in `fabric.mod.json`).

## Naechste Schritte

- Skills (aktive Faehigkeiten mit Tasten, Abklingzeit, Manakosten), passend zu den Klassen.
- Quests und Belohnungen.
