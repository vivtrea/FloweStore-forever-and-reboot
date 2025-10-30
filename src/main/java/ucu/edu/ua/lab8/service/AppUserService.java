package ucu.edu.ua.lab8.service;


import java.util.List;

import org.springframework.stereotype.Service;

import ucu.edu.ua.lab8.model.AppUser;
import ucu.edu.ua.lab8.repository.AppUserRepository;

@Service
public class AppUserService {
    private AppUserRepository appUserRepository;
    
    public AppUserService(AppUserRepository appUserRepository){
        this.appUserRepository = appUserRepository;
    }
    public List<AppUser> getAppUsers(){
        return appUserRepository.findAll();
    }
    public AppUser createAppUser(AppUser appUserser){
        return appUserRepository.save(appUserser);
    }
}
