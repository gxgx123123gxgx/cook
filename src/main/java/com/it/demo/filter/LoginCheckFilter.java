package com.it.demo.filter;


import com.alibaba.fastjson.JSON;
import com.it.demo.common.BaseContext;
import com.it.demo.common.R;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.AntPathMatcher;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * 检查用户是否已经完成登录
 */
@WebFilter(filterName = "loginCheckFilter",urlPatterns = "/*")
@Slf4j
public class LoginCheckFilter implements Filter{
    //路径匹配器，支持通配符
    public static final AntPathMatcher PATH_MATCHER = new AntPathMatcher();

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        HttpServletRequest request = (HttpServletRequest) servletRequest;
        HttpServletResponse response = (HttpServletResponse) servletResponse;

        //1、获取本次请求的URI
        String requestURI = request.getRequestURI();// /backend/index.html

        log.info("拦截到请求：{}",requestURI);

        //定义不需要处理的请求路径
        String[] urls = new String[]{
                "/admin/login",
                "/admin/logout",
                "/backend/**",
                "/common/**",
                "/user/sendMsg",
                "/user/logout",
                "/user/login"
        };


        //2、判断本次请求是否需要处理
        boolean check = check(urls, requestURI);

        //3、如果不需要处理，则直接放行
        if(check){
            log.info("本次请求{}不需要处理",requestURI);
            filterChain.doFilter(request,response);
            return;
        }
        //4、用户判断登录状态，如果已登录，则直接放行
        if (request.getSession().getAttribute("user") == null&&request.getSession().getAttribute("admin") != null){
            log.info("管理员已登录，管理员用户id为：{}",request.getSession().getAttribute("admin"));
            /*
            * 同一个对象同一次请求属于同一个线程 可以从同一个线程中获取id
            * 过滤器中的doFilter controller中的update MYMetaObjectHandler中的updatefill
            * */
            Long aId =(Long) request.getSession().getAttribute("admin");
            BaseContext.setCurrentaId(aId);
            long id=Thread.currentThread().getId();
            log.info("线程id：{}" ,id);
            filterChain.doFilter(request,response);
            return;
        }else if (request.getSession().getAttribute("admin") == null&&request.getSession().getAttribute("user") != null){
            log.info("用户已登录，用户id为：{}",request.getSession().getAttribute("user"));
            /*
             * 同一个对象同一次请求属于同一个线程 可以从同一个线程中获取id
             * 过滤器中的doFilter controller中的update MYMetaObjectHandler中的updatefill
             * */
            Long userId =(Long) request.getSession().getAttribute("user");
            BaseContext.setCurrentuId(userId);
            long id=Thread.currentThread().getId();
            log.info("线程id：{}" ,id);
            filterChain.doFilter(request,response);
            return;

        }
        log.info("未登录");
        //5、如果未登录则返回未登录结果，通过输出流方式向客户端页面响应数据
        response.getWriter().write(JSON.toJSONString(R.error("NOTLOGIN")));
        return;

    }

    /**
     * 路径匹配，检查本次请求是否需要放行
     * @param urls
     * @param requestURI
     * @return
     */
    public boolean check(String[] urls,String requestURI){
        for (String url : urls) {
            boolean match = PATH_MATCHER.match(url, requestURI);
            if(match){
                return true;
            }
        }
        return false;
    }
}
