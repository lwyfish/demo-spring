package org.example.context;

import java.util.Map;

/**
 * @author lwy
 * @date 2026/11/29 16:05
 **/
public class ClassPathXmlApplicationContext extends AbstractXmlApplicationContext {

    private String[] configLocations;

    public ClassPathXmlApplicationContext(String configLocation) {
        this.configLocations = new String[]{configLocation};
    }

    public ClassPathXmlApplicationContext(String[] configLocations) {
        this.configLocations = configLocations;
    }

    @Override
    String[] getConfigLocations() {
        return configLocations;
    }

}
