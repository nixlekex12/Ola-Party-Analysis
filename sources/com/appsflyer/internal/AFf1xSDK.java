package com.appsflyer.internal;

/* JADX INFO: loaded from: classes.dex */
public final class AFf1xSDK extends AFe1bSDK {
    public AFf1xSDK() {
        super("af_purchase", Boolean.TRUE);
    }

    @Override // com.appsflyer.internal.AFa1qSDK
    public final AFa1qSDK AFInAppEventParameterName(String r1) {
        return super.AFInAppEventParameterName(AFa1qSDK.AFKeystoreWrapper(r1));
    }

    @Override // com.appsflyer.internal.AFa1qSDK
    public final AFd1tSDK AFInAppEventType() {
        return AFd1tSDK.AFVersionDeclaration;
    }
}
