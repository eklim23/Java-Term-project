public class ImageAsset extends DigitalAsset {
    private String resolution;
    private String format;

    public ImageAsset(String assetId, String name, String status, String resolution, String format) {
        super(assetId, name, status);
        this.resolution = resolution;
        this.format = format;
    }

    public String getResolution() {
        return resolution;
    }

    public String getFormat() {
        return format;
    }
    
}
