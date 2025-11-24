import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class InventoryItemTest {

    // Pruebas de invariantes
    
    @Test
    public void testCrearItemConCantidadNegativaLanzaExcepcion() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            new InventoryItem("Producto A", -5, 10.0);
        });
        assertEquals("Quantity cannot be negative", exception.getMessage());
    }

    @Test
    public void testCrearItemConPrecioNegativoLanzaExcepcion() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            new InventoryItem("Producto B", 10, -5.0);
        });
        assertEquals("Price cannot be negative", exception.getMessage());
    }

    // Pruebas funcionales
    
    @Test
    public void testAddStockIncrementaCorrectamenteElInventario() {
        InventoryItem item = new InventoryItem("Producto C", 10, 15.0);
        item.addStock(5);
        assertEquals(15, item.getQuantity());
    }

    @Test
    public void testSellDescuentaCorrectamenteCuandoHayStockDisponible() {
        InventoryItem item = new InventoryItem("Producto D", 20, 8.0);
        item.sell(7);
        assertEquals(13, item.getQuantity());
    }

    @Test
    public void testTotalValueRetornaCantidadPorPrecioCorrectamente() {
        InventoryItem item = new InventoryItem("Producto E", 5, 12.5);
        double valorEsperado = 5 * 12.5;
        assertEquals(valorEsperado, item.totalValue(), 0.001);
    }

    // pruebas de excepciones
    
    @Test
    public void testAddStockConCantidadCeroLanzaExcepcion() {
        InventoryItem item = new InventoryItem("Producto F", 10, 20.0);
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            item.addStock(0);
        });
        assertEquals("Amount must be positive", exception.getMessage());
    }

    @Test
    public void testAddStockConCantidadNegativaLanzaExcepcion() {
        InventoryItem item = new InventoryItem("Producto G", 10, 20.0);
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            item.addStock(-3);
        });
        assertEquals("Amount must be positive", exception.getMessage());
    }

    @Test
    public void testSellConCantidadCeroLanzaExcepcion() {
        InventoryItem item = new InventoryItem("Producto H", 10, 20.0);
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            item.sell(0);
        });
        assertEquals("Amount must be positive", exception.getMessage());
    }

    @Test
    public void testSellConCantidadNegativaLanzaExcepcion() {
        InventoryItem item = new InventoryItem("Producto I", 10, 20.0);
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            item.sell(-2);
        });
        assertEquals("Amount must be positive", exception.getMessage());
    }

    @Test
    public void testSellConCantidadMayorQueStockLanzaExcepcion() {
        InventoryItem item = new InventoryItem("Producto J", 5, 30.0);
        IllegalStateException exception = assertThrows(IllegalStateException.class, () -> {
            item.sell(8);
        });
        assertEquals("Not enough stock", exception.getMessage());
    }

    // PRUEBA ADICIONAL: Verificar que quantity nunca se vuelve negativo después de operaciones válidas
    @Test
    public void testQuantityNuncaEsNegativoDespuesDeOperacionesValidas() {
        InventoryItem item = new InventoryItem("Producto K", 10, 25.0);
        
        // Vender todo el stock
        item.sell(10);
        assertEquals(0, item.getQuantity());
        
        // Agregar más stock
        item.addStock(15);
        assertEquals(15, item.getQuantity());
        
        // Verificar que la cantidad nunca fue negativa durante las operaciones
        assertTrue(item.getQuantity() >= 0);
    }
}