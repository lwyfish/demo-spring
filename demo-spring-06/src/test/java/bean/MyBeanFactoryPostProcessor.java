package bean;

import org.example.BeanDefinition;
import org.example.config.ConfigurableListableBeanFactory;
import org.example.context.BeanFactoryPostProcessor;
import org.example.property.PropertyValue;
import org.example.property.PropertyValues;

/**
 * @author lwy
 * @date 2026/11/29 16:45
 **/
public class MyBeanFactoryPostProcessor implements BeanFactoryPostProcessor {
    @Override
    public void postProcessBeanFactory(ConfigurableListableBeanFactory beanFactory) {
        BeanDefinition beanDefinition = beanFactory.getBeanDefinition("userService");
        PropertyValues propertyValues = beanDefinition.getPropertyValues();
        propertyValues.addPropertyValue(new PropertyValue("company","字节跳动"));
        // 会覆盖掉
        propertyValues.addPropertyValue(new PropertyValue("company","alibaba"));

    }
}
