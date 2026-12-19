package com.alibaba.sdk.android.oss.internal;

import android.text.TextUtils;
import com.alibaba.sdk.android.oss.ClientException;
import com.alibaba.sdk.android.oss.ServiceException;
import com.alibaba.sdk.android.oss.TaskCancelException;
import com.alibaba.sdk.android.oss.callback.OSSCompletedCallback;
import com.alibaba.sdk.android.oss.callback.OSSProgressCallback;
import com.alibaba.sdk.android.oss.common.OSSLog;
import com.alibaba.sdk.android.oss.common.utils.BinaryUtil;
import com.alibaba.sdk.android.oss.common.utils.CRC64;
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
import com.alibaba.sdk.android.oss.model.UploadPartRequest;
import com.alibaba.sdk.android.oss.model.UploadPartResult;
import com.alibaba.sdk.android.oss.network.ExecutionContext;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.zip.CheckedInputStream;

/* JADX INFO: loaded from: classes.dex */
public class SequenceUploadTask extends BaseMultipartUploadTask<ResumableUploadRequest, ResumableUploadResult> {
    private List<Integer> mAlreadyUploadIndex;
    private File mCRC64RecordFile;
    private long mFirstPartSize;
    private File mRecordFile;
    private OSSSharedPreferences mSp;

    public SequenceUploadTask(ResumableUploadRequest r1, OSSCompletedCallback<ResumableUploadRequest, ResumableUploadResult> r2, ExecutionContext r3, InternalRequestOperation r4) {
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
        int r3 = 0;
        int r4 = r2[0];
        int r5 = r2[1];
        if (this.mPartETags.size() <= 0) goto L21;
        if (this.mAlreadyUploadIndex.size() <= 0) goto L21;
        long r6 = this.mUploadedLength;
        if (r6 > this.mFileLength) goto L20;
        if (this.mFirstPartSize != r4) goto L18;
        if (TextUtils.isEmpty(this.mSp.getStringValue(this.mUploadId)) == true) goto L13;
        r6 = Long.valueOf(this.mSp.getStringValue(this.mUploadId)).longValue();
    L13:
        long r9 = r6;
        OSSProgressCallback<Request> r7 = this.mProgressCallback;
        if (r7 == 0) goto L16;
        r7.onProgress(this.mRequest, r9, this.mFileLength);
    L16:
        this.mSp.removeKey(this.mUploadId);
        goto L21
    L18:
        throw new ClientException("The part size setting is inconsistent with before");
    L20:
        throw new ClientException("The uploading file is inconsistent with before");
    L21:
        if (r3 >= r5) goto L34;
        if (this.mAlreadyUploadIndex.size() == 0) goto L28;
        if (this.mAlreadyUploadIndex.contains(Integer.valueOf(r3 + 1)) == false) goto L28;
    L33:
        r3 = r3 + 1;
    L28:
        if (r3 != (r5 - 1)) goto L30;
        r4 = (int) (this.mFileLength - r0);
    L30:
        OSSLog.logDebug("upload part readByte : " + r4);
        r0 = r0 + ((long) r4);
        uploadPart(r3, r4, r5);
        if (this.mUploadException == null) goto L33;
    L34:
        checkException();
        CompleteMultipartUploadResult r1 = completeMultipartUploadResult();
        ResumableUploadResult r8 = null;
        if (r1 == null) goto L37;
        r8 = new ResumableUploadResult(r1);
    L37:
        File r10 = this.mRecordFile;
        if (r10 == null) goto L40;
        r10.delete();
    L40:
        File r11 = this.mCRC64RecordFile;
        if (r11 == null) goto L43;
        r11.delete();
    L43:
        return r8;
    }

