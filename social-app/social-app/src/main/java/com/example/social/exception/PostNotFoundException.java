package com.example.social.exception;

public class PostNotFoundException extends RuntimeException {
    public PostNotFoundException(String postId) {
        super("Post not found: " + postId);
    }
}
