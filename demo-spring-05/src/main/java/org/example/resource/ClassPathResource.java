package org.example.resource;

import java.io.InputStream;

public class ClassPathResource implements Resource {

    private String path;
    private ClassLoader classLoader;

    public ClassPathResource(String path, ClassLoader classLoader) {
        this.path = path;
        this.classLoader = classLoader;
    }

    @Override
    public InputStream getInputStream() {
        InputStream inputStream = classLoader.getResourceAsStream(path);
        if (inputStream == null) {
            inputStream = classLoader.getResourceAsStream("/" + path);
        }
        if (inputStream == null) {
            inputStream = ClassPathResource.class.getClassLoader().getResourceAsStream(path);
        }
        if (inputStream == null) {
            inputStream = ClassPathResource.class.getClassLoader().getResourceAsStream("/" + path);
        }
        if (inputStream != null) {
            return inputStream;
        }
        return null;
    }
}
