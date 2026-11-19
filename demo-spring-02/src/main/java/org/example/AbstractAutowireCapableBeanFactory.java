package org.example;

/**
 * @author lwy
 * @date 2026/11/18 20:57
 **/
public abstract class AbstractAutowireCapableBeanFactory extends AbstractBeanFactory {
    @Override
    Object createBean(String name, BeanDefinition beanDefinition) {
        Class beanClass = beanDefinition.getBeanClass();
        Object bean;
        try {
            bean = beanClass.newInstance();
        } catch (InstantiationException e) {
            throw new RuntimeException(e);
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        }
        // 添加到单例缓存中
        addSingleton(name, bean);
        return bean;
    }
}
