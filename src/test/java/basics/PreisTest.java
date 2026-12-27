package basics;

import org.junit.jupiter.api.Test;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PreisTest {

    private final Map<String, Double> preise = Map.of(
            "Wien-Salzburg", 59.90,
            "Wien-Graz", 39.90,
            "Wien-Linz", 34.90
    );

    @Test
    void preisFuerWienGraz() {
        double preis = preise.get("Wien-Graz");
        assertEquals(39.90, preis, 0.001);
    }

    @Test
    void vorteilscardHalbiertPreis() {
        double preis = preise.get("Wien-Salzburg");   // 59.90
        double ermaessigt = preis * 0.5;              // 50 % Ermäßigung
        assertEquals(29.95, ermaessigt, 0.001);
    }
}