    @Override // com.alibaba.sdk.android.oss.internal.BaseMultipartUploadTask
    protected void initMultipartUploadId() throws IOException, ClientException, ServiceException {
        if (OSSUtils.isEmptyString(((ResumableUploadRequest) this.mRequest).getRecordDirectory()) == true) goto L69;
        String r0 = BinaryUtil.calculateMd5Str(this.mUploadFilePath);
        StringBuilder r2 = new StringBuilder();
        r2.append(r0);
        r2.append(((ResumableUploadRequest) this.mRequest).getBucketName());
        r2.append(((ResumableUploadRequest) this.mRequest).getObjectKey());
        r2.append(String.valueOf(((ResumableUploadRequest) this.mRequest).getPartSize()));
        if (this.mCheckCRC64 == false) goto L7;
        String r1 = "-crc64";
    L8:
        r2.append(r1);
        r2.append("-sequence");
        String r3 = BinaryUtil.calculateMd5Str(r2.toString().getBytes());
        StringBuilder r4 = new StringBuilder();
        r4.append(((ResumableUploadRequest) this.mRequest).getRecordDirectory());
        String r5 = File.separator;
        r4.append(r5);
        r4.append(r3);
        File r6 = new File(r4.toString());
        this.mRecordFile = r6;
        if (r6.exists() == false) goto L12;
        BufferedReader r7 = new BufferedReader(new FileReader(this.mRecordFile));
        this.mUploadId = r7.readLine();
        r7.close();
        OSSLog.logDebug("sequence [initUploadId] - Found record file, uploadid: " + this.mUploadId);
    L12:
        if (OSSUtils.isEmptyString(this.mUploadId) == true) goto L62;
        if (this.mCheckCRC64 == false) goto L31;
        File r8 = new File(((ResumableUploadRequest) this.mRequest).getRecordDirectory() + r5 + this.mUploadId);
        if (r8.exists() == false) goto L31;
        ObjectInputStream r9 = new ObjectInputStream(new FileInputStream(r8));
        Map r10 = (Map) r9.readObject();     // Catch: Throwable -> L23 ClassNotFoundException -> L25
        r8.delete();     // Catch: ClassNotFoundException -> L21 Throwable -> L23
    L28:
        r9.close();
        r8.delete();
    L32:
        int r11 = 0;
    L33:
        ListPartsRequest r12 = new ListPartsRequest(((ResumableUploadRequest) this.mRequest).getBucketName(), ((ResumableUploadRequest) this.mRequest).getObjectKey(), this.mUploadId);
        if (r11 <= 0) goto L36;
        r12.setPartNumberMarker(Integer.valueOf(r11));
    L36:
        OSSAsyncTask<ListPartsResult> r13 = this.mApiOperation.listParts(r12, null);
        ListPartsResult r14 = (ListPartsResult) r13.getResult();     // Catch: ClientException -> L51 ServiceException -> L53
        boolean r15 = r14.isTruncated();     // Catch: ClientException -> L51 ServiceException -> L53
        r11 = r14.getNextPartNumberMarker();     // Catch: ClientException -> L51 ServiceException -> L53
        List<PartSummary> r16 = r14.getParts();     // Catch: ClientException -> L51 ServiceException -> L53
        int r17 = 0;
    L39:
        if (r17 >= r16.size()) goto L57;
        PartSummary r18 = r16.get(r17);     // Catch: ClientException -> L51 ServiceException -> L53
        PartETag r19 = new PartETag(r18.getPartNumber(), r18.getETag());     // Catch: ClientException -> L51 ServiceException -> L53
        r19.setPartSize(r18.getSize());     // Catch: ClientException -> L51 ServiceException -> L53
        if (r10 != null) goto L43;
    L47:
        this.mPartETags.add(r19);     // Catch: ClientException -> L51 ServiceException -> L53
        this.mUploadedLength += r18.getSize();     // Catch: ClientException -> L51 ServiceException -> L53
        this.mAlreadyUploadIndex.add(Integer.valueOf(r18.getPartNumber()));     // Catch: ClientException -> L51 ServiceException -> L53
        if (r17 != 0) goto L50;
        this.mFirstPartSize = r18.getSize();     // Catch: ClientException -> L51 ServiceException -> L53
    L50:
        r17 = r17 + 1;
        goto L39
    L43:
        if (r10.size() <= 0) goto L47;
        if (r10.containsKey(Integer.valueOf(r19.getPartNumber())) == false) goto L47;
        r19.setCRC64(((Long) r10.get(Integer.valueOf(r19.getPartNumber()))).longValue());     // Catch: ClientException -> L51 ServiceException -> L53
    L57:
        r13.waitUntilFinished();
        if (r15 == true) goto L33;
    L51:
        e = move-exception;
        throw e;
    L53:
        e = move-exception;
        if (e.getStatusCode() != 404) goto L60;
        this.mUploadId = null;
        r15 = false;
        goto L57
    L60:
        throw e;
    L21:
        e = e;
    L27:
        OSSLog.logThrowable2Local(e);     // Catch: Throwable -> L23
    L25:
        e = e;
        r10 = null;
    L23:
        th = move-exception;
        r9.close();
        r8.delete();
        throw th;
    L31:
        r10 = null;
    L62:
        if (this.mRecordFile.exists() == true) goto L69;
        if (this.mRecordFile.createNewFile() == true) goto L69;
        throw new ClientException("Can't create file at path: " + this.mRecordFile.getAbsolutePath() + "\nPlease make sure the directory exist!");
    L7:
        r1 = "";
    L69:
        if (OSSUtils.isEmptyString(this.mUploadId) == false) goto L73;
        InitiateMultipartUploadRequest r20 = new InitiateMultipartUploadRequest(((ResumableUploadRequest) this.mRequest).getBucketName(), ((ResumableUploadRequest) this.mRequest).getObjectKey(), ((ResumableUploadRequest) this.mRequest).getMetadata());
        r20.isSequential = true;
        this.mUploadId = ((InitiateMultipartUploadResult) this.mApiOperation.initMultipartUpload(r20, null).getResult()).getUploadId();
        if (this.mRecordFile == null) goto L73;
        BufferedWriter r21 = new BufferedWriter(new FileWriter(this.mRecordFile));
        r21.write(this.mUploadId);
        r21.close();
    L73:
        ((ResumableUploadRequest) this.mRequest).setUploadId(this.mUploadId);
    }

