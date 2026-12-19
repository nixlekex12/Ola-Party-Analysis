package com.alibaba.sdk.android.oss;

import android.content.Context;
import com.alibaba.sdk.android.oss.callback.OSSCompletedCallback;
import com.alibaba.sdk.android.oss.common.OSSLogToFileUtils;
import com.alibaba.sdk.android.oss.common.auth.OSSCredentialProvider;
import com.alibaba.sdk.android.oss.common.utils.OSSUtils;
import com.alibaba.sdk.android.oss.internal.ExtensionRequestOperation;
import com.alibaba.sdk.android.oss.internal.InternalRequestOperation;
import com.alibaba.sdk.android.oss.internal.OSSAsyncTask;
import com.alibaba.sdk.android.oss.internal.ObjectURLPresigner;
import com.alibaba.sdk.android.oss.model.AbortMultipartUploadRequest;
import com.alibaba.sdk.android.oss.model.AbortMultipartUploadResult;
import com.alibaba.sdk.android.oss.model.AppendObjectRequest;
import com.alibaba.sdk.android.oss.model.AppendObjectResult;
import com.alibaba.sdk.android.oss.model.CompleteMultipartUploadRequest;
import com.alibaba.sdk.android.oss.model.CompleteMultipartUploadResult;
import com.alibaba.sdk.android.oss.model.CopyObjectRequest;
import com.alibaba.sdk.android.oss.model.CopyObjectResult;
import com.alibaba.sdk.android.oss.model.CreateBucketRequest;
import com.alibaba.sdk.android.oss.model.CreateBucketResult;
import com.alibaba.sdk.android.oss.model.DeleteBucketLifecycleRequest;
import com.alibaba.sdk.android.oss.model.DeleteBucketLifecycleResult;
import com.alibaba.sdk.android.oss.model.DeleteBucketLoggingRequest;
import com.alibaba.sdk.android.oss.model.DeleteBucketLoggingResult;
import com.alibaba.sdk.android.oss.model.DeleteBucketRequest;
import com.alibaba.sdk.android.oss.model.DeleteBucketResult;
import com.alibaba.sdk.android.oss.model.DeleteMultipleObjectRequest;
import com.alibaba.sdk.android.oss.model.DeleteMultipleObjectResult;
import com.alibaba.sdk.android.oss.model.DeleteObjectRequest;
import com.alibaba.sdk.android.oss.model.DeleteObjectResult;
import com.alibaba.sdk.android.oss.model.GeneratePresignedUrlRequest;
import com.alibaba.sdk.android.oss.model.GetBucketACLRequest;
import com.alibaba.sdk.android.oss.model.GetBucketACLResult;
import com.alibaba.sdk.android.oss.model.GetBucketInfoRequest;
import com.alibaba.sdk.android.oss.model.GetBucketInfoResult;
import com.alibaba.sdk.android.oss.model.GetBucketLifecycleRequest;
import com.alibaba.sdk.android.oss.model.GetBucketLifecycleResult;
import com.alibaba.sdk.android.oss.model.GetBucketLoggingRequest;
import com.alibaba.sdk.android.oss.model.GetBucketLoggingResult;
import com.alibaba.sdk.android.oss.model.GetBucketRefererRequest;
import com.alibaba.sdk.android.oss.model.GetBucketRefererResult;
import com.alibaba.sdk.android.oss.model.GetObjectACLRequest;
import com.alibaba.sdk.android.oss.model.GetObjectACLResult;
import com.alibaba.sdk.android.oss.model.GetObjectRequest;
import com.alibaba.sdk.android.oss.model.GetObjectResult;
import com.alibaba.sdk.android.oss.model.GetSymlinkRequest;
import com.alibaba.sdk.android.oss.model.GetSymlinkResult;
import com.alibaba.sdk.android.oss.model.HeadObjectRequest;
import com.alibaba.sdk.android.oss.model.HeadObjectResult;
import com.alibaba.sdk.android.oss.model.ImagePersistRequest;
import com.alibaba.sdk.android.oss.model.ImagePersistResult;
import com.alibaba.sdk.android.oss.model.InitiateMultipartUploadRequest;
import com.alibaba.sdk.android.oss.model.InitiateMultipartUploadResult;
import com.alibaba.sdk.android.oss.model.ListBucketsRequest;
import com.alibaba.sdk.android.oss.model.ListBucketsResult;
import com.alibaba.sdk.android.oss.model.ListMultipartUploadsRequest;
import com.alibaba.sdk.android.oss.model.ListMultipartUploadsResult;
import com.alibaba.sdk.android.oss.model.ListObjectsRequest;
import com.alibaba.sdk.android.oss.model.ListObjectsResult;
import com.alibaba.sdk.android.oss.model.ListPartsRequest;
import com.alibaba.sdk.android.oss.model.ListPartsResult;
import com.alibaba.sdk.android.oss.model.MultipartUploadRequest;
import com.alibaba.sdk.android.oss.model.PutBucketLifecycleRequest;
import com.alibaba.sdk.android.oss.model.PutBucketLifecycleResult;
import com.alibaba.sdk.android.oss.model.PutBucketLoggingRequest;
import com.alibaba.sdk.android.oss.model.PutBucketLoggingResult;
import com.alibaba.sdk.android.oss.model.PutBucketRefererRequest;
import com.alibaba.sdk.android.oss.model.PutBucketRefererResult;
import com.alibaba.sdk.android.oss.model.PutObjectRequest;
import com.alibaba.sdk.android.oss.model.PutObjectResult;
import com.alibaba.sdk.android.oss.model.PutSymlinkRequest;
import com.alibaba.sdk.android.oss.model.PutSymlinkResult;
import com.alibaba.sdk.android.oss.model.RestoreObjectRequest;
import com.alibaba.sdk.android.oss.model.RestoreObjectResult;
import com.alibaba.sdk.android.oss.model.ResumableUploadRequest;
import com.alibaba.sdk.android.oss.model.ResumableUploadResult;
import com.alibaba.sdk.android.oss.model.TriggerCallbackRequest;
import com.alibaba.sdk.android.oss.model.TriggerCallbackResult;
import com.alibaba.sdk.android.oss.model.UploadPartRequest;
import com.alibaba.sdk.android.oss.model.UploadPartResult;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;

