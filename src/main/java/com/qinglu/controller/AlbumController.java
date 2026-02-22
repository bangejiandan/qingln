package com.qinglu.controller;

import com.qinglu.entity.Album;
import com.qinglu.service.AlbumService;
import com.qinglu.common.ApiResult;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

/**
 * 相册控制器
 * 处理相册相关的API请求
 */
@Slf4j
@RestController
@RequestMapping("/api/albums")
@RequiredArgsConstructor
@Tag(name = "相册管理", description = "相册相关接口")
public class AlbumController {

    private final AlbumService albumService;

    @Operation(
        summary = "创建相册", 
        description = "创建新的相册"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "创建成功", 
            content = @Content(schema = @Schema(implementation = Album.class))),
        @ApiResponse(responseCode = "400", description = "参数错误",
            content = @Content(schema = @Schema(implementation = ApiResult.class)))
    })
    @PostMapping
    public ApiResult<Album> createAlbum(
            @Parameter(description = "用户ID", required = true, example = "1") 
            @RequestParam Long userId, 
            @Valid @RequestBody Album album) {
        try {
            Album createdAlbum = albumService.createAlbum(userId, album);
            return ApiResult.success("创建相册成功", createdAlbum);
        } catch (Exception e) {
            log.error("创建相册失败: userId={}, error={}", userId, e.getMessage(), e);
            return ApiResult.badRequest(e.getMessage());
        }
    }

    @Operation(
        summary = "获取用户相册列表", 
        description = "根据用户ID获取该用户的所有相册"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "获取成功", 
            content = @Content(schema = @Schema(implementation = Album.class))),
        @ApiResponse(responseCode = "400", description = "参数错误",
            content = @Content(schema = @Schema(implementation = ApiResult.class)))
    })
    @GetMapping("/user")
    public ApiResult<List<Album>> getAlbumsByUserId(
            @Parameter(description = "用户ID", required = true, example = "1") 
            @RequestParam Long userId) {
        try {
            List<Album> albums = albumService.getAlbumsByUserId(userId);
            return ApiResult.success(albums);
        } catch (Exception e) {
            log.error("获取用户相册列表失败: userId={}, error={}", userId, e.getMessage(), e);
            return ApiResult.error("获取相册列表失败");
        }
    }

    @Operation(
        summary = "获取相册详情", 
        description = "获取指定相册的详细信息"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "获取成功", 
            content = @Content(schema = @Schema(implementation = Album.class))),
        @ApiResponse(responseCode = "400", description = "参数错误",
            content = @Content(schema = @Schema(implementation = ApiResult.class))),
        @ApiResponse(responseCode = "404", description = "相册不存在",
            content = @Content(schema = @Schema(implementation = ApiResult.class)))
    })
    @GetMapping("/{albumId}")
    public ApiResult<Album> getAlbumDetail(
            @Parameter(description = "相册ID", required = true, example = "1") 
            @PathVariable Long albumId) {
        try {
            Album album = albumService.getAlbumDetail(albumId);
            return ApiResult.success(album);
        } catch (RuntimeException e) {
            log.error("获取相册详情失败: albumId={}, error={}", albumId, e.getMessage(), e);
            if (e.getMessage().contains("不存在")) {
                return ApiResult.notFound(e.getMessage());
            }
            return ApiResult.badRequest(e.getMessage());
        } catch (Exception e) {
            log.error("获取相册详情失败: albumId={}, error={}", albumId, e.getMessage(), e);
            return ApiResult.error("获取相册详情失败");
        }
    }

    @Operation(
        summary = "更新相册信息", 
        description = "更新相册的名称、描述等信息"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "更新成功", 
            content = @Content(schema = @Schema(implementation = Album.class))),
        @ApiResponse(responseCode = "400", description = "参数错误",
            content = @Content(schema = @Schema(implementation = ApiResult.class))),
        @ApiResponse(responseCode = "404", description = "相册不存在",
            content = @Content(schema = @Schema(implementation = ApiResult.class)))
    })
    @PutMapping("/{albumId}")
    public ApiResult<Album> updateAlbum(
            @Parameter(description = "相册ID", required = true, example = "1") 
            @PathVariable Long albumId, 
            @Valid @RequestBody Album album) {
        try {
            Album updatedAlbum = albumService.updateAlbum(albumId, album);
            return ApiResult.success("更新相册成功", updatedAlbum);
        } catch (RuntimeException e) {
            log.error("更新相册失败: albumId={}, error={}", albumId, e.getMessage(), e);
            if (e.getMessage().contains("不存在")) {
                return ApiResult.notFound(e.getMessage());
            }
            return ApiResult.badRequest(e.getMessage());
        } catch (Exception e) {
            log.error("更新相册失败: albumId={}, error={}", albumId, e.getMessage(), e);
            return ApiResult.error("更新相册失败");
        }
    }

    @Operation(
        summary = "删除相册", 
        description = "删除指定的相册"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "删除成功", 
            content = @Content(schema = @Schema(implementation = Boolean.class))),
        @ApiResponse(responseCode = "400", description = "参数错误",
            content = @Content(schema = @Schema(implementation = ApiResult.class))),
        @ApiResponse(responseCode = "404", description = "相册不存在",
            content = @Content(schema = @Schema(implementation = ApiResult.class)))
    })
    @DeleteMapping("/{albumId}")
    public ApiResult<Boolean> deleteAlbum(
            @Parameter(description = "相册ID", required = true, example = "1") 
            @PathVariable Long albumId) {
        try {
            boolean success = albumService.deleteAlbum(albumId);
            return ApiResult.success("删除相册成功", success);
        } catch (RuntimeException e) {
            log.error("删除相册失败: albumId={}, error={}", albumId, e.getMessage(), e);
            if (e.getMessage().contains("不存在")) {
                return ApiResult.notFound(e.getMessage());
            }
            return ApiResult.badRequest(e.getMessage());
        } catch (Exception e) {
            log.error("删除相册失败: albumId={}, error={}", albumId, e.getMessage(), e);
            return ApiResult.error("删除相册失败");
        }
    }

    @Operation(
        summary = "获取用户相册数量", 
        description = "获取指定用户的相册数量"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "获取成功", 
            content = @Content(schema = @Schema(implementation = Integer.class))),
        @ApiResponse(responseCode = "400", description = "参数错误",
            content = @Content(schema = @Schema(implementation = ApiResult.class)))
    })
    @GetMapping("/user/count")
    public ApiResult<Integer> getAlbumCountByUserId(
            @Parameter(description = "用户ID", required = true, example = "1") 
            @RequestParam Long userId) {
        try {
            Integer count = albumService.getAlbumCountByUserId(userId);
            return ApiResult.success(count);
        } catch (Exception e) {
            log.error("获取用户相册数量失败: userId={}, error={}", userId, e.getMessage(), e);
            return ApiResult.error("获取相册数量失败");
        }
    }

    @Operation(
        summary = "切换相册公开状态", 
        description = "切换相册的公开/私有状态"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "切换成功", 
            content = @Content(schema = @Schema(implementation = Album.class))),
        @ApiResponse(responseCode = "400", description = "参数错误",
            content = @Content(schema = @Schema(implementation = ApiResult.class))),
        @ApiResponse(responseCode = "404", description = "相册不存在",
            content = @Content(schema = @Schema(implementation = ApiResult.class)))
    })
    @PostMapping("/{albumId}/toggle-public")
    public ApiResult<Album> togglePublicStatus(
            @Parameter(description = "相册ID", required = true, example = "1") 
            @PathVariable Long albumId) {
        try {
            Album album = albumService.togglePublicStatus(albumId);
            return ApiResult.success("切换公开状态成功", album);
        } catch (RuntimeException e) {
            log.error("切换相册公开状态失败: albumId={}, error={}", albumId, e.getMessage(), e);
            if (e.getMessage().contains("不存在")) {
                return ApiResult.notFound(e.getMessage());
            }
            return ApiResult.badRequest(e.getMessage());
        } catch (Exception e) {
            log.error("切换相册公开状态失败: albumId={}, error={}", albumId, e.getMessage(), e);
            return ApiResult.error("切换公开状态失败");
        }
    }

    @Operation(
        summary = "检查相册是否存在", 
        description = "检查指定ID的相册是否存在"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "检查成功", 
            content = @Content(schema = @Schema(implementation = Boolean.class))),
        @ApiResponse(responseCode = "400", description = "参数错误",
            content = @Content(schema = @Schema(implementation = ApiResult.class)))
    })
    @GetMapping("/{albumId}/exists")
    public ApiResult<Boolean> existsAlbum(
            @Parameter(description = "相册ID", required = true, example = "1") 
            @PathVariable Long albumId) {
        try {
            boolean exists = albumService.existsAlbum(albumId);
            return ApiResult.success(exists);
        } catch (Exception e) {
            log.error("检查相册是否存在失败: albumId={}, error={}", albumId, e.getMessage(), e);
            return ApiResult.error("检查相册失败");
        }
    }
}