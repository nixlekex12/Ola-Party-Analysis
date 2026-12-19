package com.tradplus.ads.base.config;

import android.content.Context;
import android.text.TextUtils;
import com.tradplus.ads.base.bean.UserValueInfo;
import com.tradplus.ads.base.common.TPDataManager;
import com.tradplus.ads.base.db.StoreManager;
import com.tradplus.ads.base.network.TPOpenResponse;
import com.tradplus.ads.base.network.response.ConfigResponse;
import com.tradplus.ads.base.util.TestDeviceUtil;
import com.tradplus.ads.common.util.LogUtil;

/* JADX INFO: loaded from: classes4.dex */
public class TradPlusConfigUtils {
    private static TradPlusConfigUtils instance;
    private static boolean isTestModeByConfig;

    public TradPlusConfigUtils() {
    }

    private boolean checkConfigValid(ConfigResponse r6) {
        boolean r0 = false;
        if (r6 != null) goto L6;
        return false;
    L6:
        if (r6.getWaterfall() == null) goto L20;
        int r1 = 0;
    L9:
        if (r1 >= r6.getWaterfall().size()) goto L20;
        ConfigResponse.WaterfallBean r2 = r6.getWaterfall().get(r1);
        if (TextUtils.isEmpty(r2.getAdsource_placement_id()) == true) goto L18;
        if (TextUtils.isEmpty(r2.getCustomClassName()) == true) goto L18;
        if (r2.checkConfigVaild() == false) goto L18;
        r1 = r1 + 1;
    L18:
        boolean r3 = false;
    L22:
        if (r6.getBiddingwaterfall() == null) goto L36;
        int r4 = 0;
    L25:
        if (r4 >= r6.getBiddingwaterfall().size()) goto L36;
        ConfigResponse.WaterfallBean r5 = r6.getBiddingwaterfall().get(r4);
        if (TextUtils.isEmpty(r5.getAdsource_placement_id()) == true) goto L37;
        if (TextUtils.isEmpty(r5.getCustomClassName()) == true) goto L37;
        if (r5.checkConfigVaild() == false) goto L37;
        r4 = r4 + 1;
    L37:
        LogUtil.ownShow("save config to local = " + r0);
        return r0;
    L36:
        r0 = r3;
    L20:
        r3 = true;
        goto L22
    }

    public static TradPlusConfigUtils getInstance() {
        if (instance != null) goto L6;
        instance = new TradPlusConfigUtils();
    L6:
        return instance;
    }

    public static boolean isIsTestModeByConfig() {
        return isTestModeByConfig;
    }

    public static void setIsTestModeByConfig(boolean r1) {
        if (r1 == false) goto L4;
        StoreManager.clearConfigResponse();
        ConfigLoadManager.getInstance().clearConfigResponse();
    L4:
        isTestModeByConfig = r1;
    }

    public void clearUvaConfig() {
        StoreManager.clearUvaConfig();
    }

    public ConfigResponse getConfigByUnitId(String r3) {
        ConfigResponse r4 = StoreManager.getLocalConfigResponse(r3, true);
        if (r4 != null) goto L6;
        return null;
    L6:
        if (TPDataManager.getInstance().isDebugMode() == true) goto L10;
        if (isIsTestModeByConfig() == true) goto L10;
    L12:
        return r4;
    L10:
        if (TestDeviceUtil.getInstance().isTools() == true) goto L12;
        return null;
    }

    public TPOpenResponse getOpenByUnitId(Context r1, int r2) {
        TPOpenResponse r3 = StoreManager.getLocalTPOpenResponse(true);
        if (TPDataManager.getInstance().isDebugMode() == false) goto L6;
        return null;
    L6:
        return r3;
    }

    public UserValueInfo getUvaConfigByUnitId(String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L7;
        return null;
    L7:
        return StoreManager.getUvaConfigByUid(r2);
    }

    public void setConfigByUnitId(Context r2, String r3, ConfigResponse r4) {
        if (r4.getIs_test_mode() != 1) goto L6;
        return;
    L6:
        if (TextUtils.isEmpty(r3) == false) goto L8;
        return;
    L8:
        StoreManager.saveConfigResponse(r3, r4);
    }

    public void setOpenByUnitId(Context r1, TPOpenResponse r2, int r3) {
        StoreManager.saveTPOpenResponse(r2);
    }

    public void setUvaConfigByUnitId(String r2, UserValueInfo r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (TextUtils.isEmpty(r2) == true) goto L9;
        StoreManager.saveUvaConfig(r2, r3);
        return;
    }
}
