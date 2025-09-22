package com.org.blog.serviceimpl;


@Service
public class UserServiceImpl implements UserService{

    UserRepository repo;
    UserServiceImpl(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    public ResponseEntity<UserDto> getUserById(int id){

        ResponseEntity<UserDto> entity= null;

        entity = repo.getById(id).orElseThrow(()-> new ResourceNotFoundException("User","Id",id));

    }

    public String createUser(UserDto userDto){

        User user = new User();
        user.setName(userDto.getName());
        user.setAbout(userDto.getAbout());
        user.setEmail(userDto.getEmail());
        user.setPassword(userDto.getPassword());

        repo.save(user);

        return "User created successfully";
    }

    public String updateUser(UserDto userDto, int id){

        repo.get
    }

    public String deleteUser(int id){
        // Implementation here
    }

}
