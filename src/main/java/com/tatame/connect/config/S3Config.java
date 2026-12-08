package com.tatame.connect.config;

import java.net.URI;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import software.amazon.awssdk.auth.credentials.AwsBasicCredentials;
import software.amazon.awssdk.auth.credentials.StaticCredentialsProvider;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.S3Configuration;
import software.amazon.awssdk.services.s3.presigner.S3Presigner;

@Configuration
@RequiredArgsConstructor
public class S3Config {

    private final S3Properties s3Properties;

    @Bean
    public S3Client s3Client() {
        var credentials = AwsBasicCredentials.create(s3Properties.getAccessKey(), s3Properties.getSecretKey());

        return S3Client.builder()
            .region(Region.of(s3Properties.getRegion()))
            .credentialsProvider(StaticCredentialsProvider.create(credentials))
            .endpointOverride(URI.create(s3Properties.getEndpoint()))
            .forcePathStyle(s3Properties.isPathStyleAccess())
            .build();
    }

    /** Gera as URLs assinadas dos arquivos do bucket privado (certificados). */
    @Bean
    public S3Presigner s3Presigner() {
        var credentials = AwsBasicCredentials.create(s3Properties.getAccessKey(), s3Properties.getSecretKey());

        return S3Presigner.builder()
            .region(Region.of(s3Properties.getRegion()))
            .credentialsProvider(StaticCredentialsProvider.create(credentials))
            .endpointOverride(URI.create(s3Properties.getEndpoint()))
            .serviceConfiguration(S3Configuration.builder()
                .pathStyleAccessEnabled(s3Properties.isPathStyleAccess())
                .build())
            .build();
    }
}
