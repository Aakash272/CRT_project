package com.Rcoem_B4.Nagpur.controller;

import com.Rcoem_B4.Nagpur.model.UserModel;
import com.Rcoem_B4.Nagpur.userServiceImple.UserServiceImplementatiom;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserServiceImplementatiom userSerivce;

    @PostMapping
    @ResponseBody
    public ResponseEntity<UserModel> create(@RequestBody UserModel user) {

        UserModel res = userSerivce.create(user);

        return new ResponseEntity<>(res, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    @ResponseBody
    public ResponseEntity<UserModel> getUserById(@PathVariable Long id){

        UserModel res = userSerivce.getUserById(id);

        return new ResponseEntity<>(res,HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    @ResponseBody
    public ResponseEntity deleteUserById(@PathVariable Long id) {

        userSerivce.deleteUserById(id);

        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @GetMapping("/home")
    public String home() {

        return "index";
    }

    @GetMapping("/students")
    public String getAllUser(Model model) {

        model.addAttribute("users", userSerivce.getAllUser());

        return "students";
    }

    @GetMapping("/newStudent")
    public String addStudent(Model model){

        model.addAttribute("user", new UserModel());

        return "newStudent";
    }

    @PostMapping("/saveStudent")
    public String saveStudent(@ModelAttribute UserModel user){

        userSerivce.create(user);
        return "redirect:/users/students";
    }

    @GetMapping("/deleteStudent/{id}")
    public String deleteStudent(@PathVariable Long id){
        userSerivce.deleteUserById(id);
        return "redirect:/users/students";
    }
}