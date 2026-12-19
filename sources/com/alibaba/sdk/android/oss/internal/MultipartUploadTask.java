package com.alibaba.sdk.android.oss.internal;

import com.alibaba.sdk.android.oss.ClientException;
import com.alibaba.sdk.android.oss.ServiceException;
import com.alibaba.sdk.android.oss.callback.OSSCompletedCallback;
import com.alibaba.sdk.android.oss.model.AbortMultipartUploadRequest;
import com.alibaba.sdk.android.oss.model.CompleteMultipartUploadResult;
import com.alibaba.sdk.android.oss.model.InitiateMultipartUploadRequest;
import com.alibaba.sdk.android.oss.model.InitiateMultipartUploadResult;
import com.alibaba.sdk.android.oss.model.MultipartUploadRequest;
import com.alibaba.sdk.android.oss.network.ExecutionContext;
import java.io.IOException;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: classes.dex */
public class MultipartUploadTask extends BaseMultipartUploadTask<MultipartUploadRequest, CompleteMultipartUploadResult> {
    public MultipartUploadTask(InternalRequestOperation r1, MultipartUploadRequest r2, OSSCompletedCallback<MultipartUploadRequest, CompleteMultipartUploadResult> r3, ExecutionContext r4) {
        super(r1, r2, r3, r4);
    }

    @Override // com.alibaba.sdk.android.oss.internal.BaseMultipartUploadTask
    protected void abortThisUpload() {
        if (this.mUploadId == null) goto L6;
        AbortMultipartUploadRequest r0 = new AbortMultipartUploadRequest(this.mRequest.getBucketName(), this.mRequest.getObjectKey(), this.mUploadId);
        this.mApiOperation.abortMultipartUpload(r0, null).waitUntilFinished();
        return;
    }

    @Override // com.alibaba.sdk.android.oss.internal.BaseMultipartUploadTask
    protected CompleteMultipartUploadResult doMultipartUpload() throws IOException, ServiceException, ClientException, InterruptedException {
        checkCancel();
        int[] r0 = this.mPartAttr;
        final int r1 = 0;
        int r2 = r0[0];
        final int r3 = r0[1];
        final int r4 = r2;
        int r5 = 0;
    L3:
        if (r1 >= r3) goto L12;
        checkException();
        ThreadPoolExecutor r6 = this.mPoolExecutor;
        if (r6 == null) goto L10;
        if (r1 != (r3 - 1)) goto L9;
        r4 = (int) (this.mFileLength - ((long) r5));
    L9:
        r5 = r5 + r4;
        r6.execute(new AnonymousClass1(this, r1, r4, r3));
    L10:
        r1 = r1 + 1;
        goto L3
    L12:
        if (checkWaitCondition(r3) == false) goto L22;
        Object r7 = this.mLock;
        monitor-enter(r7);
        this.mLock.wait();     // Catch: Throwable -> L18
        monitor-exit(r7);     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        throw th;
    L22:
        if (this.mUploadException == null) goto L24;
        abortThisUpload();
    L24:
        checkException();
        CompleteMultipartUploadResult r8 = completeMultipartUploadResult();
        releasePool();
        return r8;
    }

    @Override // com.alibaba.sdk.android.oss.internal.BaseMultipartUploadTask
    protected void initMultipartUploadId() throws ClientException, ServiceException {
        InitiateMultipartUploadRequest r0 = new InitiateMultipartUploadRequest(this.mRequest.getBucketName(), this.mRequest.getObjectKey(), this.mRequest.getMetadata());
        String r1 = ((InitiateMultipartUploadResult) this.mApiOperation.initMultipartUpload(r0, null).getResult()).getUploadId();
        this.mUploadId = r1;
        this.mRequest.setUploadId(r1);
    }

    @Override // com.alibaba.sdk.android.oss.internal.BaseMultipartUploadTask
    protected void preUploadPart(int r1, int r2, int r3) throws Exception {
        checkException();
    }

    @Override // com.alibaba.sdk.android.oss.internal.BaseMultipartUploadTask
    protected void processException(Exception r3) {
        Object r0 = this.mLock;
        monitor-enter(r0);
        this.mPartExceptionCount++;     // Catch: Throwable -> L9
        if (this.mUploadException != null) goto L7;
        this.mUploadException = r3;     // Catch: Throwable -> L9
        this.mLock.notify();     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }
}
