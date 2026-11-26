package example.resource;

import org.example.resource.ClassPathResource;

import java.net.MalformedURLException;
import java.net.URL;

public class DefaultResourceLoader implements ResourceLoader {
    @Override
    public Resource getResource(String location) {
        if (location.startsWith(CLASSPATH)) {
            // 如果是类路径资源
            return new ClassPathResource(location.substring(CLASSPATH.length()), getClass().getClassLoader());
        } else {
            // 否则，尝试将location作为URL处理
            try {
                URL url = new URL(location);
                return new UrlResource(url);
            } catch (MalformedURLException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
