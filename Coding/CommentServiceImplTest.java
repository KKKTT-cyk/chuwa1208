package com.chuwa.redbook.service.impl;

import com.chuwa.redbook.dao.CommentRepository;
import com.chuwa.redbook.dao.PostRepository;
import com.chuwa.redbook.entity.Comment;
import com.chuwa.redbook.entity.Post;
import com.chuwa.redbook.exception.BlogAPIException;
import com.chuwa.redbook.exception.ResourceNotFoundException;
import com.chuwa.redbook.payload.CommentDto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.modelmapper.ModelMapper;

import java.util.Arrays;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CommentServiceImplTest {

    @Mock
    private CommentRepository commentRepository;

    @Mock
    private PostRepository postRepository;

    @Mock
    private ModelMapper modelMapper;

    @InjectMocks
    private CommentServiceImpl commentService;

    private Post post;
    private Comment comment;
    private CommentDto commentDto;

    @BeforeEach
    void setup() {
        post = new Post();
        post.setId(1L);

        comment = new Comment();
        comment.setId(10L);
        comment.setPost(post);

        commentDto = new CommentDto();
        commentDto.setName("John");
        commentDto.setEmail("john@test.com");
        commentDto.setBody("Nice post");
    }

    // createComment

    @Test
    void createComment_success() {
        when(postRepository.findById(1L)).thenReturn(Optional.of(post));
        when(modelMapper.map(commentDto, Comment.class)).thenReturn(comment);
        when(commentRepository.save(comment)).thenReturn(comment);
        when(modelMapper.map(comment, CommentDto.class)).thenReturn(commentDto);

        CommentDto result = commentService.createComment(1L, commentDto);

        assertNotNull(result);
        verify(commentRepository).save(comment);
    }

    @Test
    void createComment_postNotFound() {
        when(postRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> commentService.createComment(1L, commentDto));
    }

    // getCommentsByPostId

    @Test
    void getCommentsByPostId_success() {
        when(commentRepository.findByPostId(1L))
                .thenReturn(Arrays.asList(comment));
        when(modelMapper.map(comment, CommentDto.class))
                .thenReturn(commentDto);

        assertEquals(1, commentService.getCommentsByPostId(1L).size());
    }

    // getCommentById

    @Test
    void getCommentById_success() {
        when(postRepository.findById(1L)).thenReturn(Optional.of(post));
        when(commentRepository.findById(10L)).thenReturn(Optional.of(comment));
        when(modelMapper.map(comment, CommentDto.class)).thenReturn(commentDto);

        CommentDto result = commentService.getCommentById(1L, 10L);

        assertNotNull(result);
    }

    @Test
    void getCommentById_postNotFound() {
        when(postRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> commentService.getCommentById(1L, 10L));
    }

    @Test
    void getCommentById_commentNotFound() {
        when(postRepository.findById(1L)).thenReturn(Optional.of(post));
        when(commentRepository.findById(10L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> commentService.getCommentById(1L, 10L));
    }

    @Test
    void getCommentById_commentNotBelongToPost() {
        Post otherPost = new Post();
        otherPost.setId(2L);
        comment.setPost(otherPost);

        when(postRepository.findById(1L)).thenReturn(Optional.of(post));
        when(commentRepository.findById(10L)).thenReturn(Optional.of(comment));

        assertThrows(BlogAPIException.class,
                () -> commentService.getCommentById(1L, 10L));
    }

    // updateComment

    @Test
    void updateComment_success() {
        when(postRepository.findById(1L)).thenReturn(Optional.of(post));
        when(commentRepository.findById(10L)).thenReturn(Optional.of(comment));
        when(commentRepository.save(comment)).thenReturn(comment);
        when(modelMapper.map(comment, CommentDto.class)).thenReturn(commentDto);

        CommentDto result = commentService.updateComment(1L, 10L, commentDto);

        assertNotNull(result);
        verify(commentRepository).save(comment);
    }

    // deleteComment

    @Test
    void deleteComment_success() {
        when(postRepository.findById(1L)).thenReturn(Optional.of(post));
        when(commentRepository.findById(10L)).thenReturn(Optional.of(comment));

        commentService.deleteComment(1L, 10L);

        verify(commentRepository).delete(comment);
    }

    //  static method

    @Test
    void testStaticMapper() {
        CommentDto dto = CommentServiceImpl.commentServiceMapperUtil(comment);
        assertNotNull(dto);
    }
}
