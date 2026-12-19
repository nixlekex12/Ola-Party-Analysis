package com.zing.zalo.devicetrackingsdk;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import com.yy.base.taskexecutor.hook.b;
import com.yy.base.taskexecutor.hook.f;
import com.zing.zalo.zalosdk.core.BuildConfig;
import com.zing.zalo.zalosdk.core.log.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class DeviceTracking implements Handler.Callback {
    private static DeviceTracking baseAppInfoInstance;
    Api api;
    private String appID;
    private Context context;
    private Handler handler;
    private List<GetInfoListener> infoListeners;
    private boolean isGeneratingDeviceId;
    private boolean isGeneratingSDKId;
    public boolean isInitialized;
    private BaseAppInfoStorage storage;
    private HandlerThread thread;

    public interface GetInfoListener {
        void onGetDeviceIdComplete(String r1);
    }

    static {
        baseAppInfoInstance = new DeviceTracking();
    }

    DeviceTracking() {
        this.infoListeners = new ArrayList();
        this.api = new Api();
    }

    DeviceTracking(Api r2, Handler r3) {
        this.infoListeners = new ArrayList();
        this.api = r2;
        this.handler = r3;
    }

    private void callbackAndResetListener(String r3) {
        monitor-enter(this);
        List<GetInfoListener> r0 = this.infoListeners;     // Catch: Throwable -> L17
        if (r0 != null) goto L6;
    L15:
        monitor-exit(this);     // Catch: Throwable -> L17
        return;
    L6:
        if (r0.size() == 0) goto L15;
        ArrayList r1 = new ArrayList(this.infoListeners);     // Catch: Throwable -> L17
        this.infoListeners.clear();     // Catch: Throwable -> L17
        monitor-exit(this);     // Catch: Throwable -> L17
        Iterator r2 = r1.iterator();
    L12:
        if (r2.hasNext() == false) goto L14;
        ((GetInfoListener) r2.next()).onGetDeviceIdComplete(r3);
        goto L12
    L14:
        return;
    L17:
        th = move-exception;
        throw th;
    }

    private void generateDeviceIdIfNeeded() {
        monitor-enter(this);
    L25:
        th = move-exception;
        throw th;
    L4:
        if (this.isGeneratingDeviceId == false) goto L6;
    L23:
        monitor-exit(this);     // Catch: Throwable -> L25
        return;
    L6:
        if (isDeviceIdValid() == true) goto L23;
        this.isGeneratingDeviceId = true;     // Catch: Throwable -> L25
        monitor-exit(this);     // Catch: Throwable -> L25
        Api r0 = this.api;
        r0.viewer = this.storage.getViewer();
        Api r1 = this.api;
        r1.sdkId = this.storage.getSDKId();
        Api.DeviceIdResponse r2 = this.api.getDeviceId(this.context, this.storage.getDeviceId());     // Catch: Exception -> L28
        this.storage.setDeviceId(r2.deviceId, r2.expireTime);     // Catch: Exception -> L28
        String r3 = r2.deviceId;     // Catch: Exception -> L28
        if (r3 != null) goto L14;
        r3 = "";
    L14:
        callbackAndResetListener(r3);     // Catch: Exception -> L28
    L15:
        monitor-enter(this);
        this.isGeneratingDeviceId = false;     // Catch: Throwable -> L20
        monitor-exit(this);     // Catch: Throwable -> L20
        return;
    L20:
        th = move-exception;
        throw th;
    }

    private void generateSDKIdIfNeeded() {
        String r0 = this.storage.getSDKId();
        String r1 = this.storage.getPrivateKey();
        if (TextUtils.isEmpty(r0) == false) goto L5;
    L7:
        monitor-enter(this);
    L26:
        th = move-exception;
        throw th;
    L9:
        if (this.isGeneratingSDKId == false) goto L12;
        monitor-exit(this);     // Catch: Throwable -> L26
        return;
    L12:
        this.isGeneratingSDKId = true;     // Catch: Throwable -> L26
        monitor-exit(this);     // Catch: Throwable -> L26
        Api r2 = this.api;     // Catch: Exception -> L16
        r2.viewer = this.storage.getViewer();     // Catch: Exception -> L16
        Api.SDKIdResponse r3 = this.api.getSdkId(this.context);     // Catch: Exception -> L16
        this.storage.setSDKId(r3.sdkId, r3.privateKey);     // Catch: Exception -> L16
    L18:
        monitor-enter(this);
        this.isGeneratingSDKId = false;     // Catch: Throwable -> L23
        monitor-exit(this);     // Catch: Throwable -> L23
        return;
    L23:
        th = move-exception;
        throw th;
    L16:
        e = move-exception;
        Log.e(e);
        goto L18
    L5:
        if (TextUtils.isEmpty(r1) == true) goto L7;
    }

    public static DeviceTracking getInstance() {
        return baseAppInfoInstance;
    }

    private boolean hasDeviceId() {
        if (this.isInitialized == false) goto L13;
        BaseAppInfoStorage r0 = this.storage;
        if (r0 == null) goto L16;
        String r1 = r0.getDeviceId();
        if (r1 != null) goto L10;
        return false;
    L10:
        if (r1.equals("") == true) goto L15;
        return true;
    L15:
        return false;
    L16:
        return false;
    L13:
        return false;
    }

    private boolean isDeviceIdValid() {
        if (this.isInitialized == false) goto L14;
        BaseAppInfoStorage r0 = this.storage;
        if (r0 == null) goto L18;
        String r1 = r0.getDeviceId();
        if (this.storage.getDeviceIdExpiredTime() <= System.currentTimeMillis()) goto L15;
        if (r1 != null) goto L11;
        return false;
    L11:
        if (r1.equals("") == true) goto L17;
        return true;
    L17:
        return false;
    L15:
        return false;
    L18:
        return false;
    L14:
        return false;
    }

    private void loadDeviceId() {
        this.storage.loadDeviceId();
        if (isDeviceIdValid() == false) goto L5;
        callbackAndResetListener(this.storage.getDeviceId());
        return;
    L5:
        generateDeviceIdIfNeeded();
    }

    private synchronized void sendMessage(int r6) {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (this.handler != null) goto L6;
        b r0 = new b("zdt-device-tracker", 5, "\u200bcom.zing.zalo.devicetrackingsdk.DeviceTracking", "com.zing.zalo.devicetrackingsdk.DeviceTracking#sendMessage");     // Catch: Throwable -> L11
        this.thread = r0;     // Catch: Throwable -> L11
        f.h(r0, "\u200bcom.zing.zalo.devicetrackingsdk.DeviceTracking").start();     // Catch: Throwable -> L11
        this.handler = new Handler(this.thread.getLooper(), this);     // Catch: Throwable -> L11
    L6:
        Message r7 = this.handler.obtainMessage(r6);     // Catch: Throwable -> L11
        if (r7 == null) goto L9;
        this.handler.sendMessage(r7);     // Catch: Throwable -> L11
    L9:
        monitor-exit(this);
    }

    public String getDeviceId() {
        if (this.isInitialized == true) goto L7;
        return null;
    L7:
        if (isDeviceIdValid() == true) goto L10;
        sendMessage(16385);
    L10:
        return this.storage.getDeviceId();
    }

    public void getDeviceId(GetInfoListener r3) {
        if (hasDeviceId() == false) goto L9;
        if (r3 == null) goto L7;
        r3.onGetDeviceIdComplete(this.storage.getDeviceId());
    L7:
        if (isDeviceIdValid() == true) goto L23;
    L19:
        sendMessage(16385);
        return;
    L23:
        return;
    L9:
        if (r3 == null) goto L18;
        monitor-enter(this);
        this.infoListeners.add(r3);     // Catch: Throwable -> L14
        monitor-exit(this);     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    L18:
        if (this.isInitialized == true) goto L19;
    }

    public long getDeviceIdExpireTime() {
        if (this.isInitialized == true) goto L7;
        return 0;
    L7:
        return this.storage.getDeviceIdExpiredTime();
    }

    public String getPrivateKey() {
        if (this.isInitialized == true) goto L5;
        return null;
    L5:
        String r0 = this.storage.getPrivateKey();
        if (TextUtils.isEmpty(r0) == true) goto L8;
        return r0;
    L8:
        sendMessage(16386);
        return null;
    }

    public String getSDKId() {
        if (this.isInitialized == true) goto L7;
        return null;
    L7:
        return this.storage.getSDKId();
    }

    public String getVersion() {
        return BuildConfig.VERSION_NAME;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message r1) {
        switch(r1.what) {
            case 16384: goto L7;
            case 16385: goto L6;
            case 16386: goto L8;
            default: goto L4;
        };
    L4:
        return false;
    L6:
        generateDeviceIdIfNeeded();
        return true;
    L7:
        loadDeviceId();
        this.storage.loadSDKId();
    L8:
        generateSDKIdIfNeeded();
        return true;
    }

    public synchronized void initDeviceTracking(Context r2, BaseAppInfoStorage r3, String r4) {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (this.isInitialized == false) goto L7;
        monitor-exit(this);
        return;
    L7:
        this.storage = r3;     // Catch: Throwable -> L10
        this.context = r2;     // Catch: Throwable -> L10
        this.appID = r4;     // Catch: Throwable -> L10
        Api r5 = this.api;     // Catch: Throwable -> L10
        r5.appId = r4;     // Catch: Throwable -> L10
        r5.isPreInstalled = r3.ispreInstalled();     // Catch: Throwable -> L10
        this.isInitialized = true;     // Catch: Throwable -> L10
        sendMessage(16384);     // Catch: Throwable -> L10
        monitor-exit(this);
    }

    public JSONObject prepareCommonHeaderData() {
        return this.api.prepareCommonHeaderData(this.context);
    }

    public JSONObject prepareDeviceIdData() {
        return this.api.prepareDeviceIdData(this.context);
    }

    public JSONObject prepareExtraInfo(int r2) {
        return this.api.prepareExtraInfo(r2);
    }

    public JSONObject prepareTrackingData() {
        return this.api.prepareTrackingData(this.context, this.storage.getDeviceId(), System.currentTimeMillis());
    }
}
