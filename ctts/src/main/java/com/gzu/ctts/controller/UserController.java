package com.gzu.ctts.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.gzu.ctts.common.Result;
import com.gzu.ctts.common.context.CurrentUserContext;
import com.gzu.ctts.common.login.LoginUser;
import com.gzu.ctts.dto.LoginUserDTO;
import com.gzu.ctts.dto.UserDTO;
import com.gzu.ctts.entity.User;
import com.gzu.ctts.service.UserService;
import com.gzu.ctts.vo.UserVO;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/{id}")
    public Result<UserVO> getUserById(@PathVariable Long id) {
        return Result.success(userService.getUserById(id));
    }

    @GetMapping
    public Result<List<UserVO>> getAllUsers(@RequestParam int pageNum, @RequestParam int pageSize) {
        IPage<User> page = new Page<>(pageNum, pageSize);
        return Result.success(userService.getByPage(page));
    }

    // 注册用户
    @PostMapping("/register")
    public Result<UserVO> registerUser(@RequestBody UserDTO userDTO) {
        return Result.success(userService.registerUser(userDTO));
    }

    // 用户登录
    @PostMapping("/login")
    public Result<String> loginUser(@RequestBody LoginUserDTO userDTO) {
        return Result.success(userService.loginUser(userDTO));
    }
}
