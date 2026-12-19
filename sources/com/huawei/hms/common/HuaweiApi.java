package com.huawei.hms.common;

import android.app.Activity;
import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import com.huawei.hmf.tasks.Task;
import com.huawei.hmf.tasks.TaskCompletionSource;
import com.huawei.hms.adapter.BinderAdapter;
import com.huawei.hms.api.Api;
import com.huawei.hms.api.Api.ApiOptions;
import com.huawei.hms.api.ConnectionResult;
import com.huawei.hms.common.internal.AbstractClientBuilder;
import com.huawei.hms.common.internal.AnyClient;
import com.huawei.hms.common.internal.BaseHmsClient;
import com.huawei.hms.common.internal.BindResolveClients;
import com.huawei.hms.common.internal.ClientSettings;
import com.huawei.hms.common.internal.HmsClient;
import com.huawei.hms.common.internal.RequestHeader;
import com.huawei.hms.common.internal.RequestManager;
import com.huawei.hms.common.internal.ResolveClientBean;
import com.huawei.hms.common.internal.ResponseHeader;
import com.huawei.hms.common.internal.TaskApiCall;
import com.huawei.hms.common.internal.TaskApiCallWrapper;
import com.huawei.hms.common.internal.TransactionIdCreater;
import com.huawei.hms.core.aidl.IAIDLInvoke;
import com.huawei.hms.support.api.client.Status;
import com.huawei.hms.support.api.client.SubAppInfo;
import com.huawei.hms.support.api.entity.auth.Scope;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.huawei.hms.support.hianalytics.b;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.Checker;
import com.huawei.hms.utils.HMSBIInitializer;
import com.huawei.hms.utils.HMSPackageManager;
import com.huawei.hms.utils.Util;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class HuaweiApi<TOption extends Api.ApiOptions> {
    private static final String TAG = "HuaweiApi";
    private int apiLevel;
    private String innerHmsPkg;
    private boolean isFirstReqSent;
    private boolean isUseInnerHms;
    private WeakReference<Activity> mActivity;
    private String mAppID;
    private AbstractClientBuilder<?, TOption> mClientBuilder;
    private Context mContext;
    private String mHostAppid;
    private Context mHostContext;
    private int mKitSdkVersion;
    private TOption mOption;
    private SubAppInfo mSubAppInfo;
    private RequestManager requestManager;

    public static class RequestHandler<OptionsT extends Api.ApiOptions> implements BaseHmsClient.ConnectionCallbacks, BaseHmsClient.OnConnectionFailedListener {
        private final Queue<TaskApiCallbackWrapper> callbackRunQueue;
        public final Queue<TaskApiCallbackWrapper> callbackWaitQueue;
        private final HuaweiApi<OptionsT> mApi;
        private final AnyClient mClient;
        private ConnectionResult mConnectionResult;
        private ResolveClientBean mResolveClientBean;

        RequestHandler(HuaweiApi<OptionsT> r2) {
            this.callbackWaitQueue = new LinkedList();
            this.callbackRunQueue = new LinkedList();
            this.mApi = r2;
            this.mClient = r2.getClient(RequestManager.getHandler().getLooper(), this);
            this.mConnectionResult = null;
        }

        static /* synthetic */ HuaweiApi access$100(RequestHandler r0) {
            return r0.mApi;
        }

        static /* synthetic */ AnyClient access$200(RequestHandler r0) {
            return r0.mClient;
        }

        static /* synthetic */ Queue access$500(RequestHandler r0) {
            return r0.callbackRunQueue;
        }

        static /* synthetic */ void access$600(RequestHandler r0, ConnectionResult r1) {
            r0.innerConnectionFailed(r1);
        }

        static /* synthetic */ void access$700(RequestHandler r0) {
            r0.innerConnected();
        }

        static /* synthetic */ void access$800(RequestHandler r0) {
            r0.innerConnectionSuspended();
        }

        private String errorReason(ConnectionResult r5) {
            boolean r0 = Util.isAvailableLibExist(this.mApi.getContext());
            int r6 = r5.getErrorCode();
            if (r0 == false) goto L21;
            if (r6 != (-1)) goto L6;
        L27:
            return "get update result, but has other error codes";
        L6:
            if (r6 == 3) goto L20;
            if (r6 == 8) goto L26;
            if (r6 != 10) goto L10;
        L25:
            return "application configuration error, please developer check configuration";
        L10:
            if (r6 != 13) goto L12;
            return "update cancelled";
        L12:
            if (r6 == 21) goto L18;
            switch(r6) {
                case 25: goto L17;
                case 26: goto L16;
                case 27: goto L15;
                default: goto L24;
            };
        L15:
            return "there is already an update popup at the front desk, but it hasn't been clicked or it is not effective for a while";
        L16:
            return "update failed, because no activity incoming, can't pop update page";
        L17:
            return "failed to get update result";
        L24:
            return "unknown errorReason";
        L18:
            return "device is too old to be support";
        L26:
            return "internal error";
        L20:
            return "HuaWei Mobile Service is disabled";
        L21:
            if (r6 == (-1)) goto L27;
            if (r6 == 8) goto L26;
            if (r6 == 10) goto L25;
            goto L24
        }

        private String getTransactionId(String r2, String r3) {
            if (TextUtils.isEmpty(r2) == true) goto L5;
            return r2;
        L5:
            return TransactionIdCreater.getId(this.mApi.getAppID(), r3);
        }

        private void innerConnected() {
            this.mConnectionResult = null;
            this.callbackRunQueue.clear();
            Iterator<TaskApiCallbackWrapper> r0 = this.callbackWaitQueue.iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            postMessage(r0.next());
            goto L4
        L6:
            this.callbackWaitQueue.clear();
        }

        private void innerConnectionFailed(ConnectionResult r9) {
            this.mConnectionResult = r9;
            Iterator<TaskApiCallbackWrapper> r0 = this.callbackWaitQueue.iterator();
            boolean r2 = true;
        L4:
            if (r0.hasNext() == false) goto L19;
            TaskApiCallWrapper r3 = r0.next().getApiCallWrapper();
            ResponseHeader r5 = new ResponseHeader(1, CommonCode.ErrorCode.CLIENT_API_INVALID, "Connection Failed:" + errorReason(r9) + "(" + r9.getErrorCode() + ")");
            r5.setTransactionId(r3.getTaskApiCall().getTransactionId());
            b.a(this.mApi.getContext(), r5, String.valueOf(this.mApi.getKitSdkVersion()));
            if (this.mConnectionResult.getResolution() == null) goto L13;
            if (r2 == false) goto L13;
            r5.setParcelable(this.mConnectionResult.getResolution());
            r2 = false;
            if (Util.isAvailableLibExist(this.mApi.getContext()) == false) goto L13;
            if (this.mConnectionResult.getErrorCode() != 26) goto L13;
            r5.setResolution(CommonCode.Resolution.HAS_RESOLUTION);
        L13:
            int r6 = this.mConnectionResult.getErrorCode();
            if (r6 != 30) goto L16;
        L17:
            r5.setErrorCode(r6);
        L18:
            r3.getTaskApiCall().onResponse(this.mClient, r5, null, r3.getTaskCompletionSource());
            goto L4
        L16:
            if (r6 != 31) goto L18;
        L19:
            this.callbackWaitQueue.clear();
            this.callbackRunQueue.clear();
            this.mConnectionResult = null;
            this.mClient.disconnect();
        }

        private void innerConnectionSuspended() {
            HMSLog.i(HuaweiApi.TAG, "wait queue size = " + this.callbackWaitQueue.size());
            HMSLog.i(HuaweiApi.TAG, "run queue size = " + this.callbackRunQueue.size());
            Iterator<TaskApiCallbackWrapper> r0 = this.callbackWaitQueue.iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            sendConnectionSuspended(r0.next());
            goto L4
        L6:
            Iterator<TaskApiCallbackWrapper> r1 = this.callbackRunQueue.iterator();
        L8:
            if (r1.hasNext() == false) goto L10;
            sendConnectionSuspended(r1.next());
            goto L8
        L10:
            this.callbackWaitQueue.clear();
            this.callbackRunQueue.clear();
            this.mConnectionResult = null;
            this.mClient.disconnect();
        }

        private void sendConnectionSuspended(TaskApiCallbackWrapper r5) {
            TaskApiCallWrapper r6 = r5.getApiCallWrapper();
            ResponseHeader r0 = new ResponseHeader(1, CommonCode.ErrorCode.CLIENT_API_INVALID, "Connection Suspended");
            r0.setTransactionId(r6.getTaskApiCall().getTransactionId());
            r6.getTaskApiCall().onResponse(this.mClient, r0, null, r6.getTaskCompletionSource());
        }

        private TaskApiCallbackWrapper wrapperRequest(final TaskApiCallWrapper r3) {
            return new TaskApiCallbackWrapper(r3, new AnonymousClass1(this, r3));
        }

        synchronized void connect(int r2, TaskApiCallbackWrapper r3) {
            monitor-enter(this);
        L27:
            th = move-exception;
            throw th;
        L4:
            if (this.mClient.isConnected() == false) goto L9;
            HMSLog.d(HuaweiApi.TAG, "client is connected");     // Catch: Throwable -> L27
            monitor-exit(this);
            return;
        L9:
            if (this.mClient.isConnecting() == false) goto L14;
            HMSLog.d(HuaweiApi.TAG, "client is isConnecting");     // Catch: Throwable -> L27
            monitor-exit(this);
            return;
        L14:
            if (this.mApi.getActivity() != null) goto L16;
        L24:
            this.mClient.connect(r2);     // Catch: Throwable -> L27
            monitor-exit(this);
            return;
        L16:
            if (this.mResolveClientBean != null) goto L19;
            this.mResolveClientBean = new ResolveClientBean(this.mClient, r2);     // Catch: Throwable -> L27
        L19:
            if (BindResolveClients.getInstance().isClientRegistered(this.mResolveClientBean) == false) goto L23;
            HMSLog.i(HuaweiApi.TAG, "mResolveClientBean has already register, return!");     // Catch: Throwable -> L27
            monitor-exit(this);
            return;
        L23:
            BindResolveClients.getInstance().register(this.mResolveClientBean);     // Catch: Throwable -> L27
            goto L24
        }

        void disconnect() {
            this.mClient.disconnect();
        }

        public AnyClient getClient() {
            return this.mClient;
        }

        @Override // com.huawei.hms.common.internal.BaseHmsClient.ConnectionCallbacks
        public void onConnected() {
            HMSLog.i(HuaweiApi.TAG, "onConnected");
            BindResolveClients.getInstance().unRegister(this.mResolveClientBean);
            this.mResolveClientBean = null;
            RequestManager.getHandler().post(new AnonymousClass4(this));
        }

        @Override // com.huawei.hms.common.internal.BaseHmsClient.OnConnectionFailedListener
        public void onConnectionFailed(final ConnectionResult r3) {
            HMSLog.i(HuaweiApi.TAG, "onConnectionFailed");
            BindResolveClients.getInstance().unRegister(this.mResolveClientBean);
            this.mResolveClientBean = null;
            RequestManager.getHandler().post(new AnonymousClass3(this, r3));
        }

        @Override // com.huawei.hms.common.internal.BaseHmsClient.ConnectionCallbacks
        public void onConnectionSuspended(int r2) {
            HMSLog.i(HuaweiApi.TAG, "onConnectionSuspended");
            BindResolveClients.getInstance().unRegister(this.mResolveClientBean);
            this.mResolveClientBean = null;
            RequestManager.getHandler().post(new AnonymousClass5(this));
        }

        public void postMessage(final TaskApiCallbackWrapper r6) {
            RequestManager.addToConnectedReqMap(r6.getApiCallWrapper().getTaskApiCall().getTransactionId(), this);
            this.callbackRunQueue.add(r6);
            String r0 = r6.getApiCallWrapper().getTaskApiCall().getUri();
            if (HuaweiApi.access$300(this.mApi) != null) goto L5;
            Context r1 = this.mApi.getContext();
        L6:
            String r2 = r1.getPackageName();
            if (HuaweiApi.access$300(this.mApi) == null) goto L9;
            HuaweiApi<OptionsT> r3 = this.mApi;
            HuaweiApi.access$400(r3, HuaweiApi.access$300(r3));
        L9:
            final RequestHeader r4 = new RequestHeader();
            r4.setSrvName(r0.split("\\.")[0]);
            r4.setApiName(r0);
            r4.setAppID(this.mApi.getAppID() + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + this.mApi.getSubAppID());
            r4.setPkgName(r2);
            r4.setSessionId(this.mClient.getSessionId());
            TaskApiCall r5 = r6.getApiCallWrapper().getTaskApiCall();
            r4.setTransactionId(getTransactionId(r5.getTransactionId(), r0));
            r4.setParcelable(r5.getParcelable());
            r4.setKitSdkVersion(this.mApi.getKitSdkVersion());
            r4.setApiLevel(Math.max(this.mApi.getApiLevel(), r5.getApiLevel()));
            this.mClient.post(r4, r5.getRequestJson(), new AnonymousClass2(this, r6, r4));
            return;
        L5:
            r1 = HuaweiApi.access$300(this.mApi);
            goto L6
        }

        void sendRequest(TaskApiCallWrapper r4) {
            HMSLog.i(HuaweiApi.TAG, "sendRequest");
            TaskApiCallbackWrapper r1 = wrapperRequest(r4);
            if (this.mClient.isConnected() == false) goto L5;
            HMSLog.i(HuaweiApi.TAG, "isConnected:true.");
            BinderAdapter r5 = ((BaseHmsClient) this.mClient).getAdapter();
            r5.updateDelayTask();
            ((HmsClient) this.mClient).setService(IAIDLInvoke.Stub.asInterface(r5.getServiceBinder()));
            postMessage(r1);
            return;
        L5:
            HMSLog.i(HuaweiApi.TAG, "isConnected:false.");
            this.callbackWaitQueue.add(r1);
            ConnectionResult r2 = this.mConnectionResult;
            if (r2 != null) goto L8;
        L11:
            RequestManager.addRequestToQueue(this);
            Object r0 = this.mClient;
            if ((r0 instanceof BaseHmsClient) == false) goto L14;
            ((BaseHmsClient) r0).setInternalRequest(this);
        L14:
            connect(r4.getTaskApiCall().getMinApkVersion(), r1);
            return;
        L8:
            if (r2.getErrorCode() == 0) goto L11;
            HMSLog.i(HuaweiApi.TAG, "onConnectionFailed, ErrorCode:" + this.mConnectionResult.getErrorCode());
            onConnectionFailed(this.mConnectionResult);
        }
    }

    private static class RequestRunnable<OptionsT extends Api.ApiOptions> implements Runnable {
        private final HuaweiApi<OptionsT> mApi;
        private final TaskApiCallWrapper mTaskApiCallWrapper;

        public RequestRunnable(HuaweiApi<OptionsT> r1, TaskApiCallWrapper r2) {
            this.mApi = r1;
            this.mTaskApiCallWrapper = r2;
        }

        private void notifyCpException(RequestHandler r9, Exception r10) {
            boolean r1 = true;
            TaskApiCall r2 = null;
            AnyClient r11 = r9.getClient();     // Catch: RuntimeException -> L17
            ResponseHeader r3 = new ResponseHeader(1, CommonCode.ErrorCode.INTERNAL_ERROR, r10.getMessage());     // Catch: RuntimeException -> L15
            String r12 = new JSONObject().toString();     // Catch: RuntimeException -> L13
            TaskCompletionSource r4 = this.mTaskApiCallWrapper.getTaskCompletionSource();     // Catch: RuntimeException -> L11
            r2 = this.mTaskApiCallWrapper.getTaskApiCall();     // Catch: RuntimeException -> L9
        L21:
            if (r11 == null) goto L27;
            if (r3 == null) goto L27;
            if (r12 == null) goto L27;
            if (r4 == null) goto L27;
            if (r2 == null) goto L27;
        L28:
            if (r1 == false) goto L30;
            r2.onResponse(r11, r3, r12, r4);
            return;
        L30:
            HMSLog.e(HuaweiApi.TAG, "<notifyCpException> isNotify is false, Can not notify CP.");
            return;
        L27:
            r1 = false;
        L9:
            RuntimeException e = e;
        L20:
            HMSLog.e(HuaweiApi.TAG, "<notifyCpException> " + e.getMessage());
        L11:
            e = e;
            r4 = null;
        L13:
            e = e;
            r12 = null;
            r4 = null;
        L15:
            e = move-exception;
            e = e;
        L19:
            r12 = null;
            r3 = null;
            r4 = null;
        L17:
            e = move-exception;
            e = e;
            r11 = null;
            goto L19
        }

        @Override // java.lang.Runnable
        public void run() {
            RequestHandler r0 = new RequestHandler(this.mApi);
            r0.sendRequest(this.mTaskApiCallWrapper);     // Catch: RuntimeException -> L5
            return;
        L5:
            e = move-exception;
            notifyCpException(r0, e);
        }
    }

    public static class TaskApiCallbackWrapper {
        private final TaskApiCallWrapper mApiCallWrapper;
        private final AnyClient.CallBack mCallBack;

        TaskApiCallbackWrapper(TaskApiCallWrapper r1, AnyClient.CallBack r2) {
            this.mApiCallWrapper = r1;
            this.mCallBack = r2;
        }

        TaskApiCallWrapper getApiCallWrapper() {
            return this.mApiCallWrapper;
        }

        AnyClient.CallBack getCallBack() {
            return this.mCallBack;
        }
    }

    public HuaweiApi(Activity r9, Api<TOption> r10, TOption r11, AbstractClientBuilder r12) {
        this.apiLevel = 1;
        this.isFirstReqSent = false;
        Checker.checkNonNull(r9, "Null activity is not permitted.");
        this.mActivity = new WeakReference(r9);
        init(r9, r10, r11, r12, 0, null);
    }

    public HuaweiApi(Activity r9, Api<TOption> r10, TOption r11, AbstractClientBuilder r12, int r13) {
        this.apiLevel = 1;
        this.isFirstReqSent = false;
        Checker.checkNonNull(r9, "Null activity is not permitted.");
        this.mActivity = new WeakReference(r9);
        init(r9, r10, r11, r12, r13, null);
    }

    public HuaweiApi(Activity r2, Api<TOption> r3, TOption r4, AbstractClientBuilder r5, int r6, String r7) {
        this.apiLevel = 1;
        this.isFirstReqSent = false;
        Checker.checkNonNull(r2, "Null activity is not permitted.");
        this.mActivity = new WeakReference(r2);
        init(r2, r3, r4, r5, r6, r7);
    }

    public HuaweiApi(Context r9, Api<TOption> r10, TOption r11, AbstractClientBuilder r12) {
        this.apiLevel = 1;
        this.isFirstReqSent = false;
        Checker.checkNonNull(r9, "Null context is not permitted.");
        init(r9, r10, r11, r12, 0, null);
    }

    public HuaweiApi(Context r9, Api<TOption> r10, TOption r11, AbstractClientBuilder r12, int r13) {
        this.apiLevel = 1;
        this.isFirstReqSent = false;
        Checker.checkNonNull(r9, "Null context is not permitted.");
        init(r9, r10, r11, r12, r13, null);
    }

    public HuaweiApi(Context r2, Api<TOption> r3, TOption r4, AbstractClientBuilder r5, int r6, String r7) {
        this.apiLevel = 1;
        this.isFirstReqSent = false;
        Checker.checkNonNull(r2, "Null context is not permitted.");
        init(r2, r3, r4, r5, r6, r7);
    }

    static /* synthetic */ void access$000(HuaweiApi r0, HuaweiApi r1, TaskCompletionSource r2) {
        r0.innerDisconnect(r1, r2);
    }

    static /* synthetic */ Context access$300(HuaweiApi r0) {
        return r0.mHostContext;
    }

    static /* synthetic */ void access$400(HuaweiApi r0, Context r1) {
        r0.setHostAppId(r1);
    }

    private void init(Context r1, Api<TOption> r2, TOption r3, AbstractClientBuilder r4, int r5, String r6) {
        this.mContext = r1.getApplicationContext();
        this.mOption = r3;
        this.mClientBuilder = r4;
        setHostAppId(r1);
        this.mSubAppInfo = new SubAppInfo("");
        this.mKitSdkVersion = r5;
        if (TextUtils.isEmpty(r6) == false) goto L5;
    L8:
        initBI(r1);
        return;
    L5:
        if (r6.equals(this.mHostAppid) == false) goto L7;
        HMSLog.e(TAG, "subAppId is host appid");
        goto L8
    L7:
        HMSLog.i(TAG, "subAppId is " + r6);
        this.mSubAppInfo = new SubAppInfo(r6);
        goto L8
    }

    private void initBI(Context r1) {
        HMSBIInitializer.getInstance(r1).initBI();
    }

    private void innerDisconnect(HuaweiApi<?> r4, TaskCompletionSource<Boolean> r5) {
        HMSLog.i(TAG, "innerDisconnect.");
        r4.getClient(RequestManager.getHandler().getLooper(), null).disconnect();     // Catch: Exception -> L5
        r5.setResult(Boolean.TRUE);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        HMSLog.w(TAG, "disconnect the binder failed for:" + e.getMessage());
    }

    private <TResult, TClient extends AnyClient> Task<TResult> sendRequest(TaskApiCall<TClient, TResult> r4) {
        if (r4.getToken() != null) goto L5;
        TaskCompletionSource r0 = new TaskCompletionSource();
    L6:
        TaskApiCallWrapper r1 = new TaskApiCallWrapper(r4, r0);
        RequestManager.getHandler().post(new RequestRunnable(this, r1));
        return r0.getTask();
    L5:
        r0 = new TaskCompletionSource(r4.getToken());
        goto L6
    }

    private void setHostAppId(Context r1) {
        String r2 = Util.getAppId(r1);
        this.mHostAppid = r2;
        this.mAppID = r2;
    }

    @Deprecated
    public Task<Boolean> disconnectService() {
        final TaskCompletionSource r0 = new TaskCompletionSource();
        RequestManager.getInstance();
        RequestManager.getHandler().post(new AnonymousClass1(this, this, r0));
        return r0.getTask();
    }

    public <TResult, TClient extends AnyClient> Task<TResult> doWrite(TaskApiCall<TClient, TResult> r6) {
        this.isFirstReqSent = true;
        if (r6 != null) goto L7;
        HMSLog.e(TAG, "in doWrite:taskApiCall is null");
        TaskCompletionSource r7 = new TaskCompletionSource();
        r7.setException(new ApiException(Status.FAILURE));
        return r7.getTask();
    L7:
        if (TextUtils.isEmpty(this.mSubAppInfo.getSubAppID()) == false) goto L9;
        String r0 = this.mAppID;
    L10:
        b.a(this.mContext, r6.getUri(), r0, r6.getTransactionId(), String.valueOf(getKitSdkVersion()));
        if (this.requestManager != null) goto L14;
        this.requestManager = RequestManager.getInstance();
    L14:
        return sendRequest(r6);
    L9:
        r0 = this.mSubAppInfo.getSubAppID();
        goto L10
    }

    public Activity getActivity() {
        WeakReference<Activity> r0 = this.mActivity;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.get();
    }

    public int getApiLevel() {
        return this.apiLevel;
    }

    public String getAppID() {
        return this.mAppID;
    }

    public AnyClient getClient(Looper r3, RequestHandler r4) {
        return this.mClientBuilder.buildClient(this.mContext, getClientSetting(), r4, r4);
    }

    protected ClientSettings getClientSetting() {
        ClientSettings r7 = new ClientSettings(this.mContext.getPackageName(), this.mContext.getClass().getName(), getScopes(), this.mHostAppid, null, this.mSubAppInfo);
        if (this.isUseInnerHms == true) goto L5;
        this.innerHmsPkg = HMSPackageManager.getInstance(this.mContext).getHMSPackageNameForMultiService();
        HMSLog.i(TAG, "No setInnerHms, hms pkg name is " + this.innerHmsPkg);
    L5:
        r7.setInnerHmsPkg(this.innerHmsPkg);
        r7.setUseInnerHms(this.isUseInnerHms);
        WeakReference<Activity> r0 = this.mActivity;
        if (r0 == null) goto L8;
        r7.setCpActivity(r0.get());
    L8:
        return r7;
    }

    public Context getContext() {
        return this.mContext;
    }

    public int getKitSdkVersion() {
        return this.mKitSdkVersion;
    }

    public TOption getOption() {
        return this.mOption;
    }

    protected List<Scope> getScopes() {
        return Collections.emptyList();
    }

    public String getSubAppID() {
        return this.mSubAppInfo.getSubAppID();
    }

    public void setApiLevel(int r1) {
        this.apiLevel = r1;
    }

    public void setHostContext(Context r1) {
        this.mHostContext = r1;
    }

    public void setInnerHms() {
        this.innerHmsPkg = this.mContext.getPackageName();
        this.isUseInnerHms = true;
        HMSLog.i(TAG, "<setInnerHms> init inner hms pkg info:" + this.innerHmsPkg);
    }

    public void setKitSdkVersion(int r1) {
        this.mKitSdkVersion = r1;
    }

    public void setSubAppId(String r2) throws ApiException {
        if (setSubAppInfo(new SubAppInfo(r2)) == false) goto L6;
        return;
    L6:
        throw new ApiException(Status.FAILURE);
    }

    @Deprecated
    public boolean setSubAppInfo(SubAppInfo r5) {
        HMSLog.i(TAG, "Enter setSubAppInfo");
        SubAppInfo r1 = this.mSubAppInfo;
        if (r1 != null) goto L5;
    L9:
        if (r5 != null) goto L11;
        String r6 = "subAppInfo is null";
    L7:
        HMSLog.e(TAG, r6);
        return false;
    L11:
        String r2 = r5.getSubAppID();
        if (TextUtils.isEmpty(r2) == false) goto L15;
        r6 = "subAppId is empty";
        goto L7
    L15:
        if (r2.equals(this.mHostAppid) == false) goto L18;
        r6 = "subAppId is host appid";
        goto L7
    L18:
        if (this.isFirstReqSent == false) goto L20;
        r6 = "Client has sent request to Huawei Mobile Services, setting subAppId is not allowed";
        goto L7
    L20:
        this.mSubAppInfo = new SubAppInfo(r5);
        return true;
    L5:
        if (TextUtils.isEmpty(r1.getSubAppID()) == true) goto L9;
        r6 = "subAppInfo is already set";
        goto L7
    }
}
