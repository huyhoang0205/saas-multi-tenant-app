package com.huyhoang25.saas.service;

import org.springframework.security.core.userdetails.UserDetailsService;

import com.huyhoang25.saas.common.PageResponse;
import com.huyhoang25.saas.request.UserRequest;
import com.huyhoang25.saas.response.UserResponse;

public interface UserService extends UserDetailsService {
    void createUser(final UserRequest request);

    void updateUser(final String userId, final UserRequest request);

    void deleteUser(final String userId);

    UserResponse getUserById(final String userId);

    PageResponse<UserResponse> getAllUsers(final int page, final int size);

    void enableUser(final String userId);

    void disableUser(final String userId);
} 
