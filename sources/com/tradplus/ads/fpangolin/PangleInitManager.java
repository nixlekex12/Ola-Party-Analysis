package com.tradplus.ads.fpangolin;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.sdk.openadsdk.api.init.PAGConfig;
import com.bytedance.sdk.openadsdk.api.init.PAGSdk;
import com.tradplus.ads.base.adapter.TPInitMediation;
import com.tradplus.ads.base.util.TestDeviceUtil;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class PangleInitManager extends TPInitMediation {
    private static PangleInitManager sInstance;
    private String appId;
    private boolean ccpa;
    private int ischild;
    private String mName;

    public PangleInitManager() {
        this.ccpa = true;
    }

    static /* synthetic */ String access$000(PangleInitManager r0) {
        return r0.appId;
    }

    private PAGConfig buildNewConfig(Map<String, Object> r3, String r4) {
        if (r3 != null) goto L4;
    L6:
        PAGConfig.Builder r0 = new PAGConfig.Builder();
        r0.appId(r4);
        r0.useTextureView(true);
        r0.titleBarTheme(1);
        r0.supportMultiProcess(false);
        r0.needClearTaskReset(new String[0]);
        if (getGoogleUMP(r0, r3) == true) goto L11;
        Boolean r1 = updateUserConsent(r3);
        if (r1 == null) goto L11;
        r0.setGDPRConsent(r1.booleanValue() ? 1 : 0);
    L11:
        r0.setChildDirected(this.ischild);
        r0.setDoNotSell(1 ^ (this.ccpa ? 1 : 0));
        r0.setUserData(getDataString("tradplus", "19.0.0"));
        r0.debugLog(TestDeviceUtil.getInstance().isNeedTestDevice());
        if (r3.containsKey("app_icon") == false) goto L17;
        int r5 = ((Integer) r3.get("app_icon")).intValue();     // Catch: Throwable -> L18
        if (r5 == 0) goto L17;
        r0.appIcon(r5);     // Catch: Throwable -> L18
    L17:
        return r0.build();
    L4:
        if (r3.size() <= 0) goto L6;
        setPrivacyLaws(r3);
        goto L6
    }

    private static int checkConsent(char[] r4, int r5) {
    L8:
        return 0;
    L4:
        if (r5 < r4.length) goto L6;
        return 0;
    L6:
        int r6 = Integer.parseInt(String.valueOf(r4[r5]));     // Catch: Throwable -> L8
        Log.i("TCF2.0", "checkConsent index: " + r5 + ", consent" + r6);     // Catch: Throwable -> L8
        return r6;
    }

    private static String getDataString(String r6, String r7) {
        if (TextUtils.isEmpty(r6) == false) goto L5;
        return null;
    L5:
        if (TextUtils.isEmpty(r7) == true) goto L16;
        JSONArray r2 = new JSONArray();
        JSONObject r3 = new JSONObject();
        JSONObject r4 = new JSONObject();
        r3.put("name", "mediation");     // Catch: Throwable -> L13
        r3.put("value", r6);     // Catch: Throwable -> L13
        r4.put("name", "adapter_version");     // Catch: Throwable -> L13
        r4.put("value", r7);     // Catch: Throwable -> L13
    L9:
        r2.put(r3);
        r2.put(r4);
        return r2.toString();
    L16:
        return null;
    }

    private boolean getGoogleUMP(PAGConfig.Builder r6, Map<String, Object> r7) {
        String r2 = "";
        if (r7.containsKey("IABTCF_PurposeConsents") == false) goto L5;
        String r0 = (String) r7.get("IABTCF_PurposeConsents");
    L7:
        if (r7.containsKey("IABTCF_PurposeLegitimateInterests") == false) goto L10;
        r2 = (String) r7.get("IABTCF_PurposeLegitimateInterests");
    L10:
        if (TextUtils.isEmpty(r0) == false) goto L13;
        return false;
    L13:
        if (TextUtils.isEmpty(r2) == false) goto L39;
        return false;
    L39:
        char[] r8 = r0.toCharArray();     // Catch: Throwable -> L38
        char[] r1 = r2.toCharArray();     // Catch: Throwable -> L38
        if (((checkConsent(r8, 0) + checkConsent(r8, 2)) + checkConsent(r8, 3)) >= 3) goto L18;
    L26:
        boolean r9 = false;
    L27:
        Log.i("privacylaws", "Pangle userConsent: " + r9);     // Catch: Throwable -> L38
        if (r6 != null) goto L33;
        if (r9 == false) goto L31;
        int r10 = 1;
    L32:
        PAGConfig.setGDPRConsent(r10);     // Catch: Throwable -> L38
    L37:
        return true;
    L31:
        r10 = 0;
        goto L32
    L33:
        if (r9 == false) goto L35;
        int r11 = 1;
    L36:
        r6.setGDPRConsent(r11);     // Catch: Throwable -> L38
        goto L37
    L35:
        r11 = 0;
        goto L36
    L18:
        if ((checkConsent(r8, 1) + checkConsent(r1, 1)) < 1) goto L26;
        if ((checkConsent(r8, 6) + checkConsent(r1, 6)) < 1) goto L26;
        if ((checkConsent(r8, 8) + checkConsent(r1, 8)) < 1) goto L26;
        if ((checkConsent(r8, 9) + checkConsent(r1, 9)) < 1) goto L26;
        r9 = true;
    L38:
        return false;
    L5:
        r0 = "";
        goto L7
    }

    public static synchronized PangleInitManager getInstance() {
        monitor-enter(PangleInitManager.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (sInstance != null) goto L7;
        sInstance = new PangleInitManager();     // Catch: Throwable -> L10
    L7:
        PangleInitManager r1 = sInstance;     // Catch: Throwable -> L10
        monitor-exit(PangleInitManager.class);
        return r1;
    }

    private void setPrivacyLaws(Map<String, Object> r5) {
        if (r5.containsKey("COPPA") == false) goto L9;
        boolean r0 = ((Boolean) r5.get("COPPA")).booleanValue();
        if (r0 == false) goto L7;
        this.ischild = 1;
    L7:
        Log.i("privacylaws", "coppa: " + r0);
    L9:
        if (r5.containsKey("CCPA") == false) goto L12;
        this.ccpa = ((Boolean) r5.get("CCPA")).booleanValue();
        Log.i("privacylaws", "ccpa: " + this.ccpa);
        return;
    }

    public String getDefaultSPName(Context r2) {
        return r2.getPackageName() + "_preferences";
    }

    @Override // com.tradplus.ads.base.adapter.TPInitMediation
    public String getNetworkVersionCode() {
        return PAGSdk.getSDKVersion();
    }

    @Override // com.tradplus.ads.base.adapter.TPInitMediation
    public String getNetworkVersionName() {
        if (TextUtils.isEmpty(this.mName) == false) goto L6;
        return "Pangle";
    L6:
        return this.mName;
    }

    @Override // com.tradplus.ads.base.adapter.TPInitMediation
    public void initSDK(Context r3, Map<String, Object> r4, Map<String, String> r5, TPInitMediation.InitCallback r6) {
        if (r5 != null) goto L4;
    L8:
        suportGDPR(r3, r4);
        if (TPInitMediation.isInited(this.appId) == false) goto L13;
        r6.onSuccess();
        return;
    L13:
        if (hasInit(this.appId, r6) == false) goto L16;
        return;
    L16:
        if (PAGSdk.isInitSuccess() == false) goto L19;
        sendResult(this.appId, true);
        return;
    L19:
        PAGSdk.init(r3, buildNewConfig(r4, this.appId), new AnonymousClass1(this));
        return;
    L4:
        if (r5.size() <= 0) goto L8;
        this.appId = r5.get("appId");
        if (r5.containsKey("name") == false) goto L8;
        this.mName = r5.get("name");
        goto L8
    }

    @Override // com.tradplus.ads.base.adapter.TPInitMediation
    public void suportGDPR(Context r1, Map<String, Object> r2) {
        if (PAGSdk.isInitSuccess() == true) goto L5;
        return;
    L5:
        if (r2 != null) goto L7;
        return;
    L7:
        if (r2.size() <= 0) goto L16;
        setPrivacyLaws(r2);
        if (getGoogleUMP(null, r2) == true) goto L13;
        Boolean r3 = updateUserConsent(r2);
        if (r3 == null) goto L13;
        PAGConfig.setGDPRConsent(r3.booleanValue() ? 1 : 0);
    L13:
        PAGConfig.setChildDirected(this.ischild);
        PAGConfig.setDoNotSell(!this.ccpa ? 1 : 0);
        return;
    }
}
