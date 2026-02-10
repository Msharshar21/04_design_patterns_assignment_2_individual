# Adventure Awaits - Instructions

## System Requirements
- **Java**: JDK 21 (Amazon Corretto recommended)
- **Build Tool**: Maven 3.9+
- **Terminal**: Any modern terminal emulator (supporting UTF-8)

## Build and Run

### Build the project
```bash
mvn clean install
```

### Run the game
Using Maven:
```bash
mvn exec:java -Dexec.mainClass="se.dsve.Main"
```
Or using the JAR (after build):
```bash
java -jar target/04_design_patterns_assignment_2_individual-1.0-SNAPSHOT.jar
```

## Game Mechanics
1. **Adventure**: Choose a location to explore. You will encounter monsters and treasures.
2. **Combat**: Battles are automatic. Your damage depends on your weapon and enchantments. Armor reduces incoming damage.
3. **Shop**: Spend your gold to upgrade weapons, buy enchantments, buy armor, or restore health.
4. **Level Up**: Defeating monsters earns you XP. Leveling up increases your total HP and base weapon damage.
5. **Goal**: Reach Level 10 to win the game!

## Implemented Features
- **Command Pattern**: The Shop system is modular and easily extendable.
- **Decorator Pattern**: Weapons can be enchanted with elemental effects (e.g., Fire) that stack.
- **Observer Pattern**: Real-time event tracking for achievements, statistics, and UI decoupling.
- **Armor System**: A custom defense mechanic that reduces damage taken by the hero.
- **Structured Logging**: Uses SLF4J and Logback for detailed debug and event information.
