package com.qinglu.controller;

import com.qinglu.entity.Photo;
import com.qinglu.service.PhotoService;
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
import org.springframework.web.multipart.MultipartFile;

import jakarta.validation.Valid;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 照片控制器
 */
@Slf4j
@RestController
@RequestMapping("/api/photos")
@RequiredArgsConstructor
@Tag(name = "照片管理", description = "照片相关接口")
public class PhotoController {

    private final PhotoService photoService;

    @Operation(
        summary = "获取用户照片", 
        description = "根据用户ID获取该用户的所有照片"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "获取成功", 
            content = @Content(schema = @Schema(implementation = Photo.class))),
        @ApiResponse(responseCode = "400", description = "参数错误",
            content = @Content(schema = @Schema(implementation = ApiResult.class)))
    })
    @GetMapping("/my")
    public ApiResult<List<Photo>> getMyPhotos(@RequestParam("userId") Long userId) {
        try {
            List<Photo> photos = photoService.getPhotosByUserId(userId);
            return ApiResult.success(photos);
        } catch (Exception e) {
            log.error("获取用户照片失败: {}", e.getMessage(), e);
            return ApiResult.error("获取失败");
        }
    }

    @Operation(
        summary = "按相册获取照片", 
        description = "根据相册ID获取该相册中的所有照片"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "获取成功", 
            content = @Content(schema = @Schema(implementation = Photo.class))),
        @ApiResponse(responseCode = "400", description = "参数错误",
            content = @Content(schema = @Schema(implementation = ApiResult.class)))
    })
    @GetMapping("/album")
    public ApiResult<List<Photo>> getPhotosByAlbumId(@RequestParam("albumId") Long albumId) {
        try {
            List<Photo> photos = photoService.getPhotosByAlbumId(albumId);
            return ApiResult.success(photos);
        } catch (Exception e) {
            log.error("按相册获取照片失败: {}", e.getMessage(), e);
            return ApiResult.error("获取失败");
        }
    }

    @Operation(
        summary = "上传照片", 
        description = "上传新照片到指定相册"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "上传成功", 
            content = @Content(schema = @Schema(implementation = Photo.class))),
        @ApiResponse(responseCode = "400", description = "参数错误",
            content = @Content(schema = @Schema(implementation = ApiResult.class)))
    })
    @PostMapping
    public ApiResult<Photo> uploadPhoto(
            @Parameter(description = "用户ID", required = true, example = "1") 
            @RequestParam Long userId, 
            @Parameter(description = "相册ID", required = true, example = "1") 
            @RequestParam Long albumId, 
            @Parameter(description = "照片文件", required = true)
            @RequestParam("file") MultipartFile file, 
            @Parameter(description = "照片描述", example = "美丽的回忆")
            @RequestParam(required = false) String description) {
        try {
            // 创建照片对象并设置必要属性
            Photo photoInfo = new Photo();
            photoInfo.setDescription(description);
            
            Photo photo = photoService.uploadPhoto(userId, file, photoInfo);
            return ApiResult.success("上传成功", photo);
        } catch (Exception e) {
            log.error("上传照片失败: {}", e.getMessage(), e);
            return ApiResult.badRequest(e.getMessage());
        }
    }

    @Operation(
        summary = "更新照片信息", 
        description = "更新照片的描述、标签等信息"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "更新成功", 
            content = @Content(schema = @Schema(implementation = Photo.class))),
        @ApiResponse(responseCode = "400", description = "参数错误",
            content = @Content(schema = @Schema(implementation = ApiResult.class))),
        @ApiResponse(responseCode = "404", description = "照片不存在",
            content = @Content(schema = @Schema(implementation = ApiResult.class)))
    })
    @PutMapping("/{photoId}")
    public ApiResult<Photo> updatePhoto(
            @Parameter(description = "照片ID", required = true, example = "1") 
            @PathVariable Long photoId, 
            @Valid @RequestBody Photo photo) {
        try {
            Photo updatedPhoto = photoService.updatePhoto(photoId, photo);
            return ApiResult.success("更新成功", updatedPhoto);
        } catch (RuntimeException e) {
            log.error("更新照片失败: {}", e.getMessage(), e);
            if (e.getMessage().contains("不存在")) {
                return ApiResult.notFound(e.getMessage());
            }
            return ApiResult.badRequest(e.getMessage());
        } catch (Exception e) {
            log.error("更新照片失败: {}", e.getMessage(), e);
            return ApiResult.error("更新失败");
        }
    }

    @Operation(
        summary = "删除照片", 
        description = "删除指定的照片"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "删除成功", 
            content = @Content(schema = @Schema(implementation = Boolean.class))),
        @ApiResponse(responseCode = "400", description = "参数错误",
            content = @Content(schema = @Schema(implementation = ApiResult.class))),
        @ApiResponse(responseCode = "404", description = "照片不存在",
            content = @Content(schema = @Schema(implementation = ApiResult.class)))
    })
    @DeleteMapping("/{photoId}")
    public ApiResult<Boolean> deletePhoto(
            @Parameter(description = "照片ID", required = true, example = "1") 
            @PathVariable Long photoId) {
        try {
            boolean success = photoService.deletePhoto(photoId);
            return ApiResult.success("删除成功", success);
        } catch (RuntimeException e) {
            log.error("删除照片失败: {}", e.getMessage(), e);
            if (e.getMessage().contains("不存在")) {
                return ApiResult.notFound(e.getMessage());
            }
            return ApiResult.badRequest(e.getMessage());
        } catch (Exception e) {
            log.error("删除照片失败: {}", e.getMessage(), e);
            return ApiResult.error("删除失败");
        }
    }

    @Operation(
        summary = "设置相册封面", 
        description = "将指定照片设置为相册封面"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "设置成功", 
            content = @Content(schema = @Schema(implementation = Boolean.class))),
        @ApiResponse(responseCode = "400", description = "参数错误",
            content = @Content(schema = @Schema(implementation = ApiResult.class))),
        @ApiResponse(responseCode = "404", description = "照片或相册不存在",
            content = @Content(schema = @Schema(implementation = ApiResult.class)))
    })
    @PostMapping("/{photoId}/set-cover")
    public ApiResult<Boolean> setCoverPhoto(
            @Parameter(description = "照片ID", required = true, example = "1") 
            @PathVariable Long photoId) {
        try {
            boolean success = photoService.setCoverPhoto(photoId);
            return ApiResult.success("设置封面成功", success);
        } catch (RuntimeException e) {
            log.error("设置封面失败: {}", e.getMessage(), e);
            if (e.getMessage().contains("不存在")) {
                return ApiResult.notFound(e.getMessage());
            }
            return ApiResult.badRequest(e.getMessage());
        } catch (Exception e) {
            log.error("设置封面失败: {}", e.getMessage(), e);
            return ApiResult.error("设置封面失败");
        }
    }

    @Operation(
        summary = "获取最近上传的照片", 
        description = "获取用户最近上传的照片"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "获取成功", 
            content = @Content(schema = @Schema(implementation = Photo.class))),
        @ApiResponse(responseCode = "400", description = "参数错误",
            content = @Content(schema = @Schema(implementation = ApiResult.class)))
    })
    @GetMapping("/recent")
    public ApiResult<List<Photo>> getRecentPhotos(
            @Parameter(description = "用户ID", required = true, example = "1") 
            @RequestParam Long userId, 
            @Parameter(description = "照片数量", example = "20")
            @RequestParam(defaultValue = "20") Integer limit) {
        try {
            List<Photo> photos = photoService.getRecentPhotos(userId, limit);
            return ApiResult.success(photos);
        } catch (Exception e) {
            log.error("获取最近上传的照片失败: {}", e.getMessage(), e);
            return ApiResult.error("获取失败");
        }
    }

    @Operation(
        summary = "按日期范围获取照片", 
        description = "获取指定日期范围内的照片"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "获取成功", 
            content = @Content(schema = @Schema(implementation = Photo.class))),
        @ApiResponse(responseCode = "400", description = "参数错误",
            content = @Content(schema = @Schema(implementation = ApiResult.class)))
    })
    @GetMapping("/date-range")
    public ApiResult<List<Photo>> getPhotosByDateRange(
            @Parameter(description = "用户ID", required = true, example = "1") 
            @RequestParam Long userId, 
            @Parameter(description = "开始日期(格式: yyyy-MM-dd'T'HH:mm:ss)", required = true, example = "2024-01-01T00:00:00") 
            @RequestParam LocalDateTime startDate, 
            @Parameter(description = "结束日期(格式: yyyy-MM-dd'T'HH:mm:ss)", required = true, example = "2024-12-31T23:59:59") 
            @RequestParam LocalDateTime endDate) {
        try {
            List<Photo> photos = photoService.getPhotosByDateRange(userId, startDate, endDate);
            return ApiResult.success(photos);
        } catch (Exception e) {
            log.error("按日期范围获取照片失败: {}", e.getMessage(), e);
            return ApiResult.error("获取失败");
        }
    }
}