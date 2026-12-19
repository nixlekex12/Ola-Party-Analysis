package com.alibaba.sdk.android.oss;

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
public interface OSS {
    AbortMultipartUploadResult abortMultipartUpload(AbortMultipartUploadRequest r1) throws ClientException, ServiceException;

    void abortResumableUpload(ResumableUploadRequest r1) throws IOException;

    AppendObjectResult appendObject(AppendObjectRequest r1) throws ClientException, ServiceException;

    OSSAsyncTask<AbortMultipartUploadResult> asyncAbortMultipartUpload(AbortMultipartUploadRequest r1, OSSCompletedCallback<AbortMultipartUploadRequest, AbortMultipartUploadResult> r2);

    OSSAsyncTask<AppendObjectResult> asyncAppendObject(AppendObjectRequest r1, OSSCompletedCallback<AppendObjectRequest, AppendObjectResult> r2);

    OSSAsyncTask<CompleteMultipartUploadResult> asyncCompleteMultipartUpload(CompleteMultipartUploadRequest r1, OSSCompletedCallback<CompleteMultipartUploadRequest, CompleteMultipartUploadResult> r2);

    OSSAsyncTask<CopyObjectResult> asyncCopyObject(CopyObjectRequest r1, OSSCompletedCallback<CopyObjectRequest, CopyObjectResult> r2);

    OSSAsyncTask<CreateBucketResult> asyncCreateBucket(CreateBucketRequest r1, OSSCompletedCallback<CreateBucketRequest, CreateBucketResult> r2);

    OSSAsyncTask<DeleteBucketResult> asyncDeleteBucket(DeleteBucketRequest r1, OSSCompletedCallback<DeleteBucketRequest, DeleteBucketResult> r2);

    OSSAsyncTask<DeleteBucketLifecycleResult> asyncDeleteBucketLifecycle(DeleteBucketLifecycleRequest r1, OSSCompletedCallback<DeleteBucketLifecycleRequest, DeleteBucketLifecycleResult> r2);

    OSSAsyncTask<DeleteBucketLoggingResult> asyncDeleteBucketLogging(DeleteBucketLoggingRequest r1, OSSCompletedCallback<DeleteBucketLoggingRequest, DeleteBucketLoggingResult> r2);

    OSSAsyncTask<DeleteMultipleObjectResult> asyncDeleteMultipleObject(DeleteMultipleObjectRequest r1, OSSCompletedCallback<DeleteMultipleObjectRequest, DeleteMultipleObjectResult> r2);

    OSSAsyncTask<DeleteObjectResult> asyncDeleteObject(DeleteObjectRequest r1, OSSCompletedCallback<DeleteObjectRequest, DeleteObjectResult> r2);

    OSSAsyncTask<GetBucketACLResult> asyncGetBucketACL(GetBucketACLRequest r1, OSSCompletedCallback<GetBucketACLRequest, GetBucketACLResult> r2);

    OSSAsyncTask<GetBucketInfoResult> asyncGetBucketInfo(GetBucketInfoRequest r1, OSSCompletedCallback<GetBucketInfoRequest, GetBucketInfoResult> r2);

    OSSAsyncTask<GetBucketLifecycleResult> asyncGetBucketLifecycle(GetBucketLifecycleRequest r1, OSSCompletedCallback<GetBucketLifecycleRequest, GetBucketLifecycleResult> r2);

    OSSAsyncTask<GetBucketLoggingResult> asyncGetBucketLogging(GetBucketLoggingRequest r1, OSSCompletedCallback<GetBucketLoggingRequest, GetBucketLoggingResult> r2);

    OSSAsyncTask<GetBucketRefererResult> asyncGetBucketReferer(GetBucketRefererRequest r1, OSSCompletedCallback<GetBucketRefererRequest, GetBucketRefererResult> r2);

    OSSAsyncTask<GetObjectResult> asyncGetObject(GetObjectRequest r1, OSSCompletedCallback<GetObjectRequest, GetObjectResult> r2);

    OSSAsyncTask<GetObjectACLResult> asyncGetObjectACL(GetObjectACLRequest r1, OSSCompletedCallback<GetObjectACLRequest, GetObjectACLResult> r2);

