package com.org.blog.service;
import org.springframework.http.ResponseEntity;
public interface UserService {

    public ResponseEntity<UserDto> getUserById(int id);

    public String createUser(UserDto userDto);

    public String updateUser(UserDto userDto, int id);

    public String deleteUser(int id);

}
