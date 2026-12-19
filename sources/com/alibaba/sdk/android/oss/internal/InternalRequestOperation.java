package com.alibaba.sdk.android.oss.internal;

import android.content.Context;
import android.text.TextUtils;
import com.alibaba.sdk.android.oss.ClientConfiguration;
import com.alibaba.sdk.android.oss.ClientException;
import com.alibaba.sdk.android.oss.ServiceException;
import com.alibaba.sdk.android.oss.callback.OSSCompletedCallback;
import com.alibaba.sdk.android.oss.common.HttpMethod;
import com.alibaba.sdk.android.oss.common.OSSLog;
import com.alibaba.sdk.android.oss.common.auth.OSSCredentialProvider;
import com.alibaba.sdk.android.oss.common.utils.BinaryUtil;
import com.alibaba.sdk.android.oss.common.utils.CRC64;
import com.alibaba.sdk.android.oss.common.utils.DateUtil;
import com.alibaba.sdk.android.oss.common.utils.HttpUtil;
import com.alibaba.sdk.android.oss.common.utils.OSSUtils;
import com.alibaba.sdk.android.oss.common.utils.VersionInfoUtils;
import com.alibaba.sdk.android.oss.exception.InconsistentException;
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
import com.alibaba.sdk.android.oss.model.OSSRequest;
import com.alibaba.sdk.android.oss.model.OSSResult;
import com.alibaba.sdk.android.oss.model.PartETag;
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
import com.alibaba.sdk.android.oss.model.TriggerCallbackRequest;
import com.alibaba.sdk.android.oss.model.TriggerCallbackResult;
import com.alibaba.sdk.android.oss.model.UploadPartRequest;
import com.alibaba.sdk.android.oss.model.UploadPartResult;
import com.alibaba.sdk.android.oss.network.ExecutionContext;
import com.alibaba.sdk.android.oss.network.OSSRequestTask;
import com.yy.base.taskexecutor.hook.a;
import java.io.UnsupportedEncodingException;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.URI;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import okhttp3.Dispatcher;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes.dex */
public class InternalRequestOperation {
    private static ExecutorService executorService;
    private Context applicationContext;
    private ClientConfiguration conf;
    private OSSCredentialProvider credentialProvider;
    private volatile URI endpoint;
    private OkHttpClient innerClient;
    private int maxRetryCount;
    private URI service;

    static {
        executorService = a.e(5, new AnonymousClass1(), "\u200bcom.alibaba.sdk.android.oss.internal.InternalRequestOperation", "com.alibaba.sdk.android.oss.internal.InternalRequestOperation#<clinit>");
    }

    public InternalRequestOperation(Context r6, OSSCredentialProvider r7, ClientConfiguration r8) {
        this.maxRetryCount = 2;
        this.service = new URI("http://oss.aliyuncs.com");     // Catch: Exception -> L14
        this.endpoint = new URI("http://127.0.0.1");     // Catch: Exception -> L14
        this.applicationContext = r6;
        this.credentialProvider = r7;
        this.conf = r8;
        OkHttpClient.Builder r9 = new OkHttpClient.Builder().followRedirects(false).followSslRedirects(false).retryOnConnectionFailure(false).cache(null).hostnameVerifier(new AnonymousClass3(this));
        if (r8 == null) goto L12;
        Dispatcher r10 = new Dispatcher();
        r10.setMaxRequests(r8.getMaxConcurrentRequest());
        long r0 = r8.getConnectionTimeout();
        TimeUnit r2 = TimeUnit.MILLISECONDS;
        r9.connectTimeout(r0, r2).readTimeout(r8.getSocketTimeout(), r2).writeTimeout(r8.getSocketTimeout(), r2).dispatcher(r10);
        if (r8.getProxyHost() != null) goto L9;
    L11:
        this.maxRetryCount = r8.getMaxErrorRetry();
        goto L12
    L9:
        if (r8.getProxyPort() == 0) goto L11;
        r9.proxy(new Proxy(Proxy.Type.HTTP, new InetSocketAddress(r8.getProxyHost(), r8.getProxyPort())));
    L12:
        this.innerClient = r9.build();
        return;
    L15:
        throw new IllegalArgumentException("Endpoint must be a string like 'http://oss-cn-****.aliyuncs.com',or your cname like 'http://image.cnamedomain.com'!");
    }

    public InternalRequestOperation(Context r4, final URI r5, OSSCredentialProvider r6, ClientConfiguration r7) {
        this.maxRetryCount = 2;
        this.applicationContext = r4;
        this.endpoint = r5;
        this.credentialProvider = r6;
        this.conf = r7;
        OkHttpClient.Builder r8 = new OkHttpClient.Builder().followRedirects(false).followSslRedirects(false).retryOnConnectionFailure(false).cache(null).hostnameVerifier(new AnonymousClass2(this, r5));
        if (r7 == null) goto L10;
        Dispatcher r9 = new Dispatcher();
        r9.setMaxRequests(r7.getMaxConcurrentRequest());
        long r0 = r7.getConnectionTimeout();
        TimeUnit r10 = TimeUnit.MILLISECONDS;
        r8.connectTimeout(r0, r10).readTimeout(r7.getSocketTimeout(), r10).writeTimeout(r7.getSocketTimeout(), r10).dispatcher(r9);
        if (r7.getProxyHost() != null) goto L7;
    L9:
        this.maxRetryCount = r7.getMaxErrorRetry();
        goto L10
    L7:
        if (r7.getProxyPort() == 0) goto L9;
        r8.proxy(new Proxy(Proxy.Type.HTTP, new InetSocketAddress(r7.getProxyHost(), r7.getProxyPort())));
    L10:
        this.innerClient = r8.build();
    }

    static /* synthetic */ URI access$000(InternalRequestOperation r0) {
        return r0.service;
    }

    static /* synthetic */ void access$100(InternalRequestOperation r0, OSSRequest r1, OSSResult r2, OSSCompletedCallback r3) {
        r0.checkCRC64(r1, r2, r3);
    }

    static /* synthetic */ long access$200(InternalRequestOperation r0, List r1) {
        return r0.calcObjectCRCFromParts(r1);
    }

    private long calcObjectCRCFromParts(List<PartETag> r10) {
        Iterator<PartETag> r11 = r10.iterator();
        long r2 = 0;
    L4:
        if (r11.hasNext() == false) goto L12;
        PartETag r4 = r11.next();
        if (r4.getCRC64() == 0) goto L11;
        if (r4.getPartSize() <= 0) goto L11;
        r2 = CRC64.combine(r2, r4.getCRC64(), r4.getPartSize());
    L11:
        return 0;
    L12:
        return r2;
    }

