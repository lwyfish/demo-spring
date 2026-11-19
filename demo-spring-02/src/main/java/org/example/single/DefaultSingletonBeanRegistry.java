package org.example.single;

import java.util.HashMap;
import java.util.Map;

/**
 * @author lwy
 * @date 2026/11/18 20:36
 **/
public class DefaultSingletonBeanRegistry implements SingletonBeanRegistry {
    Map<String, Object> singletonObjects = new HashMap<>();
    @Override
    public Object getSingleton(String name) {
        return singletonObjects.get(name);
    }
    public void addSingleton(String name, Object obj) {
        singletonObjects.put(name, obj);
    }
}
