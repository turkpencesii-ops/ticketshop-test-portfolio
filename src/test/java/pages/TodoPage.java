package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class TodoPage {

    // 1. Die Seite, auf der wir arbeiten
    private final Page page;

    // 2. Die Locators – EINMAL an einer Stelle definiert
    private final Locator input;
    private final Locator items;

    // 3. Konstruktor: bekommt die Page vom Test und legt die Locators an
    public TodoPage(Page page) {
        this.page = page;
        this.input = page.getByPlaceholder("What needs to be done?");
        this.items = page.getByTestId("todo-item");
    }

    // 4. Aktionen – fachliche Namen statt technischer Schritte
    public void addTodo(String text) {
        input.fill(text);
        input.press("Enter");
    }

    public void deleteTodo(String text) {
        Locator todoItem = items.filter(
                new Locator.FilterOptions().setHasText(text)
        );
        todoItem.hover();
        todoItem.getByRole(
                AriaRole.BUTTON,
                new Locator.GetByRoleOptions().setName("Delete")
        ).click();
    }
    // 5. Zugriff auf die Liste für Prüfungen im Test
    public Locator items() {
        return items;
    }
}