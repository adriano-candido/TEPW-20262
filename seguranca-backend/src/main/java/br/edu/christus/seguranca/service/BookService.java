package br.edu.christus.seguranca.service;

import br.edu.christus.seguranca.domain.dto.BookDTO;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

@Service
public class BookService {

    private static final List<BookDTO> BOOKS = List.of(
            new BookDTO("O Pequeno Príncipe", "Antoine de Saint-Exupéry", 1943),
            new BookDTO("Dom Casmurro", "Machado de Assis", 1899),
            new BookDTO("Memórias Póstumas de Brás Cubas", "Machado de Assis", 1881),
            new BookDTO("O Cortiço", "Aluísio Azevedo", 1890),
            new BookDTO("Iracema", "José de Alencar", 1865)
    );

    public BookDTO random() {
        return BOOKS.get(ThreadLocalRandom.current().nextInt(BOOKS.size()));
    }
}
