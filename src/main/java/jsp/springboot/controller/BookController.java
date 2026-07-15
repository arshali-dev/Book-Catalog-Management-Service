package jsp.springboot.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jsp.springboot.dto.ResponseStructure;
import jsp.springboot.entity.Book;
import jsp.springboot.exception.IdNotFoundException;
import jsp.springboot.exception.NoRecordAvailableException;
import jsp.springboot.repository.BookRepository;
import jsp.springboot.service.BookService;

@RestController
@RequestMapping("/api/book") // Base URL for all APIs
public class BookController {

    @Autowired
    private BookRepository bookRepository; // Inject repository
    @Autowired
    private BookService bookService;
    // ===================== CREATE APIs =====================

    // POST → Save single book record
    @PostMapping
    public ResponseEntity<ResponseStructure<Book>> saveBook(@RequestBody Book book) {

       return new ResponseEntity<>(bookService.saveBook(book), HttpStatus.CREATED);
    }

    // POST → Save multiple book records
    @PostMapping("/all")
    public ResponseEntity<ResponseStructure<List<Book>>> saveAllBook(@RequestBody List<Book> books) {

       return  new ResponseEntity<>(bookService.saveAllBook(books), HttpStatus.CREATED);
    }

    // ===================== READ APIs =====================

    // GET → Fetch all books
    @GetMapping
    public ResponseEntity<ResponseStructure<List<Book>>> getAllBooks() {

        return new ResponseEntity<>(bookService.getAllBook(), HttpStatus.OK);
    }
    
    @GetMapping("/page/{pagenumber}/{pagesize}")
    public ResponseEntity<ResponseStructure<Page<Book>>> getBookByPage(
            @PathVariable int pagenumber,
            @PathVariable int pagesize) {

        return new ResponseEntity<>(
                bookService.getBookBypagination(pagenumber, pagesize),
                HttpStatus.OK
        );
    }
    

    // GET → Fetch book by ID
    @GetMapping("/{id}")
    public ResponseEntity<ResponseStructure<Book>> getBookById(@PathVariable Integer id) {

        // findById returns Optional (may contain value or be empty) 
    	//wraps the object into Optional Container
       

        return new ResponseEntity<>(bookService.getBookById(id), HttpStatus.OK);
    }

    // ===================== UPDATE API =====================

    // PUT → Update existing book
    @PutMapping("/{id}")
    public ResponseEntity<ResponseStructure<Book>> updateBook(@RequestBody Book book) {

      return new ResponseEntity<>(bookService.updateBookById(book), HttpStatus.OK);
    }

    // ===================== DELETE API =====================

    // DELETE → Remove book by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseStructure<String>> deleteBook(@PathVariable Integer id) {

        return new ResponseEntity<>(bookService.DeleteById(id), HttpStatus.OK);
    }
    
// ===================== CUSTOM SEARCH APIs =====================
    
    // GET → Find by author
    @GetMapping("/author/{author}")
    public ResponseEntity<ResponseStructure<List<Book>>> getBookByAuthor(@PathVariable String author){
    	return new ResponseEntity<>(bookService.finfByAuthor(author), HttpStatus.OK);
    	
    }
    
    // GET → Find by author + title
    @GetMapping("/search")
    public ResponseEntity<ResponseStructure<Book>> getByAuthorAndTitle(@RequestParam String author, @RequestParam String title){
    	
    	return new ResponseEntity<>(bookService.finfByAuthorTitle(author, title), HttpStatus.OK);
    }
    
    // GET → price less than
    @GetMapping("/price/less/{price}")
    public ResponseEntity<ResponseStructure<List<Book>>> getByPriceLessThan(@PathVariable double price){
    	
    	return new ResponseEntity<ResponseStructure<List<Book>>>(bookService.priceLessThan(price), HttpStatus.OK);
    }
    
    // GET → price between
    @GetMapping("/price/between/{start}/{end}")
    public ResponseEntity<ResponseStructure<List<Book>>> getByPriceBetween(@PathVariable("start") double startRange,
    		@PathVariable("end") double endRange){
    	
    	return new ResponseEntity<>(bookService.priceBetween(startRange, endRange), HttpStatus.OK);
    }
    
    // GET → available books
    @GetMapping("/available")
    public ResponseEntity<ResponseStructure<List<Book>>> getBookByAvailability(){
    	
    	return new ResponseEntity<>(bookService.getAvailableBooks(), HttpStatus.OK);
    }
    
    // GET → by year
    @GetMapping("/year/{year}")
    public ResponseEntity<ResponseStructure<List<Book>>> getBookByPublishedYear(@PathVariable Integer year){
    	return new ResponseEntity<>(bookService.getBooksByPublishedYear(year), HttpStatus.OK);
    }
    
    // GET → by genre
    @GetMapping("/genre/{genre}")
    public ResponseEntity<ResponseStructure<List<Book>>> getBookByGenre(@PathVariable String genre){
    	
    	return new ResponseEntity<>(bookService.getBooksByGenre(genre), HttpStatus.OK);
    }
    
    //Sorting bassed on specific field//
	@GetMapping("/sort/{fieldName}")
	public ResponseEntity<ResponseStructure<List<Book>>> getBookBySorting(@PathVariable String fieldName){
		return  new ResponseEntity<>(bookService.getBookBySorting(fieldName),HttpStatus.OK);
		
	}
    
  
}