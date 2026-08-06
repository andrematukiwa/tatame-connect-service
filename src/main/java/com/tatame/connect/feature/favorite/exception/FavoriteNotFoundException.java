package com.tatame.connect.feature.favorite.exception;

import com.tatame.connect.exception.base.NotFoundException;

public class FavoriteNotFoundException extends NotFoundException {

    public FavoriteNotFoundException() {
        super("Favorito não encontrado");
    }
}
