import org.example.BeanDefinition;
import org.example.BeanFactory;
import org.junit.Test;

/**
 * @author lwy
 * @date 2026/11/17 17:08
 **/
public class ApiTest {

    @Test
    public void test() {
        BeanFactory beanFactory = new BeanFactory();
        beanFactory.registerBeanDefinition("userService", new BeanDefinition(new UserService()));
        UserService userService = (UserService) beanFactory.getBean("userService");
        userService.sayHello();
    }
}
