package jsp.springboot.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import jsp.springboot.entity.Book;

// Repository interface for Book entity
// Extends JpaRepository to Provides built-in CRUD operations (save, findById, findAll, deleteById)
public interface BookRepository extends JpaRepository<Book, Integer> {
	
 // ===================== Custom method in Repository =====================
	
	//1)- Standard Naming Convention
	
	//fetch book by author
	List<Book> findByAuthor(String author);
	
	//fetch book by author and title
    Optional<Book> findByAuthorAndTitle(String author, String title);
    
    //fetch book by Price less than 
  	List<Book> findByPriceLessThan(double price);
  	
    //fetch book by price between a range
  	List<Book> findByPriceBetween(double startRange, double endRange);
  	
  	// 2)- Using @Query
  	
  	// Fetch all available books (availability = true)
  	@Query("SELECT b FROM Book b WHERE b.availability = true")
  	List<Book> getBookByAvailability();
  	
    // Fetch books by published year (positional parameter)
  	@Query("Select b from Book b where b.publishedYear=?1")
  	List<Book> getBookByPublishedYear(Integer year);
  	
  	// Fetch books by genre (named parameter)
  	@Query("Select b from Book b where b.genre=:genre")
  	List<Book> getBookByGenre(String genre);
}