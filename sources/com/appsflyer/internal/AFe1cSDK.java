package com.appsflyer.internal;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class AFe1cSDK extends AFa1qSDK {

    @Nullable
    public final AFd1tSDK AFLogger;

    @Deprecated
    public AFe1cSDK() {
    }

    public AFe1cSDK(String r3, byte[] r4, String r5, @Nullable AFd1tSDK r6) {
        super(null, r3, Boolean.FALSE);
        this.AFInAppEventParameterName = r5;
        AFKeystoreWrapper(r4);
        this.AFLogger = r6;
    }

    @Override // com.appsflyer.internal.AFa1qSDK
    public final AFd1tSDK AFInAppEventType() {
        AFd1tSDK r0 = this.AFLogger;
        if (r0 == null) goto L6;
        return r0;
    L6:
        return AFd1tSDK.AFInAppEventParameterName;
    }
}
