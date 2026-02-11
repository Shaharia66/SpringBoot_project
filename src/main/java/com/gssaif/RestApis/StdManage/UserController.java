package com.gssaif.RestApis.StdManage;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
public class UserController {
    @GetMapping("/hello")
    public String hello() {
        return "hello saif";
    }
    @GetMapping("/info")
    public UserEntity getUserEntity() {
        UserEntity user = new UserEntity(101, "saif", "xyz@em.com");
        return user;
    }
}
