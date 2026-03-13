import javax.annotation.processing.Processor;

public class Main{
    public static void main (String[] args){
        File file = null;
        Handler textHandler = new TextFileHandler("Text Handler");
        Handler documentHandler = new DocumentFileHandler("Document Handler");
        Handler imageHandler = new ImageFileHandler("Image Handler");

//Set next Handler
        textHandler.setNext(documentHandler);
        documentHandler.setNext(imageHandler);


// Create files
        File textFile = new File("README.txt", "text", "/home/docs");
        File docFile = new File("Document.doc", "document", "/home/docs");
        File imageFile = new File("Picture.jpg", "image", "/home/images");
        File audioFile = new File("Song.mp3", "audio", "/home/audio");

// Process files
        System.out.print("Processing text file: ");
        textHandler.process(textFile);
        System.out.println("----------------------------");
        System.out.print("Processing document file: ");
        textHandler.process(docFile);
        System.out.println("----------------------------");
        System.out.print("Processing image file: ");
        textHandler.process(imageFile);
        System.out.println("----------------------------");
        System.out.print("Processing audio file: ");
        textHandler.process(audioFile);
        System.out.println("----------------------------");
    }
}