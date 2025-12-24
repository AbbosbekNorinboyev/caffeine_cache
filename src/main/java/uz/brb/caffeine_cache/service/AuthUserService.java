package uz.brb.caffeine_cache.service;

import uz.brb.caffeine_cache.dto.request.LoginRequest;
import uz.brb.caffeine_cache.dto.request.RegisterRequest;
import uz.brb.caffeine_cache.dto.request.UpdatePasswordRequest;
import uz.brb.caffeine_cache.dto.response.Response;

public interface AuthUserService {
    Response<?> register(RegisterRequest registerRequest);

    Response<?> login(LoginRequest loginRequest);

    Response<?> changePassword(UpdatePasswordRequest request);
}