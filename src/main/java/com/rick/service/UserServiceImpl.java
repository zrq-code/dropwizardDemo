package com.rick.service;

import com.google.inject.Inject;
import com.rick.constant.ResponseCode;
import com.rick.dto.UserDTO;
import com.rick.entity.User;
import com.rick.exception.BizException;
import com.rick.mapper.UserMapper;
import com.rick.repository.UserRepository;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.stream.Collectors;

@RequiredArgsConstructor(onConstructor_ = {@Inject})
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    public UserDTO getUserById(Long id) {
        return userRepository.findById(id)
                .map(userMapper::toDTO)
                .orElseThrow(() -> new BizException(ResponseCode.USER_NOT_FOUND));
    }

    @Override
    public UserDTO create(UserDTO userDTO) {
        // 业务校验：用户名唯一
        if (userRepository.findByUsername(userDTO.getUsername()).isPresent()) {
            throw new BizException(ResponseCode.USER_EXIST);
        }
        User user = userMapper.toEntity(userDTO);
        User savedUser = userRepository.save(user);
        return userMapper.toDTO(savedUser);
    }

    // 删除：加 
    @Override
    public void delete(Long id) {
        // 业务校验：用户存在
        if (userRepository.findById(id).isEmpty()) {
            throw new BizException(ResponseCode.USER_NOT_FOUND);
        }
        userRepository.delete(id);
    }

    // 修改：加 
    @Override
    public UserDTO update(Long id, UserDTO userDTO) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("用户不存在"));
        // 仅更新允许修改的字段
        user.setUsername(userDTO.getUsername());
        user.setEmail(userDTO.getEmail());
        User updatedUser = userRepository.update(user);
        return userMapper.toDTO(updatedUser);
    }

    @Override
    public List<UserDTO> listAll(int page, int size) {
        return userRepository.findAll(page, size).stream()
                .map(userMapper::toDTO)
                .collect(Collectors.toList());
    }
}
