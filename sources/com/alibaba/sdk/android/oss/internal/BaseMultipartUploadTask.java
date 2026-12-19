package com.alibaba.sdk.android.oss.internal;

import com.alibaba.sdk.android.oss.ClientException;
import com.alibaba.sdk.android.oss.ServiceException;
import com.alibaba.sdk.android.oss.TaskCancelException;
import com.alibaba.sdk.android.oss.callback.OSSCompletedCallback;
import com.alibaba.sdk.android.oss.callback.OSSProgressCallback;
import com.alibaba.sdk.android.oss.common.OSSLog;
import com.alibaba.sdk.android.oss.common.utils.BinaryUtil;
import com.alibaba.sdk.android.oss.model.CompleteMultipartUploadRequest;
import com.alibaba.sdk.android.oss.model.CompleteMultipartUploadResult;
import com.alibaba.sdk.android.oss.model.MultipartUploadRequest;
import com.alibaba.sdk.android.oss.model.OSSRequest;
import com.alibaba.sdk.android.oss.model.PartETag;
import com.alibaba.sdk.android.oss.model.UploadPartRequest;
import com.alibaba.sdk.android.oss.model.UploadPartResult;
import com.alibaba.sdk.android.oss.network.ExecutionContext;
import com.inmobi.commons.core.configs.AdConfig;
import com.yy.base.taskexecutor.hook.g;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public abstract class BaseMultipartUploadTask<Request extends MultipartUploadRequest, Result extends CompleteMultipartUploadResult> implements Callable<Result> {
    protected final int CPU_SIZE;
    protected final int KEEP_ALIVE_TIME;
    protected final int MAX_CORE_POOL_SIZE;
    protected final int MAX_IMUM_POOL_SIZE;
    protected final int MAX_QUEUE_SIZE;
    protected InternalRequestOperation mApiOperation;
    protected boolean mCheckCRC64;
    protected OSSCompletedCallback<Request, Result> mCompletedCallback;
    protected ExecutionContext mContext;
    protected long mFileLength;
    protected boolean mIsCancel;
    protected long mLastPartSize;
    protected Object mLock;
    protected int[] mPartAttr;
    protected List<PartETag> mPartETags;
    protected int mPartExceptionCount;
    protected ThreadPoolExecutor mPoolExecutor;
    protected OSSProgressCallback<Request> mProgressCallback;
    protected Request mRequest;
    protected int mRunPartTaskCount;
    protected Exception mUploadException;
    protected File mUploadFile;
    protected String mUploadFilePath;
    protected String mUploadId;
    protected long mUploadedLength;

    public BaseMultipartUploadTask(InternalRequestOperation r15, Request r16, OSSCompletedCallback<Request, Result> r17, ExecutionContext r18) {
        int r5 = Runtime.getRuntime().availableProcessors() * 2;
        this.CPU_SIZE = r5;
        if (r5 >= 5) goto L5;
        int r4 = r5;
    L6:
        this.MAX_CORE_POOL_SIZE = r4;
        this.MAX_IMUM_POOL_SIZE = r5;
        this.KEEP_ALIVE_TIME = 3000;
        this.MAX_QUEUE_SIZE = AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL;
        this.mPoolExecutor = new g(r4, r5, 3000, TimeUnit.MILLISECONDS, new ArrayBlockingQueue(AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL), new AnonymousClass1(this), "\u200bcom.alibaba.sdk.android.oss.internal.BaseMultipartUploadTask", "com.alibaba.sdk.android.oss.internal.BaseMultipartUploadTask#<init>");
        this.mPartETags = new ArrayList();
        this.mLock = new Object();
        this.mUploadedLength = 0;
        boolean r1 = false;
        this.mCheckCRC64 = false;
        this.mPartAttr = new int[2];
        this.mApiOperation = r15;
        this.mRequest = r16;
        this.mProgressCallback = r16.getProgressCallback();
        this.mCompletedCallback = r17;
        this.mContext = r18;
        if (r16.getCRC64() != OSSRequest.CRC64Config.YES) goto L9;
        r1 = true;
    L9:
        this.mCheckCRC64 = r1;
        return;
    L5:
        r4 = 5;
        goto L6
    }

    protected abstract void abortThisUpload();

    @Override // java.util.concurrent.Callable
    public Result call() throws Exception {
        checkInitData();     // Catch: Exception -> L7 ServiceException -> L16
        initMultipartUploadId();     // Catch: Exception -> L7 ServiceException -> L16
        Result r1 = (Result) doMultipartUpload();
        OSSCompletedCallback<Request, Result> r2 = this.mCompletedCallback;     // Catch: Exception -> L7 ServiceException -> L16
        if (r2 == null) goto L6;
        r2.onSuccess(this.mRequest, r1);     // Catch: Exception -> L7 ServiceException -> L16
    L6:
        return r1;
    L16:
        e = move-exception;
        OSSCompletedCallback<Request, Result> r3 = this.mCompletedCallback;
        if (r3 == null) goto L20;
        r3.onFailure(this.mRequest, null, e);
    L20:
        throw e;
    L7:
        e = move-exception;
        if ((e instanceof ClientException) == false) goto L11;
        ClientException r4 = (ClientException) e;
    L12:
        OSSCompletedCallback<Request, Result> r5 = this.mCompletedCallback;
        if (r5 == null) goto L15;
        r5.onFailure(this.mRequest, r4, null);
    L15:
        throw r4;
    L11:
        r4 = new ClientException(e.toString(), e);
        goto L12
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() throws Exception {
        return call();
    }

    protected void checkCancel() throws ClientException {
        if (this.mContext.getCancellationHandler().isCancelled() == true) goto L5;
        return;
    L5:
        TaskCancelException r0 = new TaskCancelException("multipart cancel");
        throw new ClientException(r0.getMessage(), r0, Boolean.TRUE);
    }

    protected void checkException() throws IOException, ServiceException, ClientException {
        if (this.mUploadException == null) goto L18;
        releasePool();
        Exception r0 = this.mUploadException;
        if ((r0 instanceof IOException) == true) goto L17;
        if ((r0 instanceof ServiceException) == true) goto L15;
        if ((r0 instanceof ClientException) == false) goto L13;
        throw ((ClientException) r0);
    L13:
        throw new ClientException(this.mUploadException.getMessage(), this.mUploadException);
    L15:
        throw ((ServiceException) r0);
    L17:
        throw ((IOException) r0);
    }

    protected void checkInitData() throws ClientException {
        this.mUploadFilePath = this.mRequest.getUploadFilePath();
        this.mUploadedLength = 0;
        File r2 = new File(this.mUploadFilePath);
        this.mUploadFile = r2;
        long r3 = r2.length();
        this.mFileLength = r3;
        if (r3 == 0) goto L13;
        checkPartSize(this.mPartAttr);
        long r0 = this.mRequest.getPartSize();
        int r4 = this.mPartAttr[1];
        OSSLog.logDebug("[checkInitData] - partNumber : " + r4);
        OSSLog.logDebug("[checkInitData] - partSize : " + r0);
        if (r4 > 1) goto L7;
        return;
    L7:
        if (r0 < 102400) goto L10;
        return;
    L10:
        throw new ClientException("Part size must be greater than or equal to 100KB!");
    L13:
        throw new ClientException("file length must not be 0");
    }

    protected void checkPartSize(int[] r12) {
        long r0 = this.mRequest.getPartSize();
        OSSLog.logDebug("[checkPartSize] - mFileLength : " + this.mFileLength);
        OSSLog.logDebug("[checkPartSize] - partSize : " + r0);
        long r4 = this.mFileLength;
        int r2 = (int) (r4 / r0);
        if ((r4 % r0) == 0) goto L6;
        r2 = r2 + 1;
    L6:
        if (r2 != 1) goto L8;
        r0 = r4;
    L10:
        int r5 = (int) r0;
        r12[0] = r5;
        r12[1] = r2;
        this.mRequest.setPartSize(r5);
        OSSLog.logDebug("[checkPartSize] - partNumber : " + r2);
        OSSLog.logDebug("[checkPartSize] - partSize : " + r5);
        long r3 = this.mFileLength % r0;
        if (r3 == 0) goto L14;
        r0 = r3;
    L14:
        this.mLastPartSize = r0;
        return;
    L8:
        if (r2 <= 5000) goto L10;
        r0 = r4 / ((long) AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL);
        r2 = AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL;
        goto L10
    }

    protected boolean checkWaitCondition(int r2) {
        if (this.mPartETags.size() != r2) goto L6;
        return false;
    L6:
        return true;
    }

    protected CompleteMultipartUploadResult completeMultipartUploadResult() throws ClientException, ServiceException {
        if (this.mPartETags.size() <= 0) goto L11;
        Collections.sort(this.mPartETags, new AnonymousClass2(this));
        CompleteMultipartUploadRequest r0 = new CompleteMultipartUploadRequest(this.mRequest.getBucketName(), this.mRequest.getObjectKey(), this.mUploadId, this.mPartETags);
        r0.setMetadata(this.mRequest.getMetadata());
        if (this.mRequest.getCallbackParam() == null) goto L8;
        r0.setCallbackParam(this.mRequest.getCallbackParam());
    L8:
        if (this.mRequest.getCallbackVars() == null) goto L10;
        r0.setCallbackVars(this.mRequest.getCallbackVars());
    L10:
        r0.setCRC64(this.mRequest.getCRC64());
        CompleteMultipartUploadResult r1 = this.mApiOperation.syncCompleteMultipartUpload(r0);
    L12:
        this.mUploadedLength = 0;
        return r1;
    L11:
        r1 = null;
        goto L12
    }

    protected abstract Result doMultipartUpload() throws IOException, ServiceException, ClientException, InterruptedException;

    protected abstract void initMultipartUploadId() throws IOException, ClientException, ServiceException;

    protected void notifyMultipartThread() {
        this.mLock.notify();
        this.mPartExceptionCount = 0;
    }

    protected void onProgressCallback(Request r7, long r8, long r10) {
        OSSProgressCallback<Request> r0 = this.mProgressCallback;
        if (r0 == null) goto L6;
        r0.onProgress(r7, r8, r10);
        return;
    }

    protected void preUploadPart(int r1, int r2, int r3) throws Exception {
    }

    protected abstract void processException(Exception r1);

    protected void releasePool() {
        ThreadPoolExecutor r0 = this.mPoolExecutor;
        if (r0 == null) goto L6;
        r0.getQueue().clear();
        this.mPoolExecutor.shutdown();
        return;
    }

    protected void uploadPart(int r10, int r11, int r12) {
        RandomAccessFile r0 = null;
    L41:
        th = th;
    L51:
        if (r0 != null) goto L59;
    L56:
        throw th;
    L59:
        r0.close();     // Catch: IOException -> L54
    L54:
        e = move-exception;
        OSSLog.logThrowable2Local(e);
    L43:
        e = e;
    L44:
        processException(e);     // Catch: Throwable -> L41
        if (r0 == null) goto L69;
        r0.close();     // Catch: IOException -> L48
    L63:
        return;
    L69:
        return;
    L4:
        if (this.mContext.getCancellationHandler().isCancelled() == false) goto L7;
        this.mPoolExecutor.getQueue().clear();     // Catch: Throwable -> L41 Exception -> L43
        return;
    L7:
        Object r1 = this.mLock;     // Catch: Throwable -> L41 Exception -> L43
        monitor-enter(r1);     // Catch: Throwable -> L41 Exception -> L43
        this.mRunPartTaskCount++;     // Catch: Throwable -> L38
        monitor-exit(r1);     // Catch: Throwable -> L38
        preUploadPart(r10, r11, r12);     // Catch: Throwable -> L41 Exception -> L43
        RandomAccessFile r2 = new RandomAccessFile(this.mUploadFile, "r");     // Catch: Throwable -> L41 Exception -> L43
        UploadPartRequest r3 = new UploadPartRequest(this.mRequest.getBucketName(), this.mRequest.getObjectKey(), this.mUploadId, r10 + 1);     // Catch: Throwable -> L34 Exception -> L36
        long r4 = ((long) r10) * this.mRequest.getPartSize();     // Catch: Throwable -> L34 Exception -> L36
        byte[] r13 = new byte[r11];     // Catch: Throwable -> L34 Exception -> L36
        r2.seek(r4);     // Catch: Throwable -> L34 Exception -> L36
        r2.readFully(r13, 0, r11);     // Catch: Throwable -> L34 Exception -> L36
        r3.setPartContent(r13);     // Catch: Throwable -> L34 Exception -> L36
        r3.setMd5Digest(BinaryUtil.calculateBase64Md5(r13));     // Catch: Throwable -> L34 Exception -> L36
        r3.setCRC64(this.mRequest.getCRC64());     // Catch: Throwable -> L34 Exception -> L36
        UploadPartResult r14 = this.mApiOperation.syncUploadPart(r3);     // Catch: Throwable -> L34 Exception -> L36
        Object r5 = this.mLock;     // Catch: Throwable -> L34 Exception -> L36
        monitor-enter(r5);     // Catch: Throwable -> L34 Exception -> L36
        PartETag r6 = new PartETag(r3.getPartNumber(), r14.getETag());     // Catch: Throwable -> L31
        long r7 = r11;
        r6.setPartSize(r7);     // Catch: Throwable -> L31
        if (this.mCheckCRC64 == false) goto L17;
        r6.setCRC64(r14.getClientCRC().longValue());     // Catch: Throwable -> L31
    L17:
        this.mPartETags.add(r6);     // Catch: Throwable -> L31
        this.mUploadedLength += r7;     // Catch: Throwable -> L31
        uploadPartFinish(r6);     // Catch: Throwable -> L31
        if (this.mContext.getCancellationHandler().isCancelled() == false) goto L25;
        if (this.mPartETags.size() != (this.mRunPartTaskCount - this.mPartExceptionCount)) goto L28;
        TaskCancelException r15 = new TaskCancelException("multipart cancel");     // Catch: Throwable -> L31
        throw new ClientException(r15.getMessage(), r15, Boolean.TRUE);     // Catch: Throwable -> L31
    L28:
        monitor-exit(r5);     // Catch: Throwable -> L31
        r2.close();     // Catch: IOException -> L48
        goto L63
    L25:
        if (this.mPartETags.size() != (r12 - this.mPartExceptionCount)) goto L27;
        notifyMultipartThread();     // Catch: Throwable -> L31
    L27:
        onProgressCallback(this.mRequest, this.mUploadedLength, this.mFileLength);     // Catch: Throwable -> L31
    L31:
        th = move-exception;
        throw th;     // Catch: Throwable -> L34 Exception -> L36
    L36:
        e = e;
        r0 = r2;
    L34:
        th = th;
        r0 = r2;
    L38:
        th = move-exception;
        throw th;     // Catch: Throwable -> L41 Exception -> L43
    L48:
        e = move-exception;
        OSSLog.logThrowable2Local(e);
    }

    protected void uploadPartFinish(PartETag r1) throws Exception {
    }
}
