package jsp.springboot.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import jsp.springboot.dto.ResponseStructure;
import jsp.springboot.entity.Book;
import jsp.springboot.exception.IdNotFoundException;
import jsp.springboot.exception.NoRecordAvailableException;
import jsp.springboot.repository.BookRepository;

@Service
public class BookService {
	@Autowired
	private BookRepository bookRepository;
	
	public ResponseStructure<Book> saveBook(Book book){
		 Book savedBook = bookRepository.save(book);// Save book into DB

	        ResponseStructure<Book> res = new ResponseStructure<>();
	        res.setStatusCode(HttpStatus.CREATED.value()); // 201
	        res.setMessage("Book record saved successfully");
	        res.setData(savedBook);

	        // Return response with HTTP status
	        return res;
	}
	
	public ResponseStructure<List<Book>> saveAllBook(List<Book> books){
		 List<Book> savedBooks = bookRepository.saveAll(books); // Save all books

	        ResponseStructure<List<Book>> res = new ResponseStructure<>();
	        res.setStatusCode(HttpStatus.CREATED.value()); // 201
	        res.setMessage("All book records saved successfully");
	        res.setData(savedBooks);

	        return res;
	}
	
	public ResponseStructure<List<Book>> getAllBook(){
		List<Book> books = bookRepository.findAll();

        ResponseStructure<List<Book>> res = new ResponseStructure<>();

        // If data exist
        if (!books.isEmpty()) {
        	
        	res.setStatusCode(HttpStatus.OK.value()); // 200
            res.setMessage("Books fetched successfully");
            res.setData(books);

            return res;
        }
        else {
        	// If No Record found in DB → throw custom exception
        	throw new NoRecordAvailableException("No Record Available in DB");
        }
	}
	
	public ResponseStructure<Book> getBookById(Integer id){
		Optional<Book> opt = bookRepository.findById(id);
		ResponseStructure<Book> res = new ResponseStructure<>();

        if (opt.isPresent()) {
            res.setStatusCode(HttpStatus.OK.value());
            res.setMessage("Book found");
            res.setData(opt.get());

            return res;
        }
        // If book not found → throw custom exception
        throw new IdNotFoundException("Book record with Id : " + id + " does not exist");
    }
	
	
	public ResponseStructure<Book> updateBookById(Book book){
		  ResponseStructure<Book> res = new ResponseStructure<>();

	        // Case 1 → Check if ID is provided
	        if (book.getId() == null) {
	            res.setStatusCode(HttpStatus.BAD_REQUEST.value()); // 400
	            res.setMessage("Id is required for update");
	            res.setData(null);

	            return res;
	        }

	        // Check if record exists in DB
	        Optional<Book> opt = bookRepository.findById(book.getId());

	        // Case 2 → Record exists → update
	        if (opt.isPresent()) {

	            Book updatedBook = bookRepository.save(book);

	            res.setStatusCode(HttpStatus.OK.value()); // 200
	            res.setMessage("Book updated successfully with ID: " + book.getId());
	            res.setData(updatedBook);

	            return res;
	        }

	        // Case 3 → Record not found
	        throw new IdNotFoundException("Book record with Id : " + book.getId() + " does not exist");
	}
	
	
	public ResponseStructure<String> DeleteById(Integer id){
		Optional<Book> opt = bookRepository.findById(id);

        ResponseStructure<String> res = new ResponseStructure<>();

        if (opt.isPresent()) {

            bookRepository.deleteById(id);

            res.setStatusCode(HttpStatus.OK.value()); // 200
            res.setMessage("Book deleted successfully");
            res.setData("Book with ID " + id + " deleted");

            return res;
        }

        // If record not found
        throw new IdNotFoundException("Book record with Id : " + id + " does not exist");
	}
	
	public ResponseStructure<List<Book>> finfByAuthor(String author){
List<Book> books = bookRepository.findByAuthor(author);
    	
    	ResponseStructure<List<Book>> res = new ResponseStructure<>();
    	
    	if(!books.isEmpty()) {
    		res.setStatusCode(HttpStatus.OK.value());
    		res.setMessage("Books retrieved for author: " + author);
    		res.setData(books);
    		
    		return res;
    	}
    	else
    		throw new NoRecordAvailableException("No books found for author: " + author);
	}
	
