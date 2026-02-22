package com.qinglu.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.qinglu.entity.Album;
import com.qinglu.mapper.AlbumMapper;
import com.qinglu.service.AlbumService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 相册服务实现类
 * 实现相册相关的业务逻辑
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class AlbumServiceImpl extends ServiceImpl<AlbumMapper, Album> implements AlbumService {

    private final AlbumMapper albumMapper;

    @Override
    @Transactional
    public Album createAlbum(Long userId, Album album) {
        try {
            log.info("创建相册: userId={}, albumName={}", userId, album.getName());
            album.setUserId(userId);
            album.setCreateTime(LocalDateTime.now());
            album.setUpdateTime(LocalDateTime.now());
            album.setPhotoCount(0);
            album.setIsPublic(false); // 默认私有
            this.save(album);
            log.info("创建相册成功: albumId={}", album.getId());
            return album;
        } catch (Exception e) {
            log.error("创建相册失败: userId={}, albumName={}, error={}", userId, album.getName(), e.getMessage(), e);
            throw new RuntimeException("创建相册失败: " + e.getMessage());
        }
    }

    @Override
    public List<Album> getAlbumsByUserId(Long userId) {
        try {
            log.info("获取用户相册列表: userId={}", userId);
            return albumMapper.selectByUserId(userId);
        } catch (Exception e) {
            log.error("获取用户相册列表失败: userId={}, error={}", userId, e.getMessage(), e);
            throw new RuntimeException("获取相册列表失败: " + e.getMessage());
        }
    }

    @Override
    public Album getAlbumDetail(Long albumId) {
        try {
            log.info("获取相册详情: albumId={}", albumId);
            Album album = this.getById(albumId);
            if (album == null) {
                log.warn("相册不存在: albumId={}", albumId);
                throw new RuntimeException("相册不存在");
            }
            return album;
        } catch (Exception e) {
            if (e instanceof RuntimeException) {
                throw e;
            }
            log.error("获取相册详情失败: albumId={}, error={}", albumId, e.getMessage(), e);
            throw new RuntimeException("获取相册详情失败: " + e.getMessage());
        }
    }

    @Override
    @Transactional
    public Album updateAlbum(Long albumId, Album album) {
        try {
            log.info("更新相册信息: albumId={}", albumId);
            Album existingAlbum = this.getById(albumId);
            if (existingAlbum == null) {
                log.warn("相册不存在: albumId={}", albumId);
                throw new RuntimeException("相册不存在");
            }
            
            // 更新相册信息
            existingAlbum.setName(album.getName());
            existingAlbum.setDescription(album.getDescription());
            existingAlbum.setCoverPhotoId(album.getCoverPhotoId());
            existingAlbum.setIsPublic(album.getIsPublic());
            existingAlbum.setRemark(album.getRemark());
            existingAlbum.setUpdateTime(LocalDateTime.now());
            
            this.updateById(existingAlbum);
            log.info("更新相册成功: albumId={}", albumId);
            return existingAlbum;
        } catch (Exception e) {
            if (e instanceof RuntimeException) {
                throw e;
            }
            log.error("更新相册失败: albumId={}, error={}", albumId, e.getMessage(), e);
            throw new RuntimeException("更新相册失败: " + e.getMessage());
        }
    }

    @Override
    @Transactional
    public boolean deleteAlbum(Long albumId) {
        try {
            log.info("删除相册: albumId={}", albumId);
            Album album = this.getById(albumId);
            if (album == null) {
                log.warn("相册不存在: albumId={}", albumId);
                throw new RuntimeException("相册不存在");
            }
            this.removeById(albumId);
            log.info("删除相册成功: albumId={}", albumId);
            return true;
        } catch (Exception e) {
            if (e instanceof RuntimeException) {
                throw e;
            }
            log.error("删除相册失败: albumId={}, error={}", albumId, e.getMessage(), e);
            throw new RuntimeException("删除相册失败: " + e.getMessage());
        }
    }

    @Override
    public Integer getAlbumCountByUserId(Long userId) {
        try {
            log.info("获取用户相册数量: userId={}", userId);
            return albumMapper.countByUserId(userId);
        } catch (Exception e) {
            log.error("获取用户相册数量失败: userId={}, error={}", userId, e.getMessage(), e);
            throw new RuntimeException("获取相册数量失败: " + e.getMessage());
        }
    }

    @Override
    @Transactional
    public void incrementPhotoCount(Long albumId) {
        try {
            log.debug("增加相册照片数量: albumId={}", albumId);
            albumMapper.incrementPhotoCount(albumId);
        } catch (Exception e) {
            log.error("增加相册照片数量失败: albumId={}, error={}", albumId, e.getMessage(), e);
            throw new RuntimeException("更新照片数量失败: " + e.getMessage());
        }
    }

    @Override
    @Transactional
    public void decrementPhotoCount(Long albumId) {
        try {
            log.debug("减少相册照片数量: albumId={}", albumId);
            albumMapper.decrementPhotoCount(albumId);
        } catch (Exception e) {
            log.error("减少相册照片数量失败: albumId={}, error={}", albumId, e.getMessage(), e);
            throw new RuntimeException("更新照片数量失败: " + e.getMessage());
        }
    }

    @Override
    public boolean existsAlbum(Long albumId) {
        try {
            log.debug("检查相册是否存在: albumId={}", albumId);
            return this.getById(albumId) != null;
        } catch (Exception e) {
            log.error("检查相册是否存在失败: albumId={}, error={}", albumId, e.getMessage(), e);
            throw new RuntimeException("检查相册失败: " + e.getMessage());
        }
    }

    @Override
    @Transactional
    public Album togglePublicStatus(Long albumId) {
        try {
            log.info("切换相册公开状态: albumId={}", albumId);
            Album album = this.getById(albumId);
            if (album == null) {
                log.warn("相册不存在: albumId={}", albumId);
                throw new RuntimeException("相册不存在");
            }
            album.setIsPublic(!album.getIsPublic());
            album.setUpdateTime(LocalDateTime.now());
            this.updateById(album);
            log.info("切换相册公开状态成功: albumId={}, isPublic={}", albumId, album.getIsPublic());
            return album;
        } catch (Exception e) {
            if (e instanceof RuntimeException) {
                throw e;
            }
            log.error("切换相册公开状态失败: albumId={}, error={}", albumId, e.getMessage(), e);
            throw new RuntimeException("切换公开状态失败: " + e.getMessage());
        }
    }
}