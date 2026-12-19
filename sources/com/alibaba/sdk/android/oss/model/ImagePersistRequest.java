package com.alibaba.sdk.android.oss.model;

/* JADX INFO: loaded from: classes.dex */
public class ImagePersistRequest extends OSSRequest {
    public String mAction;
    public String mFromBucket;
    public String mFromObjectkey;
    public String mToBucketName;
    public String mToObjectKey;

    public ImagePersistRequest(String r1, String r2, String r3, String r4, String r5) {
        this.mFromBucket = r1;
        this.mFromObjectkey = r2;
        this.mToBucketName = r3;
        this.mToObjectKey = r4;
        this.mAction = r5;
    }
}
