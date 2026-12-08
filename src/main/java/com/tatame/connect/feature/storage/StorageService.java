package com.tatame.connect.feature.storage;

import java.io.InputStream;

public interface StorageService {

    /** Envia o arquivo para o bucket publico e retorna a URL publica para exibi-lo. */
    String uploadFile(String path, InputStream content, long contentLength, String contentType);

    void deleteFile(String path);

    /**
     * Remove do bucket publico o arquivo de uma URL devolvida por {@link #uploadFile}.
     * Melhor esforco: falhas sao apenas registradas, para nao quebrar a operacao principal.
     */
    void deleteFileByUrl(String url);

    /** Envia o arquivo para o bucket privado. O retorno e a chave, nao uma URL publica. */
    String uploadPrivateFile(String path, InputStream content, long contentLength, String contentType);

    /** Remove do bucket privado (melhor esforco). */
    void deletePrivateFile(String path);

    /** URL assinada e temporaria para ler um arquivo do bucket privado. */
    String privateFileUrl(String path);
}
