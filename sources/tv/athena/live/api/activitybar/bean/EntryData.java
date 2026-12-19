package tv.athena.live.api.activitybar.bean;

/* JADX INFO: loaded from: classes12.dex */
public class EntryData {
    private String activityInfos;
    private boolean ifPresent;
    private String showUrl;

    public EntryData() {
    }

    public String getActivityInfos() {
        return this.activityInfos;
    }

    public String getShowUrl() {
        return this.showUrl;
    }

    public boolean isIfPresent() {
        return this.ifPresent;
    }

    public void setActivityInfos(String r1) {
        this.activityInfos = r1;
    }

    public void setIfPresent(boolean r1) {
        this.ifPresent = r1;
    }

    public void setShowUrl(String r1) {
        this.showUrl = r1;
    }

    public String toString() {
        return "EntryData{activityInfos='" + this.activityInfos + "', showUrl='" + this.showUrl + "', ifPresent=" + this.ifPresent + '}';
    }
}
