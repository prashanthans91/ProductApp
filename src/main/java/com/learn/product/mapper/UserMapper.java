package com.learn.product.mapper;

import com.learn.product.dto.UserDTO;
import com.learn.product.entity.User;

public class UserMapper{
    public static UserDTO toDTO(User user){
        if(user == null)
            return null;
        UserDTO dto=new UserDTO();
        dto.setName(user.getName());
        dto.setEmail(user.getEmail());
        return dto;
    }
    public static User toEntity(UserDTO dto){
        if(dto == null)
            return null;
        User user=new User();
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
         return user;
    }
}
