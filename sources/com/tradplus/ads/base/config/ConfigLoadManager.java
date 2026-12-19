package com.tradplus.ads.base.config;

import android.content.Context;
import android.util.Base64;
import android.util.Log;
import com.tradplus.ads.base.GlobalTradPlus;
import com.tradplus.ads.base.common.TPTaskManager;
import com.tradplus.ads.base.network.TPSettingManager;
import com.tradplus.ads.base.network.response.ConfigResponse;
import com.tradplus.ads.base.network.util.TradPlusConfigLoadUtils;
import com.tradplus.ads.base.util.TestDeviceUtil;
import com.tradplus.ads.common.serialization.JSON;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class ConfigLoadManager {
    private static ConfigLoadManager mInstance;
    private ConcurrentHashMap<String, ConfigResponse> mConfigResponses;

    public interface ConfigLoadListener {
        void onFailed(int r1, String r2);

        void onSuccess(ConfigResponse r1);
    }

    static {
    }

    private ConfigLoadManager() {
        this.mConfigResponses = new ConcurrentHashMap();
    }

    static /* synthetic */ boolean access$000(ConfigLoadManager r0, Context r1, String r2, ConfigResponse r3) {
        return r0.checkConfigTimeout(r1, r2, r3);
    }

    static /* synthetic */ void access$100(ConfigLoadManager r0, ConfigResponse r1, String r2) {
        r0.setServerAutoLoad(r1, r2);
    }

    static /* synthetic */ ConcurrentHashMap access$200(ConfigLoadManager r0) {
        return r0.mConfigResponses;
    }

    private boolean checkConfigTimeout(Context r10, final String r11, ConfigResponse r12) {
        if (r12 != null) goto L6;
        return true;
    L6:
        if (TradPlusConfigLoadUtils.isConfigExpires(r12.getCreateTime(), r12.getExpires()) == true) goto L8;
        return false;
    L8:
        if (TestDeviceUtil.getInstance().isTools() == true) goto L13;
        final String r1 = UserValueGroupManager.getInstance(r11).getConfigEcpmUid(r12);
        final TradPlusConfigLoadUtils r8 = new TradPlusConfigLoadUtils(r10, r11, r12.getResp_uid(), r12.getResp_time());
        r8.setOnConfigListener(new AnonymousClass2(this, r11, r1));
        TPTaskManager.getInstance().runDyCorePool(new AnonymousClass3(this, r8));
        return true;
    L13:
        return false;
    }

    public static synchronized ConfigLoadManager getInstance() {
        monitor-enter(ConfigLoadManager.class);
    L18:
        th = move-exception;
        throw th;
    L5:
        if (mInstance != null) goto L15;
        monitor-enter(ConfigLoadManager.class);     // Catch: Throwable -> L18
    L12:
        th = move-exception;
        throw th;     // Catch: Throwable -> L18
    L8:
        if (mInstance != null) goto L10;
        mInstance = new ConfigLoadManager();     // Catch: Throwable -> L12
    L10:
        monitor-exit(ConfigLoadManager.class);     // Catch: Throwable -> L12
    L15:
        ConfigLoadManager r1 = mInstance;     // Catch: Throwable -> L18
        monitor-exit(ConfigLoadManager.class);
        return r1;
    }

    private void setServerAutoLoad(ConfigResponse r2, String r3) {
        if (r2 != null) goto L5;
        return;
    L5:
        if (r2.getOpen_auto_load() != 0) goto L7;
        TPSettingManager r4 = TPSettingManager.getInstance();
        boolean r0 = false;
    L8:
        r4.setServerAutoLoad(r3, r0);
        return;
    L7:
        r4 = TPSettingManager.getInstance();
        r0 = true;
        goto L8
    }

    public void clearConfigResponse() {
        this.mConfigResponses.clear();
    }

    public String getCurrentConfig(String r3) {
        ConfigResponse r4 = getLocalConfigResponse(r3);
        if (r4 != null) goto L10;
        return "";
    L10:
        return Base64.encodeToString(JSON.toJSONString(r4).getBytes(), 0);
    L7:
        e = move-exception;
        e.printStackTrace();
        return "";
    }

    public ConfigResponse getLocalConfigResponse(String r3) {
        String r4 = UserValueGroupManager.getInstance(r3).matchConfigByEcpmUid();
        ConfigResponse r0 = this.mConfigResponses.get(r4);
        if (r0 == null) goto L5;
        return r0;
    L5:
        ConfigResponse r1 = TradPlusConfigUtils.getInstance().getConfigByUnitId(r4);
        if (r1 == null) goto L8;
        this.mConfigResponses.put(r4, r1);
    L8:
        return r1;
    }

    public long getLocalRefreshTime(String r5) {
        ConfigResponse r0 = this.mConfigResponses.get(r5);
        if (r0 != null) goto L5;
        ConfigResponse r1 = TradPlusConfigUtils.getInstance().getConfigByUnitId(r5);
        if (r1 == null) goto L10;
        long r2 = r1.getRefreshTime();
        this.mConfigResponses.put(r5, r1);
        return r2;
    L10:
        return 0;
    L5:
        return r0.getRefreshTime();
    }

    public ConfigResponse getMemoryConfigResponse(String r2) {
        String r3 = UserValueGroupManager.getInstance(r2).matchConfigByEcpmUid();
        return this.mConfigResponses.get(r3);
    }

    public void loadConfig(final String r9, final ConfigLoadListener r10) {
        final Context r0 = GlobalTradPlus.getInstance().getContext();
        UserValueGroupManager.getInstance(r9).getUvaEcpm();
        String r1 = UserValueGroupManager.getInstance(r9).matchConfigByEcpmUid();
        ConfigResponse r2 = this.mConfigResponses.get(r1);
        if (r2 != null) goto L5;
    L8:
        TradPlusConfigLoadUtils r7 = new TradPlusConfigLoadUtils(r0, r9, "", 0);
        r7.setOnConfigListener(new AnonymousClass1(this, r0, r9, r10));
        r7.load(true);
        return;
    L5:
        if (TradPlusConfigUtils.isIsTestModeByConfig() == true) goto L8;
        r10.onSuccess(r2);
        checkConfigTimeout(r0, r9, r2);
    }

    public void setDefaultConfig(String r4, String r5) {
        if (r5 != null) goto L5;
        return;
    L5:
        if (r5.length() > 0) goto L8;
        return;
    L8:
        if (getLocalConfigResponse(r4) == null) goto L11;
        return;
    L11:
        if (r5.contains("\n") == false) goto L20;
        r5 = r5.replaceAll("\n", "").replaceAll("\r", "").replaceAll(" ", "");
    L20:
        String r1 = new String(Base64.decode(r5.getBytes(), 0), "utf-8");     // Catch: Exception -> L17
        Log.v("ConfigLoadManager", "setDefaultConfig setDefaultConfig decode ========");     // Catch: Exception -> L17
        ConfigResponse r6 = (ConfigResponse) JSON.parseObject(r1, ConfigResponse.class);     // Catch: Exception -> L17
        if (r6 == null) goto L23;
        Log.v("ConfigLoadManager", "setDefaultConfig setDefaultConfig success ========");     // Catch: Exception -> L17
        this.mConfigResponses.put(r4, r6);     // Catch: Exception -> L17
        return;
    L23:
        return;
    L17:
        e = move-exception;
        e.printStackTrace();
    }
}