    private void canonicalizeRequestMessage(RequestMessage r6, OSSRequest r7) {
        Map r0 = r6.getHeaders();
        if (r0.get("Date") != null) goto L6;
        r0.put("Date", DateUtil.currentFixedSkewedTimeInRFC822Format());
    L6:
        if (r6.getMethod() == HttpMethod.POST) goto L10;
        if (r6.getMethod() == HttpMethod.PUT) goto L10;
    L12:
        r6.setHttpDnsEnable(checkIfHttpDnsAvailable(this.conf.isHttpDnsEnable()));
        r6.setCredentialProvider(this.credentialProvider);
        r6.getHeaders().put("User-Agent", VersionInfoUtils.getUserAgent(this.conf.getCustomUserMark()));
        boolean r1 = false;
        if (r6.getHeaders().containsKey("Range") == false) goto L15;
    L16:
        r6.setCheckCRC64(false);
    L17:
        r6.setIsInCustomCnameExcludeList(OSSUtils.isInCustomCnameExcludeList(this.endpoint.getHost(), this.conf.getCustomCnameExcludeList()));
        if (r7.getCRC64() != OSSRequest.CRC64Config.NULL) goto L20;
        r1 = this.conf.isCheckCRC64();
    L23:
        r6.setCheckCRC64(r1);
        if (r1 == false) goto L26;
        OSSRequest.CRC64Config r8 = OSSRequest.CRC64Config.YES;
    L27:
        r7.setCRC64(r8);
        return;
    L26:
        r8 = OSSRequest.CRC64Config.NO;
        goto L27
    L20:
        if (r7.getCRC64() != OSSRequest.CRC64Config.YES) goto L23;
        r1 = true;
        goto L23
    L15:
        if (r6.getParameters().containsKey("x-oss-process") == false) goto L17;
    L10:
        if (OSSUtils.isEmptyString((String) r0.get("Content-Type")) == false) goto L12;
        r0.put("Content-Type", OSSUtils.determineContentType(null, r6.getUploadFilePath(), r6.getObjectKey()));
        goto L12
    }

    private <Request extends OSSRequest, Result extends OSSResult> void checkCRC64(Request r2, Result r3) throws ClientException {
        if (r2.getCRC64() == OSSRequest.CRC64Config.YES) goto L10;
        return;
    L10:
        OSSUtils.checkChecksum(r3.getClientCRC(), r3.getServerCRC(), r3.getRequestId());     // Catch: InconsistentException -> L6
        return;
    L6:
        e = move-exception;
        throw new ClientException(e.getMessage(), e);
    }

    private <Request extends OSSRequest, Result extends OSSResult> void checkCRC64(Request r2, Result r3, OSSCompletedCallback<Request, Result> r4) {
        checkCRC64(r2, r3);     // Catch: ClientException -> L6
        if (r4 == null) goto L12;
        r4.onSuccess(r2, r3);     // Catch: ClientException -> L6
        return;
    L12:
        return;
    L6:
        e = move-exception;
        if (r4 == null) goto L13;
        r4.onFailure(r2, e, null);
        return;
    }

    private boolean checkIfHttpDnsAvailable(boolean r3) {
        if (r3 == true) goto L5;
        return false;
    L5:
        if (this.applicationContext != null) goto L7;
        return false;
    L7:
        String r4 = System.getProperty("http.proxyHost");
        String r0 = this.conf.getProxyHost();
        if (TextUtils.isEmpty(r0) == true) goto L11;
        r4 = r0;
    L11:
        return TextUtils.isEmpty(r4);
    }

    public OSSAsyncTask<AbortMultipartUploadResult> abortMultipartUpload(AbortMultipartUploadRequest r5, OSSCompletedCallback<AbortMultipartUploadRequest, AbortMultipartUploadResult> r6) {
        RequestMessage r0 = new RequestMessage();
        r0.setIsAuthorizationRequired(r5.isAuthorizationRequired());
        r0.setEndpoint(this.endpoint);
        r0.setMethod(HttpMethod.DELETE);
        r0.setBucketName(r5.getBucketName());
        r0.setObjectKey(r5.getObjectKey());
        r0.getParameters().put("uploadId", r5.getUploadId());
        canonicalizeRequestMessage(r0, r5);
        ExecutionContext r1 = new ExecutionContext(getInnerClient(), r5, this.applicationContext);
        if (r6 == null) goto L5;
        r1.setCompletedCallback(r6);
    L5:
        OSSRequestTask r7 = new OSSRequestTask(r0, new ResponseParsers.AbortMultipartUploadResponseParser(), r1, this.maxRetryCount);
        return OSSAsyncTask.wrapRequestTask(executorService.submit(r7), r1);
    }

    public OSSAsyncTask<AppendObjectResult> appendObject(AppendObjectRequest r5, final OSSCompletedCallback<AppendObjectRequest, AppendObjectResult> r6) {
        RequestMessage r0 = new RequestMessage();
        r0.setIsAuthorizationRequired(r5.isAuthorizationRequired());
        r0.setEndpoint(this.endpoint);
        r0.setMethod(HttpMethod.POST);
        r0.setBucketName(r5.getBucketName());
        r0.setObjectKey(r5.getObjectKey());
        if (r5.getUploadData() == null) goto L6;
        r0.setUploadData(r5.getUploadData());
    L6:
        if (r5.getUploadFilePath() == null) goto L8;
        r0.setUploadFilePath(r5.getUploadFilePath());
    L8:
        r0.getParameters().put("append", "");
        r0.getParameters().put("position", String.valueOf(r5.getPosition()));
        OSSUtils.populateRequestMetadata(r0.getHeaders(), r5.getMetadata());
        canonicalizeRequestMessage(r0, r5);
        ExecutionContext r1 = new ExecutionContext(getInnerClient(), r5, this.applicationContext);
        if (r6 == null) goto L11;
        r1.setCompletedCallback(new AnonymousClass5(this, r6));
    L11:
        r1.setProgressCallback(r5.getProgressCallback());
        OSSRequestTask r7 = new OSSRequestTask(r0, new ResponseParsers.AppendObjectResponseParser(), r1, this.maxRetryCount);
        return OSSAsyncTask.wrapRequestTask(executorService.submit(r7), r1);
    }

    public TriggerCallbackResult asyncTriggerCallback(TriggerCallbackRequest r2) throws ClientException, ServiceException {
        return (TriggerCallbackResult) triggerCallback(r2, null).getResult();
    }

    public OSSAsyncTask<CompleteMultipartUploadResult> completeMultipartUpload(CompleteMultipartUploadRequest r5, final OSSCompletedCallback<CompleteMultipartUploadRequest, CompleteMultipartUploadResult> r6) {
        RequestMessage r0 = new RequestMessage();
        r0.setIsAuthorizationRequired(r5.isAuthorizationRequired());
        r0.setEndpoint(this.endpoint);
        r0.setMethod(HttpMethod.POST);
        r0.setBucketName(r5.getBucketName());
        r0.setObjectKey(r5.getObjectKey());
        r0.setStringBody(OSSUtils.buildXMLFromPartEtagList(r5.getPartETags()));
        r0.getParameters().put("uploadId", r5.getUploadId());
        if (r5.getCallbackParam() == null) goto L6;
        r0.getHeaders().put("x-oss-callback", OSSUtils.populateMapToBase64JsonString(r5.getCallbackParam()));
    L6:
        if (r5.getCallbackVars() == null) goto L8;
        r0.getHeaders().put("x-oss-callback-var", OSSUtils.populateMapToBase64JsonString(r5.getCallbackVars()));
    L8:
        OSSUtils.populateRequestMetadata(r0.getHeaders(), r5.getMetadata());
        canonicalizeRequestMessage(r0, r5);
        ExecutionContext r1 = new ExecutionContext(getInnerClient(), r5, this.applicationContext);
        if (r6 == null) goto L11;
        r1.setCompletedCallback(new AnonymousClass7(this, r6));
    L11:
        OSSRequestTask r7 = new OSSRequestTask(r0, new ResponseParsers.CompleteMultipartUploadResponseParser(), r1, this.maxRetryCount);
        return OSSAsyncTask.wrapRequestTask(executorService.submit(r7), r1);
    }

