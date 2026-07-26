import com.example.Feline;
import com.example.Lion;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.mockito.Mock;

@RunWith(Parameterized.class)
public class LionParamTests {
    //Переменные: пол и наличие гривы
    private String sex;
    private boolean hasMane;

    //Мок
    @Mock
    Feline feline;

    //Конструктор
    public LionParamTests(String sex, boolean hasMane) throws Exception {
        this.sex = sex;
        this.hasMane = hasMane;
    }

    //Параметризация теста: пол - наличие гривы
    @Parameterized.Parameters
    public static Object[][] getDate(){
        return new Object[][] {
                {"Самец",true},
                {"Самка",false}
        };
    }

    //Проверяем наличие гривы в зависимости от пола
    @Test
    public void testLionHasMane() throws Exception{
        Lion lion = new Lion(sex, feline);
        Assert.assertEquals(hasMane, lion.doesHaveMane());
    }
}

