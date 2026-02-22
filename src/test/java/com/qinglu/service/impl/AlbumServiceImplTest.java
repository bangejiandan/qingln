package com.qinglu.service.impl;

import com.qinglu.entity.Album;
import com.qinglu.service.AlbumService;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

public class AlbumServiceImplTest {

    @Mock
    private AlbumService albumService;

    @InjectMocks
    private AlbumServiceImpl albumServiceImpl;

    @Before
    public void setUp() {
        MockitoAnnotations.initMocks(this);
    }

    @Test
    public void createAlbum() {
        // Given
        Album album = new Album();
        album.setName("Test Album");
        album.setUserId(1L);
        Assert.assertEquals("Test Album", album.getName());

        // 修改这一行：使用 eq() 匹配器包装具体值
        when(albumService.createAlbum(eq(1L), any(Album.class))).thenReturn(album);

        // When
        Album createdAlbum = albumService.createAlbum(1L, album);

        // Then
        assertNotNull(createdAlbum);
        assertEquals("Test Album", createdAlbum.getName());
        assertEquals(Long.valueOf(1L), createdAlbum.getUserId());
        verify(albumService, times(1)).createAlbum(eq(1L), any(Album.class));
    }


    @Test
    public void getAlbumsByUserId() {
        // Given
        Long userId = 1L;
        List<Album> albums = Arrays.asList(new Album(), new Album());

        when(albumService.getAlbumsByUserId(userId)).thenReturn(albums);

        // When
        List<Album> result = albumService.getAlbumsByUserId(userId);

        // Then
        assertNotNull(result);
        assertEquals(2, result.size());
        verify(albumService, times(1)).getAlbumsByUserId(userId);
    }

    @Test
    public void getAlbumDetail() {
        // Given
        Long albumId = 1L;
        Album album = new Album();
        album.setId(albumId);
        album.setName("Test Album");

        when(albumService.getAlbumDetail(albumId)).thenReturn(album);

        // When
        Album result = albumService.getAlbumDetail(albumId);

        // Then
        assertNotNull(result);
        assertEquals(albumId, result.getId());
        verify(albumService, times(1)).getAlbumDetail(albumId);
    }

    @Test
    public void updateAlbum() {
    }

    @Test
    public void deleteAlbum() {
    }

    @Test
    public void getAlbumCountByUserId() {
    }

    @Test
    public void incrementPhotoCount() {
    }

    @Test
    public void decrementPhotoCount() {
    }

    @Test
    public void existsAlbum() {
    }

    @Test
    public void togglePublicStatus() {
    }
}