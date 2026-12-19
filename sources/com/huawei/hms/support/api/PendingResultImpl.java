package com.huawei.hms.support.api;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Pair;
import com.huawei.hms.adapter.BaseAdapter;
import com.huawei.hms.common.internal.TransactionIdCreater;
import com.huawei.hms.core.aidl.AbstractMessageEntity;
import com.huawei.hms.core.aidl.IMessageEntity;
import com.huawei.hms.support.api.client.ApiClient;
import com.huawei.hms.support.api.client.InnerPendingResult;
import com.huawei.hms.support.api.client.Result;
import com.huawei.hms.support.api.client.ResultCallback;
import com.huawei.hms.support.api.client.Status;
import com.huawei.hms.support.api.client.SubAppInfo;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.huawei.hms.support.api.transport.DatagramTransport;
import com.huawei.hms.support.gentyref.GenericTypeReflector;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.huawei.hms.support.hianalytics.HiAnalyticsUtil;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.Util;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public abstract class PendingResultImpl<R extends Result, T extends IMessageEntity> extends InnerPendingResult<R> {
    private static final String TAG = "PendingResultImpl";
    private WeakReference<ApiClient> api;
    private CountDownLatch countLatch;
    private boolean isNeedReport;
    private R result;
    private String transId;
    protected DatagramTransport transport;
    private String url;

    class a implements DatagramTransport.a {
        final /* synthetic */ PendingResultImpl a;

        a(PendingResultImpl r1) {
            this.a = r1;
        }

        @Override // com.huawei.hms.support.api.transport.DatagramTransport.a
        public void a(int r2, IMessageEntity r3) {
            PendingResultImpl.access$000(this.a, r2, r3);
            PendingResultImpl.access$100(this.a).countDown();
        }
    }

    class b implements DatagramTransport.a {
        final /* synthetic */ AtomicBoolean a;
        final /* synthetic */ PendingResultImpl b;

        b(PendingResultImpl r1, AtomicBoolean r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.huawei.hms.support.api.transport.DatagramTransport.a
        public void a(int r2, IMessageEntity r3) {
            if (this.a.get() == true) goto L5;
            PendingResultImpl.access$000(this.b, r2, r3);
        L5:
            PendingResultImpl.access$100(this.b).countDown();
        }
    }

    class c implements DatagramTransport.a {
        final /* synthetic */ d a;
        final /* synthetic */ ResultCallback b;
        final /* synthetic */ PendingResultImpl c;

        c(PendingResultImpl r1, d r2, ResultCallback r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.huawei.hms.support.api.transport.DatagramTransport.a
        public void a(int r2, IMessageEntity r3) {
            PendingResultImpl.access$000(this.c, r2, r3);
            this.a.a(this.b, PendingResultImpl.access$200(this.c));
        }
    }

    protected static class d<R extends Result> extends Handler {
        public d(Looper r1) {
            super(r1);
        }

        public void a(ResultCallback<? super R> r2, R r3) {
            sendMessage(obtainMessage(1, new Pair(r2, r3)));
        }

        /* JADX WARN: Multi-variable type inference failed */
        protected void b(ResultCallback<? super R> r1, R r2) {
            r1.onResult(r2);
        }

        @Override // android.os.Handler
        public void handleMessage(Message r3) {
            if (r3.what != 1) goto L7;
            Pair r4 = (Pair) r3.obj;
            b((ResultCallback) r4.first, (Result) r4.second);
            return;
        }
    }

    public PendingResultImpl(ApiClient r8, String r9, IMessageEntity r10) {
        this.transport = null;
        this.result = null;
        this.url = null;
        this.transId = null;
        this.isNeedReport = true;
        init(r8, r9, r10, getResponseType(), 0);
    }

    public PendingResultImpl(ApiClient r8, String r9, IMessageEntity r10, int r11) {
        this.transport = null;
        this.result = null;
        this.url = null;
        this.transId = null;
        this.isNeedReport = true;
        init(r8, r9, r10, getResponseType(), r11);
    }

    public PendingResultImpl(ApiClient r8, String r9, IMessageEntity r10, Class<T> r11) {
        this.transport = null;
        this.result = null;
        this.url = null;
        this.transId = null;
        this.isNeedReport = true;
        init(r8, r9, r10, r11, 0);
    }

    static /* synthetic */ void access$000(PendingResultImpl r0, int r1, IMessageEntity r2) {
        r0.setResult(r1, r2);
    }

    static /* synthetic */ CountDownLatch access$100(PendingResultImpl r0) {
        return r0.countLatch;
    }

    static /* synthetic */ Result access$200(PendingResultImpl r0) {
        return r0.result;
    }

    private void biReportEvent(int r5, int r6) {
        HMSLog.i(TAG, "biReportEvent ====== ");
        ApiClient r0 = this.api.get();
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.url != null) goto L7;
        return;
    L7:
        if (HiAnalyticsUtil.getInstance().hasError(r0.getContext()) == true) goto L33;
        HashMap r1 = new HashMap();
        r1.put("package", r0.getPackageName());
        r1.put(HiAnalyticsConstant.HaKey.BI_KEY_BASE_VERSION, "6.5.0.300");
        if (r6 != 1) goto L12;
        r1.put(HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION, HiAnalyticsConstant.Direction.REQUEST);
    L17:
        r1.put("version", "0");
        String r7 = Util.getAppId(r0.getContext());
        if (TextUtils.isEmpty(r7) == false) goto L22;
        SubAppInfo r8 = r0.getSubAppInfo();
        if (r8 == null) goto L22;
        r7 = r8.getSubAppID();
    L22:
        r1.put(HiAnalyticsConstant.HaKey.BI_KEY_APPID, r7);
        if (TextUtils.isEmpty(this.transId) == false) goto L25;
        String r9 = TransactionIdCreater.getId(r7, this.url);
        this.transId = r9;
        r1.put(HiAnalyticsConstant.HaKey.BI_KEY_TRANSID, r9);
    L26:
        String[] r10 = this.url.split("\\.");
        if (r10.length < 2) goto L29;
        r1.put("service", r10[0]);
        r1.put("apiName", r10[1]);
    L29:
        r1.put("callTime", String.valueOf(System.currentTimeMillis()));
        r1.put(HiAnalyticsConstant.HaKey.BI_KEY_PHONETYPE, Util.getSystemProperties("ro.logsystem.usertype", ""));
        HiAnalyticsUtil.getInstance().onEvent(r0.getContext(), HiAnalyticsConstant.HMS_SDK_BASE_CALL_AIDL, r1);
        return;
    L25:
        r1.put(HiAnalyticsConstant.HaKey.BI_KEY_TRANSID, this.transId);
        this.transId = null;
        goto L26
    L12:
        r1.put(HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION, HiAnalyticsConstant.Direction.RESPONSE);
        r1.put("result", String.valueOf(r5));
        R r11 = this.result;
        if (r11 == null) goto L17;
        if (r11.getStatus() == null) goto L17;
        r1.put(HiAnalyticsConstant.HaKey.BI_KEY_RESULT, String.valueOf(this.result.getStatus().getStatusCode()));
        goto L17
    }

    private void init(ApiClient r9, String r10, IMessageEntity r11, Class<T> r12, int r13) {
        HMSLog.i(TAG, "init uri:" + r10);
        this.url = r10;
        if (r9 != null) goto L6;
        HMSLog.e(TAG, "client is null");
        return;
    L6:
        this.api = new WeakReference(r9);
        this.countLatch = new CountDownLatch(1);
        this.transport = (DatagramTransport) Class.forName(r9.getTransportName()).getConstructor(new Class[]{String.class, IMessageEntity.class, Class.class, Integer.TYPE}).newInstance(new Object[]{r10, r11, r12, Integer.valueOf(r13)});     // Catch: ClassNotFoundException -> L9 NoSuchMethodException -> L11 InvocationTargetException -> L13 IllegalArgumentException -> L15 IllegalAccessException -> L17 Throwable -> L19
        return;
    L19:
        e = move-exception;
        HMSLog.e(TAG, "gen transport error:" + e.getMessage());
        throw new IllegalStateException("Instancing transport exception, " + e.getMessage(), e);
    }

    private void setResult(int r9, IMessageEntity r10) {
        HMSLog.i(TAG, "setResult:" + r9);
        if ((r10 instanceof AbstractMessageEntity) == false) goto L5;
        Status r0 = ((AbstractMessageEntity) r10).getCommonStatus();
    L6:
        if (r9 != 0) goto L8;
        R r11 = (R) onComplete(r10);
    L9:
        this.result = r11;
        if (this.isNeedReport == false) goto L12;
        biReportEvent(r9, 2);
    L12:
        R r12 = this.result;
        if (r12 == null) goto L26;
        Status r13 = r12.getStatus();
        if (r13 == null) goto L27;
        if (r0 == null) goto L28;
        int r14 = r13.getStatusCode();
        String r2 = r13.getStatusMessage();
        int r3 = r0.getStatusCode();
        String r1 = r0.getStatusMessage();
        if (r14 == r3) goto L21;
        HMSLog.e(TAG, "rstStatus code (" + r14 + ") is not equal commonStatus code (" + r3 + ")");
        HMSLog.e(TAG, "rstStatus msg (" + r2 + ") is not equal commonStatus msg (" + r1 + ")");
        return;
    L21:
        if (TextUtils.isEmpty(r2) == true) goto L23;
        return;
    L23:
        if (TextUtils.isEmpty(r1) == true) goto L31;
        HMSLog.i(TAG, "rstStatus msg (" + r2 + ") is not equal commonStatus msg (" + r1 + ")");
        this.result.setStatus(new Status(r14, r1, r13.getResolution()));
        return;
    L31:
        return;
    L28:
        return;
    L27:
        return;
    L26:
        return;
    L8:
        r11 = (R) onError(r9);
        goto L9
    L5:
        r0 = null;
        goto L6
    }

    @Override // com.huawei.hms.support.api.client.PendingResult
    public final R await() {
        HMSLog.i(TAG, "await");
        if (Looper.myLooper() != Looper.getMainLooper()) goto L5;
        HMSLog.e(TAG, "await in main thread");
        throw new IllegalStateException("await must not be called on the UI thread");
    L5:
        return (R) awaitOnAnyThread();
    }

    @Override // com.huawei.hms.support.api.client.PendingResult
    public R await(long r4, TimeUnit r6) {
        HMSLog.i(TAG, "await timeout:" + r4 + " unit:" + r6.toString());
        if (Looper.myLooper() != Looper.getMainLooper()) goto L5;
        HMSLog.i(TAG, "await in main thread");
        throw new IllegalStateException("await must not be called on the UI thread");
    L5:
        return (R) awaitOnAnyThread(r4, r6);
    }

    @Override // com.huawei.hms.support.api.client.InnerPendingResult
    public final R awaitOnAnyThread() {
        HMSLog.i(TAG, "awaitOnAnyThread");
        WeakReference<ApiClient> r1 = this.api;
        if (r1 != null) goto L7;
        String r2 = "api is null";
    L5:
        HMSLog.e(TAG, r2);
        setResult(CommonCode.ErrorCode.CLIENT_API_INVALID, null);
        return this.result;
    L7:
        ApiClient r3 = r1.get();
        if (checkApiClient(r3) == true) goto L11;
        r2 = "client invalid";
        goto L5
    L11:
        if (this.isNeedReport == false) goto L13;
        biReportEvent(0, 1);
    L13:
        this.transport.send(r3, new a(this));
        this.countLatch.await();     // Catch: InterruptedException -> L16
    L18:
        return this.result;
    L16:
        HMSLog.e(TAG, "await in anythread InterruptedException");
        setResult(CommonCode.ErrorCode.INTERNAL_ERROR, null);
        goto L18
    }

    @Override // com.huawei.hms.support.api.client.InnerPendingResult
    public final R awaitOnAnyThread(long r8, TimeUnit r10) {
        HMSLog.i(TAG, "awaitOnAnyThread timeout:" + r8 + " unit:" + r10.toString());
        WeakReference<ApiClient> r0 = this.api;
        if (r0 != null) goto L7;
        String r9 = "api is null";
    L5:
        HMSLog.e(TAG, r9);
        setResult(CommonCode.ErrorCode.CLIENT_API_INVALID, null);
        return this.result;
    L7:
        ApiClient r1 = r0.get();
        if (checkApiClient(r1) == true) goto L10;
        r9 = "client invalid";
        goto L5
    L10:
        AtomicBoolean r2 = new AtomicBoolean();
        if (this.isNeedReport == false) goto L13;
        biReportEvent(0, 1);
    L13:
        this.transport.post(r1, new b(this, r2));
    L18:
        HMSLog.e(TAG, "awaitOnAnyThread InterruptedException");
        setResult(CommonCode.ErrorCode.INTERNAL_ERROR, null);
    L20:
        return this.result;
    L15:
        if (this.countLatch.await(r8, r10) == true) goto L20;
        r2.set(true);     // Catch: InterruptedException -> L18
        setResult(CommonCode.ErrorCode.EXECUTE_TIMEOUT, null);     // Catch: InterruptedException -> L18
        goto L20
    }

    @Override // com.huawei.hms.support.api.client.PendingResult
    @Deprecated
    public void cancel() {
    }

    protected boolean checkApiClient(ApiClient r1) {
        return true;
    }

    protected Class<T> getResponseType() {
        Type r0 = getClass().getGenericSuperclass();
        if (r0 == null) goto L8;
        Type r1 = ((ParameterizedType) r0).getActualTypeArguments()[1];
        if (r1 != null) goto L7;
        return null;
    L7:
        return (Class) r1;
    L8:
        return null;
    }

    @Override // com.huawei.hms.support.api.client.PendingResult
    @Deprecated
    public boolean isCanceled() {
        return false;
    }

    public abstract R onComplete(T r1);

    protected R onError(int r4) {
        Type r0 = getClass().getGenericSuperclass();
        if (r0 == null) goto L5;
        Type r1 = ((ParameterizedType) r0).getActualTypeArguments()[0];
    L6:
        if (r1 == null) goto L8;
        Class<?> r2 = GenericTypeReflector.getType(r1);
    L9:
        if (r2 == null) goto L16;
        R r3 = (R) r2.newInstance();     // Catch: Exception -> L12
        this.result = r3;     // Catch: Exception -> L12
        r3.setStatus(new Status(r4));     // Catch: Exception -> L12
    L12:
        e = move-exception;
        HMSLog.e(TAG, "on Error:" + e.getMessage());
        return null;
    L16:
        return this.result;
    L8:
        r2 = null;
        goto L9
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.huawei.hms.support.api.client.PendingResult
    public final void setResultCallback(Looper r6, ResultCallback<R> r7) {
        HMSLog.i(TAG, "setResultCallback");
        if (r6 != null) goto L5;
        r6 = Looper.myLooper();
    L5:
        d r1 = new d(r6);
        WeakReference<ApiClient> r8 = this.api;
        if (r8 != null) goto L9;
        HMSLog.e(TAG, "api is null");
        setResult(CommonCode.ErrorCode.CLIENT_API_INVALID, null);
        return;
    L9:
        ApiClient r9 = r8.get();
        if (checkApiClient(r9) == true) goto L14;
        HMSLog.e(TAG, "client is invalid");
        setResult(CommonCode.ErrorCode.CLIENT_API_INVALID, null);
        r1.a(r7, this.result);
        return;
    L14:
        if (this.isNeedReport == false) goto L16;
        biReportEvent(0, 1);
    L16:
        this.transport.post(r9, new c(this, r1, r7));
    }

    @Override // com.huawei.hms.support.api.client.PendingResult
    public void setResultCallback(ResultCallback<R> r2) {
        this.isNeedReport = !(r2 instanceof BaseAdapter.BaseRequestResultCallback);
        setResultCallback(Looper.getMainLooper(), r2);
    }

    @Override // com.huawei.hms.support.api.client.PendingResult
    @Deprecated
    public void setResultCallback(ResultCallback<R> r1, long r2, TimeUnit r4) {
        setResultCallback(r1);
    }
}
