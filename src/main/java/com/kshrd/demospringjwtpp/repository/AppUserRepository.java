package com.kshrd.demospringjwtpp.repository;

import com.kshrd.demospringjwtpp.model.entity.AppUser;
import com.kshrd.demospringjwtpp.model.entity.AppUserRole;
import com.kshrd.demospringjwtpp.model.request.RegisterRequest;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface AppUserRepository {

    @Results(id = "userMapper", value = {
            @Result(property = "userId", column = "user_id"),
            @Result(property = "fullName", column = "full_name"),
            @Result(property = "roles", column = "user_id",
                many = @Many(select = "getAllRolesByUserId")
            )
    })
    @Select("""
        SELECT * FROM app_users
        WHERE email = #{email}
    """)
    AppUser findUserByEmail(String email);

    @ResultMap("userMapper")
    @Select("""
        SELECT * FROM app_users
    """)
    AppUser getAll();



    @Select("""
        SELECT role_name FROM roles r
        INNER JOIN user_role ur 
        ON r.role_id = ur.role_id
        WHERE user_id = #{userId}
    """)
    List<String> getAllRolesByUserId(Integer userId);

    @Results(id = "userMapper2", value = {
            @Result(property = "userId", column = "user_id"),
            @Result(property = "fullName", column = "full_name")

    })

    @Insert("""
    INSERT INTO app_users (full_name, email, password)
    VALUES (#{fullName}, #{email}, #{password})
""")
    @Options(useGeneratedKeys = true, keyProperty = "userId", keyColumn = "user_id")
    void insertUser(AppUser appUser);

    @Results(id = "MapUserRole", value = {
            @Result(property = "userId", column = "user_id"),
            @Result(property = "roleId", column = "role_id")
    })
    @Select("""
    insert into USER_ROLE 
    values(#{UserId} , #{RoleId})
""")
    Integer insertUserRole(@Param("UserId") Integer UserId ,@Param("RoleId") Integer RoleId);
}
