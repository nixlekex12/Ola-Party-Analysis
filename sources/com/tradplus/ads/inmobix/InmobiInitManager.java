package com.tradplus.ads.inmobix;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.inmobi.compliance.InMobiPrivacyCompliance;
import com.inmobi.sdk.InMobiSdk;
import com.tradplus.ads.base.TradPlus;
import com.tradplus.ads.base.adapter.TPInitMediation;
import com.tradplus.ads.base.util.TestDeviceUtil;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class InmobiInitManager extends TPInitMediation {
    private static InmobiInitManager sInstance;
    private String mAccountId;
    private String mName;
    private HashMap<String, String> mParameters;

    public InmobiInitManager() {
    }

    static /* synthetic */ String access$000(InmobiInitManager r0) {
        return r0.mAccountId;
    }

    private boolean availableParams(Map<String, String> r3) {
        this.mAccountId = r3.get("account_id");
        if (r3.containsKey("name") == false) goto L5;
        this.mName = r3.get("name");
    L5:
        String r4 = this.mAccountId;
        if (r4 != null) goto L8;
    L10:
        return false;
    L8:
        if (r4.length() <= 0) goto L10;
        return true;
    }

    private boolean checkGoogleUMP(Map<String, Object> r3) {
        if (r3.containsKey("IABTCF_TCString") == false) goto L6;
        String r4 = (String) r3.get("IABTCF_TCString");
        Log.i("privacylaws", "Inmobi TCString: " + r4);
        return TextUtils.isEmpty(r4);
    L6:
        return true;
    }

    public static synchronized InmobiInitManager getInstance() {
        monitor-enter(InmobiInitManager.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (sInstance != null) goto L7;
        sInstance = new InmobiInitManager();     // Catch: Throwable -> L10
    L7:
        InmobiInitManager r1 = sInstance;     // Catch: Throwable -> L10
        monitor-exit(InmobiInitManager.class);
        return r1;
    }

    public String getDefaultSPName(Context r2) {
        return r2.getPackageName() + "_preferences";
    }

    @Override // com.tradplus.ads.base.adapter.TPInitMediation
    public String getNetworkVersionCode() {
        return InMobiSdk.getVersion();
    }

    @Override // com.tradplus.ads.base.adapter.TPInitMediation
    public String getNetworkVersionName() {
        if (TextUtils.isEmpty(this.mName) == false) goto L6;
        return "InMobi";
    L6:
        return this.mName;
    }

    public Map<String, String> getParameters() {
        if (this.mParameters != null) goto L6;
        HashMap<String, String> r0 = new HashMap();
        this.mParameters = r0;
        r0.put("tp", "c_tradplus");
        this.mParameters.put("tp-ver", TradPlus.getTradPlusVersion());
    L6:
        return this.mParameters;
    }

    @Override // com.tradplus.ads.base.adapter.TPInitMediation
    public void initSDK(Context r2, Map<String, Object> r3, Map<String, String> r4, TPInitMediation.InitCallback r5) {
        if (availableParams(r4) == true) goto L7;
        r5.onFailed("", "Empty AppId @初始化sdk所需参数为null");
        return;
    L7:
        if (TPInitMediation.isInited(this.mAccountId) == false) goto L13;
        if (InMobiSdk.isSDKInitialized() == false) goto L13;
        r5.onSuccess();
        return;
    L13:
        if (hasInit(this.mAccountId, r5) == false) goto L15;
        return;
    L15:
        suportGDPR(r2, r3);
        if (TestDeviceUtil.getInstance().isNeedTestDevice() == false) goto L18;
        InMobiSdk.setLogLevel(InMobiSdk.LogLevel.DEBUG);
    L18:
        JSONObject r6 = new JSONObject();
        if (checkGoogleUMP(r3) == false) goto L31;
        Boolean r7 = updateUserConsent(r3);
        if (r7 == null) goto L31;
        int r0 = 1;
        r6.put("gdpr_consent_available", true);     // Catch: JSONException -> L28
        if (r7.booleanValue() == true) goto L26;
        r0 = 0;
    L26:
        r6.put("gdpr", r0);     // Catch: JSONException -> L28
    L30:
        InMobiSdk.updateGDPRConsent(r6);
    L28:
        e = move-exception;
        e.printStackTrace();
    L31:
        InMobiSdk.init(r2, this.mAccountId, r6, new AnonymousClass1(this));
    }

    @Override // com.tradplus.ads.base.adapter.TPInitMediation
    public void suportGDPR(Context r4, Map<String, Object> r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        if (r5.size() > 0) goto L6;
        return;
    L6:
        if (r5.containsKey("COPPA") == true) goto L10;
        if (r5.containsKey("families_policy") == true) goto L10;
    L15:
        if (r5.containsKey("CCPA") == false) goto L20;
        boolean r6 = ((Boolean) r5.get("CCPA")).booleanValue();
        InMobiPrivacyCompliance.setDoNotSell(!r6);
        Log.i("privacylaws", "ccpa:" + r6);
        return;
    L20:
        return;
    L10:
        if (r5.containsKey("COPPA") == false) goto L12;
        boolean r7 = ((Boolean) r5.get("COPPA")).booleanValue();
        StringBuilder r0 = new StringBuilder();
        String r1 = "coppa: ";
    L13:
        r0.append(r1);
        r0.append(r7);
        Log.i("privacylaws", r0.toString());
        InMobiSdk.setIsAgeRestricted(r7);
        goto L15
    L12:
        r7 = ((Boolean) r5.get("families_policy")).booleanValue();
        r0 = new StringBuilder();
        r1 = "dff:";
        goto L13
    }
}
