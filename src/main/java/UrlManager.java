import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class UrlManager {
    private BlockingQueue<Url> queue = new LinkedBlockingQueue<>();
    public void add(Url url){
        queue.add(url);
    }
    public Url getUrl() throws InterruptedException{
        return queue.take();
    }
    public boolean hasUrl(){
        if (queue.isEmpty())return false;
        return true;
    }
}