    OSSAsyncTask<GetSymlinkResult> asyncGetSymlink(GetSymlinkRequest r1, OSSCompletedCallback<GetSymlinkRequest, GetSymlinkResult> r2);

    OSSAsyncTask<HeadObjectResult> asyncHeadObject(HeadObjectRequest r1, OSSCompletedCallback<HeadObjectRequest, HeadObjectResult> r2);

    OSSAsyncTask<ImagePersistResult> asyncImagePersist(ImagePersistRequest r1, OSSCompletedCallback<ImagePersistRequest, ImagePersistResult> r2);

    OSSAsyncTask<InitiateMultipartUploadResult> asyncInitMultipartUpload(InitiateMultipartUploadRequest r1, OSSCompletedCallback<InitiateMultipartUploadRequest, InitiateMultipartUploadResult> r2);

    OSSAsyncTask<ListBucketsResult> asyncListBuckets(ListBucketsRequest r1, OSSCompletedCallback<ListBucketsRequest, ListBucketsResult> r2);

    OSSAsyncTask<ListMultipartUploadsResult> asyncListMultipartUploads(ListMultipartUploadsRequest r1, OSSCompletedCallback<ListMultipartUploadsRequest, ListMultipartUploadsResult> r2);

    OSSAsyncTask<ListObjectsResult> asyncListObjects(ListObjectsRequest r1, OSSCompletedCallback<ListObjectsRequest, ListObjectsResult> r2);

    OSSAsyncTask<ListPartsResult> asyncListParts(ListPartsRequest r1, OSSCompletedCallback<ListPartsRequest, ListPartsResult> r2);

    OSSAsyncTask<CompleteMultipartUploadResult> asyncMultipartUpload(MultipartUploadRequest r1, OSSCompletedCallback<MultipartUploadRequest, CompleteMultipartUploadResult> r2);

    OSSAsyncTask<PutBucketLifecycleResult> asyncPutBucketLifecycle(PutBucketLifecycleRequest r1, OSSCompletedCallback<PutBucketLifecycleRequest, PutBucketLifecycleResult> r2);

    OSSAsyncTask<PutBucketLoggingResult> asyncPutBucketLogging(PutBucketLoggingRequest r1, OSSCompletedCallback<PutBucketLoggingRequest, PutBucketLoggingResult> r2);

    OSSAsyncTask<PutBucketRefererResult> asyncPutBucketReferer(PutBucketRefererRequest r1, OSSCompletedCallback<PutBucketRefererRequest, PutBucketRefererResult> r2);

    OSSAsyncTask<PutObjectResult> asyncPutObject(PutObjectRequest r1, OSSCompletedCallback<PutObjectRequest, PutObjectResult> r2);

    OSSAsyncTask<PutSymlinkResult> asyncPutSymlink(PutSymlinkRequest r1, OSSCompletedCallback<PutSymlinkRequest, PutSymlinkResult> r2);

    OSSAsyncTask<RestoreObjectResult> asyncRestoreObject(RestoreObjectRequest r1, OSSCompletedCallback<RestoreObjectRequest, RestoreObjectResult> r2);

    OSSAsyncTask<ResumableUploadResult> asyncResumableUpload(ResumableUploadRequest r1, OSSCompletedCallback<ResumableUploadRequest, ResumableUploadResult> r2);

    OSSAsyncTask<ResumableUploadResult> asyncSequenceUpload(ResumableUploadRequest r1, OSSCompletedCallback<ResumableUploadRequest, ResumableUploadResult> r2);

    OSSAsyncTask<TriggerCallbackResult> asyncTriggerCallback(TriggerCallbackRequest r1, OSSCompletedCallback<TriggerCallbackRequest, TriggerCallbackResult> r2);

    OSSAsyncTask<UploadPartResult> asyncUploadPart(UploadPartRequest r1, OSSCompletedCallback<UploadPartRequest, UploadPartResult> r2);

    CompleteMultipartUploadResult completeMultipartUpload(CompleteMultipartUploadRequest r1) throws ClientException, ServiceException;

