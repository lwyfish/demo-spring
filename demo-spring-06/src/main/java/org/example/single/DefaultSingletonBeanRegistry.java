package org.example.single;

import org.example.single.SingleBeanRegistry;

import java.util.HashMap;
import java.util.Map;

/**
 * @author lwy
 * @date 2026/11/19 15:51
 **/
public class DefaultSingletonBeanRegistry implements SingleBeanRegistry {
    private Map<String, Object> singletonObjects = new HashMap<>();
    @Override
    public Object getSingleton(String beanName) {
        return singletonObjects.get(beanName);
    }
    public void addSingleton(String beanName, Object bean) {
        singletonObjects.put(beanName, bean);
    }
}
