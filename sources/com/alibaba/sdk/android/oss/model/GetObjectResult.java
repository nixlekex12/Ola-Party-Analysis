package com.alibaba.sdk.android.oss.model;

import com.alibaba.sdk.android.oss.internal.CheckCRC64DownloadInputStream;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class GetObjectResult extends OSSResult {
    private long contentLength;
    private ObjectMetadata metadata;
    private InputStream objectContent;

    public GetObjectResult() {
        this.metadata = new ObjectMetadata();
    }

    @Override // com.alibaba.sdk.android.oss.model.OSSResult
    public Long getClientCRC() {
        InputStream r0 = this.objectContent;
        if (r0 == null) goto L9;
        if ((r0 instanceof CheckCRC64DownloadInputStream) == false) goto L9;
        return Long.valueOf(((CheckCRC64DownloadInputStream) r0).getClientCRC64());
    L9:
        return super.getClientCRC();
    }

    public long getContentLength() {
        return this.contentLength;
    }

    public ObjectMetadata getMetadata() {
        return this.metadata;
    }

    public InputStream getObjectContent() {
        return this.objectContent;
    }

    public void setContentLength(long r1) {
        this.contentLength = r1;
    }

    public void setMetadata(ObjectMetadata r1) {
        this.metadata = r1;
    }

    public void setObjectContent(InputStream r1) {
        this.objectContent = r1;
    }
}
