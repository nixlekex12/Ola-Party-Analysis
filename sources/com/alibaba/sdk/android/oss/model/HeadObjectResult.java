package com.alibaba.sdk.android.oss.model;

/* JADX INFO: loaded from: classes.dex */
public class HeadObjectResult extends OSSResult {
    private ObjectMetadata metadata;

    public HeadObjectResult() {
        this.metadata = new ObjectMetadata();
    }

    public ObjectMetadata getMetadata() {
        return this.metadata;
    }

    public void setMetadata(ObjectMetadata r1) {
        this.metadata = r1;
    }

    @Override // com.alibaba.sdk.android.oss.model.OSSResult
    public String toString() {
        return String.format("HeadObjectResult<%s>:\n metadata:%s", new Object[]{super.toString(), this.metadata.toString()});
    }
}
