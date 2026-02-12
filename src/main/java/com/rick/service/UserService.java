package com.rick.service;

import com.rick.dto.UserDTO;

import java.util.List;


public interface UserService {
    UserDTO create(UserDTO userDTO);

    // 删除
    void delete(Long id);

    // 修改
    UserDTO update(Long id, UserDTO userDTO);

    // 单个查询
    UserDTO getUserById(Long id);

    // 列表查询
    List<UserDTO> listAll(int page, int size);

}
