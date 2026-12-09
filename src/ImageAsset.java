public class ImageAsset extends DigitalAsset {
    private int width;
    private int height;

    public ImageAsset(String assetId, String title, String filePath, int width, int height) {
        super(assetId, title, filePath);
        this.width = width;
        this.height = height;
    }

    @Override
    public String getSummary() {
        return "[이미지] " + title + " (" + width + "x" + height + ", 상태: " + status + ")";
    }
}