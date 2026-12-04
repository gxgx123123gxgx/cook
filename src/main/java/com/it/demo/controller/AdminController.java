package com.it.demo.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.it.demo.common.R;
import com.it.demo.entity.Admin;
import com.it.demo.service.AdminService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.DigestUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import javax.servlet.http.HttpServletRequest;
@Slf4j
@RestController
@RequestMapping("/admin")
public class AdminController {
    @Autowired
    private AdminService adminservice;
    @PostMapping("/login")
    public R<Admin> login(@RequestBody Admin admin, HttpServletRequest request){
        log.info(admin.getName());
        String name=admin.getName();
        String password= admin.getPassword();
        log.info(name);
        password= DigestUtils.md5DigestAsHex(password.getBytes());
        LambdaQueryWrapper<Admin> queryWrapper=new LambdaQueryWrapper<>();
        queryWrapper.like(Admin::getName,admin.getName());
        Admin adm=new Admin();
        try{
            adm=adminservice.getOne(queryWrapper);
            log.info(adm.getPassword());
        }catch(NullPointerException e){
            return R.error("无用户信息");
        }
        adm=adminservice.getOne(queryWrapper);

        log.info(password);
        if (adm==null){
            return R.error("登陆失败");
        }
        if (!adm.getPassword().equals(password)){
            return R.error("登陆失败2");
        }
        request.getSession().setAttribute("admin",adm.getId());
        return R.success(adm);
    }
      /*用户退出*/
    @PostMapping("/logout")
    public R<String> logout(HttpServletRequest request){
        request.getSession().invalidate();
        return R.success("退出成功");
    }

}
