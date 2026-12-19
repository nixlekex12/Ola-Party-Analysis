package com.appsflyer.internal;

import android.content.Context;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class AFf1lSDK extends AFf1pSDK {
    AFf1lSDK(String r1, String r2, Runnable r3) {
        super(r1, r2, r3);
    }

    final void valueOf(Context r3, AFb1nSDK<Map<String, Object>> r4) {
        if (AFa1dSDK.AFInAppEventType().AFKeystoreWrapper(AFa1dSDK.AFInAppEventParameterName(r3), false) <= 0) goto L5;
        return;
    L5:
        if (r4.AFInAppEventType() == false) goto L10;
        r4.AFKeystoreWrapper.AFKeystoreWrapper().execute(r4.valueOf);
        this.afDebugLog = System.currentTimeMillis();
        this.AFLogger = AFf1pSDK.AFa1vSDK.valueOf;
        addObserver(new AFf1pSDK.AnonymousClass1(this));
        return;
    }
}
