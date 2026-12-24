package tag02;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.junit.UsePlaywright;
import com.microsoft.playwright.options.AriaRole;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

@UsePlaywright
class AngularSelectTest {

    private static final String URL =
            "https://material.angular.dev/components/select/examples";

    @BeforeEach
    void openPage(Page page) {
        page.navigate(URL);
    }

    @Test
    @DisplayName("Favorite food auswählen")
    void selectFavoriteFood(Page page) {
        // 1. Dropdown finden
        Locator beispiel = page.locator("select-overview-example");
        Locator dropdown = beispiel.getByRole(
                AriaRole.COMBOBOX,
                new Locator.GetByRoleOptions().setName("Favorite food")
        );

        assertThat(dropdown).not().containsText("Steak");

        // 2. Dropdown öffnen
        dropdown.click();

        assertThat(dropdown).hasAttribute("aria-expanded", "true");

        // 3. Option Steak auswählen
        page.getByRole(
                AriaRole.OPTION,
                new Page.GetByRoleOptions().setName("Steak")
        ).click();

        // 4. Prüfen, ob Steak ausgewählt wurde
        assertThat(dropdown).containsText("Steak");
    }
}