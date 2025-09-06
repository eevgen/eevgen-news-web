package com.eevgen.blog.service.s3;


import com.eevgen.blog.service.ImageService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.DeleteObjectRequest;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;

import java.io.IOException;
import java.util.UUID;

@Service
public class S3Service {

    @Value("${aws.s3.bucket-name}")
    private String bucketName;

    private final S3Client s3Client;

    private final ImageService imageService;

    public S3Service(S3Client s3Client, ImageService imageService) {
        this.s3Client = s3Client;
        this.imageService = imageService;
    }

    public String uploadFile(MultipartFile file, String folderName, boolean crop) throws IOException {
        String key = folderName + "/" + UUID.randomUUID() + "_" + file.getOriginalFilename();

        MultipartFile imageFile = file;

        if(crop) {
            imageFile = imageService.cropToSquare(file);
        }

        PutObjectRequest putObjectRequest = PutObjectRequest.builder()
                .bucket(bucketName)
                .key(key)
                .contentType(imageFile.getContentType())
                .build();

        s3Client.putObject(putObjectRequest, RequestBody.fromInputStream(imageFile.getInputStream(), imageFile.getSize()));

        return getPublicUrl(key);
    }

    public void deleteFile(String key) {
        DeleteObjectRequest deleteObjectRequest = DeleteObjectRequest.builder()
                .bucket(bucketName)
                .key(key)
                .build();
        s3Client.deleteObject(deleteObjectRequest);

    }



    public String getPublicUrl(String key) {
        return String.format("https://%s.s3.amazonaws.com/%s", bucketName, key);
    }

    public String getKeyFromPublicUrl(String url) {
        String prefix = String.format("https://%s.s3.amazonaws.com/", bucketName);
        if (url.startsWith(prefix)) {
            return url.substring(prefix.length());
        }
        throw new IllegalArgumentException("URL does not match bucket public URL pattern");
    }




}
