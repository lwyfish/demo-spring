package org.example;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * @author lwy
 * @date 2026/11/17 16:23
 **/
public class BeanFactoryold {
    private Map<String, BeanDefinition> beanDefinitionMap = new ConcurrentHashMap<>();

    public void registerBeanDefinition(String beanName, BeanDefinition beanDefinition) {
        beanDefinitionMap.put(beanName, beanDefinition);
    }

    public BeanDefinition getBeanDefinition(String beanName) {
        return beanDefinitionMap.get(beanName);
    }

    public Object getBean(String beanName) {
        return getBeanDefinition(beanName).getBean();
    }
}
