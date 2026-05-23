package com.Rcoem_B4.Nagpur.Service;

import com.Rcoem_B4.Nagpur.model.UserModel;

import java.util.List;

public interface UserService {

    UserModel create(UserModel user);

    UserModel getUserById(Long id);

    void deleteUserById(Long id);

    List<UserModel> getAllUser();
    UserModel AddStudent(UserModel userModel);

    void DeleteStudent(Long id);
    String generateAiReport(UserModel user);

}
