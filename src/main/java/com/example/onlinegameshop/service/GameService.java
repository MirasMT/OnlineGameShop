package com.example.onlinegameshop.service;

import com.example.onlinegameshop.model.dto.GameDto;

import java.util.List;

public interface GameService {
    GameDto create(GameDto gameDto);
    GameDto getById(Long id);
    List<GameDto> getAll();
    GameDto update(Long id, GameDto gameDto);
    void delete(Long id);
}
