package com.alibaba.sdk.android.oss.model;

import com.alibaba.sdk.android.oss.common.utils.OSSUtils;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class ResumableUploadRequest extends MultipartUploadRequest {
    private Boolean deleteUploadOnCancelling;
    private String recordDirectory;

    public ResumableUploadRequest(String r7, String r8, String r9) {
        this(r7, r8, r9, null, null);
    }

    public ResumableUploadRequest(String r7, String r8, String r9, ObjectMetadata r10) {
        this(r7, r8, r9, r10, null);
    }

    public ResumableUploadRequest(String r1, String r2, String r3, ObjectMetadata r4, String r5) {
        super(r1, r2, r3, r4);
        this.deleteUploadOnCancelling = Boolean.TRUE;
        setRecordDirectory(r5);
    }

    public ResumableUploadRequest(String r7, String r8, String r9, String r10) {
        this(r7, r8, r9, null, r10);
    }

    public Boolean deleteUploadOnCancelling() {
        return this.deleteUploadOnCancelling;
    }

    public String getRecordDirectory() {
        return this.recordDirectory;
    }

    public void setDeleteUploadOnCancelling(Boolean r1) {
        this.deleteUploadOnCancelling = r1;
    }

    public void setRecordDirectory(String r3) {
        if (OSSUtils.isEmptyString(r3) == true) goto L11;
        File r0 = new File(r3);
        if (r0.exists() == false) goto L10;
        if (r0.isDirectory() == true) goto L11;
    L10:
        throw new IllegalArgumentException("Record directory must exist, and it should be a directory!");
    L11:
        this.recordDirectory = r3;
    }
}
