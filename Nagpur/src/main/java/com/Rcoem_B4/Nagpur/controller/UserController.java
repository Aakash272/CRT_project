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
    @GetMapping("/updateOptions")
    public String updateOptions(){

        return "updateOptions";
    }

    @GetMapping("/searchById")
    public String searchById(){

        return "searchById";
    }

    @GetMapping("/searchByName")
    public String searchByName(){

        return "searchByName";
    }

    @GetMapping("/searchByEmail")
    public String searchByEmail(){

        return "searchByEmail";
    }

    @GetMapping("/searchByDescription")
    public String searchByDescription(){

        return "searchByDescription";
    }

    @GetMapping("/findStudentById")
    public String findStudentById(@RequestParam Long id,
                                  Model model){

        UserModel user = userSerivce.getUserById(id);

        model.addAttribute("user", user);

        return "updateStudent";
    }

    @PostMapping("/updateStudent")
    public String updateStudent(@ModelAttribute UserModel user){

        userSerivce.create(user);

        return "redirect:/users/students";
    }

    @GetMapping("/findStudentByName")
    public String findStudentByName(@RequestParam String name,
                                    Model model){

        UserModel user = userSerivce.getUserByName(name);

        model.addAttribute("user", user);

        return "updateStudent";
    }

    @GetMapping("/findStudentByEmail")
    public String findStudentByEmail(@RequestParam String email,
                                     Model model){

        UserModel user = userSerivce.getUserByEmail(email);

        model.addAttribute("user", user);

        return "updateStudent";
    }

    @PostMapping("/generate-ai-report")
    public String generateAiReport(@ModelAttribute UserModel user, Model model) {

        String report = userSerivce.generateAiReport(user);

        user.setReport(report);

        model.addAttribute("user", user);

        return "aiReport";
    }
}