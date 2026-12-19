package tv.athena.live.api.activitybar.bean;

/* JADX INFO: loaded from: classes12.dex */
public class WebViewFeature {
    private int currentFeatures;

    public WebViewFeature() {
        this.currentFeatures = 35;
    }

    public WebViewFeature(int r1) {
        this.currentFeatures = r1;
    }

    public static int getDefaultFeatures() {
        return 35;
    }

    public void addFeatureValue(int r2) {
        this.currentFeatures = r2 | this.currentFeatures;
    }

    public int getFeatureValue() {
        return this.currentFeatures;
    }

    public boolean isSupportFeature(int r2) {
        if ((this.currentFeatures & r2) != r2) goto L5;
        return true;
    L5:
        return false;
    }

    public void setFeatureValue(int r1) {
        this.currentFeatures = r1;
    }
}
