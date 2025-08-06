package com.vulnapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;

import javax.servlet.http.HttpServletRequest;

@Controller
public class NoteController {

    @Autowired
    private JdbcTemplate jdbc;

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("notes", jdbc.queryForList("SELECT * FROM notes"));
        return "index";
    }

    @PostMapping("/add")
    public String addNote(@RequestParam String title, @RequestParam String content) {
        jdbc.execute("INSERT INTO notes (title, content) VALUES ('" + title + "', '" + content + "')");
        return "redirect:/";
    }

    @GetMapping("/view")
    public String viewNote(@RequestParam String id, Model model) {
        var result = jdbc.queryForMap("SELECT * FROM notes WHERE id = " + id);
        model.addAttribute("note", result);
        return "note";
    }

    @GetMapping("/redirect")
    public String redirect(@RequestParam String url) {
        return "redirect:" + url;
    }

    @GetMapping("/xss")
    public String xssTest(@RequestParam(defaultValue = "") String q, Model model) {
        model.addAttribute("search", q);
        return "xss";
    }

    @GetMapping("/login")
    @ResponseBody
    public String login(HttpServletRequest req) {
        String u = req.getParameter("user");
        String p = req.getParameter("pass");
        if ("admin".equals(u) && "123456".equals(p)) {
            return "Welcome admin!";
        }
        return "Login failed!";
    }
}