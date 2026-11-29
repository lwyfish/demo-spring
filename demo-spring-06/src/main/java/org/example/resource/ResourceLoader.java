package org.example.resource;

import org.example.resource.Resource;

public interface ResourceLoader {
    String CLASSPATH = "classpath:";

    Resource getResource(String location);
}
