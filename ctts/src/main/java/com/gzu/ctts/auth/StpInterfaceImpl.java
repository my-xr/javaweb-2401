package com.gzu.ctts.auth;

import cn.dev33.satoken.stp.StpInterface;
import com.gzu.ctts.entity.Role;
import com.gzu.ctts.service.UserService;
import com.gzu.ctts.vo.UserVO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component    // 保证此类被 SpringBoot 扫描，完成 Sa-Token 的自定义权限验证扩展
@RequiredArgsConstructor
public class StpInterfaceImpl implements StpInterface {

    private final UserService userService;

    /**
     * 返回一个账号所拥有的权限码集合
     */
    @Override
    public List<String> getPermissionList(Object loginId, String loginType) {
        // 本 list 仅做模拟，实际项目中要根据具体业务逻辑来查询权限
        List<String> list = new ArrayList<String>();
        list.add("USER_READ");
        return list;
    }

    /**
     * 返回一个账号所拥有的角色标识集合 (权限与角色可分开校验)
     */
    @Override
    public List<String> getRoleList(Object loginId, String loginType) {
        // 本 list 仅做模拟，实际项目中要根据具体业务逻辑来查询角色
        UserVO vo = userService.getUserById(Long.parseLong(loginId.toString()));
        if (vo == null) {
            return null;
        }
        return vo.getRoles().stream().map(Role::getRoleCode).toList();
    }

}