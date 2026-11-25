package org.example.resource;

public interface ResourceLoader {
    String CLASSPATH = "classpath:";

    Resource getResource(String location);
}
