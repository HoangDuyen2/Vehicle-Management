package tipone.buone.api.vehiclemanagement.common.utils;

import lombok.RequiredArgsConstructor;
import org.springframework.cache.Cache;
import org.springframework.cache.CacheManager;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CacheUtil {
    private final CacheManager cacheManager;
    public <T> T getDataFromCache(String cacheName, Object key, Class<T> type){
        Cache cache = cacheManager.getCache(cacheName);
        return (cache != null) ? cache.get(key, type) : null;
    }

    public void putDataInCache(String cacheName, Object key, Object value){
        Cache cache = cacheManager.getCache(cacheName);
        if (cache != null)
            cache.put(key, value);
    }

    public void deleteDataInCache(String cacheName, Object key){
        Cache cache = cacheManager.getCache(cacheName);
        if (cache != null)
            cache.evict(key);
    }
}