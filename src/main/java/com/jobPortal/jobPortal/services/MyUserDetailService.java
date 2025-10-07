package com.jobPortal.jobPortal.services;

import com.jobPortal.jobPortal.entity.UserEntity;
import com.jobPortal.jobPortal.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class MyUserDetailService implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String userName) throws UsernameNotFoundException {
        Optional<UserEntity> optionalUser=userRepository.findByUserName(userName);

        if (optionalUser.isEmpty()) {
            throw new UsernameNotFoundException("User not found: " + userName);
        }

        return new MyPrincipalService(optionalUser.get());
    }}
