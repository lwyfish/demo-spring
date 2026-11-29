package org.example.context;

import org.example.DefaultListableBeanFactory;
import org.example.config.ConfigurableListableBeanFactory;
import org.example.config.ListableBeanFactory;

/**
 * @author lwy
 * @date 2026/11/29 15:24
 **/
public abstract class AbstractRefreshableApplicationContext extends AbstractApplicationContext {

    //    private ListableBeanFactory beanFactory;
    private DefaultListableBeanFactory beanFactory;

    @Override
    public void refreshBeanFactory() {
        DefaultListableBeanFactory beanFactory = createBeanFactory();
        loadBeanDefinitions(beanFactory);
        this.beanFactory = beanFactory;


    }

    private DefaultListableBeanFactory createBeanFactory() {
        return new DefaultListableBeanFactory();
    }

    abstract void loadBeanDefinitions(DefaultListableBeanFactory beanFactory);


    @Override
    public ConfigurableListableBeanFactory getBeanFactory() {
        return beanFactory;
    }
}
