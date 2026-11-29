package org.example.context;

import org.example.config.ConfigurableListableBeanFactory;

/**
 * 修改BeanFactory中的BeanDefinition
 */
public interface BeanFactoryPostProcessor {
    /**
     * 在所有的 BeanDefinition 加载完成后，实例化 Bean 对象之前，提供修改 BeanDefinition 属性的机制
     */
    void postProcessBeanFactory(ConfigurableListableBeanFactory beanFactory);
}
