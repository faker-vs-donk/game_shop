package com.qile.game_shop.intercept;

import com.alibaba.fastjson.JSON;
import com.qile.game_shop.utils.JwtUtils;
import com.qile.game_shop.vo.ResultVo;
import org.springframework.util.StringUtils;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.PrintWriter;

public class LoginIntercept implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        //检查一下前端传过来的token
        response.setContentType("application/json;charset=UTF-8");
        String token = request.getHeader("token");
        if(!StringUtils.hasText(token)){

            PrintWriter writer =response.getWriter();
            writer.write(JSON.toJSONString(ResultVo.reject("token没传")));
            writer.close();
            writer.flush();

            return false;
        }
        try{
            JwtUtils.getUserName(token);
            return true;
        }catch (Exception e){
            PrintWriter writer =response.getWriter();
            writer.write(JSON.toJSONString(e.getMessage()));
            writer.close();
            writer.flush();

            return false;
        }

        //是不是token没传，或token不合法

    }

    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler, ModelAndView modelAndView) throws Exception {

    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {

    }
}
