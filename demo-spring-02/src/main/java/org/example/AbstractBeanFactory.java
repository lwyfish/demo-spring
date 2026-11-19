package org.example;

import org.example.single.DefaultSingletonBeanRegistry;

/**
 * @author lwy
 * @date 2026/11/18 20:24
 **/
public abstract class AbstractBeanFactory extends DefaultSingletonBeanRegistry implements BeanFactory {


    /**
     * 模板方法
     *
     * @param name
     * @return
     */
    @Override
    public Object getBean(String name) {
        // 1. 先从缓存中获取实例
        Object bean = getSingleton(name);
        if (bean != null) {
            return bean;
        }
        // 2. 如果没有则创建实例
        BeanDefinition beanDefinition = getBeanDefinition(name);
        return createBean(name, beanDefinition);
    }

    abstract BeanDefinition getBeanDefinition(String name);

    abstract Object createBean(String name, BeanDefinition beanDefinition);
}
