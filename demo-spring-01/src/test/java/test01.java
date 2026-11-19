import cn.hutool.cache.CacheUtil;
import cn.hutool.cache.impl.TimedCache;

import java.util.Set;

/**
 * @author lwy
 * @date 2026/11/17 09:56
 **/
public class test01 {
    public static void main(String[] args) {
        new test01().aa();
    }

    public void aa() {
        TimedCache<String, String> cache = CacheUtil.newTimedCache(11 * 60 * 1000L);
        cache.put("key", "value");
//        cache.keySet().removeIf(key -> "key".equals(key));
        Set<String> strings = cache.keySet();
        for (String string : strings) {
            if (string.equals("key")) {
                cache.remove(string);
            }
        }
        cache.remove("key1");
        System.out.println(cache.get("key"));
    }
}
