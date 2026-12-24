package tag01;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.junit.UsePlaywright;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.TodoPage;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

@UsePlaywright
class TodoPageTest {

    private TodoPage todoPage;

    @BeforeEach
    void setUp(Page page) {
        page.navigate("https://demo.playwright.dev/todomvc");
        todoPage = new TodoPage(page);
    }

    @Test
    @DisplayName("Ein bestimmtes Todo wird gelöscht (mit Page Object)")
    void deleteOneTodoWithPage() {
        // 1. Drei Todos anlegen
        todoPage.addTodo("Ticket Wien-Salzburg kaufen");
        todoPage.addTodo("Sitzplatz reservieren");
        todoPage.addTodo("Vorteilscard verlängern");

        // 2. Startzustand prüfen
        assertThat(todoPage.items()).hasCount(3);

        // 3. Bestimmtes Todo löschen
        todoPage.deleteTodo("Sitzplatz reservieren");

        // 4. Ergebnis prüfen
        assertThat(todoPage.items()).hasCount(2);
    }
}