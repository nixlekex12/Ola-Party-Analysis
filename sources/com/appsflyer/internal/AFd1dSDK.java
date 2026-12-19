package com.appsflyer.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.appsflyer.attribution.AppsFlyerRequestListener;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class AFd1dSDK extends AFd1jSDK<String> {
    private final Map<String, Object> afInfoLog;

    public AFd1dSDK(@NonNull Map<String, Object> r5, @NonNull AFb1bSDK r6) {
        super(AFd1tSDK.onInstallConversionFailureNative, new AFd1tSDK[]{AFd1tSDK.valueOf}, r6, String.valueOf(r5.hashCode()));
        this.afInfoLog = new HashMap(r5);
    }

    @Override // com.appsflyer.internal.AFd1jSDK
    protected final boolean afDebugLog() {
        return false;
    }

    @Override // com.appsflyer.internal.AFd1jSDK
    @Nullable
    protected final AppsFlyerRequestListener afErrorLog() {
        return null;
    }

    @Override // com.appsflyer.internal.AFd1jSDK
    protected final AFc1rSDK<String> valueOf(@NonNull String r2) {
        return this.afRDLog.values(this.afInfoLog);
    }
}
