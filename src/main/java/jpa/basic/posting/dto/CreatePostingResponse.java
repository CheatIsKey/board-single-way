package jpa.basic.posting.dto;

public record CreatePostingRequest(
        String title,
        String content
) {
}
