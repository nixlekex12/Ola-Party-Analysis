package com.alibaba.sdk.android.oss;

import android.content.Context;
import com.alibaba.sdk.android.oss.callback.OSSCompletedCallback;
import com.alibaba.sdk.android.oss.common.auth.OSSCredentialProvider;
import com.alibaba.sdk.android.oss.internal.OSSAsyncTask;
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

/* JADX INFO: loaded from: classes.dex */
public class OSSClient implements OSS {
    private OSS mOss;

    public OSSClient(Context r2, OSSCredentialProvider r3, ClientConfiguration r4) {
        this.mOss = new OSSImpl(r2, r3, r4);
    }

    public OSSClient(Context r2, String r3, OSSCredentialProvider r4) {
        this(r2, r3, r4, null);
    }

    public OSSClient(Context r2, String r3, OSSCredentialProvider r4, ClientConfiguration r5) {
        this.mOss = new OSSImpl(r2, r3, r4, r5);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public AbortMultipartUploadResult abortMultipartUpload(AbortMultipartUploadRequest r2) throws ClientException, ServiceException {
        return this.mOss.abortMultipartUpload(r2);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public void abortResumableUpload(ResumableUploadRequest r2) throws IOException {
        this.mOss.abortResumableUpload(r2);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public AppendObjectResult appendObject(AppendObjectRequest r2) throws ClientException, ServiceException {
        return this.mOss.appendObject(r2);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask<AbortMultipartUploadResult> asyncAbortMultipartUpload(AbortMultipartUploadRequest r2, OSSCompletedCallback<AbortMultipartUploadRequest, AbortMultipartUploadResult> r3) {
        return this.mOss.asyncAbortMultipartUpload(r2, r3);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask<AppendObjectResult> asyncAppendObject(AppendObjectRequest r2, OSSCompletedCallback<AppendObjectRequest, AppendObjectResult> r3) {
        return this.mOss.asyncAppendObject(r2, r3);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask<CompleteMultipartUploadResult> asyncCompleteMultipartUpload(CompleteMultipartUploadRequest r2, OSSCompletedCallback<CompleteMultipartUploadRequest, CompleteMultipartUploadResult> r3) {
        return this.mOss.asyncCompleteMultipartUpload(r2, r3);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask<CopyObjectResult> asyncCopyObject(CopyObjectRequest r2, OSSCompletedCallback<CopyObjectRequest, CopyObjectResult> r3) {
        return this.mOss.asyncCopyObject(r2, r3);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask<CreateBucketResult> asyncCreateBucket(CreateBucketRequest r2, OSSCompletedCallback<CreateBucketRequest, CreateBucketResult> r3) {
        return this.mOss.asyncCreateBucket(r2, r3);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask<DeleteBucketResult> asyncDeleteBucket(DeleteBucketRequest r2, OSSCompletedCallback<DeleteBucketRequest, DeleteBucketResult> r3) {
        return this.mOss.asyncDeleteBucket(r2, r3);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask<DeleteBucketLifecycleResult> asyncDeleteBucketLifecycle(DeleteBucketLifecycleRequest r2, OSSCompletedCallback<DeleteBucketLifecycleRequest, DeleteBucketLifecycleResult> r3) {
        return this.mOss.asyncDeleteBucketLifecycle(r2, r3);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask<DeleteBucketLoggingResult> asyncDeleteBucketLogging(DeleteBucketLoggingRequest r2, OSSCompletedCallback<DeleteBucketLoggingRequest, DeleteBucketLoggingResult> r3) {
        return this.mOss.asyncDeleteBucketLogging(r2, r3);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask<DeleteMultipleObjectResult> asyncDeleteMultipleObject(DeleteMultipleObjectRequest r2, OSSCompletedCallback<DeleteMultipleObjectRequest, DeleteMultipleObjectResult> r3) {
        return this.mOss.asyncDeleteMultipleObject(r2, r3);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask<DeleteObjectResult> asyncDeleteObject(DeleteObjectRequest r2, OSSCompletedCallback<DeleteObjectRequest, DeleteObjectResult> r3) {
        return this.mOss.asyncDeleteObject(r2, r3);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask<GetBucketACLResult> asyncGetBucketACL(GetBucketACLRequest r2, OSSCompletedCallback<GetBucketACLRequest, GetBucketACLResult> r3) {
        return this.mOss.asyncGetBucketACL(r2, r3);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask<GetBucketInfoResult> asyncGetBucketInfo(GetBucketInfoRequest r2, OSSCompletedCallback<GetBucketInfoRequest, GetBucketInfoResult> r3) {
        return this.mOss.asyncGetBucketInfo(r2, r3);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask<GetBucketLifecycleResult> asyncGetBucketLifecycle(GetBucketLifecycleRequest r2, OSSCompletedCallback<GetBucketLifecycleRequest, GetBucketLifecycleResult> r3) {
        return this.mOss.asyncGetBucketLifecycle(r2, r3);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask<GetBucketLoggingResult> asyncGetBucketLogging(GetBucketLoggingRequest r2, OSSCompletedCallback<GetBucketLoggingRequest, GetBucketLoggingResult> r3) {
        return this.mOss.asyncGetBucketLogging(r2, r3);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask<GetBucketRefererResult> asyncGetBucketReferer(GetBucketRefererRequest r2, OSSCompletedCallback<GetBucketRefererRequest, GetBucketRefererResult> r3) {
        return this.mOss.asyncGetBucketReferer(r2, r3);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask<GetObjectResult> asyncGetObject(GetObjectRequest r2, OSSCompletedCallback<GetObjectRequest, GetObjectResult> r3) {
        return this.mOss.asyncGetObject(r2, r3);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask<GetObjectACLResult> asyncGetObjectACL(GetObjectACLRequest r2, OSSCompletedCallback<GetObjectACLRequest, GetObjectACLResult> r3) {
        return this.mOss.asyncGetObjectACL(r2, r3);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask<GetSymlinkResult> asyncGetSymlink(GetSymlinkRequest r2, OSSCompletedCallback<GetSymlinkRequest, GetSymlinkResult> r3) {
        return this.mOss.asyncGetSymlink(r2, r3);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask<HeadObjectResult> asyncHeadObject(HeadObjectRequest r2, OSSCompletedCallback<HeadObjectRequest, HeadObjectResult> r3) {
        return this.mOss.asyncHeadObject(r2, r3);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask<ImagePersistResult> asyncImagePersist(ImagePersistRequest r2, OSSCompletedCallback<ImagePersistRequest, ImagePersistResult> r3) {
        return this.mOss.asyncImagePersist(r2, r3);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask<InitiateMultipartUploadResult> asyncInitMultipartUpload(InitiateMultipartUploadRequest r2, OSSCompletedCallback<InitiateMultipartUploadRequest, InitiateMultipartUploadResult> r3) {
        return this.mOss.asyncInitMultipartUpload(r2, r3);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask<ListBucketsResult> asyncListBuckets(ListBucketsRequest r2, OSSCompletedCallback<ListBucketsRequest, ListBucketsResult> r3) {
        return this.mOss.asyncListBuckets(r2, r3);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask<ListMultipartUploadsResult> asyncListMultipartUploads(ListMultipartUploadsRequest r2, OSSCompletedCallback<ListMultipartUploadsRequest, ListMultipartUploadsResult> r3) {
        return this.mOss.asyncListMultipartUploads(r2, r3);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask<ListObjectsResult> asyncListObjects(ListObjectsRequest r2, OSSCompletedCallback<ListObjectsRequest, ListObjectsResult> r3) {
        return this.mOss.asyncListObjects(r2, r3);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask<ListPartsResult> asyncListParts(ListPartsRequest r2, OSSCompletedCallback<ListPartsRequest, ListPartsResult> r3) {
        return this.mOss.asyncListParts(r2, r3);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask<CompleteMultipartUploadResult> asyncMultipartUpload(MultipartUploadRequest r2, OSSCompletedCallback<MultipartUploadRequest, CompleteMultipartUploadResult> r3) {
        return this.mOss.asyncMultipartUpload(r2, r3);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask<PutBucketLifecycleResult> asyncPutBucketLifecycle(PutBucketLifecycleRequest r2, OSSCompletedCallback<PutBucketLifecycleRequest, PutBucketLifecycleResult> r3) {
        return this.mOss.asyncPutBucketLifecycle(r2, r3);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask<PutBucketLoggingResult> asyncPutBucketLogging(PutBucketLoggingRequest r2, OSSCompletedCallback<PutBucketLoggingRequest, PutBucketLoggingResult> r3) {
        return this.mOss.asyncPutBucketLogging(r2, r3);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask<PutBucketRefererResult> asyncPutBucketReferer(PutBucketRefererRequest r2, OSSCompletedCallback<PutBucketRefererRequest, PutBucketRefererResult> r3) {
        return this.mOss.asyncPutBucketReferer(r2, r3);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask<PutObjectResult> asyncPutObject(PutObjectRequest r2, OSSCompletedCallback<PutObjectRequest, PutObjectResult> r3) {
        return this.mOss.asyncPutObject(r2, r3);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask<PutSymlinkResult> asyncPutSymlink(PutSymlinkRequest r2, OSSCompletedCallback<PutSymlinkRequest, PutSymlinkResult> r3) {
        return this.mOss.asyncPutSymlink(r2, r3);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask<RestoreObjectResult> asyncRestoreObject(RestoreObjectRequest r2, OSSCompletedCallback<RestoreObjectRequest, RestoreObjectResult> r3) {
        return this.mOss.asyncRestoreObject(r2, r3);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask<ResumableUploadResult> asyncResumableUpload(ResumableUploadRequest r2, OSSCompletedCallback<ResumableUploadRequest, ResumableUploadResult> r3) {
        return this.mOss.asyncResumableUpload(r2, r3);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask<ResumableUploadResult> asyncSequenceUpload(ResumableUploadRequest r2, OSSCompletedCallback<ResumableUploadRequest, ResumableUploadResult> r3) {
        return this.mOss.asyncSequenceUpload(r2, r3);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask<TriggerCallbackResult> asyncTriggerCallback(TriggerCallbackRequest r2, OSSCompletedCallback<TriggerCallbackRequest, TriggerCallbackResult> r3) {
        return this.mOss.asyncTriggerCallback(r2, r3);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask<UploadPartResult> asyncUploadPart(UploadPartRequest r2, OSSCompletedCallback<UploadPartRequest, UploadPartResult> r3) {
        return this.mOss.asyncUploadPart(r2, r3);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public CompleteMultipartUploadResult completeMultipartUpload(CompleteMultipartUploadRequest r2) throws ClientException, ServiceException {
        return this.mOss.completeMultipartUpload(r2);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public CopyObjectResult copyObject(CopyObjectRequest r2) throws ClientException, ServiceException {
        return this.mOss.copyObject(r2);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public CreateBucketResult createBucket(CreateBucketRequest r2) throws ClientException, ServiceException {
        return this.mOss.createBucket(r2);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public DeleteBucketResult deleteBucket(DeleteBucketRequest r2) throws ClientException, ServiceException {
        return this.mOss.deleteBucket(r2);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public DeleteBucketLifecycleResult deleteBucketLifecycle(DeleteBucketLifecycleRequest r2) throws ClientException, ServiceException {
        return this.mOss.deleteBucketLifecycle(r2);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public DeleteBucketLoggingResult deleteBucketLogging(DeleteBucketLoggingRequest r2) throws ClientException, ServiceException {
        return this.mOss.deleteBucketLogging(r2);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public DeleteMultipleObjectResult deleteMultipleObject(DeleteMultipleObjectRequest r2) throws ClientException, ServiceException {
        return this.mOss.deleteMultipleObject(r2);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public DeleteObjectResult deleteObject(DeleteObjectRequest r2) throws ClientException, ServiceException {
        return this.mOss.deleteObject(r2);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public boolean doesObjectExist(String r2, String r3) throws ClientException, ServiceException {
        return this.mOss.doesObjectExist(r2, r3);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public GetBucketACLResult getBucketACL(GetBucketACLRequest r2) throws ClientException, ServiceException {
        return this.mOss.getBucketACL(r2);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public GetBucketInfoResult getBucketInfo(GetBucketInfoRequest r2) throws ClientException, ServiceException {
        return this.mOss.getBucketInfo(r2);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public GetBucketLifecycleResult getBucketLifecycle(GetBucketLifecycleRequest r2) throws ClientException, ServiceException {
        return this.mOss.getBucketLifecycle(r2);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public GetBucketLoggingResult getBucketLogging(GetBucketLoggingRequest r2) throws ClientException, ServiceException {
        return this.mOss.getBucketLogging(r2);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public GetBucketRefererResult getBucketReferer(GetBucketRefererRequest r2) throws ClientException, ServiceException {
        return this.mOss.getBucketReferer(r2);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public GetObjectResult getObject(GetObjectRequest r2) throws ClientException, ServiceException {
        return this.mOss.getObject(r2);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public GetObjectACLResult getObjectACL(GetObjectACLRequest r2) throws ClientException, ServiceException {
        return this.mOss.getObjectACL(r2);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public GetSymlinkResult getSymlink(GetSymlinkRequest r2) throws ClientException, ServiceException {
        return this.mOss.getSymlink(r2);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public HeadObjectResult headObject(HeadObjectRequest r2) throws ClientException, ServiceException {
        return this.mOss.headObject(r2);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public ImagePersistResult imagePersist(ImagePersistRequest r2) throws ClientException, ServiceException {
        return this.mOss.imagePersist(r2);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public InitiateMultipartUploadResult initMultipartUpload(InitiateMultipartUploadRequest r2) throws ClientException, ServiceException {
        return this.mOss.initMultipartUpload(r2);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public ListBucketsResult listBuckets(ListBucketsRequest r2) throws ClientException, ServiceException {
        return this.mOss.listBuckets(r2);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public ListMultipartUploadsResult listMultipartUploads(ListMultipartUploadsRequest r2) throws ClientException, ServiceException {
        return this.mOss.listMultipartUploads(r2);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public ListObjectsResult listObjects(ListObjectsRequest r2) throws ClientException, ServiceException {
        return this.mOss.listObjects(r2);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public ListPartsResult listParts(ListPartsRequest r2) throws ClientException, ServiceException {
        return this.mOss.listParts(r2);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public CompleteMultipartUploadResult multipartUpload(MultipartUploadRequest r2) throws ClientException, ServiceException {
        return this.mOss.multipartUpload(r2);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public String presignConstrainedObjectURL(GeneratePresignedUrlRequest r2) throws ClientException {
        return this.mOss.presignConstrainedObjectURL(r2);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public String presignConstrainedObjectURL(String r2, String r3, long r4) throws ClientException {
        return this.mOss.presignConstrainedObjectURL(r2, r3, r4);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public String presignPublicObjectURL(String r2, String r3) {
        return this.mOss.presignPublicObjectURL(r2, r3);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public PutBucketLifecycleResult putBucketLifecycle(PutBucketLifecycleRequest r2) throws ClientException, ServiceException {
        return this.mOss.putBucketLifecycle(r2);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public PutBucketLoggingResult putBucketLogging(PutBucketLoggingRequest r2) throws ClientException, ServiceException {
        return this.mOss.putBucketLogging(r2);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public PutBucketRefererResult putBucketReferer(PutBucketRefererRequest r2) throws ClientException, ServiceException {
        return this.mOss.putBucketReferer(r2);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public PutObjectResult putObject(PutObjectRequest r2) throws ClientException, ServiceException {
        return this.mOss.putObject(r2);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public PutSymlinkResult putSymlink(PutSymlinkRequest r2) throws ClientException, ServiceException {
        return this.mOss.putSymlink(r2);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public RestoreObjectResult restoreObject(RestoreObjectRequest r2) throws ClientException, ServiceException {
        return this.mOss.restoreObject(r2);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public ResumableUploadResult resumableUpload(ResumableUploadRequest r2) throws ClientException, ServiceException {
        return this.mOss.resumableUpload(r2);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public ResumableUploadResult sequenceUpload(ResumableUploadRequest r2) throws ClientException, ServiceException {
        return this.mOss.sequenceUpload(r2);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public TriggerCallbackResult triggerCallback(TriggerCallbackRequest r2) throws ClientException, ServiceException {
        return this.mOss.triggerCallback(r2);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public void updateCredentialProvider(OSSCredentialProvider r2) {
        this.mOss.updateCredentialProvider(r2);
    }

    @Override // com.alibaba.sdk.android.oss.OSS
    public UploadPartResult uploadPart(UploadPartRequest r2) throws ClientException, ServiceException {
        return this.mOss.uploadPart(r2);
    }
}