    public OSSAsyncTask<CopyObjectResult> copyObject(CopyObjectRequest r5, OSSCompletedCallback<CopyObjectRequest, CopyObjectResult> r6) {
        RequestMessage r0 = new RequestMessage();
        r0.setIsAuthorizationRequired(r5.isAuthorizationRequired());
        r0.setEndpoint(this.endpoint);
        r0.setMethod(HttpMethod.PUT);
        r0.setBucketName(r5.getDestinationBucketName());
        r0.setObjectKey(r5.getDestinationKey());
        OSSUtils.populateCopyObjectHeaders(r5, r0.getHeaders());
        canonicalizeRequestMessage(r0, r5);
        ExecutionContext r1 = new ExecutionContext(getInnerClient(), r5, this.applicationContext);
        if (r6 == null) goto L5;
        r1.setCompletedCallback(r6);
    L5:
        OSSRequestTask r7 = new OSSRequestTask(r0, new ResponseParsers.CopyObjectResponseParser(), r1, this.maxRetryCount);
        return OSSAsyncTask.wrapRequestTask(executorService.submit(r7), r1);
    }

    public OSSAsyncTask<CreateBucketResult> createBucket(CreateBucketRequest r5, OSSCompletedCallback<CreateBucketRequest, CreateBucketResult> r6) {
        RequestMessage r0 = new RequestMessage();
        r0.setIsAuthorizationRequired(r5.isAuthorizationRequired());
        r0.setEndpoint(this.endpoint);
        r0.setMethod(HttpMethod.PUT);
        r0.setBucketName(r5.getBucketName());
        if (r5.getBucketACL() == null) goto L17;
        r0.getHeaders().put("x-oss-acl", r5.getBucketACL().toString());
    L17:
        HashMap r1 = new HashMap();     // Catch: UnsupportedEncodingException -> L14
        if (r5.getLocationConstraint() == null) goto L8;
        r1.put("LocationConstraint", r5.getLocationConstraint());     // Catch: UnsupportedEncodingException -> L14
    L8:
        r1.put("StorageClass", r5.getBucketStorageClass().toString());     // Catch: UnsupportedEncodingException -> L14
        r0.createBucketRequestBodyMarshall(r1);     // Catch: UnsupportedEncodingException -> L14
        canonicalizeRequestMessage(r0, r5);
        ExecutionContext r2 = new ExecutionContext(getInnerClient(), r5, this.applicationContext);
        if (r6 == null) goto L12;
        r2.setCompletedCallback(r6);
    L12:
        OSSRequestTask r7 = new OSSRequestTask(r0, new ResponseParsers.CreateBucketResponseParser(), r2, this.maxRetryCount);
        return OSSAsyncTask.wrapRequestTask(executorService.submit(r7), r2);
    L14:
        e = move-exception;
        e.printStackTrace();
        return null;
    }

    public OSSAsyncTask<DeleteBucketResult> deleteBucket(DeleteBucketRequest r5, OSSCompletedCallback<DeleteBucketRequest, DeleteBucketResult> r6) {
        RequestMessage r0 = new RequestMessage();
        r0.setIsAuthorizationRequired(r5.isAuthorizationRequired());
        r0.setEndpoint(this.endpoint);
        r0.setMethod(HttpMethod.DELETE);
        r0.setBucketName(r5.getBucketName());
        canonicalizeRequestMessage(r0, r5);
        ExecutionContext r1 = new ExecutionContext(getInnerClient(), r5, this.applicationContext);
        if (r6 == null) goto L5;
        r1.setCompletedCallback(r6);
    L5:
        OSSRequestTask r7 = new OSSRequestTask(r0, new ResponseParsers.DeleteBucketResponseParser(), r1, this.maxRetryCount);
        return OSSAsyncTask.wrapRequestTask(executorService.submit(r7), r1);
    }

    public OSSAsyncTask<DeleteBucketLifecycleResult> deleteBucketLifecycle(DeleteBucketLifecycleRequest r5, OSSCompletedCallback<DeleteBucketLifecycleRequest, DeleteBucketLifecycleResult> r6) {
        RequestMessage r0 = new RequestMessage();
        LinkedHashMap r1 = new LinkedHashMap();
        r1.put("lifecycle", "");
        r0.setIsAuthorizationRequired(r5.isAuthorizationRequired());
        r0.setEndpoint(this.endpoint);
        r0.setMethod(HttpMethod.DELETE);
        r0.setBucketName(r5.getBucketName());
        r0.setParameters(r1);
        canonicalizeRequestMessage(r0, r5);
        ExecutionContext r2 = new ExecutionContext(getInnerClient(), r5, this.applicationContext);
        if (r6 == null) goto L5;
        r2.setCompletedCallback(r6);
    L5:
        OSSRequestTask r7 = new OSSRequestTask(r0, new ResponseParsers.DeleteBucketLifecycleResponseParser(), r2, this.maxRetryCount);
        return OSSAsyncTask.wrapRequestTask(executorService.submit(r7), r2);
    }

    public OSSAsyncTask<DeleteBucketLoggingResult> deleteBucketLogging(DeleteBucketLoggingRequest r5, OSSCompletedCallback<DeleteBucketLoggingRequest, DeleteBucketLoggingResult> r6) {
        RequestMessage r0 = new RequestMessage();
        LinkedHashMap r1 = new LinkedHashMap();
        r1.put("logging", "");
        r0.setIsAuthorizationRequired(r5.isAuthorizationRequired());
        r0.setEndpoint(this.endpoint);
        r0.setMethod(HttpMethod.DELETE);
        r0.setBucketName(r5.getBucketName());
        r0.setParameters(r1);
        canonicalizeRequestMessage(r0, r5);
        ExecutionContext r2 = new ExecutionContext(getInnerClient(), r5, this.applicationContext);
        if (r6 == null) goto L5;
        r2.setCompletedCallback(r6);
    L5:
        OSSRequestTask r7 = new OSSRequestTask(r0, new ResponseParsers.DeleteBucketLoggingResponseParser(), r2, this.maxRetryCount);
        return OSSAsyncTask.wrapRequestTask(executorService.submit(r7), r2);
    }