/* JADX INFO: loaded from: classes.dex */
class OSSImpl implements OSS {
    private ClientConfiguration conf;
    private OSSCredentialProvider credentialProvider;
    private URI endpointURI;
    private ExtensionRequestOperation extensionRequestOperation;
    private InternalRequestOperation internalRequestOperation;

    public OSSImpl(Context r2, OSSCredentialProvider r3, ClientConfiguration r4) {
        this.credentialProvider = r3;
        if (r4 != null) goto L5;
        r4 = ClientConfiguration.getDefaultConf();
    L5:
        this.conf = r4;
        this.internalRequestOperation = new InternalRequestOperation(r2.getApplicationContext(), r3, this.conf);
        this.extensionRequestOperation = new ExtensionRequestOperation(this.internalRequestOperation);
    }

    public OSSImpl(Context r3, String r4, OSSCredentialProvider r5, ClientConfiguration r6) {
        OSSLogToFileUtils.init(r3.getApplicationContext(), r6);
        String r7 = r4.trim();     // Catch: URISyntaxException -> L27
        if (r7.startsWith("http") == true) goto L6;
        r7 = "http://" + r7;     // Catch: URISyntaxException -> L27
    L6:
        URI r0 = new URI(r7);     // Catch: URISyntaxException -> L27
        this.endpointURI = r0;     // Catch: URISyntaxException -> L27
        if (r5 == null) goto L26;
        Boolean r8 = Boolean.FALSE;
        r8 = Boolean.valueOf(OSSUtils.isValidateIP(r0.getHost()));     // Catch: Exception -> L11
    L14:
        if (this.endpointURI.getScheme().equals("https") == true) goto L16;
    L20:
        this.credentialProvider = r5;
        if (r6 != null) goto L23;
        r6 = ClientConfiguration.getDefaultConf();
    L23:
        this.conf = r6;
        this.internalRequestOperation = new InternalRequestOperation(r3.getApplicationContext(), this.endpointURI, r5, this.conf);
        this.extensionRequestOperation = new ExtensionRequestOperation(this.internalRequestOperation);
        return;
    L16:
        if (r8.booleanValue() == false) goto L20;
        throw new IllegalArgumentException("endpoint should not be format with https://ip.");
    L11:
        e = move-exception;
        e.printStackTrace();
        goto L14
    L26:
        throw new IllegalArgumentException("CredentialProvider can't be null.");
    L28:
        throw new IllegalArgumentException("Endpoint must be a string like 'http://oss-cn-****.aliyuncs.com',or your cname like 'http://image.cnamedomain.com'!");
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public AbortMultipartUploadResult abortMultipartUpload(AbortMultipartUploadRequest r3) throws ClientException, ServiceException {
        return (AbortMultipartUploadResult) this.internalRequestOperation.abortMultipartUpload(r3, null).getResult();
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public void abortResumableUpload(ResumableUploadRequest r2) throws IOException {
        this.extensionRequestOperation.abortResumableUpload(r2);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public AppendObjectResult appendObject(AppendObjectRequest r2) throws ClientException, ServiceException {
        return this.internalRequestOperation.syncAppendObject(r2);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask<AbortMultipartUploadResult> asyncAbortMultipartUpload(AbortMultipartUploadRequest r2, OSSCompletedCallback<AbortMultipartUploadRequest, AbortMultipartUploadResult> r3) {
        return this.internalRequestOperation.abortMultipartUpload(r2, r3);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask<AppendObjectResult> asyncAppendObject(AppendObjectRequest r2, OSSCompletedCallback<AppendObjectRequest, AppendObjectResult> r3) {
        return this.internalRequestOperation.appendObject(r2, r3);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask<CompleteMultipartUploadResult> asyncCompleteMultipartUpload(CompleteMultipartUploadRequest r2, OSSCompletedCallback<CompleteMultipartUploadRequest, CompleteMultipartUploadResult> r3) {
        return this.internalRequestOperation.completeMultipartUpload(r2, r3);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask<CopyObjectResult> asyncCopyObject(CopyObjectRequest r2, OSSCompletedCallback<CopyObjectRequest, CopyObjectResult> r3) {
        return this.internalRequestOperation.copyObject(r2, r3);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask<CreateBucketResult> asyncCreateBucket(CreateBucketRequest r2, OSSCompletedCallback<CreateBucketRequest, CreateBucketResult> r3) {
        return this.internalRequestOperation.createBucket(r2, r3);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask<DeleteBucketResult> asyncDeleteBucket(DeleteBucketRequest r2, OSSCompletedCallback<DeleteBucketRequest, DeleteBucketResult> r3) {
        return this.internalRequestOperation.deleteBucket(r2, r3);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask<DeleteBucketLifecycleResult> asyncDeleteBucketLifecycle(DeleteBucketLifecycleRequest r2, OSSCompletedCallback<DeleteBucketLifecycleRequest, DeleteBucketLifecycleResult> r3) {
        return this.internalRequestOperation.deleteBucketLifecycle(r2, r3);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask<DeleteBucketLoggingResult> asyncDeleteBucketLogging(DeleteBucketLoggingRequest r2, OSSCompletedCallback<DeleteBucketLoggingRequest, DeleteBucketLoggingResult> r3) {
        return this.internalRequestOperation.deleteBucketLogging(r2, r3);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask<DeleteMultipleObjectResult> asyncDeleteMultipleObject(DeleteMultipleObjectRequest r2, OSSCompletedCallback<DeleteMultipleObjectRequest, DeleteMultipleObjectResult> r3) {
        return this.internalRequestOperation.deleteMultipleObject(r2, r3);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask<DeleteObjectResult> asyncDeleteObject(DeleteObjectRequest r2, OSSCompletedCallback<DeleteObjectRequest, DeleteObjectResult> r3) {
        return this.internalRequestOperation.deleteObject(r2, r3);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask<GetBucketACLResult> asyncGetBucketACL(GetBucketACLRequest r2, OSSCompletedCallback<GetBucketACLRequest, GetBucketACLResult> r3) {
        return this.internalRequestOperation.getBucketACL(r2, r3);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask<GetBucketInfoResult> asyncGetBucketInfo(GetBucketInfoRequest r2, OSSCompletedCallback<GetBucketInfoRequest, GetBucketInfoResult> r3) {
        return this.internalRequestOperation.getBucketInfo(r2, r3);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask<GetBucketLifecycleResult> asyncGetBucketLifecycle(GetBucketLifecycleRequest r2, OSSCompletedCallback<GetBucketLifecycleRequest, GetBucketLifecycleResult> r3) {
        return this.internalRequestOperation.getBucketLifecycle(r2, r3);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask<GetBucketLoggingResult> asyncGetBucketLogging(GetBucketLoggingRequest r2, OSSCompletedCallback<GetBucketLoggingRequest, GetBucketLoggingResult> r3) {
        return this.internalRequestOperation.getBucketLogging(r2, r3);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask<GetBucketRefererResult> asyncGetBucketReferer(GetBucketRefererRequest r2, OSSCompletedCallback<GetBucketRefererRequest, GetBucketRefererResult> r3) {
        return this.internalRequestOperation.getBucketReferer(r2, r3);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask<GetObjectResult> asyncGetObject(GetObjectRequest r2, OSSCompletedCallback<GetObjectRequest, GetObjectResult> r3) {
        return this.internalRequestOperation.getObject(r2, r3);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask<GetObjectACLResult> asyncGetObjectACL(GetObjectACLRequest r2, OSSCompletedCallback<GetObjectACLRequest, GetObjectACLResult> r3) {
        return this.internalRequestOperation.getObjectACL(r2, r3);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask<GetSymlinkResult> asyncGetSymlink(GetSymlinkRequest r2, OSSCompletedCallback<GetSymlinkRequest, GetSymlinkResult> r3) {
        return this.internalRequestOperation.getSymlink(r2, r3);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask<HeadObjectResult> asyncHeadObject(HeadObjectRequest r2, OSSCompletedCallback<HeadObjectRequest, HeadObjectResult> r3) {
        return this.internalRequestOperation.headObject(r2, r3);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask<ImagePersistResult> asyncImagePersist(ImagePersistRequest r2, OSSCompletedCallback<ImagePersistRequest, ImagePersistResult> r3) {
        return this.internalRequestOperation.imageActionPersist(r2, r3);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask<InitiateMultipartUploadResult> asyncInitMultipartUpload(InitiateMultipartUploadRequest r2, OSSCompletedCallback<InitiateMultipartUploadRequest, InitiateMultipartUploadResult> r3) {
        return this.internalRequestOperation.initMultipartUpload(r2, r3);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask<ListBucketsResult> asyncListBuckets(ListBucketsRequest r2, OSSCompletedCallback<ListBucketsRequest, ListBucketsResult> r3) {
        return this.internalRequestOperation.listBuckets(r2, r3);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask<ListMultipartUploadsResult> asyncListMultipartUploads(ListMultipartUploadsRequest r2, OSSCompletedCallback<ListMultipartUploadsRequest, ListMultipartUploadsResult> r3) {
        return this.internalRequestOperation.listMultipartUploads(r2, r3);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask<ListObjectsResult> asyncListObjects(ListObjectsRequest r2, OSSCompletedCallback<ListObjectsRequest, ListObjectsResult> r3) {
        return this.internalRequestOperation.listObjects(r2, r3);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask<ListPartsResult> asyncListParts(ListPartsRequest r2, OSSCompletedCallback<ListPartsRequest, ListPartsResult> r3) {
        return this.internalRequestOperation.listParts(r2, r3);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask<CompleteMultipartUploadResult> asyncMultipartUpload(MultipartUploadRequest r2, OSSCompletedCallback<MultipartUploadRequest, CompleteMultipartUploadResult> r3) {
        return this.extensionRequestOperation.multipartUpload(r2, r3);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask<PutBucketLifecycleResult> asyncPutBucketLifecycle(PutBucketLifecycleRequest r2, OSSCompletedCallback<PutBucketLifecycleRequest, PutBucketLifecycleResult> r3) {
        return this.internalRequestOperation.putBucketLifecycle(r2, r3);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask<PutBucketLoggingResult> asyncPutBucketLogging(PutBucketLoggingRequest r2, OSSCompletedCallback<PutBucketLoggingRequest, PutBucketLoggingResult> r3) {
        return this.internalRequestOperation.putBucketLogging(r2, r3);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask<PutBucketRefererResult> asyncPutBucketReferer(PutBucketRefererRequest r2, OSSCompletedCallback<PutBucketRefererRequest, PutBucketRefererResult> r3) {
        return this.internalRequestOperation.putBucketReferer(r2, r3);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask<PutObjectResult> asyncPutObject(PutObjectRequest r2, OSSCompletedCallback<PutObjectRequest, PutObjectResult> r3) {
        return this.internalRequestOperation.putObject(r2, r3);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask<PutSymlinkResult> asyncPutSymlink(PutSymlinkRequest r2, OSSCompletedCallback<PutSymlinkRequest, PutSymlinkResult> r3) {
        return this.internalRequestOperation.putSymlink(r2, r3);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask<RestoreObjectResult> asyncRestoreObject(RestoreObjectRequest r2, OSSCompletedCallback<RestoreObjectRequest, RestoreObjectResult> r3) {
        return this.internalRequestOperation.restoreObject(r2, r3);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask<ResumableUploadResult> asyncResumableUpload(ResumableUploadRequest r2, OSSCompletedCallback<ResumableUploadRequest, ResumableUploadResult> r3) {
        return this.extensionRequestOperation.resumableUpload(r2, r3);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask<ResumableUploadResult> asyncSequenceUpload(ResumableUploadRequest r2, OSSCompletedCallback<ResumableUploadRequest, ResumableUploadResult> r3) {
        return this.extensionRequestOperation.sequenceUpload(r2, r3);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask<TriggerCallbackResult> asyncTriggerCallback(TriggerCallbackRequest r2, OSSCompletedCallback<TriggerCallbackRequest, TriggerCallbackResult> r3) {
        return this.internalRequestOperation.triggerCallback(r2, r3);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask<UploadPartResult> asyncUploadPart(UploadPartRequest r2, OSSCompletedCallback<UploadPartRequest, UploadPartResult> r3) {
        return this.internalRequestOperation.uploadPart(r2, r3);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public CompleteMultipartUploadResult completeMultipartUpload(CompleteMultipartUploadRequest r2) throws ClientException, ServiceException {
        return this.internalRequestOperation.syncCompleteMultipartUpload(r2);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public CopyObjectResult copyObject(CopyObjectRequest r3) throws ClientException, ServiceException {
        return (CopyObjectResult) this.internalRequestOperation.copyObject(r3, null).getResult();
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public CreateBucketResult createBucket(CreateBucketRequest r3) throws ClientException, ServiceException {
        return (CreateBucketResult) this.internalRequestOperation.createBucket(r3, null).getResult();
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public DeleteBucketResult deleteBucket(DeleteBucketRequest r3) throws ClientException, ServiceException {
        return (DeleteBucketResult) this.internalRequestOperation.deleteBucket(r3, null).getResult();
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public DeleteBucketLifecycleResult deleteBucketLifecycle(DeleteBucketLifecycleRequest r3) throws ClientException, ServiceException {
        return (DeleteBucketLifecycleResult) this.internalRequestOperation.deleteBucketLifecycle(r3, null).getResult();
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public DeleteBucketLoggingResult deleteBucketLogging(DeleteBucketLoggingRequest r3) throws ClientException, ServiceException {
        return (DeleteBucketLoggingResult) this.internalRequestOperation.deleteBucketLogging(r3, null).getResult();
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public DeleteMultipleObjectResult deleteMultipleObject(DeleteMultipleObjectRequest r3) throws ClientException, ServiceException {
        return (DeleteMultipleObjectResult) this.internalRequestOperation.deleteMultipleObject(r3, null).getResult();
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public DeleteObjectResult deleteObject(DeleteObjectRequest r3) throws ClientException, ServiceException {
        return (DeleteObjectResult) this.internalRequestOperation.deleteObject(r3, null).getResult();
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public boolean doesObjectExist(String r2, String r3) throws ClientException, ServiceException {
        return this.extensionRequestOperation.doesObjectExist(r2, r3);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public GetBucketACLResult getBucketACL(GetBucketACLRequest r3) throws ClientException, ServiceException {
        return (GetBucketACLResult) this.internalRequestOperation.getBucketACL(r3, null).getResult();
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public GetBucketInfoResult getBucketInfo(GetBucketInfoRequest r3) throws ClientException, ServiceException {
        return (GetBucketInfoResult) this.internalRequestOperation.getBucketInfo(r3, null).getResult();
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public GetBucketLifecycleResult getBucketLifecycle(GetBucketLifecycleRequest r3) throws ClientException, ServiceException {
        return (GetBucketLifecycleResult) this.internalRequestOperation.getBucketLifecycle(r3, null).getResult();
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public GetBucketLoggingResult getBucketLogging(GetBucketLoggingRequest r3) throws ClientException, ServiceException {
        return (GetBucketLoggingResult) this.internalRequestOperation.getBucketLogging(r3, null).getResult();
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public GetBucketRefererResult getBucketReferer(GetBucketRefererRequest r3) throws ClientException, ServiceException {
        return (GetBucketRefererResult) this.internalRequestOperation.getBucketReferer(r3, null).getResult();
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public GetObjectResult getObject(GetObjectRequest r3) throws ClientException, ServiceException {
        return (GetObjectResult) this.internalRequestOperation.getObject(r3, null).getResult();
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public GetObjectACLResult getObjectACL(GetObjectACLRequest r3) throws ClientException, ServiceException {
        return (GetObjectACLResult) this.internalRequestOperation.getObjectACL(r3, null).getResult();
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public GetSymlinkResult getSymlink(GetSymlinkRequest r2) throws ClientException, ServiceException {
        return this.internalRequestOperation.syncGetSymlink(r2);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public HeadObjectResult headObject(HeadObjectRequest r3) throws ClientException, ServiceException {
        return (HeadObjectResult) this.internalRequestOperation.headObject(r3, null).getResult();
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public ImagePersistResult imagePersist(ImagePersistRequest r3) throws ClientException, ServiceException {
        return (ImagePersistResult) this.internalRequestOperation.imageActionPersist(r3, null).getResult();
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public InitiateMultipartUploadResult initMultipartUpload(InitiateMultipartUploadRequest r3) throws ClientException, ServiceException {
        return (InitiateMultipartUploadResult) this.internalRequestOperation.initMultipartUpload(r3, null).getResult();
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public ListBucketsResult listBuckets(ListBucketsRequest r3) throws ClientException, ServiceException {
        return (ListBucketsResult) this.internalRequestOperation.listBuckets(r3, null).getResult();
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public ListMultipartUploadsResult listMultipartUploads(ListMultipartUploadsRequest r3) throws ClientException, ServiceException {
        return (ListMultipartUploadsResult) this.internalRequestOperation.listMultipartUploads(r3, null).getResult();
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public ListObjectsResult listObjects(ListObjectsRequest r3) throws ClientException, ServiceException {
        return (ListObjectsResult) this.internalRequestOperation.listObjects(r3, null).getResult();
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public ListPartsResult listParts(ListPartsRequest r3) throws ClientException, ServiceException {
        return (ListPartsResult) this.internalRequestOperation.listParts(r3, null).getResult();
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public CompleteMultipartUploadResult multipartUpload(MultipartUploadRequest r3) throws ClientException, ServiceException {
        return (CompleteMultipartUploadResult) this.extensionRequestOperation.multipartUpload(r3, null).getResult();
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public String presignConstrainedObjectURL(GeneratePresignedUrlRequest r5) throws ClientException {
        return new ObjectURLPresigner(this.endpointURI, this.credentialProvider, this.conf).presignConstrainedURL(r5);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public String presignConstrainedObjectURL(String r5, String r6, long r7) throws ClientException {
        return new ObjectURLPresigner(this.endpointURI, this.credentialProvider, this.conf).presignConstrainedURL(r5, r6, r7);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public String presignPublicObjectURL(String r5, String r6) {
        return new ObjectURLPresigner(this.endpointURI, this.credentialProvider, this.conf).presignPublicURL(r5, r6);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public PutBucketLifecycleResult putBucketLifecycle(PutBucketLifecycleRequest r3) throws ClientException, ServiceException {
        return (PutBucketLifecycleResult) this.internalRequestOperation.putBucketLifecycle(r3, null).getResult();
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public PutBucketLoggingResult putBucketLogging(PutBucketLoggingRequest r3) throws ClientException, ServiceException {
        return (PutBucketLoggingResult) this.internalRequestOperation.putBucketLogging(r3, null).getResult();
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public PutBucketRefererResult putBucketReferer(PutBucketRefererRequest r3) throws ClientException, ServiceException {
        return (PutBucketRefererResult) this.internalRequestOperation.putBucketReferer(r3, null).getResult();
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public PutObjectResult putObject(PutObjectRequest r2) throws ClientException, ServiceException {
        return this.internalRequestOperation.syncPutObject(r2);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public PutSymlinkResult putSymlink(PutSymlinkRequest r2) throws ClientException, ServiceException {
        return this.internalRequestOperation.syncPutSymlink(r2);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public RestoreObjectResult restoreObject(RestoreObjectRequest r2) throws ClientException, ServiceException {
        return this.internalRequestOperation.syncRestoreObject(r2);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public ResumableUploadResult resumableUpload(ResumableUploadRequest r3) throws ClientException, ServiceException {
        return (ResumableUploadResult) this.extensionRequestOperation.resumableUpload(r3, null).getResult();
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public ResumableUploadResult sequenceUpload(ResumableUploadRequest r3) throws ClientException, ServiceException {
        return (ResumableUploadResult) this.extensionRequestOperation.sequenceUpload(r3, null).getResult();
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public TriggerCallbackResult triggerCallback(TriggerCallbackRequest r2) throws ClientException, ServiceException {
        return this.internalRequestOperation.asyncTriggerCallback(r2);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public void updateCredentialProvider(OSSCredentialProvider r2) {
        this.credentialProvider = r2;
        this.internalRequestOperation.setCredentialProvider(r2);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public UploadPartResult uploadPart(UploadPartRequest r2) throws ClientException, ServiceException {
        return this.internalRequestOperation.syncUploadPart(r2);
    }
}
