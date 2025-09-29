package com.example.ssm_vue3_demo.mapper;

import com.example.ssm_vue3_demo.entity.User;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface UserMapper {
    List<User> getAllUsers();
}