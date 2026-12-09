public class DocumentAsset extends DigitalAsset {
    private String format;
    private int pageCount;

    public DocumentAsset(String assetId, String title, String filePath, String format, int pageCount) {
        super(assetId, title, filePath);
        this.format = format;
        this.pageCount = pageCount;
    }

    @Override
    public String getSummary() {    
        return "[문서] " + title + " (" + format + ", " + pageCount + "페이지, 상태: " + status + ")";
    }   
    
}
