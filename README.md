# Sand Dimension

Mod Fabric per **Minecraft Java 26.3** (Fabric Loader 0.19.5 o superiore, Fabric API, Java 25).

> **ATTENZIONE:** questa mod può **cancellare per sempre il tuo mondo**. Non c'è modo di annullare.
> Fai una copia dei mondi a cui tieni prima di installarla.

## Come funziona

1. Muori e premi "Rinasci": arrivi nella dimensione dei morti (`sand_dimension:limbo`).
2. Devi completare il parkour fino alla piattaforma d'oro. Sei in modalità avventura e non puoi usare oggetti.
3. Se arrivi in fondo, torni nel tuo mondo (letto o spawn) e continui a giocare.
4. Se cadi o muori, il gioco si chiude sul mondo e la sua cartella viene eliminata.

Su un server il mondo è condiviso: se **un** giocatore fallisce, viene cancellato il mondo di **tutti**.

Il percorso si modifica nella lista `JUMPS` in `Parkour.java`.

## Compilare

`gradle build` (JDK 25, Gradle 9.6). Il file JAR è in `build/libs/`. Ogni push su `main` lo compila anche su GitHub Actions.
