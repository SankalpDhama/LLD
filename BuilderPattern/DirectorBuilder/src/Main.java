public class Main {
    public static void main(String[] args) throws Exception {
        HttpRequest req=new HttpRequest.HttpRequestDirector().createGetRequest("tesing");
        req.execute();
    }
}
class HttpRequest{
    private HttpRequest(){}
    private String url;
    private String timeout;
    private String method;
    private String headers;
    private String queryParams;
    private String body;
    public void execute(){
        System.out.println("executing");
        if(url!=null){
            System.out.print(url);
        }
        if(method!=null){
            System.out.print(" + "+method);
        }
        if(body!=null){
            System.out.print(" + "+body);
        }
        System.out.println();
    }
     static class HttpRequestBuilder{
        HttpRequest request;
        HttpRequestBuilder(){
            request=new HttpRequest();
        }
        HttpRequestBuilder withUrl(String url){
            request.url=url;
            return this;
        }
        HttpRequestBuilder withTimeout(String timeout){
            request.timeout=timeout;
            return this;
        }
        HttpRequestBuilder withHeaders(String header){
            request.headers=header;
            return this;
        }
        HttpRequestBuilder withMethod(String method){
            request.method=method;
            return this;
        }
        HttpRequestBuilder withQueryParams(String queryParams){
            request.queryParams=queryParams;
            return this;
        }
        HttpRequestBuilder withBody(String body){
            request.body=body;
            return this;
        }
        HttpRequest build() throws Exception {
            if(request.url==null){
                throw new Exception("Url is not set");
            }
            if(request.method.equalsIgnoreCase("POST") && request.body==null){
                throw new Exception("Body is not set");
            }
            return request;
        }
    }
    static class HttpRequestDirector{
        HttpRequest createGetRequest(String url) throws Exception {
            return new HttpRequestBuilder().withUrl("Testing.com").withMethod("GET").build();
        }
        HttpRequest createPostRequest(String url,String body) throws Exception {
            return new HttpRequestBuilder().withUrl("Testing.com").withMethod("GET").withBody("Hello").build();
        }

    }
}