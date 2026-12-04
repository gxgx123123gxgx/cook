package com.it.demo.controller;

import cn.hutool.core.lang.Snowflake;
import cn.hutool.core.util.IdUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.it.demo.common.BaseContext;
import com.it.demo.common.R;
import com.it.demo.entity.Admin;
import com.it.demo.entity.Sug;
import com.it.demo.entity.User;
import com.it.demo.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.DigestUtils;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/user")
@Slf4j
public class UserController {
    @Autowired
    private UserService userService;
    /*
     *
     * 用户分页查询
     * */
    @GetMapping("/page")
    public R<Page> page(int page, int pageSize, String name){
        Page pageInfo=new Page(page,pageSize);
        LambdaQueryWrapper<User> queryWrapper=new LambdaQueryWrapper();
        queryWrapper.like(StringUtils.isNotEmpty(name),User::getName,name);
        queryWrapper.orderByDesc(User::getName);
        userService.page(pageInfo,queryWrapper);
        return R.success(pageInfo);
    }
    /*
新增用户*0/
 */
    @PostMapping
    public R<String> save(HttpServletRequest request, @RequestBody User user){
        Snowflake snowflake = IdUtil.createSnowflake(12, 13);
        user.setId(snowflake.nextId());
        user.setPassword(DigestUtils.md5DigestAsHex(user.getPassword().getBytes()));
        //employee.setCreateTime(LocalDateTime.now());
        //employee.setUpdateTime(LocalDateTime.now());
        //Long empId=(Long)request.getSession().getAttribute("employee");
        //employee.setCreateUser(empId);
        //employee.setUpdateUser(empId);
        userService.save(user);
        return R.success("新增用户成功");
    }
    /*
     * 根据id修改用户信息
     * */
    @PutMapping("/userstatus")
    public R<String> update(HttpServletRequest request,@RequestBody User user){
        //Long empId=(Long)request.getSession().getAttribu+te("employee");
        //employee.setUpdateTime(LocalDateTime.now());
        //employee.setUpdateUser(empId);
        User user1=new User();
        user1=userService.getById(user.getId());

            user1.setStatus(user.getStatus());

        userService.updateById(user1);
        return R.success("用户信息修改成功");
    }
    @PutMapping
    public R<String> updatestatus(@RequestBody User user){
        //Long empId=(Long)request.getSession().getAttribu+te("employee");
        //employee.setUpdateTime(LocalDateTime.now());
        //employee.setUpdateUser(empId);
        User user1=new User();
        user1=userService.getById(user.getId());
        user1.setPassword(DigestUtils.md5DigestAsHex(user.getPassword().getBytes()));
        userService.updateById(user1);
        return R.success("用户信息修改成功");
    }
    /*
     * 根据id查询用户信息
     * */
    @GetMapping("/{id}")
    public R<User> getById(@PathVariable Long id){
        log.info("根据id查询用户信息");
        User user=userService.getById(id);
        if (user!=null){
            return R.success(user);
        }
        return R.error("没有查询到用户信息");
    }
    @GetMapping("/id")
    public R<User> getById(){
        log.info("根据id查询用户信息");
        Long id= BaseContext.getCurrentuId();
        User user=userService.getById(id);
        if (user!=null){
            return R.success(user);
        }
        return R.error("没有查询到用户信息");
    }
    @PostMapping("/login")
    public R<User> login(@RequestBody User user, HttpServletRequest request){
        log.info(user.getName());
        String name=user.getName();
        String password= user.getPassword();
        log.info(name);
        password= DigestUtils.md5DigestAsHex(password.getBytes());
        LambdaQueryWrapper<User> queryWrapper=new LambdaQueryWrapper<>();
        queryWrapper.eq(User::getName,user.getName());
        User use=userService.getOne(queryWrapper);
        log.info(use.getPassword());
        log.info(password);
        if (use==null){
            return R.error("登陆失败");
        }else if(use.getStatus()==0)
        {
            return R.error("用户被禁用，请联系管理员解禁");
        }
        if (!use.getPassword().equals(password)){
            return R.error("登陆失败2");
        }
        request.getSession().setAttribute("user",use.getId());
        return R.success(use);
    }
    /*用户退出*/
    @PostMapping("/logout")
    public R<String> logout(HttpServletRequest request){
        request.getSession().invalidate();
        return R.success("退出成功");
    }
    @DeleteMapping
    private R<String> delete(Long[] ids){
        for (Long id : ids)
        {
            userService.removeById(id);
        }
        return R.success("删除成功");
    }
}
