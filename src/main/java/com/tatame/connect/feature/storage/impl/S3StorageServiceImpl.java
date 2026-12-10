package com.tatame.connect.feature.storage.impl;

import com.tatame.connect.config.S3Properties;
import com.tatame.connect.feature.storage.StorageService;
import java.io.InputStream;
import java.time.Duration;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import software.amazon.awssdk.core.exception.SdkException;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.DeleteObjectRequest;
import software.amazon.awssdk.services.s3.model.GetObjectRequest;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;
import software.amazon.awssdk.services.s3.presigner.S3Presigner;
import software.amazon.awssdk.services.s3.presigner.model.GetObjectPresignRequest;

@Slf4j
@Service
@RequiredArgsConstructor
public class S3StorageServiceImpl implements StorageService {

    private final S3Client s3Client;
    private final S3Presigner s3Presigner;
    private final S3Properties s3Properties;

    @Override
    public String uploadFile(String path, InputStream content, long contentLength, String contentType) {
        put(s3Properties.getBucket(), path, content, contentLength, contentType);
        return s3Properties.getPublicBaseUrl() + "/" + path;
    }

    @Override
    public void deleteFile(String path) {
        s3Client.deleteObject(DeleteObjectRequest.builder().bucket(s3Properties.getBucket()).key(path).build());
    }

    @Override
    public void deleteFileByUrl(String url) {
        String prefix = s3Properties.getPublicBaseUrl() + "/";
        if (url == null || !url.startsWith(prefix)) {
            return;
        }
        deleteQuietly(s3Properties.getBucket(), url.substring(prefix.length()));
    }

    @Override
    public String uploadPrivateFile(String path, InputStream content, long contentLength, String contentType) {
        put(s3Properties.getPrivateBucket(), path, content, contentLength, contentType);
        return path;
    }

    @Override
    public void deletePrivateFile(String path) {
        if (path != null) {
            deleteQuietly(s3Properties.getPrivateBucket(), path);
        }
    }

    @Override
    public String privateFileUrl(String path) {
        GetObjectPresignRequest presignRequest = GetObjectPresignRequest.builder()
            .signatureDuration(Duration.ofMinutes(s3Properties.getPresignedUrlMinutes()))
            .getObjectRequest(GetObjectRequest.builder().bucket(s3Properties.getPrivateBucket()).key(path).build())
            .build();
        return s3Presigner.presignGetObject(presignRequest).url().toString();
    }

    private void put(String bucket, String path, InputStream content, long contentLength, String contentType) {
        PutObjectRequest request = PutObjectRequest.builder()
            .bucket(bucket)
            .key(path)
            .contentType(contentType)
            .build();

        s3Client.putObject(request, RequestBody.fromInputStream(content, contentLength));
    }

    private void deleteQuietly(String bucket, String path) {
        try {
            s3Client.deleteObject(DeleteObjectRequest.builder().bucket(bucket).key(path).build());
        } catch (SdkException exception) {
            log.warn("Falha ao remover arquivo antigo do storage. bucket={}, key={}", bucket, path, exception);
        }
    }
}
