package com.app.ecom;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class UserService {
    private List<User> userList = new ArrayList<>();
    private Long nextId = 1L;
    public List<User> fetchAllUsers() {
        return userList; 
    }

    public void addUser(User user)
    {
        user.setId(nextId++); // incrementing the id for the users
        userList.add(user);
    }

    public User fetchUser(Long id)
    {
        for(User user : userList)
        {
            if(user.getId().equals(id))
                {
                    return user;
                }
        }
        return null;
    }
}
