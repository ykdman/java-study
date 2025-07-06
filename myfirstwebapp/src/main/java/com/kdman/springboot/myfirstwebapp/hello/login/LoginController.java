package com.kdman.springboot.myfirstwebapp.hello.login;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
public class LoginController {
    private Logger logger = LoggerFactory.getLogger(getClass());

    // Model : Model Map 추가 및 JSP 값 설정 가능
    @RequestMapping("login")
    public String login(@RequestParam String name, ModelMap model) {
        model.put("name", name);
        logger.info("Request Params Is {}", name); // 로깅 추가
        return "login"; // 해당 return 값이 jsp 파일의 이름 (확장자 제외)
    }
}
