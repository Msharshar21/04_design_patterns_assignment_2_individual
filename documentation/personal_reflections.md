# Inlämningsrapport

Information

- **OBS!!!** Ändra absolut inte på rubrikerna i denna fil!!!!
- Skriv utförligt så er reflektioner blir tydliga så att det går att bilda sig en uppfattning om hur ni tänker och er motiveringar till val ni gör mm.

## Inledning

### Beskriv kort ditt Adventure Awaits-projekt och din betygsambition (G/VG/Bonus)

Detta projekt är en refaktorering av ett textbaserat rollspel (Adventure Awaits) med fokus på att implementera designmönster och följa SOLID-principerna. Min betygsambition är **VG** (Väl Godkänd) då jag har implementerat alla tre obligatoriska designmönster (Command, Decorator, Observer) samt åtgärdat legacy-kod och lagt till en extra feature (Armor-system).
--- Skriv ovanför och ta inte bort denna raden ---

### Vilka SOLID-brott identifierade du i den ursprungliga kodbasen?

1. **Single Responsibility Principle (SRP)**: Klassen `Player` gjorde för mycket (combat, gold, leveling). Jag bröt ut funktionalitet och skapade stats-tracking som separata listeners.
2. **Open/Closed Principle (OCP)**: `Shop` klassen var full av statiska metoder som krävde ändringar varje gång en ny vara lades till. Detta löstes med **Command Pattern**.
3. **Tight Coupling (GameEngine -> UI)**: `GameEngine` skrev ut text direkt till konsolen. Detta löstes med **Observer Pattern** (ConsoleUIListener), vilket separerar spellogik från gränssnitt.
--- Skriv ovanför och ta inte bort denna raden ---

## Planering och genomförande

### Hur planerade du implementationen av designmönstren (Command, Decorator, Observer)?

Jag började med att kartlägga beroenden. 
- För **Command Pattern** skapade jag ett interface för att kunna lägga till nya varor utan att röra `Shop`-klassen.
- För **Decorator Pattern** definierade jag ett `WeaponComponent` interface för att kunna "wrappa" vapen med olika enchantments stegvis.
- För **Observer Pattern** skapade jag ett enum med events för att `GameEngine` skulle kunna kommunicera med UI och statistiksystem utan att känna till dem direkt.
--- Skriv ovanför och ta inte bort denna raden ---

## Utmaningar och lösningar

### Vilka tekniska utmaningar mötte du vid implementation av designmönstren och refaktorering av legacy-kod?

Den största utmaningen var att gå från den gamla `Weapon`-klassen till det nya `WeaponComponent`-gränssnittet då det fanns många referenser i koden. Jag löste detta genom att stegvis refaktorera `Player`, `Menu` och tester för att säkerställa att allt fortfarande kompilerade. Att hantera "legacy" metoder krävde också noggrannhet för att inte bryta `Combatant`-kontraktet.
--- Skriv ovanför och ta inte bort denna raden ---

### Hur löste du integrationen mellan de olika designmönstren (t.ex. Shop Commands + Weapon Decorators)?

Integrationen skedde genom att skapa en `BuyFireEnchantmentCommand` i shopen. När spelaren köper en enchantment så exekveras kommandot, skapar en ny `FireEnchantment` (Decorator) som wrappar spelarens nuvarande vapen, och uppdaterar spelaren. Detta visar hur mönstren kan samarbeta sömlöst.
--- Skriv ovanför och ta inte bort denna raden ---

## Reflektion och utvärdering

### Vad lärde du dig om designmönster och SOLID-principer genom denna uppgift?

Jag lärde mig hur kraftfullt det är att koda mot interface istället för konkreta implementationer. Designmönster är inte bara teoretiska koncept utan verktyg som faktiskt gör koden mer testbar och lättare att bygga ut. SOLID-principerna gav mig en "kompass" för när jag ska dela upp en klass.
--- Skriv ovanför och ta inte bort denna raden ---

### Vad skulle du göra annorlunda om du fick göra om uppgiften, och hur kan du använda dessa erfarenheter i framtida projekt?

Om jag gjorde om det skulle jag skriva fler enhetstester från början för att underlätta refaktoreringen. I framtiden kommer jag att vara mer proaktiv med att identifiera SRP-brott tidigt, innan koden växer och blir för komplex.
--- Skriv ovanför och ta inte bort denna raden ---
