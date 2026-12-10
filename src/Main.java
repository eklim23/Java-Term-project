public class Main {
    public static void main(String[] args) {
        User adminUser = new User("u1", "admin", Role.ADMIN);
        User editorUser = new User("u2", "editor", Role.EDITOR);
        User viewerUser = new User("u3", "viewer", Role.VIEWER);

        DigitalAssetManager assetManager = new DigitalAssetManager();

        // Admin registers a new asset
        DigitalAsset asset1 = new DigitalAsset("asset1", "Title 1", "/path/to/file1");
        assetManager.register(asset1, adminUser);

        // Editor tries to register a new asset
        DigitalAsset asset2 = new DigitalAsset("asset2", "Title 2", "/path/to/file2");
        assetManager.register(asset2, editorUser);

        // Viewer tries to register a new asset (should fail)
        DigitalAsset asset3 = new DigitalAsset("asset3", "Title 3", "/path/to/file3");
        assetManager.register(asset3, viewerUser);

        // Admin updates the draft of an existing asset
        assetManager.updateDraft("asset1", "Updated Title 1", "/new/path/to/file1", adminUser);

        // Editor updates the draft of an existing asset
        assetManager.updateDraft("asset2", "Updated Title 2", "/new/path/to/file2", editorUser);

        // Viewer tries to update the draft of an existing asset (should fail)
        assetManager.updateDraft("asset1", "Viewer Update Attempt", "/new/path/to/file1", viewerUser);

        // Admin adds a tag to an existing asset
        assetManager.addTag("asset1", "Important", adminUser);

        // Editor adds a tag to an existing asset
        assetManager.addTag("asset2", "Review Needed", editorUser);

        // Viewer tries to add a tag to an existing asset (should fail)
        assetManager.addTag("asset1", "Viewer Tag Attempt", viewerUser);
    }
}
