package com.org.blog.controller;


@RestController
@RequestMapping("/api/users")
public class UserController {

    @GetMapping("/getuserinfo/id")
    public ResponseEntity<UserDto> getUserById(@PathVariable int id) {
        UserDto user = userService.getUserById(id);
        return ResponseEntity.ok(user);
    }

    @PostMapping("/createuser/user")
    public String createUser(@RequestBody UserDto userDto) {
        userService.createUser(userDto);
        return "User created successfully";
    }



}