    public OSSAsyncTask<DeleteMultipleObjectResult> deleteMultipleObject(DeleteMultipleObjectRequest r6, OSSCompletedCallback<DeleteMultipleObjectRequest, DeleteMultipleObjectResult> r7) {
        RequestMessage r0 = new RequestMessage();
        LinkedHashMap r1 = new LinkedHashMap();
        r1.put("delete", "");
        r0.setIsAuthorizationRequired(r6.isAuthorizationRequired());
        r0.setEndpoint(this.endpoint);
        r0.setMethod(HttpMethod.POST);
        r0.setBucketName(r6.getBucketName());
        r0.setParameters(r1);
        byte[] r2 = r0.deleteMultipleObjectRequestBodyMarshall(r6.getObjectKeys(), r6.getQuiet().booleanValue());     // Catch: UnsupportedEncodingException -> L13
        if (r2 != null) goto L6;
    L8:
        canonicalizeRequestMessage(r0, r6);
        ExecutionContext r3 = new ExecutionContext(getInnerClient(), r6, this.applicationContext);
        if (r7 == null) goto L11;
        r3.setCompletedCallback(r7);
    L11:
        OSSRequestTask r8 = new OSSRequestTask(r0, new ResponseParsers.DeleteMultipleObjectResponseParser(), r3, this.maxRetryCount);
        return OSSAsyncTask.wrapRequestTask(executorService.submit(r8), r3);
    L6:
        if (r2.length <= 0) goto L8;
        r0.getHeaders().put("Content-MD5", BinaryUtil.calculateBase64Md5(r2));     // Catch: UnsupportedEncodingException -> L13
        r0.getHeaders().put("Content-Length", String.valueOf(r2.length));     // Catch: UnsupportedEncodingException -> L13
    L13:
        e = move-exception;
        e.printStackTrace();
        return null;
    }

    public OSSAsyncTask<DeleteObjectResult> deleteObject(DeleteObjectRequest r5, OSSCompletedCallback<DeleteObjectRequest, DeleteObjectResult> r6) {
        RequestMessage r0 = new RequestMessage();
        r0.setIsAuthorizationRequired(r5.isAuthorizationRequired());
        r0.setEndpoint(this.endpoint);
        r0.setMethod(HttpMethod.DELETE);
        r0.setBucketName(r5.getBucketName());
        r0.setObjectKey(r5.getObjectKey());
        canonicalizeRequestMessage(r0, r5);
        ExecutionContext r1 = new ExecutionContext(getInnerClient(), r5, this.applicationContext);
        if (r6 == null) goto L5;
        r1.setCompletedCallback(r6);
    L5:
        OSSRequestTask r7 = new OSSRequestTask(r0, new ResponseParsers.DeleteObjectResponseParser(), r1, this.maxRetryCount);
        return OSSAsyncTask.wrapRequestTask(executorService.submit(r7), r1);
    }

    public Context getApplicationContext() {
        return this.applicationContext;
    }

    public OSSAsyncTask<GetBucketACLResult> getBucketACL(GetBucketACLRequest r5, OSSCompletedCallback<GetBucketACLRequest, GetBucketACLResult> r6) {
        RequestMessage r0 = new RequestMessage();
        LinkedHashMap r1 = new LinkedHashMap();
        r1.put("acl", "");
        r0.setIsAuthorizationRequired(r5.isAuthorizationRequired());
        r0.setEndpoint(this.endpoint);
        r0.setMethod(HttpMethod.GET);
        r0.setBucketName(r5.getBucketName());
        r0.setParameters(r1);
        canonicalizeRequestMessage(r0, r5);
        ExecutionContext r2 = new ExecutionContext(getInnerClient(), r5, this.applicationContext);
        if (r6 == null) goto L5;
        r2.setCompletedCallback(r6);
    L5:
        OSSRequestTask r7 = new OSSRequestTask(r0, new ResponseParsers.GetBucketACLResponseParser(), r2, this.maxRetryCount);
        return OSSAsyncTask.wrapRequestTask(executorService.submit(r7), r2);
    }

    public OSSAsyncTask<GetBucketInfoResult> getBucketInfo(GetBucketInfoRequest r5, OSSCompletedCallback<GetBucketInfoRequest, GetBucketInfoResult> r6) {
        RequestMessage r0 = new RequestMessage();
        LinkedHashMap r1 = new LinkedHashMap();
        r1.put("bucketInfo", "");
        r0.setIsAuthorizationRequired(r5.isAuthorizationRequired());
        r0.setEndpoint(this.endpoint);
        r0.setMethod(HttpMethod.GET);
        r0.setBucketName(r5.getBucketName());
        r0.setParameters(r1);
        canonicalizeRequestMessage(r0, r5);
        ExecutionContext r2 = new ExecutionContext(getInnerClient(), r5, this.applicationContext);
        if (r6 == null) goto L5;
        r2.setCompletedCallback(r6);
    L5:
        OSSRequestTask r7 = new OSSRequestTask(r0, new ResponseParsers.GetBucketInfoResponseParser(), r2, this.maxRetryCount);
        return OSSAsyncTask.wrapRequestTask(executorService.submit(r7), r2);
    }

    public OSSAsyncTask<GetBucketLifecycleResult> getBucketLifecycle(GetBucketLifecycleRequest r5, OSSCompletedCallback<GetBucketLifecycleRequest, GetBucketLifecycleResult> r6) {
        RequestMessage r0 = new RequestMessage();
        LinkedHashMap r1 = new LinkedHashMap();
        r1.put("lifecycle", "");
        r0.setIsAuthorizationRequired(r5.isAuthorizationRequired());
        r0.setEndpoint(this.endpoint);
        r0.setMethod(HttpMethod.GET);
        r0.setBucketName(r5.getBucketName());
        r0.setParameters(r1);
        canonicalizeRequestMessage(r0, r5);
        ExecutionContext r2 = new ExecutionContext(getInnerClient(), r5, this.applicationContext);
        if (r6 == null) goto L5;
        r2.setCompletedCallback(r6);
    L5:
        OSSRequestTask r7 = new OSSRequestTask(r0, new ResponseParsers.GetBucketLifecycleResponseParser(), r2, this.maxRetryCount);
        return OSSAsyncTask.wrapRequestTask(executorService.submit(r7), r2);
    }

    public OSSAsyncTask<GetBucketLoggingResult> getBucketLogging(GetBucketLoggingRequest r5, OSSCompletedCallback<GetBucketLoggingRequest, GetBucketLoggingResult> r6) {
        RequestMessage r0 = new RequestMessage();
        LinkedHashMap r1 = new LinkedHashMap();
        r1.put("logging", "");
        r0.setIsAuthorizationRequired(r5.isAuthorizationRequired());
        r0.setEndpoint(this.endpoint);
        r0.setMethod(HttpMethod.GET);
        r0.setBucketName(r5.getBucketName());
        r0.setParameters(r1);
        canonicalizeRequestMessage(r0, r5);
        ExecutionContext r2 = new ExecutionContext(getInnerClient(), r5, this.applicationContext);
        if (r6 == null) goto L5;
        r2.setCompletedCallback(r6);
    L5:
        OSSRequestTask r7 = new OSSRequestTask(r0, new ResponseParsers.GetBucketLoggingResponseParser(), r2, this.maxRetryCount);
        return OSSAsyncTask.wrapRequestTask(executorService.submit(r7), r2);
    }

