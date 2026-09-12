package practice;

import java.util.*;

interface Storage {

    void saveData(String data);

    List<String> loadData();

    void clear();
}

class StorageService implements Storage {
    private Storage storage;

    public StorageService(Storage storage) {
        this.storage = storage;
    }

    public void saveData(String data) {
        System.out.println("Saving data to the storage..");
        storage.saveData(data);
    }

    public List<String> loadData() {
        System.out.println("Loading data...");
        return storage.loadData();
    }

    public void clear() {
        System.out.println("clearing storage...");
        storage.clear();
    }
}

class MemoryStorage implements Storage {
    private List<String> dataStore;

    public MemoryStorage() {
        this.dataStore = new ArrayList<>();
    }

    public void saveData(String data) {
        if (data == null || data.trim().isEmpty())
            return;
        System.out.println("Saving data to the storage..");
        dataStore.add(data);
    }

    public List<String> loadData() {
        System.out.println("Loading data...");
        return dataStore;
    }

    public void clear() {
        System.out.println("clearing storage...");
        dataStore.clear();
    }
}

class BackupStorage implements Storage {
    private List<String> backupStore;

    public BackupStorage() {
        this.backupStore = new ArrayList<>();
    }

    public void saveData(String data) {
        if (data == null || data.trim().isEmpty())
            return;
        System.out.println("Saving data to the storage..");
        backupStore.add(data);
    }

    public List<String> loadData() {
        System.out.println("Loading data...");
        return backupStore;
    }

    public void clear() {
        System.out.println("clearing storage...");
        backupStore.clear();
    }
}

public class StorageManagementSystem {
    public static void main(String[] args) {
        Storage storage = new MemoryStorage();

        StorageService storageService = new StorageService(storage);

        storageService.saveData("Report A");
        storageService.saveData("Monthly Summary");

        System.out.println(storageService.loadData());
        storageService.clear();

        System.out.print(storageService.loadData());
    }
}
