package com.app.ecom;

// import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    // private List<User> userList = new ArrayList<>();


    @GetMapping("/api/users")
    // for controlling the response entity we can use ResponseEntity class 
    // which is a generic class that represents the entire HTTP response, including the status code, headers, and body. 
    // It allows us to customize the response based on our requirements.
    public ResponseEntity<List<User>> getAllUsers()
    {
        return new ResponseEntity<>(userService.fetchAllUsers(), HttpStatus.OK); // if changed from OK to NOT_FOUND
        // return ResponseEntity.ok(userService.fetchAllUsers());
    }
    // @GetMapping("/api/users")
    // public List<User> getAllUsers()
    // {
    //     return userService.fetchAllUsers();
    // }

    // public List<User> getAllUsers() {
    //     // Logic to retrieve all users from the database
    //     return userList; 
    // }


    @GetMapping("/api/users/{id}")
    public ResponseEntity<User> getUser(@PathVariable Long id)
    {
        //return userService.fetchUser(id);

        // for null check
        // User user = userService.fetchUser(id);
        // if(user == null)
        // {
        //     return ResponseEntity.notFound().build();
        // }
        // return ResponseEntity.ok(user);

        // for Optional
        return userService.fetchUser(id)    
                            .map(ResponseEntity::ok)
                            .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping("/api/users")
    public ResponseEntity<String> createUser(@RequestBody User user)
    {
        userService.addUser(user);
        //return "User Added successfully";
        return ResponseEntity.ok("User Added successfully");
       // return new ResponseEntity<>("User Added successfully", HttpStatus.CREATED);
    }

    // public List<User> createUser(@RequestBody User user)
    // {
    //     userList.add(user);
    //     return userList;
    // }

    @PutMapping("/api/users/{id}")
    public ResponseEntity<String> updateUser(@PathVariable Long id, @RequestBody User updatedUser)
    {
        return userService.fetchUser(id)
                .map(existingUser -> {
                    existingUser.setFirstName(updatedUser.getFirstName());
                    existingUser.setLastName(updatedUser.getLastName());
                    return ResponseEntity.ok("User updated successfully");
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}