    CopyObjectResult copyObject(CopyObjectRequest r1) throws ClientException, ServiceException;

    CreateBucketResult createBucket(CreateBucketRequest r1) throws ClientException, ServiceException;

    DeleteBucketResult deleteBucket(DeleteBucketRequest r1) throws ClientException, ServiceException;

    DeleteBucketLifecycleResult deleteBucketLifecycle(DeleteBucketLifecycleRequest r1) throws ClientException, ServiceException;

    DeleteBucketLoggingResult deleteBucketLogging(DeleteBucketLoggingRequest r1) throws ClientException, ServiceException;

    DeleteMultipleObjectResult deleteMultipleObject(DeleteMultipleObjectRequest r1) throws ClientException, ServiceException;

    DeleteObjectResult deleteObject(DeleteObjectRequest r1) throws ClientException, ServiceException;

    boolean doesObjectExist(String r1, String r2) throws ClientException, ServiceException;

    GetBucketACLResult getBucketACL(GetBucketACLRequest r1) throws ClientException, ServiceException;

    GetBucketInfoResult getBucketInfo(GetBucketInfoRequest r1) throws ClientException, ServiceException;

    GetBucketLifecycleResult getBucketLifecycle(GetBucketLifecycleRequest r1) throws ClientException, ServiceException;

    GetBucketLoggingResult getBucketLogging(GetBucketLoggingRequest r1) throws ClientException, ServiceException;

    GetBucketRefererResult getBucketReferer(GetBucketRefererRequest r1) throws ClientException, ServiceException;

    GetObjectResult getObject(GetObjectRequest r1) throws ClientException, ServiceException;

    GetObjectACLResult getObjectACL(GetObjectACLRequest r1) throws ClientException, ServiceException;

    GetSymlinkResult getSymlink(GetSymlinkRequest r1) throws ClientException, ServiceException;

    HeadObjectResult headObject(HeadObjectRequest r1) throws ClientException, ServiceException;

    ImagePersistResult imagePersist(ImagePersistRequest r1) throws ClientException, ServiceException;

    InitiateMultipartUploadResult initMultipartUpload(InitiateMultipartUploadRequest r1) throws ClientException, ServiceException;

    ListBucketsResult listBuckets(ListBucketsRequest r1) throws ClientException, ServiceException;

    ListMultipartUploadsResult listMultipartUploads(ListMultipartUploadsRequest r1) throws ClientException, ServiceException;

    ListObjectsResult listObjects(ListObjectsRequest r1) throws ClientException, ServiceException;

    ListPartsResult listParts(ListPartsRequest r1) throws ClientException, ServiceException;

    CompleteMultipartUploadResult multipartUpload(MultipartUploadRequest r1) throws ClientException, ServiceException;

    String presignConstrainedObjectURL(GeneratePresignedUrlRequest r1) throws ClientException;

    String presignConstrainedObjectURL(String r1, String r2, long r3) throws ClientException;

    String presignPublicObjectURL(String r1, String r2);

    PutBucketLifecycleResult putBucketLifecycle(PutBucketLifecycleRequest r1) throws ClientException, ServiceException;

    PutBucketLoggingResult putBucketLogging(PutBucketLoggingRequest r1) throws ClientException, ServiceException;

    PutBucketRefererResult putBucketReferer(PutBucketRefererRequest r1) throws ClientException, ServiceException;

    PutObjectResult putObject(PutObjectRequest r1) throws ClientException, ServiceException;

    PutSymlinkResult putSymlink(PutSymlinkRequest r1) throws ClientException, ServiceException;

    RestoreObjectResult restoreObject(RestoreObjectRequest r1) throws ClientException, ServiceException;

    ResumableUploadResult resumableUpload(ResumableUploadRequest r1) throws ClientException, ServiceException;

    ResumableUploadResult sequenceUpload(ResumableUploadRequest r1) throws ClientException, ServiceException;

    TriggerCallbackResult triggerCallback(TriggerCallbackRequest r1) throws ClientException, ServiceException;

    void updateCredentialProvider(OSSCredentialProvider r1);

    UploadPartResult uploadPart(UploadPartRequest r1) throws ClientException, ServiceException;
}
