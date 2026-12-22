abstract class CloudFile {
    protected double sizeInMB;
    static final double MAX_FILE_SIZE = 1000;

    CloudFile(double sizeInMB) {
        this.sizeInMB = sizeInMB;
    }

    boolean validateFile() {
        return sizeInMB > 0 && sizeInMB <= MAX_FILE_SIZE;
    }

    abstract double calculateStorageCost();

    void displayFileDetails() {
        if (validateFile()) {
            System.out.println("File Size: " + sizeInMB + " MB");
            System.out.println("Storage Cost: " + calculateStorageCost());
        } else {
            System.out.println("File size is not permitted");
        }
    }
}

class ImageFile extends CloudFile {
    ImageFile(double size) {
        super(size);
    }

    double calculateStorageCost() {
        return sizeInMB * 0.5;
    }
}

class VideoFile extends CloudFile {
    VideoFile(double size) {
        super(size);
    }

    double calculateStorageCost() {
        return sizeInMB * 1.5;
    }
}

class DocumentFile extends CloudFile {
    DocumentFile(double size) {
        super(size);
    }

    double calculateStorageCost() {
        return sizeInMB * 0.2;
    }
}

public class CloudStorageManagement {
    public static void main(String[] args) {
        CloudFile image = new ImageFile(100);
        CloudFile video = new VideoFile(300);
        CloudFile document = new DocumentFile(50);

        image.displayFileDetails();
        video.displayFileDetails();
        document.displayFileDetails();
    }
}
