package tag01;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.junit.UsePlaywright;
import com.microsoft.playwright.options.AriaRole;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;

import java.util.regex.Pattern;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

// @UsePlaywright: Playwright startet den Browser und gibt jedem Test
// eine frische Page in einem eigenen BrowserContext -> Tests sind isoliert.
@UsePlaywright
class TodoTest {

    private static final String URL = "https://demo.playwright.dev/todomvc";

    @BeforeEach
    void openApp(Page page) {
        page.navigate(URL);
    }

    @Test
    @DisplayName("Seite lädt mit dem richtigen Titel")
    void pageHasTitle(Page page) {
        assertThat(page).hasTitle(Pattern.compile("TodoMVC"));
    }

    @Test
    @DisplayName("Neues Todo wird in der Liste angezeigt")
    void addTodo(Page page) {
        Locator input = page.getByPlaceholder("What needs to be done?");
        input.fill("Ticket Wien-Salzburg kaufen");
        input.press("Enter");

        assertThat(page.getByTestId("todo-title"))
                .hasText("Ticket Wien-Salzburg kaufen");
    }

    @Test
    @DisplayName("Erledigtes Todo wird als completed markiert")
    void completeTodo(Page page) {
        Locator input = page.getByPlaceholder("What needs to be done?");
        input.fill("Vorteilscard verlängern");
        input.press("Enter");

        page.getByRole(AriaRole.CHECKBOX, new Page.GetByRoleOptions().setName("Toggle Todo")).check();

        assertThat(page.getByTestId("todo-item"))
                .hasClass(Pattern.compile("completed"));
    }

    @Test
    @DisplayName("Drei Todos werden hinzugefügt und gelöscht")
    void addThreeTodos(Page page) {
        Locator input = page.getByPlaceholder("What needs to be done?");

        List<String> todos = List.of(
                "Ticket Wien-Salzburg kaufen",
                "Sitzplatz reservieren",
                "Vorteilscard verlängern");

        for (String todo : todos) {
            input.fill(todo);
            input.press("Enter");
        }
        Locator todoItems = page.getByTestId("todo-item");
        assertThat(todoItems).hasCount(3);

        for (int i = 0; i < todos.size(); i++) {
            Locator firstTodo = todoItems.first();
            firstTodo.hover();
            firstTodo.getByRole(AriaRole.BUTTON,new Locator.GetByRoleOptions().setName("Delete")).click();
        }

        assertThat(todoItems).hasCount(0);
    }



    @Test
    @DisplayName("Ein bestimmtes Todo wird gelöscht")
    void deleteOneTodo(Page page) {
        
        Locator input = page.getByPlaceholder("What needs to be done?");

        List<String> todos = List.of(
                "Ticket Wien-Salzburg kaufen",
                "Sitzplatz reservieren",
                "Vorteilscard verlängern");

        // Drei Todos anlegen
        for (String todo : todos) {
            input.fill(todo);
            input.press("Enter");
        }
        // Ausgangszustand prüfen
        Locator todoItems = page.getByTestId("todo-item");
        assertThat(todoItems).hasCount(3);

        // Bestimmtes Todo finden und löschen
        Locator ziel = todoItems.filter(
                new Locator.FilterOptions().setHasText("Sitzplatz reservieren"));
        ziel.hover();
        ziel.getByRole(AriaRole.BUTTON,
                new Locator.GetByRoleOptions().setName("Delete")).click();

        // Ergebnis prüfen
        assertThat(todoItems).hasCount(2);
        assertThat(page.getByText("Sitzplatz reservieren")).not().isVisible();
    }

}
