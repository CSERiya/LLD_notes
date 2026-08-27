package practice;

import java.util.*;

interface Storage {
    void save(String data);

    List<String> load();

    void clear();
}

class MemoryStorage implements Storage {
    private List<String> dataStore;

    public MemoryStorage() {
        this.dataStore = new ArrayList<>();
    }

    @Override
    public void save(String data) {
        if (data == null || data.trim().isEmpty())
            return;
        dataStore.add(data);
    }

    @Override
    public List<String> load() {
        return dataStore;
    }

    @Override
    public void clear() {
        dataStore.clear();
    }
}

class BackupStorage implements Storage {
    private List<String> backupStore;

    public BackupStorage() {
        this.backupStore = new ArrayList<>();
    }

    @Override
    public void save(String data) {
        if (data == null || data.trim().isEmpty())
            return;
        backupStore.add(data);
    }

    @Override
    public List<String> load() {
        return backupStore;
    }

    @Override
    public void clear() {
        backupStore.clear();
    }
}

class StorageService {
    private Storage storage;

    public StorageService(Storage storage) {
        this.storage = storage;
    }

    public void saveData(String data) {
        storage.save(data);
    }

    public List<String> loadData() {
        return storage.load();
    }

    public void clearStorage() {
        storage.clear();
    }
}

public class StorageManagement {
    public static void main(String[] args) {
        Storage storage = new MemoryStorage();
        StorageService service = new StorageService(storage);

        service.saveData("Report A");
        service.saveData("Monthly Summary");

        System.out.println(service.loadData());

        service.clearStorage();

        System.out.println(service.loadData());
    }
}
