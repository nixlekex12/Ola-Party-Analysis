package com.huawei.hms.adapter;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.text.TextUtils;
import com.huawei.hms.activity.BridgeActivity;
import com.huawei.hms.api.BindingFailedResolution;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.Util;

/* JADX INFO: loaded from: classes4.dex */
public class BinderAdapter implements ServiceConnection {
    private static final int BINDER_SYSTEM_ERROR = -1;
    private static final int DELAY_MILLIS = 1800000;
    private static final String TAG = "BinderAdapter";
    private final Object LOCK_CONNECT_TIMEOUT_HANDLER;
    private boolean bindFail;
    private BinderCallBack callback;
    private Handler delayDisconnectHandler;
    private final String mAction;
    private Handler mBinderTimeoutHandler;
    private Context mContext;
    private final String mService;
    private IBinder serviceBinder;

    public interface BinderCallBack {
        void onBinderFailed(int r1);

        void onBinderFailed(int r1, Intent r2);

        void onNullBinding(ComponentName r1);

        void onServiceConnected(ComponentName r1, IBinder r2);

        void onServiceDisconnected(ComponentName r1);

        void onTimedDisconnected();
    }

    public BinderAdapter(Context r2, String r3, String r4) {
        this.LOCK_CONNECT_TIMEOUT_HANDLER = new Object();
        this.bindFail = false;
        this.mBinderTimeoutHandler = null;
        this.delayDisconnectHandler = null;
        this.mContext = r2;
        this.mAction = r3;
        this.mService = r4;
    }

    static /* synthetic */ void access$000(BinderAdapter r0) {
        r0.binderServiceFailed();
    }

    static /* synthetic */ BinderCallBack access$100(BinderAdapter r0) {
        return r0.getCallBack();
    }

    private void bindCoreService() {
        if (TextUtils.isEmpty(this.mAction) == false) goto L5;
    L6:
        getBindFailPendingIntent();
    L7:
        Intent r0 = new Intent(this.mAction);
        r0.setPackage(this.mService);
        Object r1 = this.LOCK_CONNECT_TIMEOUT_HANDLER;
        monitor-enter(r1);
    L18:
        th = move-exception;
        throw th;
    L10:
        if (this.mContext.bindService(r0, this, 1) == false) goto L14;
        postConnDelayHandle();     // Catch: Throwable -> L18
        monitor-exit(r1);     // Catch: Throwable -> L18
        return;
    L14:
        this.bindFail = true;     // Catch: Throwable -> L18
        monitor-exit(r1);     // Catch: Throwable -> L18
        getBindFailPendingIntent();
        return;
    L5:
        if (TextUtils.isEmpty(this.mService) == false) goto L7;
        goto L6
    }

    private void binderServiceFailed() {
        BinderCallBack r0 = getCallBack();
        if (r0 == null) goto L6;
        r0.onBinderFailed(-1);
        return;
    }

    private void cancelConnDelayHandle() {
        Object r0 = this.LOCK_CONNECT_TIMEOUT_HANDLER;
        monitor-enter(r0);
        Handler r1 = this.mBinderTimeoutHandler;     // Catch: Throwable -> L9
        if (r1 == null) goto L7;
        r1.removeMessages(getConnTimeOut());     // Catch: Throwable -> L9
        this.mBinderTimeoutHandler = null;     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }

    private void delayedUnbind() {
        Handler r0 = new Handler(Looper.getMainLooper(), new AnonymousClass2(this));
        this.delayDisconnectHandler = r0;
        r0.sendEmptyMessageDelayed(getMsgDelayDisconnect(), 1800000);
    }

    private void getBindFailPendingIntent() {
        HMSLog.e(TAG, "In connect, bind core service fail");
        ComponentName r1 = new ComponentName(this.mContext.getApplicationInfo().packageName, "com.huawei.hms.activity.BridgeActivity");
        Intent r0 = new Intent();
        r0.setComponent(r1);
        r0.putExtra(BridgeActivity.EXTRA_DELEGATE_CLASS_NAME, BindingFailedResolution.class.getName());
        BinderCallBack r2 = getCallBack();
        if (r2 == null) goto L6;
        r2.onBinderFailed(-1, r0);
        return;
    }

    private BinderCallBack getCallBack() {
        return this.callback;
    }

    private void postConnDelayHandle() {
        Handler r0 = this.mBinderTimeoutHandler;
        if (r0 == null) goto L5;
        r0.removeMessages(getConnTimeOut());
    L6:
        this.mBinderTimeoutHandler.sendEmptyMessageDelayed(getConnTimeOut(), 10000);
        return;
    L5:
        this.mBinderTimeoutHandler = new Handler(Looper.getMainLooper(), new AnonymousClass1(this));
        goto L6
    }

    private void removeDelayDisconnectTask() {
        HMSLog.d(TAG, "removeDelayDisconnectTask.");
        monitor-enter(BinderAdapter.class);
        Handler r1 = this.delayDisconnectHandler;     // Catch: Throwable -> L9
        if (r1 == null) goto L7;
        r1.removeMessages(getMsgDelayDisconnect());     // Catch: Throwable -> L9
    L7:
        monitor-exit(BinderAdapter.class);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }

    public void binder(BinderCallBack r1) {
        if (r1 != null) goto L4;
        return;
    L4:
        this.callback = r1;
        bindCoreService();
    }

    protected int getConnTimeOut() {
        return 0;
    }

    protected int getMsgDelayDisconnect() {
        return 0;
    }

    public IBinder getServiceBinder() {
        return this.serviceBinder;
    }

    @Override // android.content.ServiceConnection
    public void onNullBinding(ComponentName r3) {
        HMSLog.e(TAG, "Enter onNullBinding, than unBind.");
        if (this.bindFail == false) goto L6;
        this.bindFail = false;
        return;
    L6:
        unBind();
        cancelConnDelayHandle();
        BinderCallBack r0 = getCallBack();
        if (r0 == null) goto L10;
        r0.onNullBinding(r3);
        return;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName r3, IBinder r4) {
        HMSLog.i(TAG, "BinderAdapter Enter onServiceConnected.");
        this.serviceBinder = r4;
        cancelConnDelayHandle();
        BinderCallBack r0 = getCallBack();
        if (r0 == null) goto L5;
        r0.onServiceConnected(r3, r4);
    L5:
        delayedUnbind();
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName r3) {
        HMSLog.i(TAG, "Enter onServiceDisconnected.");
        BinderCallBack r0 = getCallBack();
        if (r0 == null) goto L5;
        r0.onServiceDisconnected(r3);
    L5:
        removeDelayDisconnectTask();
    }

    public void unBind() {
        Util.unBindServiceCatchException(this.mContext, this);
    }

    public void updateDelayTask() {
        HMSLog.d(TAG, "updateDelayTask.");
        monitor-enter(BinderAdapter.class);
        Handler r1 = this.delayDisconnectHandler;     // Catch: Throwable -> L9
        if (r1 == null) goto L7;
        r1.removeMessages(getMsgDelayDisconnect());     // Catch: Throwable -> L9
        this.delayDisconnectHandler.sendEmptyMessageDelayed(getMsgDelayDisconnect(), 1800000);     // Catch: Throwable -> L9
    L7:
        monitor-exit(BinderAdapter.class);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }
}