    public OSSAsyncTask<GetBucketRefererResult> getBucketReferer(GetBucketRefererRequest r5, OSSCompletedCallback<GetBucketRefererRequest, GetBucketRefererResult> r6) {
        RequestMessage r0 = new RequestMessage();
        LinkedHashMap r1 = new LinkedHashMap();
        r1.put("referer", "");
        r0.setIsAuthorizationRequired(r5.isAuthorizationRequired());
        r0.setEndpoint(this.endpoint);
        r0.setMethod(HttpMethod.GET);
        r0.setBucketName(r5.getBucketName());
        r0.setParameters(r1);
        canonicalizeRequestMessage(r0, r5);
        ExecutionContext r2 = new ExecutionContext(getInnerClient(), r5, this.applicationContext);
        if (r6 == null) goto L5;
        r2.setCompletedCallback(r6);
    L5:
        OSSRequestTask r7 = new OSSRequestTask(r0, new ResponseParsers.GetBucketRefererResponseParser(), r2, this.maxRetryCount);
        return OSSAsyncTask.wrapRequestTask(executorService.submit(r7), r2);
    }

    public ClientConfiguration getConf() {
        return this.conf;
    }

    public OkHttpClient getInnerClient() {
        return this.innerClient;
    }

    public OSSAsyncTask<GetObjectResult> getObject(GetObjectRequest r6, OSSCompletedCallback<GetObjectRequest, GetObjectResult> r7) {
        RequestMessage r0 = new RequestMessage();
        r0.setIsAuthorizationRequired(r6.isAuthorizationRequired());
        r0.setEndpoint(this.endpoint);
        r0.setMethod(HttpMethod.GET);
        r0.setBucketName(r6.getBucketName());
        r0.setObjectKey(r6.getObjectKey());
        if (r6.getRange() == null) goto L6;
        r0.getHeaders().put("Range", r6.getRange().toString());
    L6:
        if (r6.getxOssProcess() == null) goto L8;
        r0.getParameters().put("x-oss-process", r6.getxOssProcess());
    L8:
        canonicalizeRequestMessage(r0, r6);
        if (r6.getRequestHeaders() == null) goto L14;
        Iterator<Map.Entry<String, String>> r1 = r6.getRequestHeaders().entrySet().iterator();
    L12:
        if (r1.hasNext() == false) goto L14;
        Map.Entry<String, String> r2 = r1.next();
        r0.getHeaders().put(r2.getKey(), r2.getValue());
    L14:
        ExecutionContext r3 = new ExecutionContext(getInnerClient(), r6, this.applicationContext);
        if (r7 == null) goto L17;
        r3.setCompletedCallback(r7);
    L17:
        r3.setProgressCallback(r6.getProgressListener());
        OSSRequestTask r8 = new OSSRequestTask(r0, new ResponseParsers.GetObjectResponseParser(), r3, this.maxRetryCount);
        return OSSAsyncTask.wrapRequestTask(executorService.submit(r8), r3);
    }

    public OSSAsyncTask<GetObjectACLResult> getObjectACL(GetObjectACLRequest r5, OSSCompletedCallback<GetObjectACLRequest, GetObjectACLResult> r6) {
        RequestMessage r0 = new RequestMessage();
        LinkedHashMap r1 = new LinkedHashMap();
        r1.put("acl", "");
        r0.setIsAuthorizationRequired(r5.isAuthorizationRequired());
        r0.setEndpoint(this.endpoint);
        r0.setMethod(HttpMethod.GET);
        r0.setParameters(r1);
        r0.setBucketName(r5.getBucketName());
        r0.setObjectKey(r5.getObjectKey());
        canonicalizeRequestMessage(r0, r5);
        ExecutionContext r2 = new ExecutionContext(getInnerClient(), r5, this.applicationContext);
        if (r6 == null) goto L5;
        r2.setCompletedCallback(r6);
    L5:
        OSSRequestTask r7 = new OSSRequestTask(r0, new ResponseParsers.GetObjectACLResponseParser(), r2, this.maxRetryCount);
        return OSSAsyncTask.wrapRequestTask(executorService.submit(r7), r2);
    }

    public OSSAsyncTask<GetSymlinkResult> getSymlink(GetSymlinkRequest r5, OSSCompletedCallback<GetSymlinkRequest, GetSymlinkResult> r6) {
        RequestMessage r0 = new RequestMessage();
        LinkedHashMap r1 = new LinkedHashMap();
        r1.put("symlink", "");
        r0.setEndpoint(this.endpoint);
        r0.setMethod(HttpMethod.GET);
        r0.setBucketName(r5.getBucketName());
        r0.setObjectKey(r5.getObjectKey());
        r0.setParameters(r1);
        canonicalizeRequestMessage(r0, r5);
        ExecutionContext r2 = new ExecutionContext(getInnerClient(), r5, this.applicationContext);
        if (r6 == null) goto L5;
        r2.setCompletedCallback(r6);
    L5:
        OSSRequestTask r7 = new OSSRequestTask(r0, new ResponseParsers.GetSymlinkResponseParser(), r2, this.maxRetryCount);
        return OSSAsyncTask.wrapRequestTask(executorService.submit(r7), r2);
    }

    public OSSAsyncTask<HeadObjectResult> headObject(HeadObjectRequest r5, OSSCompletedCallback<HeadObjectRequest, HeadObjectResult> r6) {
        RequestMessage r0 = new RequestMessage();
        r0.setIsAuthorizationRequired(r5.isAuthorizationRequired());
        r0.setEndpoint(this.endpoint);
        r0.setMethod(HttpMethod.HEAD);
        r0.setBucketName(r5.getBucketName());
        r0.setObjectKey(r5.getObjectKey());
        canonicalizeRequestMessage(r0, r5);
        ExecutionContext r1 = new ExecutionContext(getInnerClient(), r5, this.applicationContext);
        if (r6 == null) goto L5;
        r1.setCompletedCallback(r6);
    L5:
        OSSRequestTask r7 = new OSSRequestTask(r0, new ResponseParsers.HeadObjectResponseParser(), r1, this.maxRetryCount);
        return OSSAsyncTask.wrapRequestTask(executorService.submit(r7), r1);
    }

    public OSSAsyncTask<ImagePersistResult> imageActionPersist(ImagePersistRequest r5, OSSCompletedCallback<ImagePersistRequest, ImagePersistResult> r6) {
        RequestMessage r0 = new RequestMessage();
        LinkedHashMap r1 = new LinkedHashMap();
        r1.put("x-oss-process", "");
        r0.setEndpoint(this.endpoint);
        r0.setMethod(HttpMethod.POST);
        r0.setBucketName(r5.mFromBucket);
        r0.setObjectKey(r5.mFromObjectkey);
        r0.setParameters(r1);
        r0.setStringBody(OSSUtils.buildImagePersistentBody(r5.mToBucketName, r5.mToObjectKey, r5.mAction));
        canonicalizeRequestMessage(r0, r5);
        ExecutionContext r2 = new ExecutionContext(getInnerClient(), r5, this.applicationContext);
        if (r6 == null) goto L5;
        r2.setCompletedCallback(r6);
    L5:
        OSSRequestTask r7 = new OSSRequestTask(r0, new ResponseParsers.ImagePersistResponseParser(), r2, this.maxRetryCount);
        return OSSAsyncTask.wrapRequestTask(executorService.submit(r7), r2);
    }

