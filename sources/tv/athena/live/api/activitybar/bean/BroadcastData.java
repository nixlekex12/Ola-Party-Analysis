package tv.athena.live.api.activitybar.bean;

import tv.athena.core.sly.c;

/* JADX INFO: loaded from: classes12.dex */
public class BroadcastData implements c {
    private String data;
    private String url;

    public BroadcastData() {
    }

    public String getData() {
        return this.data;
    }

    public String getUrl() {
        return this.url;
    }

    public void setData(String r1) {
        this.data = r1;
    }

    public void setUrl(String r1) {
        this.url = r1;
    }

    public String toString() {
        return "BroadcastData{url='" + this.url + "', data='" + this.data + "'}";
    }
}
