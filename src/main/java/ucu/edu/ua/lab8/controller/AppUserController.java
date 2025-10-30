package ucu.edu.ua.lab8.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import ucu.edu.ua.lab8.model.AppUser;
import ucu.edu.ua.lab8.service.AppUserService;

@RestController
public class AppUserController {
    private AppUserService appUserService;
    @Autowired
    private AppUserController(AppUserService appUserService){
        this.appUserService = appUserService;
    }
    @GetMapping("/appusers")
    public List<AppUser> getAppUsers(){
        return appUserService.getAppUsers();

    }
    @PostMapping("/appusers")
    public AppUser createAppUser(AppUser appUser){
        return appUserService.createAppUser(appUser);
    }
}
