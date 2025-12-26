package payloads;

public class ObjectPayload {

    public static String createObjectPayload(String name, int year, int price) {

        return """
        {
          "name": "%s",
          "data": {
            "year": %d,
            "price": %d
          }
        }
        """.formatted(name, year, price);
    }
}
