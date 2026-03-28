package com.learn.product.repository;

import com.learn.product.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository  extends JpaRepository <User,Long>{

}
