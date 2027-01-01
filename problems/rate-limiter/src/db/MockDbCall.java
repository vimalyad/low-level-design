package db;

public class MockDbCall implements ApplicationRepository {
    @Override
    public String mockApi() {
        return "DB fetched!";
    }
}
