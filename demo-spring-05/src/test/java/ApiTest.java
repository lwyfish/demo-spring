import org.example.BeanDefinition;
import org.example.DefaultListableBeanFactory;
import org.example.XmlBeanDefinitionReader;
import org.example.property.BeanReference;
import org.example.property.PropertyValue;
import org.example.property.PropertyValues;
import org.junit.Test;

/**
 * @author lwy
 * @date 2026/11/17 17:08
 **/
public class ApiTest {

    @Test
    public void test() {
        DefaultListableBeanFactory beanFactory = new DefaultListableBeanFactory();

        beanFactory.registerBeanDefinition("userService", new BeanDefinition(UserService.class));
        UserService userService = (UserService) beanFactory.getBean("userService");
        userService.sayHello();
    }

    @Test
    public void test2() {
        DefaultListableBeanFactory beanFactory = new DefaultListableBeanFactory();
        beanFactory.registerBeanDefinition("userDao", new BeanDefinition(UserDao.class));

        PropertyValues propertyValues = new PropertyValues();
        propertyValues.addPropertyValue(new PropertyValue("uId", "12345"));
        propertyValues.addPropertyValue(new PropertyValue("userDao", new BeanReference("userDao")));

        beanFactory.registerBeanDefinition("userService", new BeanDefinition(UserService.class, propertyValues));
        UserService userService = ((UserService) beanFactory.getBean("userService"));
        userService.queryUserName();
    }


    @Test
    public void test3() {
        DefaultListableBeanFactory beanFactory = new DefaultListableBeanFactory();

        // 接收beanFactory目的，是为了让xmlBeanDefinitionReader能注册beanDefinition
        XmlBeanDefinitionReader xmlBeanDefinitionReader = new XmlBeanDefinitionReader(beanFactory);

        xmlBeanDefinitionReader.loadBeanDefinitions("classpath:spring.xml");
        UserService userService = (UserService) beanFactory.getBean("userService");

        userService.queryUserName();

    }
}
