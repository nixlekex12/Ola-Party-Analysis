package com.tradplus.ads.base.network;

import android.content.Context;
import android.text.TextUtils;
import com.tradplus.ads.base.GlobalTradPlus;
import com.tradplus.ads.base.TradPlus;
import com.tradplus.ads.base.network.response.UserDataInfo;
import com.tradplus.ads.base.util.PrivacyDataInfo;
import com.tradplus.ads.common.util.CustomLogUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class TPSettingManager {
    private static TPSettingManager instance;
    private boolean isGlobalCloseAutoload;
    private boolean isGlobalCloseLimitReload;
    private boolean isHttpEncrypt;
    private ArrayList<String> mServerAutoLoadUnitId;
    private ConcurrentHashMap<String, Object> mUserSettingParam;
    private String oaid;

    public TPSettingManager() {
        this.isGlobalCloseAutoload = false;
        this.isGlobalCloseLimitReload = false;
        this.isHttpEncrypt = false;
        this.mServerAutoLoadUnitId = new ArrayList();
        this.mUserSettingParam = new ConcurrentHashMap();
    }

    private void canReadOaid(Map<String, Object> r3) {
        if (r3.containsKey("oaid") == false) goto L13;
        Object r4 = r3.get("oaid");
        if ((r4 instanceof String) == false) goto L14;
        String r5 = (String) r4;
        if (TextUtils.isEmpty(r5) == true) goto L15;
        Context r0 = GlobalTradPlus.getInstance().getContext();
        if (r0 == null) goto L11;
        TradPlus.setDevOaid(r0, r5);
        return;
    L11:
        setOaid(r5);
        return;
    L15:
        return;
    L14:
        return;
    }

    private void checkUID2(Map<String, Object> r4) {
        UserDataInfo r1 = new UserDataInfo();
    L13:
        th = move-exception;
        th.printStackTrace();
        return;
    L4:
        if (r4.containsKey("uid2_token") == false) goto L6;
        boolean r2 = true;
        String r5 = (String) r4.get("uid2_token");     // Catch: Throwable -> L13
    L8:
        if (TextUtils.isEmpty(r5) == true) goto L10;
        r1.setAdvertisingToken(r5);     // Catch: Throwable -> L13
    L10:
        if (r2 == false) goto L18;
        setUserDataInfo(r1);     // Catch: Throwable -> L13
        return;
    L18:
        return;
    L6:
        r5 = null;
        r2 = false;
        goto L8
    }

    public static TPSettingManager getInstance() {
        if (instance != null) goto L15;
        monitor-enter(TPSettingManager.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (instance != null) goto L9;
        instance = new TPSettingManager();     // Catch: Throwable -> L11
    L9:
        monitor-exit(TPSettingManager.class);     // Catch: Throwable -> L11
    L15:
        return instance;
    }

    public HashMap<String, Object> getCustomDeviceInfo() {
        Object r0 = this.mUserSettingParam.get("custom_device_info");
        if (r0 != null) goto L6;
        return null;
    L6:
        return (HashMap) r0;
    }

    public int getHttpSettingData(String r2) {
        Object r3 = this.mUserSettingParam.get(r2);
        if (r3 == null) goto L12;
        return ((Integer) r3).intValue();
    L6:
        th = move-exception;
        th.printStackTrace();
        return 20000;
    L12:
        return 20000;
    }

    public String getOaid() {
        return this.oaid;
    }

    public boolean isGlobalCloseAutoload() {
        return this.isGlobalCloseAutoload;
    }

    public boolean isGlobalCloseLimitReload() {
        if (this.mUserSettingParam.containsKey("limit_reload_close") == false) goto L8;
        Object r0 = this.mUserSettingParam.get("limit_reload_close");
        if ((r0 instanceof Boolean) == false) goto L8;
        this.isGlobalCloseLimitReload = ((Boolean) r0).booleanValue();
    L8:
        return this.isGlobalCloseLimitReload;
    }

    public boolean isHttpEncrypt() {
        return this.isHttpEncrypt;
    }

    public boolean isOpenAutoLoad(String r6) {
        if (TextUtils.isEmpty(r6) == false) goto L5;
        return true;
    L5:
        Object r0 = this.mUserSettingParam.get("autoload_close");
        if (this.isGlobalCloseAutoload == false) goto L8;
        return false;
    L8:
        if (r0 == null) goto L26;
    L31:
        th = move-exception;
        th.printStackTrace();
        return true;
    L10:
        if ((r0 instanceof ArrayList) == false) goto L18;
        ArrayList r1 = (ArrayList) r0;     // Catch: Throwable -> L31
        int r2 = 0;
    L13:
        if (r2 >= r1.size()) goto L26;
        if (r6.equals(r1.get(r2)) == true) goto L16;
        r2 = r2 + 1;     // Catch: Throwable -> L31
        goto L13
    L16:
        return false;
    L18:
        String[] r3 = (String[]) r0;     // Catch: Throwable -> L31
        int r4 = 0;
    L20:
        if (r4 >= r3.length) goto L26;
        if (r6.equals(r3[r4]) == true) goto L23;
        r4 = r4 + 1;     // Catch: Throwable -> L31
        goto L20
    L23:
        return false;
    L26:
        if (this.mServerAutoLoadUnitId.size() <= 0) goto L30;
        return !this.mServerAutoLoadUnitId.contains(r6);
    L30:
        return true;
    }

    public void setGlobalCloseAutoload(boolean r1) {
        this.isGlobalCloseAutoload = r1;
    }

    public void setGlobalCloseLimitReload(boolean r1) {
        this.isGlobalCloseLimitReload = r1;
    }

    public void setHttpEncrypt(boolean r1) {
        this.isHttpEncrypt = r1;
    }

    public void setOaid(String r1) {
        this.oaid = r1;
    }

    public void setServerAutoLoad(String r4, boolean r5) {
        if (this.mServerAutoLoadUnitId != null) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r4) == true) goto L11;
        if (r5 == true) goto L8;
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.CLOSE_AUTOLOAD, " unitId == " + r4);
        this.mServerAutoLoadUnitId.add(r4);
        return;
    L8:
        this.mServerAutoLoadUnitId.remove(r4);
        return;
    }

    public void setSettingDataParam(Map<String, Object> r9) {
        if (r9 != null) goto L5;
        return;
    L5:
        if (PrivacyDataInfo.getInstance().isPrivacyDeviceInfo() == false) goto L10;
        HashMap<String, Boolean> r0 = PrivacyDataInfo.getInstance().getPrivacyDeviceParam();
        if (r0 == null) goto L12;
        if (r0.containsKey("device_oaid") == false) goto L10;
    L12:
        if (r9.containsKey("autoload_close") == false) goto L30;
        Object r1 = r9.get("autoload_close");
        int r3 = 0;
        if ((r1 instanceof ArrayList) == false) goto L23;
        ArrayList r2 = (ArrayList) r1;
    L17:
        if (r3 >= r2.size()) goto L30;
        String r4 = (String) r2.get(r3);
        if (TextUtils.isEmpty(r4) == true) goto L21;
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.CLOSE_AUTOLOAD, " unitId == " + r4);
    L21:
        r3 = r3 + 1;
        goto L17
    L23:
        if ((r1 instanceof String[]) == false) goto L30;
        String[] r5 = (String[]) r1;
        int r6 = r5.length;
    L25:
        if (r3 >= r6) goto L30;
        String r7 = r5[r3];
        if (TextUtils.isEmpty(r7) == true) goto L29;
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.CLOSE_AUTOLOAD, " unitId == " + r7);
    L29:
        r3 = r3 + 1;
    L30:
        this.mUserSettingParam.putAll(r9);
        checkUID2(r9);
        return;
    L10:
        canReadOaid(r9);
        goto L12
    }

    public void setUserDataInfo(UserDataInfo r2) {
        TTDUtilManager.getInstance().setUserDataInfo(r2);
    }
}
