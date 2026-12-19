package com.alibaba.sdk.android.oss.internal;

import android.os.Environment;
import com.alibaba.sdk.android.oss.ClientException;
import com.alibaba.sdk.android.oss.ServiceException;
import com.alibaba.sdk.android.oss.callback.OSSCompletedCallback;
import com.alibaba.sdk.android.oss.common.OSSLog;
import com.alibaba.sdk.android.oss.common.utils.BinaryUtil;
import com.alibaba.sdk.android.oss.common.utils.OSSUtils;
import com.alibaba.sdk.android.oss.model.AbortMultipartUploadRequest;
import com.alibaba.sdk.android.oss.model.CompleteMultipartUploadResult;
import com.alibaba.sdk.android.oss.model.HeadObjectRequest;
import com.alibaba.sdk.android.oss.model.MultipartUploadRequest;
import com.alibaba.sdk.android.oss.model.OSSRequest;
import com.alibaba.sdk.android.oss.model.ResumableUploadRequest;
import com.alibaba.sdk.android.oss.model.ResumableUploadResult;
import com.alibaba.sdk.android.oss.network.ExecutionContext;
import com.yy.base.taskexecutor.hook.a;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
public class ExtensionRequestOperation {
    private static ExecutorService executorService;
    private InternalRequestOperation apiOperation;

    static {
        executorService = a.e(5, new AnonymousClass1(), "\u200bcom.alibaba.sdk.android.oss.internal.ExtensionRequestOperation", "com.alibaba.sdk.android.oss.internal.ExtensionRequestOperation#<clinit>");
    }

    public ExtensionRequestOperation(InternalRequestOperation r1) {
        this.apiOperation = r1;
    }

    private void setCRC64(OSSRequest r3) {
        if (r3.getCRC64() == OSSRequest.CRC64Config.NULL) goto L6;
        Enum r0 = r3.getCRC64();
    L9:
        r3.setCRC64(r0);
        return;
    L6:
        if (this.apiOperation.getConf().isCheckCRC64() == false) goto L8;
        r0 = OSSRequest.CRC64Config.YES;
        goto L9
    L8:
        r0 = OSSRequest.CRC64Config.NO;
        goto L9
    }

    public void abortResumableUpload(ResumableUploadRequest r6) throws IOException {
        setCRC64(r6);
        String r0 = r6.getUploadFilePath();
        if (OSSUtils.isEmptyString(r6.getRecordDirectory()) == true) goto L14;
        String r1 = BinaryUtil.calculateMd5Str((BinaryUtil.calculateMd5Str(r0) + r6.getBucketName() + r6.getObjectKey() + String.valueOf(r6.getPartSize())).getBytes());
        StringBuilder r2 = new StringBuilder();
        r2.append(r6.getRecordDirectory());
        r2.append("/");
        r2.append(r1);
        File r3 = new File(r2.toString());
        if (r3.exists() == false) goto L12;
        BufferedReader r4 = new BufferedReader(new FileReader(r3));
        String r5 = r4.readLine();
        r4.close();
        OSSLog.logDebug("[initUploadId] - Found record file, uploadid: " + r5);
        if (r6.getCRC64() != OSSRequest.CRC64Config.YES) goto L11;
        StringBuilder r7 = new StringBuilder();
        r7.append(Environment.getExternalStorageDirectory().getPath());
        String r8 = File.separator;
        r7.append(r8);
        r7.append("oss");
        r7.append(r8);
        r7.append(r5);
        File r9 = new File(r7.toString());
        if (r9.exists() == false) goto L11;
        r9.delete();
    L11:
        this.apiOperation.abortMultipartUpload(new AbortMultipartUploadRequest(r6.getBucketName(), r6.getObjectKey(), r5), null);
    L12:
        r3.delete();
        return;
    }

    public boolean doesObjectExist(String r2, String r3) throws ClientException, ServiceException {
        HeadObjectRequest r0 = new HeadObjectRequest(r2, r3);     // Catch: ServiceException -> L5
        this.apiOperation.headObject(r0, null).getResult();     // Catch: ServiceException -> L5
        return true;
    L5:
        e = move-exception;
        if (e.getStatusCode() != 404) goto L10;
        return false;
    L10:
        throw e;
    }

    public OSSAsyncTask<CompleteMultipartUploadResult> multipartUpload(MultipartUploadRequest r5, OSSCompletedCallback<MultipartUploadRequest, CompleteMultipartUploadResult> r6) {
        setCRC64(r5);
        ExecutionContext r0 = new ExecutionContext(this.apiOperation.getInnerClient(), r5, this.apiOperation.getApplicationContext());
        return OSSAsyncTask.wrapRequestTask(executorService.submit(new MultipartUploadTask(this.apiOperation, r5, r6, r0)), r0);
    }

    public OSSAsyncTask<ResumableUploadResult> resumableUpload(ResumableUploadRequest r5, OSSCompletedCallback<ResumableUploadRequest, ResumableUploadResult> r6) {
        setCRC64(r5);
        ExecutionContext r0 = new ExecutionContext(this.apiOperation.getInnerClient(), r5, this.apiOperation.getApplicationContext());
        return OSSAsyncTask.wrapRequestTask(executorService.submit(new ResumableUploadTask(r5, r6, r0, this.apiOperation)), r0);
    }

    public OSSAsyncTask<ResumableUploadResult> sequenceUpload(ResumableUploadRequest r4, OSSCompletedCallback<ResumableUploadRequest, ResumableUploadResult> r5) {
        setCRC64(r4);
        ExecutionContext r0 = new ExecutionContext(this.apiOperation.getInnerClient(), r4, this.apiOperation.getApplicationContext());
        SequenceUploadTask r1 = new SequenceUploadTask(r4, r5, r0, this.apiOperation);
        return OSSAsyncTask.wrapRequestTask(executorService.submit(r1), r0);
    }
}
