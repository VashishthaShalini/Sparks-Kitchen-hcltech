package com.foodapp.backend.service;

import java.util.List;
import com.foodapp.backend.model.Cart;
import com.foodapp.backend.model.User;
import com.foodapp.backend.repository.UserRepository;
import org.springframework.stereotype.Service;
import com.foodapp.backend.model.Role;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User registerUser(User user) {

        if (userRepository.findByEmail(user.getEmail()) != null) {
            throw new RuntimeException("Email already exists");
        }

        user.setRole(Role.USER);

        Cart cart = user.getCart();

        if (cart == null) {
            cart = new Cart();
            cart.setUser(user);
            user.setCart(cart);
        }


        return userRepository.save(user);
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
}

