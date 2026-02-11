package com.example.onlinegameshop.service.serviceImpl;

import com.example.onlinegameshop.model.dto.GameDto;
import com.example.onlinegameshop.model.entity.Game;
import com.example.onlinegameshop.repository.GameRepository;
import com.example.onlinegameshop.service.GameService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GameServiceImpl implements GameService {

    private final GameRepository gameRepository;

    @Override
    public GameDto create(GameDto gameDto) {
        gameRepository.findByTitle(gameDto.getTitle())
                .ifPresent(existing -> {
                    throw new IllegalArgumentException("Game with title already exists: " + gameDto.getTitle());
                });

        Game game = toEntity(gameDto);
        game.setId(null);

        return toDto(gameRepository.save(game));
    }

    @Override
    public GameDto getById(Long id) {
        Game game = gameRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Game not found with id: " + id));
        return toDto(game);
    }

    @Override
    public List<GameDto> getAll() {
        return gameRepository.findAll()
                .stream()
                .map(this::toDto)
                .toList();
    }

    @Override
    public GameDto update(Long id, GameDto gameDto) {
        Game existingGame = gameRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Game not found with id: " + id));

        gameRepository.findByTitle(gameDto.getTitle())
                .filter(found -> !found.getId().equals(id))
                .ifPresent(found -> {
                    throw new IllegalArgumentException("Another game with this title already exists: " + gameDto.getTitle());
                });

        existingGame.setTitle(gameDto.getTitle());
        existingGame.setGenre(gameDto.getGenre());
        existingGame.setPrice(gameDto.getPrice());
        existingGame.setDeveloper(gameDto.getDeveloper());

        return toDto(gameRepository.save(existingGame));
    }

    @Override
    public void delete(Long id) {
        if (!gameRepository.existsById(id)) {
            throw new IllegalArgumentException("Game not found with id: " + id);
        }
        gameRepository.deleteById(id);
    }

    private GameDto toDto(Game game) {
        return GameDto.builder()
                .id(game.getId())
                .title(game.getTitle())
                .genre(game.getGenre())
                .price(game.getPrice())
                .developer(game.getDeveloper())
                .build();
    }

    private Game toEntity(GameDto gameDto) {
        return Game.builder()
                .id(gameDto.getId())
                .title(gameDto.getTitle())
                .genre(gameDto.getGenre())
                .price(gameDto.getPrice())
                .developer(gameDto.getDeveloper())
                .build();
    }
}
