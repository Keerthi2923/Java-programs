abstract class CloudFile {
    String fileName;
    double fileSize;

    static final double MAX_FILE_SIZE = 1000;

    CloudFile(String fileName, double fileSize) {
        this.fileName = fileName;
        this.fileSize = fileSize;
    }

    void validateFile() {
        if (fileSize > 0 && fileSize <= MAX_FILE_SIZE) {
            System.out.println("File Validation Successful");
        } else {
            System.out.println("Invalid File Size");
        }
    }

    abstract double calculateStorageCost();

    void display() {
        System.out.println("File Name: " + fileName);
        System.out.println("File Size: " + fileSize + " MB");
        validateFile();

        if (fileSize > 0 && fileSize <= MAX_FILE_SIZE) {
            System.out.println("Storage Cost: Rs. " + calculateStorageCost());
        }
    }
}

class ImageFile extends CloudFile {
    ImageFile(String name, double size) {
        super(name, size);
    }

    double calculateStorageCost() {
        return fileSize * 0.5;
    }
}

class VideoFile extends CloudFile {
    VideoFile(String name, double size) {
        super(name, size);
    }

    double calculateStorageCost() {
        return fileSize * 2;
    }
}

class DocumentFile extends CloudFile {
    DocumentFile(String name, double size) {
        super(name, size);
    }

    double calculateStorageCost() {
        return fileSize * 0.2;
    }
}

public class CloudStorageManagement {
    public static void main(String[] args) {
        CloudFile f1 = new ImageFile("photo.jpg", 100);
        CloudFile f2 = new VideoFile("movie.mp4", 500);
        CloudFile f3 = new DocumentFile("notes.pdf", 50);

        f1.display();

        System.out.println();

        f2.display();

        System.out.println();

        f3.display();
    }
}