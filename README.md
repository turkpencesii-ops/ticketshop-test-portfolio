# ticketshop-test-portfolio

Mit diesem Projekt teste ich die grundlegenden Todo-Funktionen wie Erstellen, Erledigen und Löschen sowie die korrekte Anzeige der Ergebnisse mithilfe von Playwright und Java.

Im nächsten Schritt wird das Projekt um typische Szenarien eines Ticket-Webshops erweitert, zum Beispiel Buchung, Formulare und API-Tests.

## Tech-Stack

- Java 17+
- Playwright 1.65.1
- JUnit 5.11.4
- Maven

## Tests ausführen

1. Browser installieren:

```
mvn exec:java -e -D exec.mainClass=com.microsoft.playwright.CLI -D exec.args="install chromium" -D exec.classpathScope=test
```

2. Tests starten:

```
mvn test
```

## Inhalt

Testklasse: `src/test/java/tag01/TodoTest.java`

| Test | Prüft |
| --- | --- |
| `pageHasTitle` | Die Seite lädt mit dem richtigen Titel |
| `addTodo` | Ein neues Todo erscheint in der Liste |
| `completeTodo` | Ein erledigtes Todo wird als „completed“ markiert |
| `addThreeTodos` | Mehrere Todos werden angelegt und angezeigt |
| `deleteOneTodo` | Ein Todo wird gelöscht, die übrigen bleiben erhalten |

## Gezeigte Konzepte

- Isolierte Tests: `@UsePlaywright` gibt jedem Test eine eigene Browser-Session
- Nutzerorientierte Locators wie `getByPlaceholder` und `getByTestId`
- Web-First-Assertions mit automatischem Warten (`assertThat`), ohne `Thread.sleep`
- Testdaten getrennt von der Logik (`List.of` und Schleife)

## Roadmap

- [ ] Angular-Material-Komponenten testen
- [ ] Page Object Model
- [ ] Network-Mocking
- [ ] API-Tests mit REST Assured
- [ ] CI-Pipeline mit GitHub Actions