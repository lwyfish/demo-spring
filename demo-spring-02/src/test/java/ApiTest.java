import org.example.BeanDefinition;
import org.example.BeanFactoryold;
import org.example.DefaultListableBeanFactory;
import org.junit.Test;

/**
 * @author lwy
 * @date 2026/11/17 17:08
 **/
public class ApiTest {

    @Test
    public void test() {
        DefaultListableBeanFactory beanFactory = new DefaultListableBeanFactory();
        beanFactory.registryBeanDefinition("userService", new BeanDefinition<>(UserService.class));
        UserService userService = (UserService) beanFactory.getBean("userService");
        userService.sayHello();
    }
}
