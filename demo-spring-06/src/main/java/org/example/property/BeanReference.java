package org.example.property;

/**
 * @author lwy
 * @date 2026/11/21 17:40
 **/
public class BeanReference {
    private String beanName;
    public BeanReference(String beanName) {
        this.beanName = beanName;
    }
    public String getBeanName() {
        return beanName;
    }
}
