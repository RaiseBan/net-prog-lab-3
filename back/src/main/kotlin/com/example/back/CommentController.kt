package com.example.back

import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import java.util.*

@CrossOrigin
@RestController
class CommentController {

    @GetMapping("/allComments")
    fun allComments(): MutableList<CommentModel> {
        // ... //
        return mutableListOf()
    }

    @PostMapping("/addComment")
    fun addComment(@RequestBody comment: CommentDto): ResponseEntity<Any> {
        // ... //
        return ResponseEntity(HttpStatus.OK)
    }
}