import java.net.http.*;
import java.net.URI;

public class DropboxAPITest {
    public static void main(String[] args) throws Exception {

        // 👇 Paste your valid access token here
        String ACCESS_TOKEN = "sl.u.AGFi9hYJygHN0_f1qVQrbTCShUm1akLfoIKChNhWjzsI6TkyRATGz928mL4LnlDLz0ZqgQ8I4Oa5D4Ru1MCtTXt1DHa7Xvk_jM6ZkaG7ISnnE5vR9y-8yUnxex18-UGnOVt5ANrG94RtBd0tTb5G1OtmkRqxdwTdcTgMVk5xOmOgV9LAI5GxqPCCwo2jvwUCTE1kENXXIkjCHdWz2w9zjsfLbXhiQ7wujEc402GwK7eioqtN8Mk-AeMiJtQ9l6uBZM2F0Btv4zkMyO7T_0z8s3NUcykmwpwDHm034TiKFL0CU8c1_wiPsg0mt2iHf-h3EgOqMK4zWN7SNEFHytp8FeKtVgoJh80RBoUCgWKbauZDqBc8RWWIbtX9aR634ZN4nPWP_Bh9rYfmAMUM5c_DxhvnGBJsHDmR9ln58_muZKWTMbOfA4fh7x0-4jqq1ZG29B12P74jRppAJRC4l9L3rjHIDZAmpo1O07iCLhL-Heteg6GfibGA0JT6g6dhuGOF02Z2YhD2YkZyY9pQfhqJSG60TLS9PGCMfH8ZdshrZRiN69Xmnl9IFC0bxiZu3RX1rySiKv3AB2r4Lrww9JOIClm4pmS0HzJn186T6HESrVKNGhOJImXQmhCS7ALAQ0Lcu0CAEop115fhIm1rps0c-7M_vvhNBCgiq1kRcaE-jPGxLo8-v7vUfd4dN6dwz-ekct6FlCPft4MILUxY92NZ82I7ltetdYcWYphnBJE8t6wD0R0DgBR7G-yPzUaTzaQRJ-Ou7KIrqTKNSYkPbdPJW3mcgqVw4MjVV1KTSg3Q2REBeO7yOtqGe2v48q1qphUlFLoxak21K1tbJq7HdYWGt7IjfLsfZdx_6lgHfMN1V6va0yNtq1qh-2ZYtW-dfx0q9cFcjBNlsjrIcyW5I5KEVAwVLgu9GFFvo_d3PfSpHV3obmEAp8v9eG7utxacSHOE1pzbFSf-3NikUIEAlvVIA3p01eM9-6Jdsxtgqk5VNYEyv9-3WDebZYxTo554mCs8196OoZKKxaWy3V_GLsrkTDrEC9-w8-T-RY7eLaDKf0-DIhM53e6s7svJk3OBCJdfhFRicwVxc9DyFnLNBXGxSm1mJwggs11ysKvAc4EkIiE3AQ";

        // Dropbox API endpoint
        String url = "https://api.dropboxapi.com/2/team/get_info";

        // HTTP client
        HttpClient client = HttpClient.newHttpClient();

        // ✅ Correct request — no body, no content-type
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("Authorization", "Bearer " + ACCESS_TOKEN)
                .POST(HttpRequest.BodyPublishers.noBody())
                .build();

        // Send request
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        // Print output
        System.out.println("Response code: " + response.statusCode());
        System.out.println("Response body:\n" + response.body());
    }
}
