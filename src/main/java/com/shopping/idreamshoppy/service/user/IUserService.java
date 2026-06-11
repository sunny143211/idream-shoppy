package com.shopping.idreamshoppy.service.user;

import com.shopping.idreamshoppy.dto.UserDto;
import com.shopping.idreamshoppy.model.User;
import com.shopping.idreamshoppy.request.CreateUserRequest;
import com.shopping.idreamshoppy.request.UserUpdateRequest;

public interface IUserService {

    User getUserById(Long userId);
    User createUser(CreateUserRequest request);
    User updateUser(UserUpdateRequest request, Long userId);
    void deleteUser(Long userId);

    UserDto convertUserToDto(User user);
}
