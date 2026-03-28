package com.learn.product.service;

import com.learn.product.dto.UserDTO;
import com.learn.product.entity.User;
import com.learn.product.mapper.UserMapper;
import com.learn.product.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserRepository userRepository;
    @Override
    public UserDTO createUser(UserDTO dto) {
        User user = UserMapper.toEntity(dto);
        user= userRepository.save(user);


        return UserMapper.toDTO(user);
    }
}
