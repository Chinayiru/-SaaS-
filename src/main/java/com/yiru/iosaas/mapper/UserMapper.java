package com.yiru.iosaas.mapper;

import com.yiru.iosaas.entity.User;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserMapper {
    
    User findByEmail(String email);
    
    User findById(Long id);
    
    int countByEmail(String email);
    
}
