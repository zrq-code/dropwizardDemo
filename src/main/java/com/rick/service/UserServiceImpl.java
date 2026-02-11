package com.rick.service;

import com.google.inject.Inject;
import com.rick.DropwizardDemoConfiguration;
import com.rick.constant.ResponseCode;
import com.rick.exception.BizException;
import com.rick.repository.UserRepository;
import com.rick.utils.DateUtils;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor(onConstructor_ = {@Inject})
public class UserServiceImpl implements UserService{

    private final UserRepository userRepository;
    private final DropwizardDemoConfiguration config;
    private final DateUtils dateUtils;

    @Override
    public String getUserById(Long id) {
        // 1. 校验参数：非法则抛业务异常
        if (id == null || id <= 0) {
            throw new BizException(ResponseCode.USER_ID_ILLEGAL);
        }

        // 2. 查询用户：不存在则抛业务异常
        String userName = userRepository.find(id);
        if (userName == null || userName.isEmpty()) {
            throw new BizException(ResponseCode.USER_NOT_FOUND);
        }

        // 3. 正常业务逻辑
        String currentTime = dateUtils.getCurrentTime();
        return String.format("User[%s] from %s, query time: %s",
                userName.trim(),
                config.getMessage().trim(),
                currentTime);
    }
}
