package com.santhoshikarri.identity_service.service;

import com.santhoshikarri.identity_service.dto.UserDto;

public interface UserService {
    UserDto getUserByUsername(String username);
}
