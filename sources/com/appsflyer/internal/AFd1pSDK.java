package com.appsflyer.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.appsflyer.PurchaseHandler;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class AFd1pSDK extends AFd1oSDK {
    public AFd1pSDK(@NonNull Map<String, Object> r8, @Nullable PurchaseHandler.PurchaseValidationCallback r9, @NonNull AFb1bSDK r10) {
        super(AFd1tSDK.onInstallConversionDataLoadedNative, new AFd1tSDK[]{AFd1tSDK.valueOf}, r10, null, r8, r9);
        this.values.add(AFd1tSDK.values);
    }

    @Override // com.appsflyer.internal.AFd1jSDK
    protected final AFc1rSDK<String> valueOf(@NonNull String r3) {
        return this.afRDLog.AFKeystoreWrapper(getLevel(), r3);
    }
}