	public ResponseStructure<Book> finfByAuthorTitle(String author, String title){
		List<Book> books = bookRepository.findByAuthor(author);
Optional<Book> book= bookRepository.findByAuthorAndTitle(author, title);
    	
    	ResponseStructure<Book> res = new ResponseStructure<>();
    	
    	if(book.isPresent()) {
    		res.setStatusCode(HttpStatus.OK.value());
    		res.setMessage("Book found for author: " + author + " and title: " + title);
    		res.setData(book.get());
    		
    		return res;
    	}
    	else
    		throw new NoRecordAvailableException("Book not found for author: " + author + " and title: " + title);
	}
	
	
	public ResponseStructure<List<Book>> priceLessThan(double price){
List<Book> books = bookRepository.findByPriceLessThan(price);
    	
    	ResponseStructure<List<Book>> res = new ResponseStructure<>();
    	
    	if(!books.isEmpty()) {
    		res.setStatusCode(HttpStatus.OK.value());
    		res.setMessage("Books with price less than " + price + " retrieved");
    		res.setData(books);
    		
    		return res;
    	}
    	else
    		throw new NoRecordAvailableException("Books with price less than : " +price+ " does not exist");
	}
	
	
	public ResponseStructure<List<Book>> priceBetween(double startRange, double endRange){
List<Book> books = bookRepository.findByPriceBetween(startRange, endRange);
    	
    	ResponseStructure<List<Book>> res = new ResponseStructure<>();
    	
    	if(!books.isEmpty()) {
    		res.setStatusCode(HttpStatus.OK.value());
    		res.setMessage("Books with price range : " + startRange + " to " + endRange);
    		res.setData(books);
    		
    		return res;
    	}
    	else
    		throw new NoRecordAvailableException("Books with price range : " + startRange + " to " + endRange+ " does not exist");
	}
	
	
	public ResponseStructure<List<Book>> getAvailableBooks(){
List<Book> books = bookRepository.getBookByAvailability();
    	
    	ResponseStructure<List<Book>> res = new ResponseStructure<>();
    	
    	if(!books.isEmpty()) {
    		res.setStatusCode(HttpStatus.OK.value());
    		res.setMessage("Book record with availability retrieved");
    		res.setData(books);
    		
    		return res;
    	}
    	else
    		throw new NoRecordAvailableException("Book record with availability does not exist");
	}
	
	
	
	public ResponseStructure<List<Book>> getBooksByPublishedYear(Integer year){

    	List<Book> books = bookRepository.getBookByPublishedYear(year);
    	
    	ResponseStructure<List<Book>> res = new ResponseStructure<>();
    	
    	if(!books.isEmpty()) {
    		res.setStatusCode(HttpStatus.OK.value());
    		res.setMessage("Book record with published year : " +year+ " retrieved");
    		res.setData(books);
    		
    		return res;
    	}
    	else
    		throw new NoRecordAvailableException("Book record with published year : " +year+ " does not exist");
	}
	
	
	public ResponseStructure<List<Book>> getBooksByGenre(String genre){
List<Book> books = bookRepository.getBookByGenre(genre);
    	
    	ResponseStructure<List<Book>> res = new ResponseStructure<>();
    	
    	if(!books.isEmpty()) {
    		res.setStatusCode(HttpStatus.OK.value());
    		res.setMessage("Book record with genre : " +genre+ " retrieved");
    		res.setData(books);
    		
    		return res;
    	}
    	else
    		throw new NoRecordAvailableException("Book record with genre : " +genre+ " does not exist");
	}
	
	
	
	public ResponseStructure<Page<Book>> getBookBypagination(int pageNumber, int pageSize){
		Page<Book> pages=bookRepository.findAll(PageRequest.of(pageNumber, pageSize));
		
		ResponseStructure<Page<Book>> res= new ResponseStructure<Page<Book>>();
		
		if(!pages.isEmpty()) {
			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("Book record retrieve by pagination");
			res.setData(pages);
			return res;
		}
		else
		throw new NoRecordAvailableException("No record Available in DataBase");
	}
	
	//Sorting bassed on specific field//
  	public ResponseStructure<List<Book>> getBookBySorting(String fieldName){
  		List<Book> book=bookRepository.findAll(Sort.by(fieldName).ascending());
  		ResponseStructure <List<Book>> res=new ResponseStructure<>();
  		res.setStatusCode(HttpStatus.OK.value());
  		res.setMessage("Book Record successfully fetched");
  		res.setData(book);
  		return res;
  	}
	
}
