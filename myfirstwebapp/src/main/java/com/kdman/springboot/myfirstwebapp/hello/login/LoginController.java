package com.kdman.springboot.myfirstwebapp.hello.login;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
public class LoginController {
    private Logger logger = LoggerFactory.getLogger(getClass());

    private AuthenticationService authenticationService;

    public LoginController(AuthenticationService authenticationService) {
        super();
        this.authenticationService = authenticationService;
    }

    // Model : Model Map 추가 및 JSP 값 설정 가능
    @RequestMapping( value = "login", method= RequestMethod.GET)
    public String login() {
        return "login"; // 해당 return 값이 jsp 파일의 이름 (확장자 제외)
    }
    @RequestMapping(value = "login", method = RequestMethod.POST)
    public String gotoWelcomePage(@RequestParam String name, @RequestParam String password, ModelMap model) {

        // Authentication
        // valid name - kdman
        // valid password - dummy
        if (authenticationService.authenticate(name, password)) {
            model.put("name", name);
            model.put("password", password);
            return "welcome"; // 유효한 계정일 떄 welcome.jsp 로 연결
        }
        model.put("errorMessage", "Invalid Credentials!");
        return "login"; //  유효하지 않은 계쩡일 떄, login.jsp 로 연결
    }

}
