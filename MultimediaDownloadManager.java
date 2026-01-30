// File Name: MultimediaDownloadManager.java

// A class representing a file download task
class DownloadTask extends Thread {

    private String fileName;
    private int fileSize; // total size in MB

    public DownloadTask(String fileName, int fileSize) {
        this.fileName = fileName;
        this.fileSize = fileSize;
    }

    // Simulate file downloading
    @Override
    public void run() {

        System.out.println(fileName + " download started...");

        for (int downloaded = 1; downloaded <= fileSize; downloaded++) {
            try {
                // Simulating network delay
                Thread.sleep(200);

                // Display progress
                int progress = (downloaded * 100) / fileSize;
                System.out.println(fileName + " : " + progress + "% downloaded");

            } catch (InterruptedException e) {
                System.out.println(fileName + " download interrupted.");
            }
        }

        System.out.println(fileName + " download completed!");
    }
}

// Main class
public class MultimediaDownloadManager {

    public static void main(String[] args) {

        System.out.println("=== Multimedia Download Manager Started ===");

        // Creating download tasks
        DownloadTask fileA = new DownloadTask("File A", 20);
        DownloadTask fileB = new DownloadTask("File B", 25);
        DownloadTask fileC = new DownloadTask("File C", 30);

        // Starting downloads simultaneously
        fileA.start();
        fileB.start();
        fileC.start();

        // Main thread message
        System.out.println("All downloads are running concurrently...");

        try {
            // Waiting for all threads to finish
            fileA.join();
            fileB.join();
            fileC.join();
        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted.");
        }

        System.out.println("=== All Downloads Completed Successfully ===");
    }
}
