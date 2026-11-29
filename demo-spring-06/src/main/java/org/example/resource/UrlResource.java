package org.example.resource;

import org.example.resource.Resource;

import java.io.InputStream;
import java.net.URL;

public class UrlResource implements Resource {
    private URL url;

    public UrlResource(URL url) {
        this.url = url;
    }

    @Override
    public InputStream getInputStream() {
        try {
            return url.openStream();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}
