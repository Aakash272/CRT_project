package com.Rcoem_B4.Nagpur.userServiceImple;

import com.Rcoem_B4.Nagpur.Repository.UserRepository;
import com.Rcoem_B4.Nagpur.Service.UserService;
import com.Rcoem_B4.Nagpur.model.UserModel;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImplementatiom implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public UserModel create(UserModel user) {

        return userRepository.save(user);
    }

    public UserModel getUserById(Long id) {
        UserModel response = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return response;
    }

    public void deleteUserById(Long id) {
     userRepository.deleteById(id);


    }

    public List<UserModel> getAllUser() {
        List<UserModel> response=userRepository.findAll();
        return response;
    }

    public UserModel AddStudent(UserModel userModel) {

        return  userRepository.save(userModel);
    }

    public void DeleteStudent(Long id) {
        userRepository.deleteById(id);
    }
}