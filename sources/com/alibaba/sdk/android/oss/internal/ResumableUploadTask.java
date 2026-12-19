package com.alibaba.sdk.android.oss.internal;

import android.text.TextUtils;
import com.alibaba.sdk.android.oss.ClientException;
import com.alibaba.sdk.android.oss.ServiceException;
import com.alibaba.sdk.android.oss.callback.OSSCompletedCallback;
import com.alibaba.sdk.android.oss.callback.OSSProgressCallback;
import com.alibaba.sdk.android.oss.common.OSSLog;
import com.alibaba.sdk.android.oss.common.utils.BinaryUtil;
import com.alibaba.sdk.android.oss.common.utils.OSSSharedPreferences;
import com.alibaba.sdk.android.oss.common.utils.OSSUtils;
import com.alibaba.sdk.android.oss.model.AbortMultipartUploadRequest;
import com.alibaba.sdk.android.oss.model.CompleteMultipartUploadResult;
import com.alibaba.sdk.android.oss.model.InitiateMultipartUploadRequest;
import com.alibaba.sdk.android.oss.model.InitiateMultipartUploadResult;
import com.alibaba.sdk.android.oss.model.ListPartsRequest;
import com.alibaba.sdk.android.oss.model.ListPartsResult;
import com.alibaba.sdk.android.oss.model.PartETag;
import com.alibaba.sdk.android.oss.model.PartSummary;
import com.alibaba.sdk.android.oss.model.ResumableUploadRequest;
import com.alibaba.sdk.android.oss.model.ResumableUploadResult;
import com.alibaba.sdk.android.oss.network.ExecutionContext;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: classes.dex */
public class ResumableUploadTask extends BaseMultipartUploadTask<ResumableUploadRequest, ResumableUploadResult> {
    private List<Integer> mAlreadyUploadIndex;
    private File mCRC64RecordFile;
    private File mRecordFile;
    private OSSSharedPreferences mSp;

    public ResumableUploadTask(ResumableUploadRequest r1, OSSCompletedCallback<ResumableUploadRequest, ResumableUploadResult> r2, ExecutionContext r3, InternalRequestOperation r4) {
        super(r4, r1, r2, r3);
        this.mAlreadyUploadIndex = new ArrayList();
        this.mSp = OSSSharedPreferences.instance(this.mContext.getApplicationContext());
    }

    @Override // com.alibaba.sdk.android.oss.internal.BaseMultipartUploadTask
    protected void abortThisUpload() {
        if (this.mUploadId == null) goto L6;
        AbortMultipartUploadRequest r0 = new AbortMultipartUploadRequest(((ResumableUploadRequest) this.mRequest).getBucketName(), ((ResumableUploadRequest) this.mRequest).getObjectKey(), this.mUploadId);
        this.mApiOperation.abortMultipartUpload(r0, null).waitUntilFinished();
        return;
    }

    @Override // com.alibaba.sdk.android.oss.internal.BaseMultipartUploadTask
    protected void checkException() throws IOException, ServiceException, ClientException {
        if (this.mContext.getCancellationHandler().isCancelled() == true) goto L5;
    L41:
        super.checkException();
        return;
    L5:
        if (((ResumableUploadRequest) this.mRequest).deleteUploadOnCancelling().booleanValue() == false) goto L9;
        abortThisUpload();
        File r0 = this.mRecordFile;
        if (r0 == null) goto L41;
        r0.delete();
        goto L41
    L9:
        List<PartETag> r1 = this.mPartETags;
        if (r1 == null) goto L41;
        if (r1.size() <= 0) goto L41;
        if (this.mCheckCRC64 == false) goto L41;
        if (((ResumableUploadRequest) this.mRequest).getRecordDirectory() == null) goto L41;
        HashMap r2 = new HashMap();
        Iterator<PartETag> r3 = this.mPartETags.iterator();
    L19:
        if (r3.hasNext() == false) goto L21;
        PartETag r4 = r3.next();
        r2.put(Integer.valueOf(r4.getPartNumber()), Long.valueOf(r4.getCRC64()));
        goto L19
    L21:
        ObjectOutputStream r5 = null;
        File r6 = new File(((ResumableUploadRequest) this.mRequest).getRecordDirectory() + File.separator + this.mUploadId);     // Catch: Throwable -> L32 IOException -> L34
        this.mCRC64RecordFile = r6;     // Catch: Throwable -> L32 IOException -> L34
        if (r6.exists() == true) goto L25;
        this.mCRC64RecordFile.createNewFile();     // Catch: Throwable -> L32 IOException -> L34
    L25:
        ObjectOutputStream r7 = new ObjectOutputStream(new FileOutputStream(this.mCRC64RecordFile));     // Catch: Throwable -> L32 IOException -> L34
        r7.writeObject(r2);     // Catch: Throwable -> L28 IOException -> L30
        r7.close();
        goto L41
    L30:
        e = e;
        r5 = r7;
    L35:
        OSSLog.logThrowable2Local(e);     // Catch: Throwable -> L32
        if (r5 == null) goto L41;
        r5.close();
    L28:
        th = th;
        r5 = r7;
    L38:
        if (r5 == null) goto L40;
        r5.close();
    L40:
        throw th;
    L32:
        th = th;
    L34:
        e = e;
        goto L35
    }

