package jsp.springboot.dto;

// Generic response wrapper class
// Used to send structured API response to client
// <T> → Generic type (can hold any type of data like Book, List<Book>, String, etc.)
public class ResponseStructure<T> {

    private int statusCode;
    // Message describing response (success/failure)
    private String message;
    // Actual data returned from API
    private T data;

    public int getStatusCode() {
        return statusCode;
    }
    public void setStatusCode(int statusCode) {
        this.statusCode = statusCode;
    }

    public String getMessage() {
        return message;
    }
    public void setMessage(String message) {
        this.message = message;
    }

    public T getData() {
        return data;
    }
    public void setData(T data) {
        this.data = data;
    }
}