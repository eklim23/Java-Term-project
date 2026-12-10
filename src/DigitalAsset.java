public class DigitalAsset {
    protected String assetId;
    protected String title;
    protected String filePath;
    protected String status;
    protected AssetMetadata metadata;

    public DigitalAsset(String assetId, String title, String filePath) {
        this.assetId = assetId;
        this.title = title;
        this.filePath = filePath;
        this.status = AssetStatus.DRAFT;
        this.metadata = new AssetMetadata();
    }

    public String getAssetId() {
        return assetId;
    }

    public String getStatus() {
        return status;
    }

    public boolean matches(String keyword) {
        if (title.contains(keyword)) {
            return true;
        }
        return metadata.matchesTag(keyword);
    }

    public void editDraft(String title, String filePath) {
        if (this.status.equals(AssetStatus.DRAFT)) {
            this.title = title;
            this.filePath = filePath;
        } else {
            System.out.println("초안(DRAFT) 상태일 때만 수정할 수 있습니다.");
        }
    }

    public void addTag(String tag) {
        metadata.addTag(tag);
    }

    public void requestReview() {
        if (this.status.equals(AssetStatus.DRAFT)) {
            this.status = AssetStatus.IN_REVIEW;
        }
    }

    public void approve() {
        if (this.status.equals(AssetStatus.IN_REVIEW)) {
            this.status = AssetStatus.PUBLISHED;
        }
    }

    public void reject() {
        if (this.status.equals(AssetStatus.IN_REVIEW)) {
            this.status = AssetStatus.DRAFT;
        }
    }

    public void archive() {
        this.status = AssetStatus.ARCHIVED;
    }

    public String getSummary() {
        return "[자산] " + title + " (상태: " + status + ")";
    }
}