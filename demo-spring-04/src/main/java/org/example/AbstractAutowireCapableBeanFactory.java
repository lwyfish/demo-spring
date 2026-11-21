package org.example;

import org.example.instantiate.InstantiationStrategy;
import org.example.instantiate.SimpleInstantiationStrategy;

import java.lang.reflect.Constructor;

/**
 * @author lwy
 * @date 2026/11/19 17:23
 **/
public abstract class AbstractAutowireCapableBeanFactory extends AbstractBeanFactory {
    private InstantiationStrategy instantiationStrategy = new SimpleInstantiationStrategy();

    @Override
    Object createBean(String beanName, BeanDefinition beanDefinition, Object... args) {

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
}
