package com.itnian.cn.turbo.admin.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 *  用户后台管理
 */
@Slf4j
@RestController
@RequiredArgsConstructor //将标有final字段的属性，在编译时就生成构造器函数
@RequestMapping("admin/user")
@CrossOrigin(origins = "*")
public class UserAdminController {

}
