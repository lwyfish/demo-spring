package org.example.instantiate;

import org.example.BeanDefinition;

import java.lang.reflect.Constructor;

public interface InstantiationStrategy {
    /**
     * 实例化对象
     * @param beanDefinition
     * @param beanName
     * @param constructor
     * @param args
     * @return
     */
    Object instantiate(BeanDefinition beanDefinition, String beanName, Constructor constructor, Object[] args);
}
