package com.tradplus.ads.facebook;

import android.content.Context;
import android.text.TextUtils;
import com.facebook.ads.AdSettings;
import com.facebook.ads.AudienceNetworkAds;
import com.tradplus.ads.base.adapter.TPInitMediation;
import com.tradplus.ads.base.util.TestDeviceUtil;
import com.tradplus.ads.pushcenter.utils.RequestUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class FacebookInitManager extends TPInitMediation {
    private static FacebookInitManager sInstance;
    private String mName;

    public FacebookInitManager() {
    }

    public static synchronized FacebookInitManager getInstance() {
        monitor-enter(FacebookInitManager.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (sInstance != null) goto L7;
        sInstance = new FacebookInitManager();     // Catch: Throwable -> L10
    L7:
        FacebookInitManager r1 = sInstance;     // Catch: Throwable -> L10
        monitor-exit(FacebookInitManager.class);
        return r1;
    }

    @Override // com.tradplus.ads.base.adapter.TPInitMediation
    public String getNetworkVersionCode() {
        return "6.17.0";
    }

    @Override // com.tradplus.ads.base.adapter.TPInitMediation
    public String getNetworkVersionName() {
        if (TextUtils.isEmpty(this.mName) == false) goto L6;
        return "Meta Audience Network";
    L6:
        return this.mName;
    }

    @Override // com.tradplus.ads.base.adapter.TPInitMediation
    public void initSDK(Context r3, Map<String, Object> r4, Map<String, String> r5, TPInitMediation.InitCallback r6) {
        final String r7 = RequestUtils.getInstance().getCustomAs("1");
        if (r5 != null) goto L5;
    L9:
        AdSettings.setTestMode(TestDeviceUtil.getInstance().isNeedTestDevice());
        if (TPInitMediation.isInited(r7) == false) goto L14;
        r6.onSuccess();
        return;
    L14:
        if (hasInit(r7, r6) == false) goto L17;
        return;
    L17:
        if (AudienceNetworkAds.isInitialized(r3) == false) goto L19;
        sendResult(r7, true);
        return;
    L19:
        if (com.facebook.ads.BuildConfig.DEBUG == false) goto L21;
        AdSettings.turnOnSDKDebugger(r3);
    L21:
        AudienceNetworkAds.buildInitSettings(r3).withInitListener(new AnonymousClass1(this, r7)).initialize();
        return;
    L5:
        if (r5.size() <= 0) goto L9;
        if (r5.containsKey("name") == false) goto L9;
        this.mName = r5.get("name");
        goto L9
    }

    @Override // com.tradplus.ads.base.adapter.TPInitMediation
    public void suportGDPR(Context r1, Map<String, Object> r2) {
    }
}
