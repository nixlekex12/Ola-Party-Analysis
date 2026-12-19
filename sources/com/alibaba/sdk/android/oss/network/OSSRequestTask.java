package com.alibaba.sdk.android.oss.network;

import com.alibaba.sdk.android.oss.ClientException;
import com.alibaba.sdk.android.oss.ServiceException;
import com.alibaba.sdk.android.oss.common.HttpMethod;
import com.alibaba.sdk.android.oss.common.OSSLog;
import com.alibaba.sdk.android.oss.common.utils.CRC64;
import com.alibaba.sdk.android.oss.common.utils.DateUtil;
import com.alibaba.sdk.android.oss.common.utils.OSSUtils;
import com.alibaba.sdk.android.oss.internal.OSSRetryHandler;
import com.alibaba.sdk.android.oss.internal.OSSRetryType;
import com.alibaba.sdk.android.oss.internal.RequestMessage;
import com.alibaba.sdk.android.oss.internal.ResponseMessage;
import com.alibaba.sdk.android.oss.internal.ResponseParser;
import com.alibaba.sdk.android.oss.internal.ResponseParsers;
import com.alibaba.sdk.android.oss.model.GetObjectRequest;
import com.alibaba.sdk.android.oss.model.ListBucketsRequest;
import com.alibaba.sdk.android.oss.model.OSSRequest;
import com.alibaba.sdk.android.oss.model.OSSResult;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.zip.CheckedInputStream;
import okhttp3.Call;
import okhttp3.Headers;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

/* JADX INFO: loaded from: classes.dex */
public class OSSRequestTask<T extends OSSResult> implements Callable<T> {
    private OkHttpClient client;
    private ExecutionContext context;
    private int currentRetryCount;
    private RequestMessage message;
    private ResponseParser<T> responseParser;
    private OSSRetryHandler retryHandler;