    @Override // com.alibaba.sdk.android.oss.internal.BaseMultipartUploadTask
    protected /* bridge */ /* synthetic */ CompleteMultipartUploadResult doMultipartUpload() throws IOException, ServiceException, ClientException, InterruptedException {
        return doMultipartUpload();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.alibaba.sdk.android.oss.internal.BaseMultipartUploadTask
    protected ResumableUploadResult doMultipartUpload() throws IOException, ClientException, ServiceException, InterruptedException {
        long r0 = this.mUploadedLength;
        checkCancel();
        int[] r2 = this.mPartAttr;
        final int r3 = 0;
        final int r4 = r2[0];
        final int r5 = r2[1];
        if (this.mPartETags.size() > 0) goto L5;
    L17:
        this.mRunPartTaskCount = this.mPartETags.size();
    L18:
        if (r3 >= r5) goto L32;
        if (this.mAlreadyUploadIndex.size() != 0) goto L22;
    L24:
        ThreadPoolExecutor r6 = this.mPoolExecutor;
        if (r6 == null) goto L30;
        if (r3 != (r5 - 1)) goto L29;
        r4 = (int) (this.mFileLength - r0);
    L29:
        r0 = r0 + ((long) r4);
        r6.execute(new AnonymousClass1(this, r3, r4, r5));
    L30:
        r3 = r3 + 1;
        goto L18
    L22:
        if (this.mAlreadyUploadIndex.contains(Integer.valueOf(r3 + 1)) == false) goto L24;
    L32:
        if (checkWaitCondition(r5) == false) goto L41;
        Object r1 = this.mLock;
        monitor-enter(r1);
        this.mLock.wait();     // Catch: Throwable -> L38
        monitor-exit(r1);     // Catch: Throwable -> L38
    L38:
        th = move-exception;
        throw th;
    L41:
        checkException();
        CompleteMultipartUploadResult r7 = completeMultipartUploadResult();
        ResumableUploadResult r8 = null;
        if (r7 == null) goto L44;
        r8 = new ResumableUploadResult(r7);
    L44:
        File r9 = this.mRecordFile;
        if (r9 == null) goto L47;
        r9.delete();
    L47:
        File r10 = this.mCRC64RecordFile;
        if (r10 == null) goto L50;
        r10.delete();
    L50:
        releasePool();
        return r8;
    L5:
        if (this.mAlreadyUploadIndex.size() <= 0) goto L17;
        long r11 = this.mUploadedLength;
        if (r11 > this.mFileLength) goto L16;
        if (TextUtils.isEmpty(this.mSp.getStringValue(this.mUploadId)) == true) goto L11;
        r11 = Long.valueOf(this.mSp.getStringValue(this.mUploadId)).longValue();
    L11:
        long r12 = r11;
        OSSProgressCallback<Request> r13 = this.mProgressCallback;
        if (r13 == 0) goto L14;
        r13.onProgress(this.mRequest, r12, this.mFileLength);
    L14:
        this.mSp.removeKey(this.mUploadId);
        goto L17
    L16:
        throw new ClientException("The uploading file is inconsistent with before");
    }

    @Override // com.alibaba.sdk.android.oss.internal.BaseMultipartUploadTask
    protected void initMultipartUploadId() throws IOException, ClientException, ServiceException {
        String r2 = "[initUploadId] -  ";
        OSSCompletedCallback<ListPartsRequest, ListPartsResult> r3 = null;
        if (OSSUtils.isEmptyString(((ResumableUploadRequest) this.mRequest).getRecordDirectory()) == true) goto L102;
        OSSLog.logDebug("[initUploadId] - mUploadFilePath : " + this.mUploadFilePath);
        String r0 = BinaryUtil.calculateMd5Str(this.mUploadFilePath);
        OSSLog.logDebug("[initUploadId] - mRequest.getPartSize() : " + ((ResumableUploadRequest) this.mRequest).getPartSize());
        StringBuilder r4 = new StringBuilder();
        r4.append(r0);
        r4.append(((ResumableUploadRequest) this.mRequest).getBucketName());
        r4.append(((ResumableUploadRequest) this.mRequest).getObjectKey());
        r4.append(String.valueOf(((ResumableUploadRequest) this.mRequest).getPartSize()));
        if (this.mCheckCRC64 == false) goto L7;
        String r1 = "-crc64";
    L8:
        r4.append(r1);
        String r5 = BinaryUtil.calculateMd5Str(r4.toString().getBytes());
        StringBuilder r6 = new StringBuilder();
        r6.append(((ResumableUploadRequest) this.mRequest).getRecordDirectory());
        String r7 = File.separator;
        r6.append(r7);
        r6.append(r5);
        File r8 = new File(r6.toString());
        this.mRecordFile = r8;
        if (r8.exists() == false) goto L11;
        BufferedReader r9 = new BufferedReader(new FileReader(this.mRecordFile));
        this.mUploadId = r9.readLine();
        r9.close();
    L11:
        OSSLog.logDebug("[initUploadId] - mUploadId : " + this.mUploadId);
        if (OSSUtils.isEmptyString(this.mUploadId) == true) goto L95;
        if (this.mCheckCRC64 == false) goto L31;
        File r10 = new File(((ResumableUploadRequest) this.mRequest).getRecordDirectory() + r7 + this.mUploadId);
        if (r10.exists() == false) goto L31;
        ObjectInputStream r11 = new ObjectInputStream(new FileInputStream(r10));
        Map r12 = (Map) r11.readObject();     // Catch: Throwable -> L23 ClassNotFoundException -> L25
        r10.delete();     // Catch: ClassNotFoundException -> L21 Throwable -> L23
    L28:
        r11.close();
        r10.delete();
    L32:
        char r13 = 0;
        int r14 = 0;
    L33:
        ListPartsRequest r15 = new ListPartsRequest(((ResumableUploadRequest) this.mRequest).getBucketName(), ((ResumableUploadRequest) this.mRequest).getObjectKey(), this.mUploadId);
        if (r14 <= 0) goto L36;
        r15.setPartNumberMarker(Integer.valueOf(r14));
    L36:
        OSSAsyncTask<ListPartsResult> r16 = this.mApiOperation.listParts(r15, r3);
        ListPartsResult r17 = (ListPartsResult) r16.getResult();     // Catch: ClientException -> L81 ServiceException -> L83
        boolean r18 = r17.isTruncated();     // Catch: ClientException -> L81 ServiceException -> L83
        r14 = r17.getNextPartNumberMarker();     // Catch: ClientException -> L81 ServiceException -> L83
        List<PartSummary> r19 = r17.getParts();     // Catch: ServiceException -> L79 ClientException -> L81
        int[] r20 = this.mPartAttr;     // Catch: ServiceException -> L79 ClientException -> L81
        int r110 = r20[r13];     // Catch: ServiceException -> L79 ClientException -> L81
        int r21 = r20[1];     // Catch: ServiceException -> L79 ClientException -> L81
        int r111 = 0;
    L40:
        if (r111 >= r19.size()) goto L78;
        PartSummary r112 = r19.get(r111);     // Catch: ServiceException -> L79 ClientException -> L81
        PartETag r113 = new PartETag(r112.getPartNumber(), r112.getETag());     // Catch: ServiceException -> L79 ClientException -> L81
        r113.setPartSize(r112.getSize());     // Catch: ServiceException -> L79 ClientException -> L81
        if (r12 != null) goto L44;
    L48:
        OSSLog.logDebug(r2 + r111 + " part.getPartNumber() : " + r112.getPartNumber());     // Catch: ServiceException -> L79 ClientException -> L81
        StringBuilder r22 = new StringBuilder();     // Catch: ServiceException -> L79 ClientException -> L81
        r22.append(r2);     // Catch: ServiceException -> L79 ClientException -> L81
        r22.append(r111);     // Catch: ServiceException -> L79 ClientException -> L81
        r22.append(" part.getSize() : ");     // Catch: ServiceException -> L79 ClientException -> L81
        int r114 = r111;
        r22.append(r112.getSize());     // Catch: ServiceException -> L79 ClientException -> L81
        OSSLog.logDebug(r22.toString());     // Catch: ServiceException -> L79 ClientException -> L81
        if (r112.getPartNumber() != r21) goto L51;
        boolean r23 = true;
    L53:
        if (r23 == true) goto L114;
        int r24 = r14;
        Map r115 = r12;
    L64:
        if (r23 == false) goto L66;
        String r116 = r2;
    L112:
        this.mPartETags.add(r113);     // Catch: ServiceException -> L76 ClientException -> L81
        this.mUploadedLength += r112.getSize();     // Catch: ServiceException -> L76 ClientException -> L81
        this.mAlreadyUploadIndex.add(Integer.valueOf(r112.getPartNumber()));     // Catch: ServiceException -> L76 ClientException -> L81
        r111 = r114 + 1;
        r2 = r116;
        r12 = r115;
        r14 = r24;
    L76:
        e = e;
    L77:
        r14 = r24;
    L87:
        if (e.getStatusCode() != 404) goto L93;
        this.mUploadId = null;
        r18 = false;
    L89:
        r16.waitUntilFinished();
        if (r18 == false) goto L95;
        r2 = r116;
        r12 = r115;
        r3 = null;
        r13 = 0;
        goto L33
    L93:
        throw e;
    L66:
        r116 = r2;
        if (r112.getSize() == r110) goto L112;
        throw new ClientException("current part size " + r112.getSize() + " setting is inconsistent with PartSize : " + r110 + " or lastPartSize : " + this.mLastPartSize);     // Catch: ServiceException -> L76 ClientException -> L81
    L114:
        r24 = r14;
        r115 = r12;
    L71:
        e = e;
        r116 = r2;
        goto L77
    L57:
        if (r112.getSize() == this.mLastPartSize) goto L64;
        throw new ClientException("current part size " + r112.getSize() + " setting is inconsistent with PartSize : " + r110 + " or lastPartSize : " + this.mLastPartSize);     // Catch: ServiceException -> L71 ClientException -> L81
    L61:
        e = e;
        r115 = r12;
        r116 = r2;
        goto L87
    L51:
        r23 = false;
        goto L53
    L44:
        if (r12.size() <= 0) goto L48;
        if (r12.containsKey(Integer.valueOf(r113.getPartNumber())) == false) goto L48;
        r113.setCRC64(((Long) r12.get(Integer.valueOf(r113.getPartNumber()))).longValue());     // Catch: ClientException -> L81 ServiceException -> L83
        goto L48
    L78:
        r116 = r2;
        r115 = r12;
    L79:
        e = e;
        r116 = r2;
    L85:
        r115 = r12;
    L81:
        e = move-exception;
        throw e;
    L83:
        e = e;
        r116 = r2;
    L21:
        e = e;
    L27:
        OSSLog.logThrowable2Local(e);     // Catch: Throwable -> L23
    L25:
        e = e;
        r12 = null;
    L23:
        th = move-exception;
        r11.close();
        r10.delete();
        throw th;
    L31:
        r12 = null;
    L95:
        if (this.mRecordFile.exists() == true) goto L102;
        if (this.mRecordFile.createNewFile() == true) goto L102;
        throw new ClientException("Can't create file at path: " + this.mRecordFile.getAbsolutePath() + "\nPlease make sure the directory exist!");
    L7:
        r1 = "";
    L102:
        if (OSSUtils.isEmptyString(this.mUploadId) == false) goto L106;
        this.mUploadId = ((InitiateMultipartUploadResult) this.mApiOperation.initMultipartUpload(new InitiateMultipartUploadRequest(((ResumableUploadRequest) this.mRequest).getBucketName(), ((ResumableUploadRequest) this.mRequest).getObjectKey(), ((ResumableUploadRequest) this.mRequest).getMetadata()), null).getResult()).getUploadId();
        if (this.mRecordFile == null) goto L106;
        BufferedWriter r25 = new BufferedWriter(new FileWriter(this.mRecordFile));
        r25.write(this.mUploadId);
        r25.close();
    L106:
        ((ResumableUploadRequest) this.mRequest).setUploadId(this.mUploadId);
    }

    @Override // com.alibaba.sdk.android.oss.internal.BaseMultipartUploadTask
    protected void processException(Exception r4) {
        Object r0 = this.mLock;
        monitor-enter(r0);
        this.mPartExceptionCount++;     // Catch: Throwable -> L14
        this.mUploadException = r4;     // Catch: Throwable -> L14
        OSSLog.logThrowable2Local(r4);     // Catch: Throwable -> L14
        if (this.mContext.getCancellationHandler().isCancelled() == false) goto L10;
        if (this.mIsCancel == true) goto L10;
        this.mIsCancel = true;     // Catch: Throwable -> L14
        this.mLock.notify();     // Catch: Throwable -> L14
    L10:
        if (this.mPartETags.size() != (this.mRunPartTaskCount - this.mPartExceptionCount)) goto L12;
        notifyMultipartThread();     // Catch: Throwable -> L14
    L12:
        monitor-exit(r0);     // Catch: Throwable -> L14
        return;
    L14:
        th = move-exception;
        throw th;
    }

    @Override // com.alibaba.sdk.android.oss.internal.BaseMultipartUploadTask
    protected void uploadPartFinish(PartETag r9) throws Exception {
        if (this.mContext.getCancellationHandler().isCancelled() == true) goto L5;
        return;
    L5:
        if (this.mSp.contains(this.mUploadId) == true) goto L9;
        this.mSp.setStringValue(this.mUploadId, String.valueOf(this.mUploadedLength));
        onProgressCallback(this.mRequest, this.mUploadedLength, this.mFileLength);
        return;
    }
}
