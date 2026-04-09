package com.stadtbild.backend.services;

import com.stadtbild.backend.dtos.LoginDetailsDTO;
import com.stadtbild.backend.dtos.RegistrationDetailsDTO;
import com.stadtbild.backend.dtos.UserDTO;
import com.stadtbild.backend.entities.User;
import com.stadtbild.backend.repositories.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserDTO login(LoginDetailsDTO loginDetails) {
        User user =  userRepository.findByMailAddressAndPassword(loginDetails.getMailAddress(), loginDetails.getPassword());

        if(user == null) {
            return  null;
        }

        return new UserDTO(user.getUserId(), user.getName());
    }

    public UserDTO register(RegistrationDetailsDTO registrationDetails) {
        User user = new User();
        user.setName(registrationDetails.getName());
        user.setPassword(registrationDetails.getPassword());
        user.setMailAddress(registrationDetails.getMailAddress());

        User createdUser = userRepository.save(user);
        return new UserDTO(createdUser.getUserId(), createdUser.getName());
    }
}
