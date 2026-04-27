# Zadanie sekwencyjne: Media społecznościowe

## O projekcie
Ten repo zawiera ćwiczenia z zajęć (pakiet `task08`) dotyczące użycia Java Streams i operacji na kolekcjach.
Kod jest zorganizowany jako zestaw zadań (P1..P5), każde zadanie znajduje się w klasie w pakiecie `task08.tasks`.

Projekt służy do praktycznych ćwiczeń z:
- tworzenia strumieni (`Stream.of`, `Arrays.stream`, `Stream.iterate`, `Stream.generate`),
- operacji pośrednich (`filter`, `map`, `sorted`, `distinct`, `limit`, `skip`),
- operacji terminalnych (`forEach`, `collect`, `findFirst`, `count`, `anyMatch`, `allMatch`, `noneMatch`),
- pracy z `Optional` oraz formatowaniem wyjścia.

## Struktura projektu (ważne pliki)
- `task08/Main.java` — uruchamia wszystkie zadania (P1..P5).
- `task08/tasks/` — klasy z zadaniami:
  - `P1_CreatingStreams.java`
  - `P2_FilterAndMap.java`
  - `P3_SortLimitSkip.java`
  - `P4_TerminalOperations.java`
  - `P5_CollectBasic.java`
- `task08/model/` — modele danych:
  - `Post.java`, `User.java`
- `task08/data/` — testowe dane (`TestData.java`).
- `build/` — katalog, do którego trafiają skompilowane klasy (ignorowany w `.gitignore`).

## Kompilacja i uruchomienie
W katalogu projektu (gdzie znajduje się katalog `task08`) możesz skompilować i uruchomić program używając poleceń:

```bash
javac -d build task08/Main.java
java -cp build task08.Main
```

Uwaga: powyższe polecenie `find` działa w powłokach UNIX (macOS, Linux). Alternatywnie możesz użyć IDE (IntelliJ, VS Code) do kompilacji i uruchomienia.

## Co zawierają zadania
- **P1_CreatingStreams** — przykłady tworzenia strumieni i wypisywania elementów.
- **P2_FilterAndMap** — filtracja, mapowanie, `distinct`, formatowanie wyników.
- **P3_SortLimitSkip** — sortowanie, `limit`, `skip`, paginacja i wielokryterialne sortowanie.
- **P4_TerminalOperations** — operacje terminalne (count, anyMatch, allMatch, noneMatch, findFirst) i demonstracja `Optional`.
- **P5_CollectBasic** — przykłady zbierania wyników przy pomocy `collect` i `Collectors`.