    public OSSAsyncTask<InitiateMultipartUploadResult> initMultipartUpload(InitiateMultipartUploadRequest r5, OSSCompletedCallback<InitiateMultipartUploadRequest, InitiateMultipartUploadResult> r6) {
        RequestMessage r0 = new RequestMessage();
        r0.setIsAuthorizationRequired(r5.isAuthorizationRequired());
        r0.setEndpoint(this.endpoint);
        r0.setMethod(HttpMethod.POST);
        r0.setBucketName(r5.getBucketName());
        r0.setObjectKey(r5.getObjectKey());
        r0.getParameters().put("uploads", "");
        if (r5.isSequential == false) goto L5;
        r0.getParameters().put("sequential", "");
    L5:
        OSSUtils.populateRequestMetadata(r0.getHeaders(), r5.getMetadata());
        canonicalizeRequestMessage(r0, r5);
        ExecutionContext r1 = new ExecutionContext(getInnerClient(), r5, this.applicationContext);
        if (r6 == null) goto L8;
        r1.setCompletedCallback(r6);
    L8:
        OSSRequestTask r7 = new OSSRequestTask(r0, new ResponseParsers.InitMultipartResponseParser(), r1, this.maxRetryCount);
        return OSSAsyncTask.wrapRequestTask(executorService.submit(r7), r1);
    }

    public OSSAsyncTask<ListBucketsResult> listBuckets(ListBucketsRequest r5, OSSCompletedCallback<ListBucketsRequest, ListBucketsResult> r6) {
        RequestMessage r0 = new RequestMessage();
        r0.setIsAuthorizationRequired(r5.isAuthorizationRequired());
        r0.setMethod(HttpMethod.GET);
        r0.setService(this.service);
        r0.setEndpoint(this.endpoint);
        canonicalizeRequestMessage(r0, r5);
        OSSUtils.populateListBucketRequestParameters(r5, r0.getParameters());
        ExecutionContext r1 = new ExecutionContext(getInnerClient(), r5, this.applicationContext);
        if (r6 == null) goto L5;
        r1.setCompletedCallback(r6);
    L5:
        OSSRequestTask r7 = new OSSRequestTask(r0, new ResponseParsers.ListBucketResponseParser(), r1, this.maxRetryCount);
        return OSSAsyncTask.wrapRequestTask(executorService.submit(r7), r1);
    }

    public OSSAsyncTask<ListMultipartUploadsResult> listMultipartUploads(ListMultipartUploadsRequest r5, OSSCompletedCallback<ListMultipartUploadsRequest, ListMultipartUploadsResult> r6) {
        RequestMessage r0 = new RequestMessage();
        r0.setIsAuthorizationRequired(r5.isAuthorizationRequired());
        r0.setEndpoint(this.endpoint);
        r0.setMethod(HttpMethod.GET);
        r0.setBucketName(r5.getBucketName());
        r0.getParameters().put("uploads", "");
        OSSUtils.populateListMultipartUploadsRequestParameters(r5, r0.getParameters());
        canonicalizeRequestMessage(r0, r5);
        ExecutionContext r1 = new ExecutionContext(getInnerClient(), r5, this.applicationContext);
        if (r6 == null) goto L5;
        r1.setCompletedCallback(r6);
    L5:
        OSSRequestTask r7 = new OSSRequestTask(r0, new ResponseParsers.ListMultipartUploadsResponseParser(), r1, this.maxRetryCount);
        return OSSAsyncTask.wrapRequestTask(executorService.submit(r7), r1);
    }

    public OSSAsyncTask<ListObjectsResult> listObjects(ListObjectsRequest r5, OSSCompletedCallback<ListObjectsRequest, ListObjectsResult> r6) {
        RequestMessage r0 = new RequestMessage();
        r0.setIsAuthorizationRequired(r5.isAuthorizationRequired());
        r0.setEndpoint(this.endpoint);
        r0.setMethod(HttpMethod.GET);
        r0.setBucketName(r5.getBucketName());
        canonicalizeRequestMessage(r0, r5);
        OSSUtils.populateListObjectsRequestParameters(r5, r0.getParameters());
        ExecutionContext r1 = new ExecutionContext(getInnerClient(), r5, this.applicationContext);
        if (r6 == null) goto L5;
        r1.setCompletedCallback(r6);
    L5:
        OSSRequestTask r7 = new OSSRequestTask(r0, new ResponseParsers.ListObjectsResponseParser(), r1, this.maxRetryCount);
        return OSSAsyncTask.wrapRequestTask(executorService.submit(r7), r1);
    }

    public OSSAsyncTask<ListPartsResult> listParts(ListPartsRequest r12, OSSCompletedCallback<ListPartsRequest, ListPartsResult> r13) {
        RequestMessage r0 = new RequestMessage();
        r0.setIsAuthorizationRequired(r12.isAuthorizationRequired());
        r0.setEndpoint(this.endpoint);
        r0.setMethod(HttpMethod.GET);
        r0.setBucketName(r12.getBucketName());
        r0.setObjectKey(r12.getObjectKey());
        r0.getParameters().put("uploadId", r12.getUploadId());
        Integer r1 = r12.getMaxParts();
        if (r1 != null) goto L5;
    L9:
        Integer r2 = r12.getPartNumberMarker();
        if (r2 != null) goto L12;
    L16:
        canonicalizeRequestMessage(r0, r12);
        ExecutionContext r3 = new ExecutionContext(getInnerClient(), r12, this.applicationContext);
        if (r13 == null) goto L20;
        r3.setCompletedCallback(r13);
    L20:
        return OSSAsyncTask.wrapRequestTask(executorService.submit(new OSSRequestTask(r0, new ResponseParsers.ListPartsResponseParser(), r3, this.maxRetryCount)), r3);
    L12:
        if (OSSUtils.checkParamRange(r2.intValue(), 0, false, 10000, true) == false) goto L15;
        r0.getParameters().put("part-number-marker", r2.toString());
        goto L16
    L15:
        throw new IllegalArgumentException("PartNumberMarkerOutOfRange: 10000");
    L5:
        if (OSSUtils.checkParamRange(r1.intValue(), 0, true, 1000, true) == false) goto L8;
        r0.getParameters().put("max-parts", r1.toString());
        goto L9
    L8:
        throw new IllegalArgumentException("MaxPartsOutOfRange: 1000");
    }

