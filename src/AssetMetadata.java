public class AssetMetadata {
    private String allTags = "";

    public void addTag(String tag) {
        allTags = allTags + tag + " ";
    }

    public boolean matchesTag(String keyword) {
        return allTags.contains(keyword);
    }
}