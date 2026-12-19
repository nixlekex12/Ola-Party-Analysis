package com.appsflyer.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.appsflyer.AppsFlyerLib;
import com.appsflyer.PurchaseHandler;
import com.appsflyer.internal.components.network.http.ResponseNetwork;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class AFd1mSDK extends AFd1oSDK {
    private final AFb1dSDK afInfoLog;

    public AFd1mSDK(@NonNull Map<String, Object> r8, @Nullable PurchaseHandler.PurchaseValidationCallback r9, @NonNull AFb1bSDK r10) {
        super(AFd1tSDK.AFVersionDeclaration, new AFd1tSDK[]{AFd1tSDK.valueOf}, r10, null, r8, r9);
        this.afInfoLog = r10.AFInAppEventParameterName();
        this.values.add(AFd1tSDK.values);
    }

    @Override // com.appsflyer.internal.AFd1jSDK, com.appsflyer.internal.AFd1wSDK
    public final boolean AFInAppEventParameterName() {
        ResponseNetwork r0 = this.AFLogger;
        if (r0 == null) goto L9;
        if (r0.getStatusCode() != 503) goto L9;
        return true;
    L9:
        return super.AFInAppEventParameterName();
    }

    @Override // com.appsflyer.internal.AFd1jSDK
    protected final AFc1rSDK<String> valueOf(@NonNull String r5) {
        StringBuilder r0 = new StringBuilder();
        r0.append(String.format("https://%sviap.%s/api/v1/android/validate_purchase?app_id=", new Object[]{AppsFlyerLib.getInstance().getHostPrefix(), AFa1dSDK.AFInAppEventType().getHostName()}));
        r0.append(this.afInfoLog.AFKeystoreWrapper.valueOf.getPackageName());
        String r1 = r0.toString();
        String r2 = new JSONObject(getLevel()).toString();
        StringBuilder r3 = new StringBuilder();
        r3.append(this);
        r3.append(": preparing data: ");
        r3.append(r2);
        AFc1qSDK.AFInAppEventParameterName(r3.toString());
        this.afErrorLog.AFInAppEventType(r1, r2);
        return this.afRDLog.values(getLevel(), r5);
    }
}
