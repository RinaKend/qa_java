import com.example.Feline;
import org.junit.Assert;
import org.junit.Test;
import java.util.List;

public class FelineTests {
    //Проверяем список еды для хищников
    @Test
    public void testEatMeat() throws Exception{
        Feline feline= new Feline();
        Assert.assertEquals(List.of("Животные", "Птицы", "Рыба"), feline.eatMeat());
    }

    //Проверяем принадлежность к семейству кошачьих
    @Test
    public void testGetFamily(){
        Feline feline= new Feline();
        Assert.assertEquals("Кошачьи", feline.getFamily());
    }

    //Проверяем получение одного котенка
    @Test
    public void testGetKittens(){
        Feline feline= new Feline();
        Assert.assertEquals(1, feline.getKittens());
    }

    //Проверяем получение нескольких котят
    @Test
    public void testGetKittensNumber(){
        Feline feline= new Feline();
        Assert.assertEquals(5, feline.getKittens(5));
    }
}
