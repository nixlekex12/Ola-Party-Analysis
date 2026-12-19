package com.tradplus.ads.pushcenter.event.utils;

/* JADX INFO: loaded from: classes4.dex */
public class SegmentIds {
    private String bucket_id;
    private String segment_id;

    public SegmentIds(String r1, String r2) {
        this.bucket_id = r1;
        this.segment_id = r2;
    }

    public String getBucket_id() {
        return this.bucket_id;
    }

    public String getSegment_id() {
        return this.segment_id;
    }

    public void setBucket_id(String r1) {
        this.bucket_id = r1;
    }

    public void setSegment_id(String r1) {
        this.segment_id = r1;
    }
}
