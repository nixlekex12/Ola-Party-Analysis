package com.zing.zalo.zalosdk;

import android.app.Application;
import com.zing.zalo.devicetrackingsdk.BaseAppInfoStorage;
import com.zing.zalo.devicetrackingsdk.DeviceTracking;
import com.zing.zalo.zalosdk.core.helper.AppInfo;
import com.zing.zalo.zalosdk.core.log.Log;
import com.zing.zalo.zalosdk.core.servicemap.ServiceMapManager;

/* JADX INFO: loaded from: classes10.dex */
public class ZaloSDKCore {
    public ZaloSDKCore() {
    }

    public static void enableWriteLogFile(boolean r0) {
        Log.LOG_WRITABLE = Boolean.valueOf(r0);
    }

    public static void init(Application r0) {
        ZaloSDKContext.init(r0);
        initServices(r0);
    }

    private static void initServices(final Application r3) {
        ServiceMapManager.getInstance().load(r3);
        String r0 = AppInfo.getAppId(r3);
        BaseAppInfoStorage r1 = new BaseAppInfoStorage(r3);
        DeviceTracking r2 = DeviceTracking.getInstance();
        r2.initDeviceTracking(r3, r1, r0);
        r2.getDeviceId(new AnonymousClass1(r3));
    }
}