    @Override // com.alibaba.sdk.android.oss.internal.BaseMultipartUploadTask
    protected void processException(Exception r3) {
        if (this.mUploadException != null) goto L5;
    L6:
        this.mUploadException = r3;
    L7:
        OSSLog.logThrowable2Local(r3);
        if (this.mContext.getCancellationHandler().isCancelled() == true) goto L10;
        return;
    L10:
        if (this.mIsCancel == true) goto L14;
        this.mIsCancel = true;
        return;
    L14:
        return;
    L5:
        if (r3.getMessage().equals(this.mUploadException.getMessage()) == true) goto L7;
        goto L6
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.alibaba.sdk.android.oss.internal.BaseMultipartUploadTask
    public void uploadPart(int r9, int r10, int r11) {
        RandomAccessFile r0 = 0;
        UploadPartRequest r1 = null;
        r1 = null;
        r0 = 0;
    L32:
        e = move-exception;
        OSSLog.logThrowable2Local(e);
        return;
    L25:
        th = th;
    L48:
        if (r0 != 0) goto L62;
    L53:
        throw th;
    L62:
        r0.close();     // Catch: IOException -> L51
    L51:
        e = move-exception;
        OSSLog.logThrowable2Local(e);
    L34:
        e = e;
        RandomAccessFile r12 = null;
    L37:
        if (e.getStatusCode() == 409) goto L39;
        processException(e);     // Catch: Throwable -> L46
    L43:
        if (r12 == null) goto L67;
        r12.close();     // Catch: IOException -> L32
    L54:
        return;
    L67:
        return;
    L39:
        PartETag r2 = new PartETag(r1.getPartNumber(), e.getPartEtag());     // Catch: Throwable -> L46
        r2.setPartSize(r1.getPartContent().length);     // Catch: Throwable -> L46
        if (this.mCheckCRC64 == false) goto L42;
        r2.setCRC64(new CheckedInputStream(new ByteArrayInputStream(r1.getPartContent()), new CRC64()).getChecksum().getValue());     // Catch: Throwable -> L46
    L42:
        this.mPartETags.add(r2);     // Catch: Throwable -> L46
        this.mUploadedLength += (long) r10;     // Catch: Throwable -> L46
    L27:
        e = e;
    L28:
        processException(e);     // Catch: Throwable -> L25
        if (r0 == 0) goto L65;
        r0.close();     // Catch: IOException -> L32
        goto L54
    L65:
        return;
    L4:
        if (this.mContext.getCancellationHandler().isCancelled() == false) goto L6;
        return;
    L6:
        this.mRunPartTaskCount++;     // Catch: Throwable -> L25 Exception -> L27 ServiceException -> L34
        preUploadPart(r9, r10, r11);     // Catch: Throwable -> L25 Exception -> L27 ServiceException -> L34
        r12 = new RandomAccessFile(this.mUploadFile, "r");     // Catch: Throwable -> L25 Exception -> L27 ServiceException -> L34
        UploadPartRequest r3 = new UploadPartRequest(((ResumableUploadRequest) this.mRequest).getBucketName(), ((ResumableUploadRequest) this.mRequest).getObjectKey(), this.mUploadId, r9 + 1);     // Catch: Exception -> L21 ServiceException -> L23 Throwable -> L46
        byte[] r13 = new byte[r10];     // Catch: ServiceException -> L19 Exception -> L21 Throwable -> L46
        r12.seek(r9 * ((ResumableUploadRequest) this.mRequest).getPartSize());     // Catch: ServiceException -> L19 Exception -> L21 Throwable -> L46
        r12.readFully(r13, 0, r10);     // Catch: ServiceException -> L19 Exception -> L21 Throwable -> L46
        r3.setPartContent(r13);     // Catch: ServiceException -> L19 Exception -> L21 Throwable -> L46
        r3.setMd5Digest(BinaryUtil.calculateBase64Md5(r13));     // Catch: ServiceException -> L19 Exception -> L21 Throwable -> L46
        r3.setCRC64(((ResumableUploadRequest) this.mRequest).getCRC64());     // Catch: ServiceException -> L19 Exception -> L21 Throwable -> L46
        UploadPartResult r14 = this.mApiOperation.syncUploadPart(r3);     // Catch: ServiceException -> L19 Exception -> L21 Throwable -> L46
        PartETag r4 = new PartETag(r3.getPartNumber(), r14.getETag());     // Catch: ServiceException -> L19 Exception -> L21 Throwable -> L46
        long r5 = r10;
        r4.setPartSize(r5);     // Catch: ServiceException -> L19 Exception -> L21 Throwable -> L46
        if (this.mCheckCRC64 == false) goto L12;
        r4.setCRC64(r14.getClientCRC().longValue());     // Catch: ServiceException -> L19 Exception -> L21 Throwable -> L46
    L12:
        this.mPartETags.add(r4);     // Catch: ServiceException -> L19 Exception -> L21 Throwable -> L46
        this.mUploadedLength += r5;     // Catch: ServiceException -> L19 Exception -> L21 Throwable -> L46
        uploadPartFinish(r4);     // Catch: ServiceException -> L19 Exception -> L21 Throwable -> L46
        if (this.mContext.getCancellationHandler().isCancelled() == true) goto L17;
        onProgressCallback(this.mRequest, this.mUploadedLength, this.mFileLength);     // Catch: ServiceException -> L19 Exception -> L21 Throwable -> L46
        r12.close();     // Catch: IOException -> L32
        goto L54
    L17:
        TaskCancelException r15 = new TaskCancelException("sequence upload task cancel");     // Catch: ServiceException -> L19 Exception -> L21 Throwable -> L46
        throw new ClientException(r15.getMessage(), r15, Boolean.TRUE);     // Catch: ServiceException -> L19 Exception -> L21 Throwable -> L46
    L19:
        e = e;
        r1 = r3;
    L23:
        e = e;
    L21:
        e = e;
        r0 = r12;
        goto L28
    L46:
        th = th;
        r0 = r11;
        goto L48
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
