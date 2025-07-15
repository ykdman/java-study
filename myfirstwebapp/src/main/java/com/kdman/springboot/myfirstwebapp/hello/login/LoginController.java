package com.kdman.springboot.myfirstwebapp.hello.login;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
public class LoginController {
    private Logger logger = LoggerFactory.getLogger(getClass());

    // Model : Model Map 추가 및 JSP 값 설정 가능
    @RequestMapping( value = "login", method= RequestMethod.GET)
    public String login() {
        return "login"; // 해당 return 값이 jsp 파일의 이름 (확장자 제외)
    }
    @RequestMapping(value = "login", method = RequestMethod.POST)
    public String gotoWelcomePage(@RequestParam String name, @RequestParam String password, ModelMap model) {
        model.put("name", name);
        model.put("password", password);
        return "welcome";
    }

}
