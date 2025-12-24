package uz.brb.caffeine_cache.service;

import org.springframework.data.domain.Pageable;
import uz.brb.caffeine_cache.dto.response.Response;

import java.time.LocalDateTime;

public interface ApiLogService {
    Response<?> saveLog(String username, String method, String path, LocalDateTime time, long duration);

    Response<?> getAll(Pageable pageable);
}