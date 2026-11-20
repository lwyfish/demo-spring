package org.example;

/**
 * @author lwy
 * @date 2026/11/17 16:20
 **/
public class BeanDefinition {
    private Class<?> beanClass;

    public BeanDefinition(Class<?> beanClass) {
        this.beanClass = beanClass;
    }

    public Class<?> getBeanClass() {
        return beanClass;
    }
}

//public class BeanDefinition {
//    private Class<?> beanClass;
//
//    public BeanDefinition(Class<?> beanClass) {
//        this.beanClass = beanClass;
//    }
//
//    public Class<?> getBeanClass() {
//        return beanClass;
//    }
//}