package com.example.bokesingle.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.bokesingle.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface UserMapper extends BaseMapper<User> {
    @Select("select * from users where username = #{username}")
    User selectByUsername(@Param("username") String username);
    User selectByEmailUsername(@Param("email") String email);
}
