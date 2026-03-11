package com.example.literAlura.service;

import com.example.literAlura.client.GutendexClient;
import com.example.literAlura.dto.GutendexResponse;
import com.example.literAlura.dto.BookDTO;
import com.example.literAlura.dto.AuthorDTO;
import com.example.literAlura.model.Book;
import com.example.literAlura.model.Author;
import com.example.literAlura.repository.BookRepository;
import com.example.literAlura.repository.AuthorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

@Service
public class LiterAluraService {
    
    @Autowired
    private BookRepository bookRepository;
    
    @Autowired
    private AuthorRepository authorRepository;
    
    @Autowired
    private GutendexClient gutendexClient;
    
    private final Scanner scanner = new Scanner(System.in);
    
    public void showMenu() {
        int option = -1;
        
        while (option != 0) {
            System.out.println("\n=== CATÁLOGO DE LIBROS LITERALURA ===");
            System.out.println("1. Buscar libro por título");
            System.out.println("2. Listar todos los libros");
            System.out.println("3. Listar autores");
            System.out.println("4. Listar autores vivos en determinado año");
            System.out.println("5. Listar libros por idioma");
            System.out.println("6. Estadísticas de libros por idioma");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            
            try {
                option = Integer.parseInt(scanner.nextLine());
                
                switch (option) {
                    case 1:
                        searchBookByTitle();
                        break;
                    case 2:
                        listAllBooks();
                        break;
                    case 3:
                        listAuthors();
                        break;
                    case 4:
                        listAuthorsAliveInYear();
                        break;
                    case 5:
                        listBooksByLanguage();
                        break;
                    case 6:
                        showLanguageStatistics();
                        break;
                    case 0:
                        System.out.println("¡Gracias por usar LiterAlura!");
                        break;
                    default:
                        System.out.println("Opción no válida. Intente nuevamente.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Por favor, ingrese un número válido.");
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
    
    @Transactional
    public void searchBookByTitle() {
        System.out.print("Ingrese el título del libro a buscar: ");
        String title = scanner.nextLine();
        
        try {
            GutendexResponse response = gutendexClient.searchBooksByTitle(title);
            
            if (response.getResults() == null || response.getResults().isEmpty()) {
                System.out.println("No se encontraron libros con ese título.");
                return;
            }
            
            BookDTO firstBook = response.getResults().get(0);
            
            if (bookRepository.existsByTitleAndAuthorName(firstBook.getTitle(), 
                    firstBook.getAuthors().get(0).getName())) {
                System.out.println("Este libro ya está en la base de datos.");
                return;
            }
            
            Book book = convertDTOToEntity(firstBook);
            bookRepository.save(book);
            
            System.out.println("Libro guardado exitosamente:");
            System.out.println(book);
            
        } catch (Exception e) {
            System.out.println("Error al buscar el libro: " + e.getMessage());
        }
    }
    
    public void listAllBooks() {
        List<Book> books = bookRepository.findAll();
        
        if (books.isEmpty()) {
            System.out.println("No hay libros en la base de datos.");
            return;
        }
        
        System.out.println("\n=== LISTA DE TODOS LOS LIBROS ===");
        books.forEach(book -> System.out.println(book));
    }
    
    public void listAuthors() {
        List<Author> authors = authorRepository.findAll();
        
        if (authors.isEmpty()) {
            System.out.println("No hay autores en la base de datos.");
            return;
        }
        
        System.out.println("\n=== LISTA DE AUTORES ===");
        authors.forEach(author -> System.out.println(author));
    }
    
    public void listAuthorsAliveInYear() {
        System.out.print("Ingrese el año para buscar autores vivos: ");
        
        try {
            int year = Integer.parseInt(scanner.nextLine());
            List<Author> authors = authorRepository.findAuthorsAliveInYear(year);
            
            if (authors.isEmpty()) {
                System.out.println("No se encontraron autores vivos en el año " + year);
                return;
            }
            
            System.out.println("\n=== AUTORES VIVOS EN " + year + " ===");
            authors.forEach(author -> System.out.println(author));
            
        } catch (NumberFormatException e) {
            System.out.println("Por favor, ingrese un año válido.");
        }
    }
    
    public void listBooksByLanguage() {
        System.out.println("Idiomas disponibles:");
        System.out.println("1. Español (es)");
        System.out.println("2. Inglés (en)");
        System.out.println("3. Francés (fr)");
        System.out.println("4. Alemán (de)");
        System.out.print("Seleccione el idioma (1-4): ");
        
        try {
            int option = Integer.parseInt(scanner.nextLine());
            String language = "";
            
            switch (option) {
                case 1: language = "es"; break;
                case 2: language = "en"; break;
                case 3: language = "fr"; break;
                case 4: language = "de"; break;
                default:
                    System.out.println("Opción no válida.");
                    return;
            }
            
            List<Book> books = bookRepository.findByLanguage(language);
            
            if (books.isEmpty()) {
                System.out.println("No hay libros en ese idioma.");
                return;
            }
            
            System.out.println("\n=== LIBROS EN " + language.toUpperCase() + " ===");
            books.forEach(book -> System.out.println(book));
            
        } catch (NumberFormatException e) {
            System.out.println("Por favor, ingrese un número válido.");
        }
    }
    
    public void showLanguageStatistics() {
        System.out.println("\n=== ESTADÍSTICAS DE LIBROS POR IDIOMA ===");
        
        String[] languages = {"es", "en", "fr", "de"};
        String[] languageNames = {"Español", "Inglés", "Francés", "Alemán"};
        
        for (int i = 0; i < languages.length; i++) {
            Long count = bookRepository.countBooksByLanguage(languages[i]);
            System.out.println(languageNames[i] + " (" + languages[i] + "): " + count + " libros");
        }
    }
    
    private Book convertDTOToEntity(BookDTO bookDTO) {
        AuthorDTO authorDTO = bookDTO.getAuthors().get(0);
        
        Author author = authorRepository.findByName(authorDTO.getName())
                .orElseGet(() -> {
                    Author newAuthor = new Author();
                    newAuthor.setName(authorDTO.getName());
                    newAuthor.setBirthYear(authorDTO.getBirthYear());
                    newAuthor.setDeathYear(authorDTO.getDeathYear());
                    return authorRepository.save(newAuthor);
                });
        
        String language = bookDTO.getLanguages().get(0);
        
        Book book = new Book();
        book.setTitle(bookDTO.getTitle());
        book.setAuthor(author);
        book.setLanguage(language);
        book.setDownloadCount(bookDTO.getDownloadCount());
        book.setGutendexId(bookDTO.getId());
        
        return book;
    }
}
