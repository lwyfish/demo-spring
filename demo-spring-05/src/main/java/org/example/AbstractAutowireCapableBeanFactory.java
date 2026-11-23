package org.example;

import cn.hutool.core.bean.BeanUtil;
import org.example.instantiate.InstantiationStrategy;
import org.example.instantiate.SimpleInstantiationStrategy;
import org.example.property.BeanReference;
import org.example.property.PropertyValue;
import org.example.property.PropertyValues;

import java.lang.reflect.Constructor;

/**
 * @author lwy
 * @date 2026/11/19 17:23
 **/
public abstract class AbstractAutowireCapableBeanFactory extends AbstractBeanFactory {
    private InstantiationStrategy instantiationStrategy = new SimpleInstantiationStrategy();

    @Override
    Object createBean(String beanName, BeanDefinition beanDefinition, Object... args) {
        // 创建 bean
        Object object = doCreateBean(beanName, beanDefinition, args);
        // 设置属性值
        applyPropertyValues(beanName, object, beanDefinition);

        // 添加到单例 bean 缓存
        addSingleton(beanName, object);
        return object;
    }

    Object doCreateBean(String beanName, BeanDefinition beanDefinition, Object... args) {
        Class beanClass = beanDefinition.getBeanClass();
        Constructor[] declaredConstructors = beanClass.getDeclaredConstructors();
        for (Constructor declaredConstructor : declaredConstructors) {
            // 判断构造器参数个数是否与 args 个数一致, 如果一致则使用该构造器
            if (declaredConstructor.getParameterTypes().length == args.length) {
                return instantiationStrategy.instantiate(beanDefinition, beanName, declaredConstructor, args);
            }
        }
        throw new RuntimeException("No matching constructor found for " + beanClass.getName());

    }

    public void applyPropertyValues(String beanName, Object bean, BeanDefinition beanDefinition) {
        PropertyValues propertyValues = beanDefinition.getPropertyValues();
//        if (propertyValues == null) {
//            return;
//        }
        for (PropertyValue propertyValue : propertyValues.getPropertyValueList()) {

            String propertyName = propertyValue.getName();
            Object value = propertyValue.getValue();
            // 如果值是 BeanReference，则递归获取 bean
            if (value instanceof BeanReference beanReference) {
                value = getBean(beanReference.getBeanName());
            }
            // 设置属性值
            BeanUtil.setFieldValue(bean, propertyName, value);
        }
    }
}
