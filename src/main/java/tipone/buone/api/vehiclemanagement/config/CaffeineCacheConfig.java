package tipone.buone.api.vehiclemanagement.config;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import org.springframework.cache.CacheManager;
import org.springframework.cache.caffeine.CaffeineCache;
import org.springframework.cache.support.SimpleCacheManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Duration;
import java.util.List;

import static tipone.buone.api.vehiclemanagement.common.constants.Constant.CACHE_DURATIONS;

@Configuration
public class CaffeineCacheConfig {
    @Bean
    public CacheManager cacheManager(){
        SimpleCacheManager simpleCacheManager = new SimpleCacheManager();
        List<CaffeineCache> caffeineCacheList = CACHE_DURATIONS.entrySet().stream().
                                                    map(entry -> new CaffeineCache(
                                                            entry.getKey(), caffeineCacheBuilder(entry.getValue())
                                                    )).toList();
        simpleCacheManager.setCaches(caffeineCacheList);
        return simpleCacheManager;
    }

    private Cache<Object, Object> caffeineCacheBuilder(Duration duration){
        return Caffeine.newBuilder()
                .initialCapacity(100)
                .maximumSize(500)
                .expireAfterAccess(duration)
                .recordStats()
                .build();
    }
}