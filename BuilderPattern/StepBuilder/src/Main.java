public class Main {
    public static void main(String[] args) {
        HttpRequest request = HttpRequest.newBuilder()
                .withUrl("https://example.com")
                .withMethod("GET")
                .withHeader("Auth: token")
                .withTimeout("30s")
                .build();
    }
}

class HttpRequest {
    private final String body;
    private final String method;
    private final String url;
    private final String headers;
    private final String timeout;

    private HttpRequest(Builder builder) {
        this.body = builder.body;
        this.method = builder.method;
        this.url = builder.url;
        this.headers = builder.headers;
        this.timeout = builder.timeout;
    }

    // Step interfaces
    interface UrlStep {
        MethodStep withUrl(String url);
    }

    interface MethodStep {
        HeaderStep withMethod(String method);
    }

    interface HeaderStep {
        OptionalStep withHeader(String header);
    }

    interface OptionalStep {
        OptionalStep withBody(String body);
        OptionalStep withTimeout(String timeout);
        HttpRequest build();
    }

    public static UrlStep newBuilder() {
        return new Builder();
    }

    static class Builder implements UrlStep, MethodStep, HeaderStep, OptionalStep {
        private String body;
        private String method;
        private String url;
        private String headers;
        private String timeout;

        public MethodStep withUrl(String url) {
            this.url = url;
            return this;
        }

        public HeaderStep withMethod(String method) {
            this.method = method;
            return this;
        }

        public OptionalStep withHeader(String header) {
            this.headers = header;
            return this;
        }

        public OptionalStep withBody(String body) {
            this.body = body;
            return this;
        }

        public OptionalStep withTimeout(String timeout) {
            this.timeout = timeout;
            return this;
        }

        public HttpRequest build() {
            return new HttpRequest(this);
        }
    }
}
