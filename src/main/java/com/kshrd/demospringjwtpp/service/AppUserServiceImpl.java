package com.kshrd.demospringjwtpp.service;

import com.kshrd.demospringjwtpp.model.entity.AppUser;
import com.kshrd.demospringjwtpp.model.request.RegisterRequest;
import com.kshrd.demospringjwtpp.repository.AppUserRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AppUserServiceImpl implements AppUserService{

    private final AppUserRepository appUserRepository;
    private final PasswordEncoder passwordEncoder;
    private final ModelMapper modelMapper;


    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {

        AppUser appUser = appUserRepository.findUserByEmail(email);

        if(appUser == null) {
            System.out.println("User not found");
        }
        return appUser;
    }

    public AppUser registerUser(AppUser user) {
        appUserRepository.insertUser(user);
        System.out.println("The user id :" + user.getUserId());
        return user;
    }


}
