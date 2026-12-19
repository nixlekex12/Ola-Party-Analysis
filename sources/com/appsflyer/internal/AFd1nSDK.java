package com.appsflyer.internal;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.appsflyer.AFLogger;
import com.appsflyer.attribution.AppsFlyerRequestListener;

/* JADX INFO: loaded from: classes.dex */
public final class AFd1nSDK extends AFd1jSDK<String> {

    @NonNull
    private final String afInfoLog;

    @Nullable
    private final AFg1zSDK getLevel;

    public AFd1nSDK(@NonNull AFb1bSDK r5, @NonNull String r6, @Nullable AFg1zSDK r7) {
        super(AFd1tSDK.AppsFlyer2dXConversionCallback, new AFd1tSDK[]{AFd1tSDK.valueOf}, r5, r6);
        this.afInfoLog = r6;
        this.getLevel = r7;
    }

    @Override // com.appsflyer.internal.AFd1jSDK, com.appsflyer.internal.AFd1wSDK
    public final void AFKeystoreWrapper() {
        super.AFKeystoreWrapper();
        AFc1fSDK<Result> r0 = this.AFLogger;
        if (r0 == 0) goto L30;
        int r1 = r0.getStatusCode();
        if (r1 != 200) goto L7;
        StringBuilder r2 = new StringBuilder("Cross promotion impressions success: ");
        r2.append(this.afInfoLog);
        AFLogger.afInfoLog(r2.toString(), false);
        return;
    L7:
        if (r1 != 301) goto L9;
    L11:
        StringBuilder r3 = new StringBuilder("Cross promotion redirection success: ");
        r3.append(this.afInfoLog);
        AFLogger.afInfoLog(r3.toString(), false);
        String r4 = r0.AFInAppEventParameterName("Location");
        AFg1zSDK r5 = this.getLevel;
        if (r5 == null) goto L32;
        if (r4 == null) goto L33;
        r5.AFKeystoreWrapper = r4;
        Context r6 = r5.AFInAppEventType.get();
        if (r6 == null) goto L27;
    L20:
        e = move-exception;
        AFLogger.afErrorLog("Failed to open cross promotion url, does OS have browser installed?".concat(String.valueOf(e)), e);
        return;
    L17:
        if (r5.AFKeystoreWrapper == null) goto L28;
        r6.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(r5.AFKeystoreWrapper)).setFlags(268435456));     // Catch: Exception -> L20
        return;
    L28:
        return;
    L27:
        return;
    L33:
        return;
    L32:
        return;
    L9:
        if (r1 == 302) goto L11;
        StringBuilder r7 = new StringBuilder("call to ");
        r7.append(this.afInfoLog);
        r7.append(" failed: ");
        r7.append(r1);
        AFLogger.afInfoLog(r7.toString());
        return;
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
        return this.afRDLog.AFInAppEventType(this.afInfoLog);
    }
}
