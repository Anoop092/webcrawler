public class Page {
    private Url url;
    private String content;
    public Page(Url url,String content){
        this.url = url;
        this.content = content;
    }
    public Url getUrl(){
        return  this.url;
    }

    public String getContent() {
        return content;
    }
}