    public OSSAsyncTask<PutBucketLifecycleResult> putBucketLifecycle(PutBucketLifecycleRequest r5, OSSCompletedCallback<PutBucketLifecycleRequest, PutBucketLifecycleResult> r6) {
        RequestMessage r0 = new RequestMessage();
        LinkedHashMap r1 = new LinkedHashMap();
        r1.put("lifecycle", "");
        r0.setIsAuthorizationRequired(r5.isAuthorizationRequired());
        r0.setEndpoint(this.endpoint);
        r0.setMethod(HttpMethod.PUT);
        r0.setBucketName(r5.getBucketName());
        r0.setParameters(r1);
        r0.putBucketLifecycleRequestBodyMarshall(r5.getLifecycleRules());     // Catch: UnsupportedEncodingException -> L9
        canonicalizeRequestMessage(r0, r5);
        ExecutionContext r2 = new ExecutionContext(getInnerClient(), r5, this.applicationContext);
        if (r6 == null) goto L7;
        r2.setCompletedCallback(r6);
    L7:
        OSSRequestTask r7 = new OSSRequestTask(r0, new ResponseParsers.PutBucketLifecycleResponseParser(), r2, this.maxRetryCount);
        return OSSAsyncTask.wrapRequestTask(executorService.submit(r7), r2);
    L9:
        e = move-exception;
        e.printStackTrace();
        return null;
    }

    public OSSAsyncTask<PutBucketLoggingResult> putBucketLogging(PutBucketLoggingRequest r5, OSSCompletedCallback<PutBucketLoggingRequest, PutBucketLoggingResult> r6) {
        RequestMessage r0 = new RequestMessage();
        LinkedHashMap r1 = new LinkedHashMap();
        r1.put("logging", "");
        r0.setIsAuthorizationRequired(r5.isAuthorizationRequired());
        r0.setEndpoint(this.endpoint);
        r0.setMethod(HttpMethod.PUT);
        r0.setBucketName(r5.getBucketName());
        r0.setParameters(r1);
        r0.putBucketLoggingRequestBodyMarshall(r5.getTargetBucketName(), r5.getTargetPrefix());     // Catch: UnsupportedEncodingException -> L9
        canonicalizeRequestMessage(r0, r5);
        ExecutionContext r2 = new ExecutionContext(getInnerClient(), r5, this.applicationContext);
        if (r6 == null) goto L7;
        r2.setCompletedCallback(r6);
    L7:
        OSSRequestTask r7 = new OSSRequestTask(r0, new ResponseParsers.PutBucketLoggingResponseParser(), r2, this.maxRetryCount);
        return OSSAsyncTask.wrapRequestTask(executorService.submit(r7), r2);
    L9:
        e = move-exception;
        e.printStackTrace();
        return null;
    }

    public OSSAsyncTask<PutBucketRefererResult> putBucketReferer(PutBucketRefererRequest r5, OSSCompletedCallback<PutBucketRefererRequest, PutBucketRefererResult> r6) {
        RequestMessage r0 = new RequestMessage();
        LinkedHashMap r1 = new LinkedHashMap();
        r1.put("referer", "");
        r0.setIsAuthorizationRequired(r5.isAuthorizationRequired());
        r0.setEndpoint(this.endpoint);
        r0.setMethod(HttpMethod.PUT);
        r0.setBucketName(r5.getBucketName());
        r0.setParameters(r1);
        r0.putBucketRefererRequestBodyMarshall(r5.getReferers(), r5.isAllowEmpty());     // Catch: UnsupportedEncodingException -> L9
        canonicalizeRequestMessage(r0, r5);
        ExecutionContext r2 = new ExecutionContext(getInnerClient(), r5, this.applicationContext);
        if (r6 == null) goto L7;
        r2.setCompletedCallback(r6);
    L7:
        OSSRequestTask r7 = new OSSRequestTask(r0, new ResponseParsers.PutBucketRefererResponseParser(), r2, this.maxRetryCount);
        return OSSAsyncTask.wrapRequestTask(executorService.submit(r7), r2);
    L9:
        e = move-exception;
        e.printStackTrace();
        return null;
    }

    public OSSAsyncTask<PutObjectResult> putObject(PutObjectRequest r5, final OSSCompletedCallback<PutObjectRequest, PutObjectResult> r6) {
        OSSLog.logDebug(" Internal putObject Start ");
        RequestMessage r0 = new RequestMessage();
        r0.setIsAuthorizationRequired(r5.isAuthorizationRequired());
        r0.setEndpoint(this.endpoint);
        r0.setMethod(HttpMethod.PUT);
        r0.setBucketName(r5.getBucketName());
        r0.setObjectKey(r5.getObjectKey());
        if (r5.getUploadData() == null) goto L6;
        r0.setUploadData(r5.getUploadData());
    L6:
        if (r5.getUploadFilePath() == null) goto L9;
        r0.setUploadFilePath(r5.getUploadFilePath());
    L9:
        if (r5.getCallbackParam() == null) goto L12;
        r0.getHeaders().put("x-oss-callback", OSSUtils.populateMapToBase64JsonString(r5.getCallbackParam()));
    L12:
        if (r5.getCallbackVars() == null) goto L14;
        r0.getHeaders().put("x-oss-callback-var", OSSUtils.populateMapToBase64JsonString(r5.getCallbackVars()));
    L14:
        OSSLog.logDebug(" populateRequestMetadata ");
        OSSUtils.populateRequestMetadata(r0.getHeaders(), r5.getMetadata());
        OSSLog.logDebug(" canonicalizeRequestMessage ");
        canonicalizeRequestMessage(r0, r5);
        OSSLog.logDebug(" ExecutionContext ");
        ExecutionContext r1 = new ExecutionContext(getInnerClient(), r5, this.applicationContext);
        if (r6 == null) goto L18;
        r1.setCompletedCallback(new AnonymousClass4(this, r6));
    L18:
        if (r5.getRetryCallback() == null) goto L20;
        r1.setRetryCallback(r5.getRetryCallback());
    L20:
        r1.setProgressCallback(r5.getProgressCallback());
        OSSRequestTask r7 = new OSSRequestTask(r0, new ResponseParsers.PutObjectResponseParser(), r1, this.maxRetryCount);
        OSSLog.logDebug(" call OSSRequestTask ");
        return OSSAsyncTask.wrapRequestTask(executorService.submit(r7), r1);
    }

    public OSSAsyncTask<PutSymlinkResult> putSymlink(PutSymlinkRequest r5, OSSCompletedCallback<PutSymlinkRequest, PutSymlinkResult> r6) {
        RequestMessage r0 = new RequestMessage();
        LinkedHashMap r1 = new LinkedHashMap();
        r1.put("symlink", "");
        r0.setEndpoint(this.endpoint);
        r0.setMethod(HttpMethod.PUT);
        r0.setBucketName(r5.getBucketName());
        r0.setObjectKey(r5.getObjectKey());
        r0.setParameters(r1);
        if (OSSUtils.isEmptyString(r5.getTargetObjectName()) == true) goto L5;
        String r2 = HttpUtil.urlEncode(r5.getTargetObjectName(), "utf-8");
        r0.getHeaders().put("x-oss-symlink-target", r2);
    L5:
        OSSUtils.populateRequestMetadata(r0.getHeaders(), r5.getMetadata());
        canonicalizeRequestMessage(r0, r5);
        ExecutionContext r3 = new ExecutionContext(getInnerClient(), r5, this.applicationContext);
        if (r6 == null) goto L8;
        r3.setCompletedCallback(r6);
    L8:
        OSSRequestTask r7 = new OSSRequestTask(r0, new ResponseParsers.PutSymlinkResponseParser(), r3, this.maxRetryCount);
        return OSSAsyncTask.wrapRequestTask(executorService.submit(r7), r3);
    }

