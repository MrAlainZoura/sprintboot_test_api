package com.test.testProjet.controller
import com.test.testProjet.model.Ouvrage
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/ouvrage")
class OuvrageController {
    @GetMapping
    fun getOuvrage(): Ouvrage {
        return Ouvrage(
            name = "Legend of the Seekers",
            editor = "Zedikis",
            yearPublication = 2007,
            genre = "Cinema"
        )
    }

}