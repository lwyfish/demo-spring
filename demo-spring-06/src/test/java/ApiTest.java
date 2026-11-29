import cn.hutool.core.io.IoUtil;
import org.example.BeanDefinition;
import org.example.DefaultListableBeanFactory;
import org.example.XmlBeanDefinitionReader;
import org.example.context.ClassPathXmlApplicationContext;
import org.example.property.BeanReference;
import org.example.property.PropertyValue;
import org.example.property.PropertyValues;
import org.example.resource.DefaultResourceLoader;
import org.example.resource.Resource;
import org.example.resource.ResourceLoader;
import org.junit.Test;

import java.io.IOException;
import java.io.InputStream;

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

    @Test
    public void test_url() throws IOException {
        ResourceLoader resourceLoader = new DefaultResourceLoader();
        // 网络原因可能导致GitHub不能读取，可以放到自己的Gitee仓库。读取后可以从内容中搜索关键字；OLpj9823dZ
        Resource resource = resourceLoader.getResource("https://my.feishu.cn/wiki/VPm2wqAN3iArL1k8f1vcialengh?fromScene=spaceOverview");
        InputStream inputStream = resource.getInputStream();
        String content = IoUtil.readUtf8(inputStream);
        System.out.println(content);
    }

    @Test
    public void test_spring06() {
        ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("classpath:spring.xml");
        context.refresh();
        UserService userService = (UserService) context.getBean("userService");

        userService.queryUserName();
        userService.getCompany();
    }

    @Test
    public void test_spring06_2() {
        ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("classpath:spring.xml");
        context.refresh();
        UserService userService = (UserService) context.getBean("userService");

        userService.queryUserName();
    }

}
