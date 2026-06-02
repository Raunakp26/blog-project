

package com.blog.Bloging.project.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.blog.Bloging.project.Model.Post;
import com.blog.Bloging.project.Repository.Postrepository;

@Controller
public class Postcontroller {

    @Autowired
    private Postrepository repo;

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("listPosts", repo.findAll());
        return "index";
    }

    @GetMapping("/new")
    public String newPost(Model model) {
        model.addAttribute("post", new Post());//post ka ek khali aobject bej rahe
        return "newpost";
    }

    @PostMapping("/save")
    public String savePost(@ModelAttribute Post post) {
        repo.save(post);
        return "redirect:/";
    }

  @GetMapping("/edit")
public String editPost(@RequestParam Integer id, Model model) {
    model.addAttribute("post", repo.findById(id).get());
    return "editpost";
}

    @PostMapping("/update")
    public String updatePost(@ModelAttribute Post post) {
        repo.save(post);
        return "redirect:/";
    }

    @GetMapping("/delete")
public String deletePost(@RequestParam Integer id) {
    repo.deleteById(id);
    return "redirect:/";
}
}