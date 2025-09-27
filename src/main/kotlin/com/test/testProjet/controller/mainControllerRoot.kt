package com.test.testProjet.controller

import org.springframework.stereotype.Controller
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping

@Controller
@RequestMapping("/")

class mainControllerRoot {
    @GetMapping
    fun home(): String {
        return "redirect:/dashboard"
    }

    @GetMapping("/dashboard")
    fun dashboard(): String {
        return "dashboard" // correspond à dashboard.html
    }

    @GetMapping("/ouvrages")
    fun redirectToOuvrages(): String {
        return "redirect:/ouvrages/list"
    }

    @GetMapping("/auteurs")
    fun redirectToAuteurs(): String {
        return "redirect:/auteurs/list"
    }
    @GetMapping("/categories")
    fun redirectToCategories(): String {
        return "redirect:/categories/list"
    }

    @GetMapping("/login")
    fun login(): String {
        return "login"
    }
}