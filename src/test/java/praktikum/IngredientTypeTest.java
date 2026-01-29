package praktikum;

import org.junit.Test;
import static org.junit.Assert.*;

public class IngredientTypeTest {

    @Test
    public void testEnumValues() {
        // Проверяем, что enum содержит оба значения
        IngredientType[] values = IngredientType.values();
        assertEquals("Должно быть 2 значения в enum", 2, values.length);

        // Проверяем конкретные значения
        assertEquals(IngredientType.SAUCE, IngredientType.valueOf("SAUCE"));
        assertEquals(IngredientType.FILLING, IngredientType.valueOf("FILLING"));
    }

    @Test
    public void testEnumToString() {
        // Проверяем, что toString() возвращает имя
        assertEquals("SAUCE", IngredientType.SAUCE.toString());
        assertEquals("FILLING", IngredientType.FILLING.toString());
    }
}
