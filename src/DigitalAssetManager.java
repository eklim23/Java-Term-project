public class DigitalAssetManager {
    private DigitalAsset[] assets;
    private int count;

    public DigitalAssetManager() {
        this.assets = new DigitalAsset[100];
        this.count = 0;
    }
    
    private DigitalAsset findAssetById(String assetId) {
        for (int i = 0; i < count; i++) {
            if (assets[i].getAssetId().equals(assetId)) {
                return assets[i];
            }
        }
        return null;
    }

    public void register(DigitalAsset asset, User user) {
        if (user.canEdit()) {
            assets[count++] = asset;
            System.out.println("자산이 등록되었습니다: " + asset.getSummary());
        } else {
            System.out.println("권한이 없습니다. 자산을 등록할 수 없습니다.");
        }
    }

    public void updateDraft(String assetId, String title, String filePath, User user) {
        DigitalAsset asset = findAssetById(assetId);
        if (asset != null && user.canEdit()) {
            asset.editDraft(title, filePath);
            System.out.println("자산이 수정되었습니다: " + asset.getSummary());
        } else {
            System.out.println("권한이 없거나 자산을 찾을 수 없습니다.");
        }
    }

    public void addTag(String assetId, String tag, User user) {
        DigitalAsset asset = findAssetById(assetId);
        if (asset != null && user.canEdit()) {
            asset.addTag(tag);
            System.out.println("태그가 추가되었습니다: " + tag);
        } else {
            System.out.println("권한이 없거나 자산을 찾을 수 없습니다.");
        }
    }
}
