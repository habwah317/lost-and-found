package org.campuslostfound.mapper;

import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.campuslostfound.pojo.User;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserMapper {

    // 手机号+密码登录
    @Select("SELECT * FROM campus_lost_found.user WHERE phone = #{phone} AND password = #{password}")
    User login(@Param("phone") String phone, @Param("password") String password);

    // 根据ID查询用户（溯源用）
    @Select("SELECT * FROM campus_lost_found.user WHERE id = #{id}")
    User selectById(@Param("id") Integer id);
}