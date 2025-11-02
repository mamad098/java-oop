package programmer.zaman.now.data;

public record LoginRequest(String username, String password) { // untuk mengisi data aja otomatis

  public LoginRequest {
    System.out.println("Membuat object LoginRequest");
  }

  public LoginRequest(String username) {
    this(username, "");
  }

  public LoginRequest() {
    this("", "");
  }

}
