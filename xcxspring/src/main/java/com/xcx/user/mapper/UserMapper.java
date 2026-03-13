package com.xcx.user.mapper;

import com.xcx.user.entity.User;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author xswl
 * @since 12:21:40
 */
public interface UserMapper extends BaseMapper<User> {

    @Select("select count(1) from m_user where username = #{username}")
    Integer countUserByName(String username);

    @Select("select * from m_user where username = #{username}")
    User getUserByName(String username);

    @Update("update m_user set avatar = #{avatar} where id = #{userId}")
    void updateUserAvatar(Integer userId, String avatar);

    @Update("update m_user set username = #{username} where id = #{userId}")
    void updateUsername(Integer userId, String username);

    @Update("update m_user set sex = #{sex} where id = #{userId}")
    void updateSex(Integer userId, String sex);

    @Update("update m_user set school = #{school} where id = #{userId}")
    void updateSchool(Integer userId, String school);

    @Update("update m_user set phone = #{phone} where id = #{userId}")
    void updatePhone(Integer userId, String phone);

    @Select("select * from m_user where openid = #{openid}")
    User getUserByOpenid(String openid);
}
