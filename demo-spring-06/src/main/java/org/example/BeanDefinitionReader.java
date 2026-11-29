package org.example;

import org.example.resource.Resource;
import org.example.resource.ResourceLoader;

public interface BeanDefinitionReader {
    BeanDefinitionRegistry getRegistry();

    ResourceLoader getResourceLoader();

    void loadBeanDefinitions(Resource resource);

    void loadBeanDefinitions(String location);

    void loadBeanDefinitions(String... locations);

}
