package com.appsflyer.internal;

import android.util.Base64;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.appsflyer.AFLogger;
import com.appsflyer.attribution.AppsFlyerRequestListener;
import java.net.URL;

/* JADX INFO: loaded from: classes.dex */
public final class AFd1hSDK extends AFd1jSDK<String> {
    private final AFe1cSDK afInfoLog;

    public AFd1hSDK(@NonNull AFe1cSDK r8, @NonNull AFb1bSDK r9) {
        AFd1tSDK r0 = r8.AFLogger;
        if (r0 != null) goto L6;
        r0 = AFd1tSDK.AFInAppEventParameterName;
    L6:
        AFd1tSDK r2 = r0;
        AFd1tSDK[] r3 = {AFd1tSDK.valueOf};
        StringBuilder r1 = new StringBuilder();
        r1.append(r8.AFInAppEventParameterName);
        r1.append("-");
        r1.append(AFKeystoreWrapper(r8));
        super(r2, r3, r9, r1.toString(), r8.AFInAppEventParameterName);
        this.afInfoLog = r8;
    }

    private static String AFKeystoreWrapper(AFe1cSDK r1) {
        return new URL(r1.afErrorLog).getHost();
    L4:
        return "";
    }

    @Override // com.appsflyer.internal.AFd1jSDK
    protected final boolean afDebugLog() {
        return false;
    }

    @Override // com.appsflyer.internal.AFd1jSDK
    @Nullable
    protected final AppsFlyerRequestListener afErrorLog() {
        return this.afInfoLog.valueOf;
    }

    @Override // com.appsflyer.internal.AFd1jSDK
    protected final AFc1rSDK<String> valueOf(String r3) {
        String r4 = Base64.encodeToString(this.afInfoLog.AFInAppEventParameterName(), 2);
        AFLogger.afInfoLog("cached data: ".concat(String.valueOf(r4)));
        this.afErrorLog.AFInAppEventType(this.afInfoLog.afErrorLog, r4);
        return this.afRDLog.AFInAppEventType(this.afInfoLog);
    }
}
