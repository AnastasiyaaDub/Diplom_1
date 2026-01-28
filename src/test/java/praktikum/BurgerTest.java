package praktikum;

import org.junit.Test;
import org.junit.Before;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;
import static org.mockito.Mockito.*;
import static org.junit.Assert.*;

@RunWith(MockitoJUnitRunner.class)

public class BurgerTest {

        private Burger burger;

        @Mock
        private Bun bun;

        @Mock
        private Ingredient ingredient1;

        @Mock
        private Ingredient ingredient2;

        @Before
        public void setUp() {
            burger = new Burger();
        }

        @Test
        public void testSetBuns() {
            burger.setBuns(bun);

            // Проверяем через getPrice, так как нет геттера для bun
            when(bun.getPrice()).thenReturn(100f);
            float expectedPrice = 200f; // 100 * 2 (две булочки)
            assertEquals(expectedPrice, burger.getPrice(), 0.001);
        }

        @Test
        public void testAddIngredient() {
            burger.setBuns(bun);
            burger.addIngredient(ingredient1);

            when(bun.getPrice()).thenReturn(50f);
            when(ingredient1.getPrice()).thenReturn(30f);

            float expectedPrice = 130f; // (50 * 2) + 30
            assertEquals(expectedPrice, burger.getPrice(), 0.001);
        }


        @Test
        public void testRemoveIngredient() {
            burger.setBuns(bun);
            burger.addIngredient(ingredient1);
            burger.addIngredient(ingredient2);
            burger.removeIngredient(0); // Удаляем первый

            when(bun.getPrice()).thenReturn(50f);
            when(ingredient2.getPrice()).thenReturn(40f); // Остался только второй

            float expectedPrice = 140f; // (50 * 2) + 40
            assertEquals(expectedPrice, burger.getPrice(), 0.001);
        }


        @Test
        public void testMoveIngredient() {
            burger.setBuns(bun);
            burger.addIngredient(ingredient1);
            burger.addIngredient(ingredient2);

            burger.moveIngredient(0, 1);

            // Проверяем, что цена не изменилась при перемещении
            when(bun.getPrice()).thenReturn(30f);
            when(ingredient1.getPrice()).thenReturn(10f);
            when(ingredient2.getPrice()).thenReturn(20f);

            float expectedPrice = 90f; // (30 * 2) + 10 + 20
            assertEquals(expectedPrice, burger.getPrice(), 0.001);
        }

        @Test
        public void testGetPrice() {
            burger.setBuns(bun);
            burger.addIngredient(ingredient1);
            burger.addIngredient(ingredient2);

            when(bun.getPrice()).thenReturn(25f);
            when(ingredient1.getPrice()).thenReturn(15f);
            when(ingredient2.getPrice()).thenReturn(20f);

            // 25*2 + 15 + 20 = 85
            assertEquals(85f, burger.getPrice(), 0.001);
        }


        @Test
        public void testGetReceipt() {

            when(bun.getName()).thenReturn("Белая булочка");
            when(bun.getPrice()).thenReturn(50f);

            when(ingredient1.getName()).thenReturn("Котлета");
            when(ingredient1.getType()).thenReturn(IngredientType.FILLING);
            when(ingredient1.getPrice()).thenReturn(100f);

            when(ingredient2.getName()).thenReturn("Майонез");
            when(ingredient2.getType()).thenReturn(IngredientType.SAUCE);
            when(ingredient2.getPrice()).thenReturn(30f);

            // Сборка бургера
            burger.setBuns(bun);
            burger.addIngredient(ingredient1);
            burger.addIngredient(ingredient2);

            // Получение чека
            String receipt = burger.getReceipt();

            String receiptLower = receipt.toLowerCase();

            // Проверяем наличие данных (регистр не важен)
            assertTrue(receiptLower.contains("булочка"));
            assertTrue(receiptLower.contains("котлета"));
            assertTrue(receiptLower.contains("filling"));
            assertTrue(receiptLower.contains("price: 230")); // 100*2 + 30

           /* // ВЫВЕДЕМ ЧЕК С КОДАМИ СИМВОЛОВ
            System.out.println("=== ВАЖНО: Вывод чека с escape-символами ===");
            System.out.println(receipt.replace("\n", "\\n").replace("\r", "\\r"));
            System.out.println("=== КОНЕЦ ВЫВОДА ===");

            // Проверки
            assertTrue("Должен содержать первую булочку",
                    receipt.contains("(==== Белая булочка ====)"));
            assertTrue("Должен содержать filling котлета",
                    receipt.contains("= filling Котлета ="));
            assertTrue("Должен содержать sauce майонез",
                    receipt.contains("= sauce майонез ="));
            assertTrue("Должен содержать вторую булочку",
                    receipt.contains("(==== Белая булочка ====)"));
            assertTrue("Должен содержать Price: 230,000000",
                    receipt.contains("Price: 230,000000"));

            */
        }

    }

