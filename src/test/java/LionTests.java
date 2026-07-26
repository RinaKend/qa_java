import com.example.Feline;
import com.example.Lion;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.MockitoJUnitRunner;
import java.util.List;

@RunWith(MockitoJUnitRunner.class)
public class LionTests {
    //Тестируемый объект
    private Lion lion;

    //Мок
    @Mock
    Feline feline;

    //Проверяем список еды для хищников
    @Test
    public void testGetFood() throws Exception {
        lion = new Lion("Самец", feline);
        Mockito.when(feline.getFood("Хищник")).thenReturn(List.of("Животные", "Птицы", "Рыба"));
        Assert.assertEquals(List.of("Животные", "Птицы", "Рыба"), lion.getFood());
    }

    //Проверяем получение одного котенка
    @Test
    public void testGetKittens() throws Exception {
        lion = new Lion("Самец", feline);
        Mockito.when(feline.getKittens()).thenReturn(1);
        Assert.assertEquals(1, lion.getKittens());
    }

    //Проверяем выброс исключения, если пол - пустое значение
    @Test(expected = Exception.class)
    public void testLionWithEmptySexThrowsException() throws Exception {
        new Lion("", feline);
    }
}
