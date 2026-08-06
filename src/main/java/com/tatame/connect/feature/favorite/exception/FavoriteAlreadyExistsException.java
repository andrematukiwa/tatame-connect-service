package com.tatame.connect.feature.favorite.exception;

import com.tatame.connect.exception.base.ConflictException;

public class FavoriteAlreadyExistsException extends ConflictException {

    public FavoriteAlreadyExistsException() {
        super("Este perfil já está nos seus favoritos");
    }
}
