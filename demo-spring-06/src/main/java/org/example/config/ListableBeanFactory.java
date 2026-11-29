package org.example.config;

import org.example.BeanFactory;

import java.util.Map;

public interface ListableBeanFactory extends BeanFactory {
    //    Object getBeansOfType(Class<?> type);
    String[] getBeanDefinitionNames();

    <T> Map<String, T> getBeansOfType(Class<T> type);
}
