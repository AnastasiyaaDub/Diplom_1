package praktikum;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import java.util.Arrays;
import java.util.Collection;
import static org.junit.Assert.*;

@RunWith(Parameterized.class)
public class IngredientTest {

        private final IngredientType type;
        private final String name;
        private final float price;
        private final Ingredient ingredient;

        public IngredientTest(IngredientType type, String name, float price) {
            this.type = type;
            this.name = name;
            this.price = price;
            this.ingredient = new Ingredient(type, name, price);
        }

        @Parameterized.Parameters
        public static Collection<Object[]> data() {
            return Arrays.asList(new Object[][] {
                    {IngredientType.SAUCE, "Майонез", 50f},
                    {IngredientType.FILLING, "Котлета", 100f},
                    {IngredientType.SAUCE, "Горчица", 0f}, // нулевая цена
                    {IngredientType.FILLING, "Сыр", 75.5f}, // дробная цена
                    {IngredientType.SAUCE, "Кетчуп", 30.25f}
            });
        }

        @Test
        public void testGetType() {
            assertEquals(type, ingredient.getType());
        }

        @Test
        public void testGetName() {
            assertEquals(name, ingredient.getName());
        }

        @Test
        public void testGetPrice() {
            assertEquals(price, ingredient.getPrice(), 0.001);
        }
    }

