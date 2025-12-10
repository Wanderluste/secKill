package com.cy.seckill.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cy.seckill.pojo.User;
import com.cy.seckill.vo.LoginVO;
import com.cy.seckill.vo.RespBean;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author augustus
 * @since 2025-11-24
 */
public interface IUserService extends IService<User> {

    RespBean doLogin(LoginVO loginVO, HttpServletRequest request, HttpServletResponse response);
}
