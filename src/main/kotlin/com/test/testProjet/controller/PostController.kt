package com.test.testProjet.controller

import org.springframework.beans.factory.annotation.Autowired
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController
import org.springframework.web.client.RestTemplate
import org.springframework.web.bind.annotation.RequestMapping
import com.test.testProjet.model.Post
import org.springframework.web.bind.annotation.*


@RestController
@RequestMapping("/api/data")
class PostController(@field:Autowired val restTemplate: RestTemplate) {
    @GetMapping("/post")
    fun getAllPosts(): List<Post> {
        val url = "https://jsonplaceholder.typicode.com/posts/"
        val response = restTemplate.getForObject(url, Array<Post>::class.java)
        return response?.toList() ?: emptyList()
    }

    @GetMapping("/post/{id}")
    fun getOnePost(@PathVariable id: Int): Post {
        val url = "https://jsonplaceholder.typicode.com/posts/$id"
        return restTemplate.getForObject(url, Post::class.java)!!
    }


    @PostMapping("/storePost")
    fun storePost(): Post {
        val url = "https://jsonplaceholder.typicode.com/posts"
        val newPost = Post(userId = 1, id = 0, title = "Nouveau titre", body = "Contenu du post")
        return restTemplate.postForObject(url, newPost, Post::class.java)!!
    }

    @PutMapping("/updatePost/{id}")
    fun updatePost(@PathVariable id: Int): String {
        val url = "https://jsonplaceholder.typicode.com/posts/$id"
        val updatedPost = Post(userId = 1, id = id, title = "Titre modifié", body = "Contenu mis à jour")
        restTemplate.put(url, updatedPost)
        return "Post $id mis à jour"
    }
    @DeleteMapping("/deletePost/{id}")
    fun deletePost(@PathVariable id: Int): String {
        val url = "https://jsonplaceholder.typicode.com/posts/$id"
        restTemplate.delete(url)
        return "Post $id supprimé"
    }

    @RequestMapping("/error")
    fun handleError(): String {
        return "Une erreur est survenue. Veuillez réessayer plus tard."
    }


}