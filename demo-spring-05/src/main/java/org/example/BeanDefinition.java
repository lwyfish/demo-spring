package org.example;

import org.example.property.PropertyValues;

/**
 * @author lwy
 * @date 2026/11/17 16:20
 **/
public class BeanDefinition {
    private Class<?> beanClass;
    // 属性值
    private PropertyValues propertyValues = new PropertyValues();

    public BeanDefinition(Class<?> beanClass) {
        this.beanClass = beanClass;
    }

    public BeanDefinition(Class<?> beanClass, PropertyValues propertyValues) {
        this.beanClass = beanClass;
        this.propertyValues = propertyValues;
    }

    public Class<?> getBeanClass() {
        return beanClass;
    }

    public PropertyValues getPropertyValues() {
        return propertyValues;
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