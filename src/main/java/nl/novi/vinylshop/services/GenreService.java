
package nl.novi.vinylshop.services;  // ← kleine letters

import nl.novi.vinylshop.entities.Genre;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
@Service
public class GenreService{

    private final ArrayList<Genre> genreRepository;

    public GenreService() {
        genreRepository = new ArrayList<>();
        // Voeg wat test data toe voor demonstratie
        Genre rock = new Genre();
        rock.setId(1L);
        rock.setName("Rock");
        rock.setDescription("Gitaar gedreven muziek");
        genreRepository.add(rock);

        Genre jazz = new Genre();
        jazz.setId(2L);
        jazz.setName("Jazz");
        jazz.setDescription("Improvisatie en swing");
        genreRepository.add(jazz);
    }

    public List<Genre> findAllGenres() {
        return new ArrayList<>(genreRepository);
    }

    public Genre findGenreById(Long id) {
        return genreRepository.stream()
                .filter(g -> g.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Genre met ID " + id + " niet gevonden"));
    }

    public Genre createGenre(Genre genre) {
        genre.setId(findNextId());
        genreRepository.add(genre);
        return genre;
    }

    public Genre updateGenre(Long id, Genre genreInput) {
        Genre existingGenre = findGenreById(id);
        existingGenre.setName(genreInput.getName());
        existingGenre.setDescription(genreInput.getDescription());
        return existingGenre;
    }

    public void deleteGenre(Long id) {
        Genre existingGenre = findGenreById(id);
        genreRepository.remove(existingGenre);
    }

    private Long findNextId() {
        if (genreRepository.isEmpty()) {
            return 1L;
        }
        return genreRepository.stream()
                .mapToLong(Genre::getId)
                .max()
                .orElse(0) + 1;
    }
}