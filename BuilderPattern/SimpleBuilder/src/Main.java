public class Main {
    public static void main(String[] args) {

    }
}
class HttpRequest{
    private String body;
    private String method;
    private String url;
    private String headers;
    private String queryParams;
    private String timeout;
    private HttpRequest(String body,String method,String url,String headers,String queryParams,String timeout){
        this.body=body;
        this.method=method;
        this.url=url;
        this.headers=headers;
        this.queryParams=queryParams;
        this.timeout=timeout;
    }
    static class Builder{
        private String body;
        private String method;
        private String url;
        private String headers;
        private String queryParams;
        private String timeout;
        Builder(){}
        Builder withBody(String body){
            this.body=body;
            return this;
        }
        Builder withMethod(String method){
            this.method=method;
            return this;
        }
        Builder withUrl(String url){
            this.url=url;
            return this;
        }
        Builder withHeaders(String headers){
            this.headers=headers;
            return this;
        }
        Builder withQueryParams(String queryParams){
            this.queryParams=queryParams;
            return this;
        }
        Builder withTimeout(String timeout){
            this.timeout=timeout;
            return this;
        }
        HttpRequest build(){
            if(url==null){
                System.out.println("URL cannot be null");
                return null;
            }
            return new HttpRequest(this.body,this.method,this.url,this.headers,this.queryParams,this.timeout);
        }
    }
}