import com.example.Cat;
import com.example.Feline;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.MockitoJUnitRunner;
import java.util.List;

@RunWith(MockitoJUnitRunner.class)
public class CatTests {
    //Тестируемый объект
    private Cat cat;

    //Мок
    @Mock
    Feline feline;

    //Проверяем звук, который издает кот
    @Test
    public void testGetSound() {
        cat = new Cat(feline);
        Assert.assertEquals("Мяу", cat.getSound());
    }

    //Проверяем список еды для хищников
    @Test
    public void testGetFood() throws Exception {
        cat = new Cat(feline);
        Mockito.when(feline.eatMeat()).thenReturn(List.of("Животные", "Птицы", "Рыба"));
        Assert.assertEquals(List.of("Животные", "Птицы", "Рыба"), cat.getFood());
    }
}
