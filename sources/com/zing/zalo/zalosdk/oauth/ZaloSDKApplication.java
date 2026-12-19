package com.zing.zalo.zalosdk.oauth;

import android.app.Application;
import android.content.Context;
import com.zing.zalo.devicetrackingsdk.AppTracker;
import com.zing.zalo.devicetrackingsdk.BaseAppInfoStorage;
import com.zing.zalo.devicetrackingsdk.DeviceTracking;
import com.zing.zalo.zalosdk.ZaloSDKCore;
import com.zing.zalo.zalosdk.core.helper.AppInfo;
import com.zing.zalo.zalosdk.core.helper.Utils;

/* JADX INFO: loaded from: classes10.dex */
public class ZaloSDKApplication extends Application {
    private static AppTracker.Listener a = null;
    protected static String appID = null;
    protected static String facebookAppID = "";

    class a implements DeviceTracking.GetInfoListener {
        final /* synthetic */ Context a;
        final /* synthetic */ BaseAppInfoStorage b;
        final /* synthetic */ DeviceTracking c;

        a(Context r1, BaseAppInfoStorage r2, DeviceTracking r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.zing.zalo.devicetrackingsdk.DeviceTracking.GetInfoListener
        public void onGetDeviceIdComplete(String r5) {
            new AppTracker(this.a, this.b, ZaloSDKApplication.appID, this.c).setListener(ZaloSDKApplication.a());
            ZaloSDKApplication.a(null);
        }
    }

    static {
    }

    public ZaloSDKApplication() {
    }

    static /* synthetic */ AppTracker.Listener a() {
        return a;
    }

    static /* synthetic */ AppTracker.Listener a(AppTracker.Listener r0) {
        a = r0;
        return r0;
    }

    private static void a(Application r1) {
        appID = AppInfo.getAppId(r1);
        facebookAppID = AppInfo.getFacebookAppId(r1);
        ZaloSDKCore.init(r1);
        a(r1);
        Utils.initZingAnalytics(r1, appID);
        ZaloSDK.Instance.initialize(r1);
    }

    private static void a(Context r3) {
        BaseAppInfoStorage r0 = new BaseAppInfoStorage(r3);
        DeviceTracking r1 = DeviceTracking.getInstance();
        r1.initDeviceTracking(r3, r0, appID);
        r1.getDeviceId(new a(r3, r0, r1));
    }

    public static void setAppTrackerListener(AppTracker.Listener r0) {
        a = r0;
    }

    public static void wrap(Application r0) {
        a(r0);
    }

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        a(this);
    }
}
