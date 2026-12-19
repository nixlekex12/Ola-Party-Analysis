package com.tradplus.ads.base.util;

import android.content.Context;
import android.os.Build;
import com.tradplus.ads.base.GlobalTradPlus;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public class PrivacyDataInfo {
    private static PrivacyDataInfo mInstance;
    private boolean isCanUsePhoneState;
    private HashMap<String, Boolean> mPrivacyDeviceParam;

    public PrivacyDataInfo() {
        this.mPrivacyDeviceParam = new HashMap();
        this.isCanUsePhoneState = false;
    }

    public static PrivacyDataInfo getInstance() {
        if (mInstance != null) goto L15;
        monitor-enter(PrivacyDataInfo.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (mInstance != null) goto L9;
        mInstance = new PrivacyDataInfo();     // Catch: Throwable -> L11
    L9:
        monitor-exit(PrivacyDataInfo.class);     // Catch: Throwable -> L11
    L15:
        return mInstance;
    }

    public void canUsePhoneState(boolean r1) {
        this.isCanUsePhoneState = r1;
    }

    public String getModel() {
        HashMap<String, Boolean> r0 = this.mPrivacyDeviceParam;
        if (r0 == null) goto L9;
        if (r0.containsKey("model") == false) goto L9;
        return "";
    L9:
        return Build.MODEL;
    }

    public String getOSName() {
        HashMap<String, Boolean> r0 = this.mPrivacyDeviceParam;
        if (r0 == null) goto L9;
        if (r0.containsKey("os_vn") == false) goto L9;
        return "";
    L9:
        return Build.MANUFACTURER;
    }

    public int getOSVersion() {
        HashMap<String, Boolean> r0 = this.mPrivacyDeviceParam;
        if (r0 == null) goto L9;
        if (r0.containsKey("os_vc") == false) goto L9;
        return 0;
    L9:
        return Build.VERSION.SDK_INT;
    }

    public int getOrientationInt() {
        if (this.mPrivacyDeviceParam.containsKey("orient") == false) goto L5;
        return 1;
    L5:
        Context r0 = GlobalTradPlus.getInstance().getContext();
        if (r0 != null) goto L9;
        return 1;
    L9:
        return r0.getResources().getConfiguration().orientation;
    }

    public HashMap<String, Boolean> getPrivacyDeviceParam() {
        if (this.isCanUsePhoneState == false) goto L8;
        HashMap<String, Boolean> r0 = this.mPrivacyDeviceParam;
        if (r0 == null) goto L17;
        r0.remove("imei");
        this.mPrivacyDeviceParam.remove("imsi");
        this.mPrivacyDeviceParam.remove("mac");
    L17:
        return this.mPrivacyDeviceParam;
    L8:
        if (this.mPrivacyDeviceParam.containsKey("imei") == true) goto L11;
        this.mPrivacyDeviceParam.put("imei", Boolean.FALSE);
    L11:
        if (this.mPrivacyDeviceParam.containsKey("imsi") == true) goto L14;
        this.mPrivacyDeviceParam.put("imsi", Boolean.FALSE);
    L14:
        if (this.mPrivacyDeviceParam.containsKey("mac") == true) goto L17;
        this.mPrivacyDeviceParam.put("mac", Boolean.FALSE);
        goto L17
    }

    public boolean isPrivacyDeviceInfo() {
        HashMap<String, Boolean> r0 = this.mPrivacyDeviceParam;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.isEmpty() == true) goto L7;
        return true;
    }

    public void setPrivacyDeviceInfo(String... r6) {
        if (r6 == null) goto L9;
        int r0 = r6.length;
        int r1 = 0;
    L4:
        if (r1 >= r0) goto L13;
        String r2 = r6[r1];
        if (r2 == null) goto L8;
        this.mPrivacyDeviceParam.put(r2, Boolean.FALSE);
    L8:
        r1 = r1 + 1;
        goto L4
    L13:
        return;
    }
}