    /* JADX INFO: renamed from: com.alibaba.sdk.android.oss.network.OSSRequestTask$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$alibaba$sdk$android$oss$common$HttpMethod = null;

        static {
            int[] r0 = new int[HttpMethod.values().length];
            $SwitchMap$com$alibaba$sdk$android$oss$common$HttpMethod = r0;
            r0[HttpMethod.POST.ordinal()] = 1;     // Catch: NoSuchFieldError -> L9
        L14:
            $SwitchMap$com$alibaba$sdk$android$oss$common$HttpMethod[HttpMethod.PUT.ordinal()] = 2;     // Catch: NoSuchFieldError -> L10
        L18:
            $SwitchMap$com$alibaba$sdk$android$oss$common$HttpMethod[HttpMethod.GET.ordinal()] = 3;     // Catch: NoSuchFieldError -> L11
        L22:
            $SwitchMap$com$alibaba$sdk$android$oss$common$HttpMethod[HttpMethod.HEAD.ordinal()] = 4;     // Catch: NoSuchFieldError -> L12
        L16:
            $SwitchMap$com$alibaba$sdk$android$oss$common$HttpMethod[HttpMethod.DELETE.ordinal()] = 5;     // Catch: NoSuchFieldError -> L13
            return;
        }
    }

    public OSSRequestTask(RequestMessage r1, ResponseParser r2, ExecutionContext r3, int r4) {
        this.responseParser = r2;
        this.message = r1;
        this.context = r3;
        this.client = r3.getClient();
        this.retryHandler = new OSSRetryHandler(r4);
    }

    private ResponseMessage buildResponseMessage(RequestMessage r6, Response r7) {
        ResponseMessage r0 = new ResponseMessage();
        r0.setRequest(r6);
        r0.setResponse(r7);
        HashMap r8 = new HashMap();
        Headers r1 = r7.headers();
        int r2 = 0;
    L4:
        if (r2 >= r1.size()) goto L6;
        r8.put(r1.name(r2), r1.value(r2));
        r2 = r2 + 1;
        goto L4
    L6:
        r0.setHeaders(r8);
        r0.setStatusCode(r7.code());
        r0.setContentLength(r7.body().contentLength());
        r0.setContent(r7.body().byteStream());
        return r0;
    }

    @Override // java.util.concurrent.Callable
    public T call() throws Exception {
    L76:
        e = e;
        Call r3 = null;
        Request r4 = null;
    L78:
        OSSLog.logError("Encounter local execpiton: " + e.toString());
        if (OSSLog.isEnableLog() == false) goto L81;
        e.printStackTrace();
    L81:
        Exception r5 = new ClientException(e.getMessage(), e);
        ResponseMessage r0 = null;
    L82:
        if (r5 == null) goto L84;
    L88:
        if (r5 == null) goto L137;
    L95:
        if (r3 == null) goto L99;
        if (r3.isCanceled() == false) goto L99;
    L100:
        r5 = new ClientException("Task is cancelled!", r5.getCause(), Boolean.TRUE);
    L101:
        OSSRetryType r6 = this.retryHandler.shouldRetry(r5, this.currentRetryCount);
        OSSLog.logError("[run] - retry, retry type: " + r6);
        if (r6 != OSSRetryType.OSSRetryTypeShouldRetry) goto L113;
        this.currentRetryCount++;
        if (this.context.getRetryCallback() == null) goto L133;
        this.context.getRetryCallback().onRetryCallback();
    L133:
        Thread.sleep(this.retryHandler.timeInterval(this.currentRetryCount, r6));     // Catch: InterruptedException -> L108
    L111:
        return (T) call();
    L108:
        e = move-exception;
        Thread.currentThread().interrupt();
        e.printStackTrace();
        goto L111
    L113:
        if (r6 != OSSRetryType.OSSRetryTypeShouldFixedTimeSkewedAndRetry) goto L125;
        if (r0 == null) goto L119;
        String r1 = (String) r0.getHeaders().get("Date");
        DateUtil.setCurrentServerTime(DateUtil.parseRfc822Date(r1).getTime());     // Catch: Exception -> L118
        this.message.getHeaders().put("Date", r1);     // Catch: Exception -> L118
    L118:
        OSSLog.logError("[error] - synchronize time, reponseDate:" + r1);
    L119:
        this.currentRetryCount++;
        if (this.context.getRetryCallback() == null) goto L123;
        this.context.getRetryCallback().onRetryCallback();
    L123:
        return (T) call();
    L125:
        if ((r5 instanceof ClientException) == false) goto L130;
        if (this.context.getCompletedCallback() == null) goto L146;
        this.context.getCompletedCallback().onFailure(this.context.getRequest(), (ClientException) r5, null);
        throw r5;
    L146:
        throw r5;
    L130:
        if (this.context.getCompletedCallback() == null) goto L148;
        this.context.getCompletedCallback().onFailure(this.context.getRequest(), null, (ServiceException) r5);
        throw r5;
    L148:
        throw r5;
    L99:
        if (this.context.getCancellationHandler().isCancelled() == false) goto L101;
    L137:
        T r7 = (T) this.responseParser.parse(r0);
        if (this.context.getCompletedCallback() == null) goto L92;
        this.context.getCompletedCallback().onSuccess(this.context.getRequest(), r7);     // Catch: IOException -> L93
    L92:
        return r7;
    L93:
        e = move-exception;
        r5 = new ClientException(e.getMessage(), e);
        goto L95
    L84:
        if (r0.getStatusCode() != 203) goto L86;
    L87:
        r5 = ResponseParsers.parseResponseErrorXML(r0, r4.method().equals("HEAD"));
        goto L95
    L86:
        if (r0.getStatusCode() < 300) goto L88;
    L4:
        if (this.context.getApplicationContext() == null) goto L6;
        OSSLog.logInfo(OSSUtils.buildBaseLogInfo(this.context.getApplicationContext()));     // Catch: Exception -> L76
    L6:
        OSSLog.logDebug("[call] - ");     // Catch: Exception -> L76
        OSSRequest r8 = this.context.getRequest();     // Catch: Exception -> L76
        OSSUtils.ensureRequestValid(r8, this.message);     // Catch: Exception -> L76
        OSSUtils.signRequest(this.message);     // Catch: Exception -> L76
        if (this.context.getCancellationHandler().isCancelled() == true) goto L75;
        Request.Builder r9 = new Request.Builder();     // Catch: Exception -> L76
        if ((r8 instanceof ListBucketsRequest) == false) goto L11;
        String r10 = this.message.buildOSSServiceURL();     // Catch: Exception -> L76
    L12:
        Request.Builder r11 = r9.url(r10);     // Catch: Exception -> L76
        Iterator r12 = this.message.getHeaders().keySet().iterator();     // Catch: Exception -> L76
    L14:
        if (r12.hasNext() == false) goto L16;
        String r13 = (String) r12.next();     // Catch: Exception -> L76
        r11 = r11.addHeader(r13, (String) this.message.getHeaders().get(r13));     // Catch: Exception -> L76
        goto L14
    L16:
        String r14 = (String) this.message.getHeaders().get("Content-Type");     // Catch: Exception -> L76
        OSSLog.logDebug("request method = " + this.message.getMethod());     // Catch: Exception -> L76
        int r15 = AnonymousClass1.$SwitchMap$com$alibaba$sdk$android$oss$common$HttpMethod[this.message.getMethod().ordinal()];     // Catch: Exception -> L76
        if (r15 != 1) goto L19;
    L30:
        if (r14 == null) goto L32;
        boolean r16 = true;
    L33:
        OSSUtils.assertTrue(r16, "Content type can't be null when upload!");     // Catch: Exception -> L76
        if (this.message.getUploadData() == null) goto L38;
        InputStream r17 = new ByteArrayInputStream(this.message.getUploadData());     // Catch: Exception -> L76
        long r18 = this.message.getUploadData().length;     // Catch: Exception -> L76
    L36:
        long r19 = r18;
        String r20 = null;
    L48:
        if (r17 != null) goto L50;
        if (r20 == null) goto L55;
        r11 = r11.method(this.message.getMethod().toString(), RequestBody.create(MediaType.parse(r14), r20.getBytes("UTF-8")));     // Catch: Exception -> L76
    L56:
        r4 = r11.build();     // Catch: Exception -> L76
    L72:
        e = e;
        r3 = null;
        goto L78
    L58:
        if ((r8 instanceof GetObjectRequest) == false) goto L60;
        this.client = NetworkProgressHelper.addProgressResponseListener(this.client, this.context);     // Catch: Exception -> L72
        OSSLog.logDebug("getObject");     // Catch: Exception -> L72
    L60:
        r3 = this.client.newCall(r4);     // Catch: Exception -> L72
        this.context.getCancellationHandler().setCall(r3);     // Catch: Exception -> L70
        Response r21 = r3.execute();     // Catch: Exception -> L70
        if (OSSLog.isEnableLog() == false) goto L68;
        Map<String, List<String>> r22 = r21.headers().toMultimap();     // Catch: Exception -> L70
        StringBuilder r23 = new StringBuilder();     // Catch: Exception -> L70
        r23.append("response:---------------------\n");     // Catch: Exception -> L70
        r23.append("response code: " + r21.code() + " for url: " + r4.url() + "\n");     // Catch: Exception -> L70
        Iterator<String> r24 = r22.keySet().iterator();     // Catch: Exception -> L70
    L65:
        if (r24.hasNext() == false) goto L67;
        String r110 = r24.next();     // Catch: Exception -> L70
        r23.append("responseHeader [" + r110 + "]: ");     // Catch: Exception -> L70
        StringBuilder r111 = new StringBuilder();     // Catch: Exception -> L70
        r111.append(r22.get(r110).get(0));     // Catch: Exception -> L70
        r111.append("\n");     // Catch: Exception -> L70
        r23.append(r111.toString());     // Catch: Exception -> L70
        goto L65
    L67:
        OSSLog.logDebug(r23.toString());     // Catch: Exception -> L70
    L68:
        r0 = buildResponseMessage(this.message, r21);     // Catch: Exception -> L70
        r5 = null;
    L70:
        e = e;
        goto L78
    L55:
        r11 = r11.method(this.message.getMethod().toString(), RequestBody.create(null, new byte[0]));     // Catch: Exception -> L76
        goto L56
    L50:
        if (this.message.isCheckCRC64() == false) goto L52;
        r17 = new CheckedInputStream(r17, new CRC64());     // Catch: Exception -> L76
    L52:
        this.message.setContent(r17);     // Catch: Exception -> L76
        this.message.setContentLength(r19);     // Catch: Exception -> L76
        r11 = r11.method(this.message.getMethod().toString(), NetworkProgressHelper.addProgressRequestBody(r17, r19, r14, this.context));     // Catch: Exception -> L76
        goto L56
    L38:
        if (this.message.getUploadFilePath() == null) goto L45;
        File r25 = new File(this.message.getUploadFilePath());     // Catch: Exception -> L76
        FileInputStream r112 = new FileInputStream(r25);     // Catch: Exception -> L76
        r19 = r25.length();     // Catch: Exception -> L76
        if (r19 <= 0) goto L43;
        r20 = null;
        r17 = r112;
        goto L48
    L43:
        throw new ClientException("the length of file is 0!");     // Catch: Exception -> L76
    L45:
        if (this.message.getContent() == null) goto L47;
        r17 = this.message.getContent();     // Catch: Exception -> L76
        r18 = this.message.getContentLength();     // Catch: Exception -> L76
        goto L36
    L47:
        r19 = 0;
        r20 = this.message.getStringBody();     // Catch: Exception -> L76
        r17 = null;
        goto L48
    L32:
        r16 = false;
        goto L33
    L19:
        if (r15 == 2) goto L30;
        if (r15 != 3) goto L23;
        r11 = r11.get();     // Catch: Exception -> L76
        goto L56
    L23:
        if (r15 != 4) goto L25;
        r11 = r11.head();     // Catch: Exception -> L76
        goto L56
    L25:
        if (r15 != 5) goto L56;
        r11 = r11.delete();     // Catch: Exception -> L76
        goto L56
    L11:
        r10 = this.message.buildCanonicalURL();     // Catch: Exception -> L76
        goto L12
    L75:
        throw new InterruptedIOException("This task is cancelled!");     // Catch: Exception -> L76
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() throws Exception {
        return call();
    }
}
