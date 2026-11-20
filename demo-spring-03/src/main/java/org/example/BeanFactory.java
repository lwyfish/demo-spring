package org.example;

public interface BeanFactory {
    Object getBean(String name);

    Object getBean(String name, Object... args);
}
