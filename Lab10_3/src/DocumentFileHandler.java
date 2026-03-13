public class DocumentFileHandler implements  Handler{
    private Handler next;
    private final String handlerName;

    public DocumentFileHandler(String name) {
        this.handlerName = name;
    }

    @Override
    public void setNext(Handler next) {
        this.next = next;
    }

    @Override
    public String getHandlerName() {
        return "";
    }

    //รับ File เข้าสู่ process และทำการ Check fileType
    @Override
    public void process(File file) {
        System.out.println(file.getFileName());
        if(file.getFileType().equals("document")){
            System.out.println(handlerName + "is processing:" + file.getFileName());
        }
        else if(next != null){ //ส่งไปยัง nextHandler ก็คือส่งไปยัง ImageFileHandler
            System.out.println(handlerName + "forward to request to" +next.getHandlerName());
            next.process(file);
        }
        else{
            System.out.println("File not supported");
        }

    }
}
