public interface Handler {
    public void setNext(Handler next); // send to next handler
    public String getHandlerName();
    public void process(File file);
}