    public OSSAsyncTask<RestoreObjectResult> restoreObject(RestoreObjectRequest r5, OSSCompletedCallback<RestoreObjectRequest, RestoreObjectResult> r6) {
        RequestMessage r0 = new RequestMessage();
        LinkedHashMap r1 = new LinkedHashMap();
        r1.put("restore", "");
        r0.setEndpoint(this.endpoint);
        r0.setMethod(HttpMethod.POST);
        r0.setBucketName(r5.getBucketName());
        r0.setObjectKey(r5.getObjectKey());
        r0.setParameters(r1);
        canonicalizeRequestMessage(r0, r5);
        ExecutionContext r2 = new ExecutionContext(getInnerClient(), r5, this.applicationContext);
        if (r6 == null) goto L5;
        r2.setCompletedCallback(r6);
    L5:
        OSSRequestTask r7 = new OSSRequestTask(r0, new ResponseParsers.RestoreObjectResponseParser(), r2, this.maxRetryCount);
        return OSSAsyncTask.wrapRequestTask(executorService.submit(r7), r2);
    }

    public void setCredentialProvider(OSSCredentialProvider r1) {
        this.credentialProvider = r1;
    }

    public AppendObjectResult syncAppendObject(AppendObjectRequest r11) throws ClientException, ServiceException {
        AppendObjectResult r0 = (AppendObjectResult) appendObject(r11, null).getResult();
        if (r11.getCRC64() != OSSRequest.CRC64Config.YES) goto L5;
        boolean r1 = true;
    L7:
        if (r11.getInitCRC64() == null) goto L10;
        if (r1 == false) goto L10;
        r0.setClientCRC(Long.valueOf(CRC64.combine(r11.getInitCRC64().longValue(), r0.getClientCRC().longValue(), r0.getNextPosition() - r11.getPosition())));
    L10:
        checkCRC64(r11, r0);
        return r0;
    L5:
        r1 = false;
        goto L7
    }

    public CompleteMultipartUploadResult syncCompleteMultipartUpload(CompleteMultipartUploadRequest r4) throws ClientException, ServiceException {
        CompleteMultipartUploadResult r0 = (CompleteMultipartUploadResult) completeMultipartUpload(r4, null).getResult();
        if (r0.getServerCRC() == null) goto L5;
        r0.setClientCRC(Long.valueOf(calcObjectCRCFromParts(r4.getPartETags())));
    L5:
        checkCRC64(r4, r0);
        return r0;
    }

    public GetSymlinkResult syncGetSymlink(GetSymlinkRequest r2) throws ClientException, ServiceException {
        return (GetSymlinkResult) getSymlink(r2, null).getResult();
    }

    public PutObjectResult syncPutObject(PutObjectRequest r2) throws ClientException, ServiceException {
        PutObjectResult r0 = (PutObjectResult) putObject(r2, null).getResult();
        checkCRC64(r2, r0);
        return r0;
    }

    public PutSymlinkResult syncPutSymlink(PutSymlinkRequest r2) throws ClientException, ServiceException {
        return (PutSymlinkResult) putSymlink(r2, null).getResult();
    }

    public RestoreObjectResult syncRestoreObject(RestoreObjectRequest r2) throws ClientException, ServiceException {
        return (RestoreObjectResult) restoreObject(r2, null).getResult();
    }

    public UploadPartResult syncUploadPart(UploadPartRequest r2) throws ClientException, ServiceException {
        UploadPartResult r0 = (UploadPartResult) uploadPart(r2, null).getResult();
        checkCRC64(r2, r0);
        return r0;
    }

    public OSSAsyncTask<TriggerCallbackResult> triggerCallback(TriggerCallbackRequest r5, OSSCompletedCallback<TriggerCallbackRequest, TriggerCallbackResult> r6) {
        RequestMessage r0 = new RequestMessage();
        LinkedHashMap r1 = new LinkedHashMap();
        r1.put("x-oss-process", "");
        r0.setEndpoint(this.endpoint);
        r0.setMethod(HttpMethod.POST);
        r0.setBucketName(r5.getBucketName());
        r0.setObjectKey(r5.getObjectKey());
        r0.setParameters(r1);
        String r2 = OSSUtils.buildTriggerCallbackBody(r5.getCallbackParam(), r5.getCallbackVars());
        r0.setStringBody(r2);
        String r3 = BinaryUtil.calculateBase64Md5(r2.getBytes());
        r0.getHeaders().put("Content-MD5", r3);
        canonicalizeRequestMessage(r0, r5);
        ExecutionContext r4 = new ExecutionContext(getInnerClient(), r5, this.applicationContext);
        if (r6 == null) goto L5;
        r4.setCompletedCallback(r6);
    L5:
        OSSRequestTask r7 = new OSSRequestTask(r0, new ResponseParsers.TriggerCallbackResponseParser(), r4, this.maxRetryCount);
        return OSSAsyncTask.wrapRequestTask(executorService.submit(r7), r4);
    }

    public OSSAsyncTask<UploadPartResult> uploadPart(UploadPartRequest r5, final OSSCompletedCallback<UploadPartRequest, UploadPartResult> r6) {
        RequestMessage r0 = new RequestMessage();
        r0.setIsAuthorizationRequired(r5.isAuthorizationRequired());
        r0.setEndpoint(this.endpoint);
        r0.setMethod(HttpMethod.PUT);
        r0.setBucketName(r5.getBucketName());
        r0.setObjectKey(r5.getObjectKey());
        r0.getParameters().put("uploadId", r5.getUploadId());
        r0.getParameters().put("partNumber", String.valueOf(r5.getPartNumber()));
        r0.setUploadData(r5.getPartContent());
        if (r5.getMd5Digest() == null) goto L5;
        r0.getHeaders().put("Content-MD5", r5.getMd5Digest());
    L5:
        canonicalizeRequestMessage(r0, r5);
        ExecutionContext r1 = new ExecutionContext(getInnerClient(), r5, this.applicationContext);
        if (r6 == null) goto L8;
        r1.setCompletedCallback(new AnonymousClass6(this, r6));
    L8:
        r1.setProgressCallback(r5.getProgressCallback());
        OSSRequestTask r7 = new OSSRequestTask(r0, new ResponseParsers.UploadPartResponseParser(), r1, this.maxRetryCount);
        return OSSAsyncTask.wrapRequestTask(executorService.submit(r7), r1);
    }
}
