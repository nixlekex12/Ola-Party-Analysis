package com.huawei.hms.common.internal;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import com.huawei.hms.adapter.AvailableAdapter;
import com.huawei.hms.adapter.BinderAdapter;
import com.huawei.hms.adapter.InnerBinderAdapter;
import com.huawei.hms.adapter.OuterBinderAdapter;
import com.huawei.hms.api.ConnectionResult;
import com.huawei.hms.api.HuaweiApiAvailability;
import com.huawei.hms.api.IPCTransport;
import com.huawei.hms.common.HuaweiApi;
import com.huawei.hms.core.aidl.IAIDLInvoke;
import com.huawei.hms.support.api.client.AidlApiClient;
import com.huawei.hms.support.api.client.SubAppInfo;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.HMSPackageManager;
import com.huawei.hms.utils.Util;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public abstract class BaseHmsClient implements AidlApiClient {
    private static final int BINDING = 5;
    private static final int CONNECTED = 3;
    private static final AtomicInteger CONN_STATUS = null;
    private static final int DISCONNECTED = 1;
    private static final AtomicInteger INNER_CONN_STATUS = null;
    private static final Object LOCK_CONNECT_TIMEOUT_HANDLER = null;
    private static final int MSG_CONN_TIMEOUT = 2;
    private static final String TAG = "BaseHmsClient";
    protected static final int TIMEOUT_DISCONNECTED = 6;
    private static BinderAdapter mInnerBinderAdapter;
    private static BinderAdapter mOuterBinderAdapter;
    private HuaweiApi.RequestHandler internalRequest;
    private String mAppID;
    private final ClientSettings mClientSettings;
    private Handler mConnectTimeoutHandler;
    private final ConnectionCallbacks mConnectionCallbacks;
    private final OnConnectionFailedListener mConnectionFailedListener;
    private final Context mContext;
    private volatile IAIDLInvoke mService;
    protected String sessionId;

    public interface ConnectionCallbacks {
        public static final int CAUSE_API_CLIENT_EXPIRED = 3;
        public static final int CAUSE_NETWORK_LOST = 2;
        public static final int CAUSE_SERVICE_DISCONNECTED = 1;

        void onConnected();

        void onConnectionSuspended(int r1);
    }

    public static final class ConnectionResultWrapper {
        private ConnectionResult connectionResult;
        private HuaweiApi.RequestHandler request;

        public ConnectionResultWrapper(HuaweiApi.RequestHandler r1, ConnectionResult r2) {
            this.request = r1;
            this.connectionResult = r2;
        }

        public ConnectionResult getConnectionResult() {
            return this.connectionResult;
        }

        public HuaweiApi.RequestHandler getRequest() {
            return this.request;
        }
    }

    public interface OnConnectionFailedListener {
        void onConnectionFailed(ConnectionResult r1);
    }

    static {
        LOCK_CONNECT_TIMEOUT_HANDLER = new Object();
        CONN_STATUS = new AtomicInteger(1);
        INNER_CONN_STATUS = new AtomicInteger(1);
    }

    public BaseHmsClient(Context r2, ClientSettings r3, OnConnectionFailedListener r4, ConnectionCallbacks r5) {
        this.mConnectTimeoutHandler = null;
        this.mContext = r2;
        this.mClientSettings = r3;
        this.mAppID = r3.getAppID();
        this.mConnectionFailedListener = r4;
        this.mConnectionCallbacks = r5;
    }

    static /* synthetic */ void access$000(BaseHmsClient r0, ConnectionResult r1) {
        r0.notifyFailed(r1);
    }

    static /* synthetic */ IAIDLInvoke access$102(BaseHmsClient r0, IAIDLInvoke r1) {
        r0.mService = r1;
        return r1;
    }

    static /* synthetic */ Context access$200(BaseHmsClient r0) {
        return r0.mContext;
    }

    static /* synthetic */ ConnectionCallbacks access$300(BaseHmsClient r0) {
        return r0.mConnectionCallbacks;
    }

    static /* synthetic */ void access$400(BaseHmsClient r0, int r1) {
        r0.notifyFailed(r1);
    }

    private void bindCoreInternal(String r5, String r6) {
        if (this.mClientSettings.isUseInnerHms() == false) goto L10;
        mInnerBinderAdapter = InnerBinderAdapter.getInstance(this.mContext, r6, r5);
        if (isConnected() == false) goto L8;
        HMSLog.i(TAG, "The binder is already connected.");
        getAdapter().updateDelayTask();
        connectedInternal(getAdapter().getServiceBinder());
        return;
    L8:
        setConnectStatus(5);
        mInnerBinderAdapter.binder(newBinderCallBack());
        return;
    L10:
        mOuterBinderAdapter = OuterBinderAdapter.getInstance(this.mContext, r6, r5);
        if (isConnected() == false) goto L14;
        HMSLog.i(TAG, "The binder is already connected.");
        getAdapter().updateDelayTask();
        connectedInternal(getAdapter().getServiceBinder());
        return;
    L14:
        setConnectStatus(5);
        mOuterBinderAdapter.binder(newBinderCallBack());
    }

    private void cancelConnDelayHandle() {
        Object r0 = LOCK_CONNECT_TIMEOUT_HANDLER;
        monitor-enter(r0);
        Handler r1 = this.mConnectTimeoutHandler;     // Catch: Throwable -> L9
        if (r1 == null) goto L7;
        r1.removeMessages(2);     // Catch: Throwable -> L9
        this.mConnectTimeoutHandler = null;     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }

    private void checkAvailabilityAndConnect(int r5, boolean r6) {
        HMSLog.i(TAG, "====== HMSSDK version: 60500300 ======");
        if (this.mClientSettings.isUseInnerHms() == false) goto L5;
        AtomicInteger r1 = INNER_CONN_STATUS;
    L6:
        int r2 = r1.get();
        HMSLog.i(TAG, "Enter connect, Connection Status: " + r2);
        if (r6 == true) goto L14;
        if (r2 != 3) goto L11;
        return;
    L11:
        if (r2 != 5) goto L14;
        return;
    L14:
        if (getMinApkVersion() <= r5) goto L16;
        r5 = getMinApkVersion();
    L16:
        HMSLog.i(TAG, "connect minVersion:" + r5 + " packageName:" + this.mClientSettings.getInnerHmsPkg());
        if (this.mContext.getPackageName().equals(this.mClientSettings.getInnerHmsPkg()) == false) goto L21;
        HMSLog.i(TAG, "service packageName is same, bind core service return");
        bindCoreService();
        return;
    L21:
        if (Util.isAvailableLibExist(this.mContext) == false) goto L32;
        AvailableAdapter r7 = new AvailableAdapter(r5);
        int r8 = r7.isHuaweiMobileServicesAvailable(this.mContext);
        HMSLog.i(TAG, "check available result: " + r8);
        if (r8 != 0) goto L26;
    L34:
        bindCoreService();
        return;
    L26:
        if (r7.isUserResolvableError(r8) == false) goto L29;
        HMSLog.i(TAG, "bindCoreService3.0 fail, start resolution now.");
        resolution(r7, r8);
        return;
    L29:
        if (r7.isUserNoticeError(r8) == false) goto L31;
        HMSLog.i(TAG, "bindCoreService3.0 fail, start notice now.");
        notice(r7, r8);
        return;
    L31:
        HMSLog.i(TAG, "bindCoreService3.0 fail: " + r8 + " is not resolvable.");
    L35:
        notifyFailed(r8);
        return;
    L32:
        r8 = HuaweiApiAvailability.getInstance().isHuaweiMobileServicesAvailable(this.mContext, r5);
        HMSLog.i(TAG, "HuaweiApiAvailability check available result: " + r8);
        if (r8 != 0) goto L35;
    L5:
        r1 = CONN_STATUS;
        goto L6
    }

    private BinderAdapter.BinderCallBack newBinderCallBack() {
        return new AnonymousClass1(this);
    }

    private void notice(AvailableAdapter r4, int r5) {
        HMSLog.i(TAG, "enter notice");
        if (getClientSettings().isHasActivity() == false) goto L5;
        Activity r6 = Util.getActiveActivity(getClientSettings().getCpActivity(), getContext());
        if (r6 == null) goto L12;
        r4.startNotice(r6, new AnonymousClass2(this));
        return;
    L12:
        notifyFailed(26);
        return;
    L5:
        if (r5 != 29) goto L7;
        r5 = 9;
    L7:
        notifyFailed(new ConnectionResult(26, HuaweiApiAvailability.getInstance().getErrPendingIntent(this.mContext, r5, 0)));
    }

    private void notifyFailed(int r5) {
        HMSLog.i(TAG, "notifyFailed result: " + r5);
        Message r0 = new Message();
        r0.what = RequestManager.NOTIFY_CONNECT_FAILED;
        r0.obj = new ConnectionResultWrapper(this.internalRequest, new ConnectionResult(r5));
        RequestManager.getHandler().sendMessage(r0);
        OnConnectionFailedListener r1 = this.mConnectionFailedListener;
        if (r1 != null) goto L5;
        return;
    L5:
        if ((r1 instanceof HuaweiApi.RequestHandler) == true) goto L9;
        r1.onConnectionFailed(new ConnectionResult(r5));
        return;
    }

    private void notifyFailed(ConnectionResult r4) {
        HMSLog.i(TAG, "notifyFailed result: " + r4.getErrorCode());
        Message r0 = new Message();
        r0.what = RequestManager.NOTIFY_CONNECT_FAILED;
        HuaweiApi.RequestHandler r1 = this.internalRequest;
        this.internalRequest = null;
        r0.obj = new ConnectionResultWrapper(r1, r4);
        RequestManager.getHandler().sendMessage(r0);
        OnConnectionFailedListener r2 = this.mConnectionFailedListener;
        if (r2 != null) goto L5;
        return;
    L5:
        if ((r2 instanceof HuaweiApi.RequestHandler) == true) goto L9;
        r2.onConnectionFailed(r4);
        return;
    }

    private void resolution(AvailableAdapter r4, int r5) {
        HMSLog.i(TAG, "enter HmsCore resolution");
        if (getClientSettings().isHasActivity() == true) goto L6;
        notifyFailed(new ConnectionResult(26, HuaweiApiAvailability.getInstance().getErrPendingIntent(this.mContext, r5, 0)));
        return;
    L6:
        Activity r6 = Util.getActiveActivity(getClientSettings().getCpActivity(), getContext());
        if (r6 == null) goto L9;
        r4.startResolution(r6, new AnonymousClass3(this));
        return;
    L9:
        notifyFailed(26);
    }

    private void tryUnBind() {
        HMSLog.w(TAG, "Failed to get service as interface, trying to unbind.");
        if (this.mClientSettings.isUseInnerHms() == false) goto L8;
        BinderAdapter r1 = mInnerBinderAdapter;
        if (r1 != null) goto L12;
        HMSLog.w(TAG, "mInnerBinderAdapter is null.");
        return;
    L12:
        r1.unBind();
        setConnectStatus(1);
        notifyFailed(10);
        return;
    L8:
        r1 = mOuterBinderAdapter;
        if (r1 != null) goto L12;
        HMSLog.w(TAG, "mOuterBinderAdapter is null.");
    }

    private void unBindAdapter() {
        if (this.mClientSettings.isUseInnerHms() == false) goto L8;
        BinderAdapter r0 = mInnerBinderAdapter;
        if (r0 == null) goto L12;
        r0.unBind();
        return;
    L12:
        return;
    L8:
        BinderAdapter r1 = mOuterBinderAdapter;
        if (r1 == null) goto L13;
        r1.unBind();
        return;
    }

    void bindCoreService() {
        String r0 = this.mClientSettings.getInnerHmsPkg();
        String r1 = getServiceAction();
        HMSLog.i(TAG, "enter bindCoreService, packageName is " + r0 + ", serviceAction is " + r1);
        bindCoreInternal(r0, r1);
    }

    protected final void checkConnected() {
        if (isConnected() == false) goto L6;
        return;
    L6:
        throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
    }

    public void connect(int r2) {
        checkAvailabilityAndConnect(r2, false);
    }

    public void connect(int r1, boolean r2) {
        checkAvailabilityAndConnect(r1, r2);
    }

    public void connectedInternal(IBinder r2) {
        this.mService = IAIDLInvoke.Stub.asInterface(r2);
        if (this.mService != null) goto L6;
        HMSLog.e(TAG, "mService is null, try to unBind.");
        tryUnBind();
        return;
    L6:
        onConnecting();
    }

    protected final void connectionConnected() {
        setConnectStatus(3);
        RequestManager.getHandler().sendEmptyMessage(RequestManager.NOTIFY_CONNECT_SUCCESS);
        ConnectionCallbacks r0 = this.mConnectionCallbacks;
        if (r0 != null) goto L5;
        return;
    L5:
        if ((r0 instanceof HuaweiApi.RequestHandler) == true) goto L9;
        r0.onConnected();
        return;
    }

    public void disconnect() {
        if (this.mClientSettings.isUseInnerHms() == false) goto L5;
        AtomicInteger r0 = INNER_CONN_STATUS;
    L6:
        int r1 = r0.get();
        HMSLog.i(TAG, "Enter disconnect, Connection Status: " + r1);
        if (r1 != 1) goto L9;
        return;
    L9:
        if (r1 != 3) goto L11;
        unBindAdapter();
    L15:
        setConnectStatus(1);
        return;
    L11:
        if (r1 != 5) goto L18;
        cancelConnDelayHandle();
        goto L15
    L18:
        return;
    L5:
        r0 = CONN_STATUS;
        goto L6
    }

    public BinderAdapter getAdapter() {
        HMSLog.i(TAG, "getAdapter:isInner:" + this.mClientSettings.isUseInnerHms() + ", mInnerBinderAdapter:" + mInnerBinderAdapter + ", mOuterBinderAdapter:" + mOuterBinderAdapter);
        if (this.mClientSettings.isUseInnerHms() == false) goto L6;
        return mInnerBinderAdapter;
    L6:
        return mOuterBinderAdapter;
    }

    @Override // com.huawei.hms.support.api.client.AidlApiClient
    public List<String> getApiNameList() {
        return this.mClientSettings.getApiName();
    }

    @Override // com.huawei.hms.support.api.client.ApiClient
    public String getAppID() {
        return this.mAppID;
    }

    protected ClientSettings getClientSettings() {
        return this.mClientSettings;
    }

    public int getConnectionStatus() {
        if (this.mClientSettings.isUseInnerHms() == false) goto L5;
        AtomicInteger r0 = INNER_CONN_STATUS;
    L7:
        return r0.get();
    L5:
        r0 = CONN_STATUS;
        goto L7
    }

    @Override // com.huawei.hms.support.api.client.ApiClient
    public Context getContext() {
        return this.mContext;
    }

    @Override // com.huawei.hms.support.api.client.ApiClient
    public String getCpID() {
        return this.mClientSettings.getCpID();
    }

    @Deprecated
    public int getMinApkVersion() {
        return 30000000;
    }

    @Override // com.huawei.hms.support.api.client.ApiClient
    public String getPackageName() {
        return this.mClientSettings.getClientPackageName();
    }

    @Override // com.huawei.hms.support.api.client.AidlApiClient
    public IAIDLInvoke getService() {
        return this.mService;
    }

    public String getServiceAction() {
        HMSPackageManager r0 = HMSPackageManager.getInstance(this.mContext);
        if (this.mClientSettings.isUseInnerHms() == false) goto L6;
        return r0.getInnerServiceAction();
    L6:
        return r0.getServiceAction();
    }

    @Override // com.huawei.hms.support.api.client.ApiClient
    public String getSessionId() {
        return this.sessionId;
    }

    @Override // com.huawei.hms.support.api.client.ApiClient
    public SubAppInfo getSubAppInfo() {
        return this.mClientSettings.getSubAppID();
    }

    @Override // com.huawei.hms.support.api.client.ApiClient
    public String getTransportName() {
        return IPCTransport.class.getName();
    }

    @Override // com.huawei.hms.support.api.client.ApiClient
    public boolean isConnected() {
        if (this.mClientSettings.isUseInnerHms() == false) goto L8;
        if (INNER_CONN_STATUS.get() == 3) goto L9;
    L10:
        return false;
    L9:
        return true;
    L8:
        if (CONN_STATUS.get() != 3) goto L10;
        goto L9
    }

    public boolean isConnecting() {
        if (this.mClientSettings.isUseInnerHms() == false) goto L5;
        AtomicInteger r0 = INNER_CONN_STATUS;
    L7:
        if (r0.get() != 5) goto L9;
        return true;
    L9:
        return false;
    L5:
        r0 = CONN_STATUS;
        goto L7
    }

    public void onConnecting() {
        connectionConnected();
    }

    void setConnectStatus(int r2) {
        if (this.mClientSettings.isUseInnerHms() == false) goto L5;
        AtomicInteger r0 = INNER_CONN_STATUS;
    L6:
        r0.set(r2);
        return;
    L5:
        r0 = CONN_STATUS;
        goto L6
    }

    public final void setInternalRequest(HuaweiApi.RequestHandler r1) {
        this.internalRequest = r1;
    }

    public void setService(IAIDLInvoke r1) {
        this.mService = r1;
    }
}
