package com.example.User.Service;

import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class UserService {

    private final List<User> users = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public List<User> getAllUsers() {
        return new ArrayList<>(users);
    }

    public User saveUser(User user) {
        if (user.getId() == null) {
            user.setId(String.valueOf(idGenerator.getAndIncrement()));
        }
        users.add(user);
        return user;
    }
}