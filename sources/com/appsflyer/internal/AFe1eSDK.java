package com.appsflyer.internal;

/* JADX INFO: loaded from: classes.dex */
public final class AFe1eSDK extends AFa1qSDK {
    public AFe1eSDK() {
    }

    @Override // com.appsflyer.internal.AFa1qSDK
    public final AFd1tSDK AFInAppEventType() {
        if (this.afInfoLog != 1) goto L7;
        return AFd1tSDK.values;
    L7:
        return AFd1tSDK.getLevel;
    }

    @Override // com.appsflyer.internal.AFa1qSDK
    public final boolean afRDLog() {
        return true;
    }
}
