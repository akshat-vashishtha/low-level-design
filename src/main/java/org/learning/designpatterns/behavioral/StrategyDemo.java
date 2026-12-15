package org.learning.designpatterns.behavioral;

public class StrategyDemo {

    public static void main(String[] args) {
        FileUploadService uploadService = new FileUploadService(new S3Storage());
        uploadService.upload("report.pdf");

        uploadService.setStorageStrategy(new AzureStorage());
        uploadService.upload("report.pdf");

        uploadService.setStorageStrategy(new LocalStorage());
        uploadService.upload("report.pdf");
    }
}

interface StorageStrategy {
    void upload(String file);
}

class LocalStorage implements StorageStrategy {

    @Override
    public void upload(String fileName) {
        System.out.println("Uploading " + fileName + " to Local Disk");
    }
}

class S3Storage implements StorageStrategy {

    @Override
    public void upload(String fileName) {
        System.out.println("Uploading " + fileName + " to AWS S3");
    }
}

class AzureStorage implements StorageStrategy {

    @Override
    public void upload(String fileName) {
        System.out.println("Uploading " + fileName + " to Azure Blob");
    }
}

class FileUploadService {

    private StorageStrategy storageStrategy;

    public FileUploadService(StorageStrategy storageStrategy) {
        this.storageStrategy = storageStrategy;
    }

    public void setStorageStrategy(StorageStrategy storageStrategy) {
        this.storageStrategy = storageStrategy;
    }

    public void upload(String fileName) {
        storageStrategy.upload(fileName);
    }
}