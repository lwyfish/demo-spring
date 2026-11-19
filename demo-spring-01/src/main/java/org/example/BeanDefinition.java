package org.example;

import java.util.Objects;

/**
 * @author lwy
 * @date 2026/11/17 16:20
 **/
public class BeanDefinition {
    private Object bean;

    public BeanDefinition(Object bean) {
        this.bean = bean;
    }

    public Object getBean() {
        return bean;
    }

}
