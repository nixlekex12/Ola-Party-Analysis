package com.huawei.hms.common.internal;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.huawei.hms.common.HuaweiApi;
import com.huawei.hms.core.aidl.IAIDLInvoke;
import com.huawei.hms.support.log.HMSLog;
import com.yy.base.taskexecutor.hook.b;
import com.yy.base.taskexecutor.hook.f;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: classes4.dex */
public class RequestManager implements Handler.Callback {
    private static final Object LOCK_OBJECT = null;
    public static final int NOTIFY_CONNECT_FAILED = 10012;
    public static final int NOTIFY_CONNECT_SUCCESS = 10011;
    public static final int NOTIFY_CONNECT_SUSPENDED = 10013;
    private static final String TAG = "RequestManager";
    private static Map<String, HuaweiApi.RequestHandler> connectedReqMap;
    private static Handler mHandler;
    private static volatile RequestManager mInstance;
    private static Queue<HuaweiApi.RequestHandler> requestQueue;

    static {
        LOCK_OBJECT = new Object();
        requestQueue = new ConcurrentLinkedQueue();
        connectedReqMap = new LinkedHashMap();
    }

    private RequestManager(Looper r2) {
        mHandler = new Handler(r2, this);
    }

    static /* synthetic */ Map access$000() {
        return connectedReqMap;
    }

    public static void addRequestToQueue(HuaweiApi.RequestHandler r1) {
        requestQueue.add(r1);
    }

    public static void addToConnectedReqMap(final String r2, final HuaweiApi.RequestHandler r3) {
        if (mHandler != null) goto L5;
        return;
    L5:
        HMSLog.i(TAG, "addToConnectedReqMap");
        mHandler.post(new AnonymousClass1(r2, r3));
    }

    public static Handler getHandler() {
        return mHandler;
    }

    public static RequestManager getInstance() {
        Object r0 = LOCK_OBJECT;
        monitor-enter(r0);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (mInstance != null) goto L7;
        b r1 = new b(TAG, "\u200bcom.huawei.hms.common.internal.RequestManager", "com.huawei.hms.common.internal.RequestManager#getInstance");     // Catch: Throwable -> L10
        f.h(r1, "\u200bcom.huawei.hms.common.internal.RequestManager").start();     // Catch: Throwable -> L10
        mInstance = new RequestManager(r1.getLooper());     // Catch: Throwable -> L10
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L10
        return mInstance;
    }

    private void handleConnectFailed(Message r4) {
        HMSLog.i(TAG, "NOTIFY_CONNECT_FAILED.");
        BaseHmsClient.ConnectionResultWrapper r5 = (BaseHmsClient.ConnectionResultWrapper) r4.obj;     // Catch: RuntimeException -> L5
        HuaweiApi.RequestHandler r1 = r5.getRequest();     // Catch: RuntimeException -> L5
        requestQueue.remove(r1);     // Catch: RuntimeException -> L5
        r1.onConnectionFailed(r5.getConnectionResult());     // Catch: RuntimeException -> L5
        return;
    L5:
        e = move-exception;
        HMSLog.e(TAG, "<handleConnectFailed> handle Failed" + e.getMessage());
    }

    private void handleConnectSuccess() {
    L3:
        if (requestQueue.isEmpty() == true) goto L11;
        HuaweiApi.RequestHandler r0 = requestQueue.poll();
        if (r0 == null) goto L3;
        Object r1 = r0.getClient();
        if ((r1 instanceof BaseHmsClient) == false) goto L3;
        BaseHmsClient r2 = (BaseHmsClient) r1;
        r2.setService(IAIDLInvoke.Stub.asInterface(r2.getAdapter().getServiceBinder()));
        r0.onConnected();
        goto L3
    }

    private void handleConnectSuspend() {
        HMSLog.i(TAG, "NOTIFY_CONNECT_SUSPENDED.");
    L4:
        if (requestQueue.isEmpty() == true) goto L6;
        requestQueue.poll().onConnectionSuspended(1);
        goto L4
    L6:
        notifyRunningRequestConnectSuspend();
    }

    private void notifyRunningRequestConnectSuspend() {
        HMSLog.i(TAG, "notifyRunningRequestConnectSuspend, connectedReqMap.size(): " + connectedReqMap.size());
        Iterator<Map.Entry<String, HuaweiApi.RequestHandler>> r0 = connectedReqMap.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L11;
        r0.next().getValue().onConnectionSuspended(1);     // Catch: RuntimeException -> L8
    L10:
        r0.remove();
    L8:
        e = move-exception;
        HMSLog.e(TAG, "NOTIFY_CONNECT_SUSPENDED Exception: " + e.getMessage());
        goto L10
    }

    public static void removeReqByTransId(final String r2) {
        if (mHandler != null) goto L5;
        return;
    L5:
        HMSLog.i(TAG, "removeReqByTransId");
        mHandler.post(new AnonymousClass2(r2));
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message r5) {
        if (r5 != null) goto L5;
        return false;
    L5:
        HMSLog.i(TAG, "RequestManager handleMessage.");
        switch(r5.what) {
            case 10011: goto L13;
            case 10012: goto L11;
            case 10013: goto L9;
            default: goto L7;
        };
    L7:
        HMSLog.i(TAG, "handleMessage unknown msg:" + r5.what);
        return false;
    L9:
        handleConnectSuspend();
        return true;
    L11:
        handleConnectFailed(r5);
        return true;
    L13:
        handleConnectSuccess();
        return true;
    }
}
