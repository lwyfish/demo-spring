package org.example.context;

import org.example.DefaultListableBeanFactory;
import org.example.XmlBeanDefinitionReader;

/**
 * @author lwy
 * @date 2026/11/29 15:59
 **/
public abstract class AbstractXmlApplicationContext extends AbstractRefreshableApplicationContext {

    @Override
    void loadBeanDefinitions(DefaultListableBeanFactory beanFactory) {
        XmlBeanDefinitionReader xmlBeanDefinitionReader = new XmlBeanDefinitionReader(beanFactory);
        String[] locations = getConfigLocations();
        if (locations != null) {
            xmlBeanDefinitionReader.loadBeanDefinitions(locations);
        }
    }

    //???
    abstract String[] getConfigLocations();
}
