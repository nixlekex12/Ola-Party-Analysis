package com.appsflyer.internal;

import android.content.SharedPreferences;
import com.appsflyer.AFLogger;

/* JADX INFO: loaded from: classes.dex */
public final class AFb1gSDK implements AFb1fSDK {
    private final SharedPreferences values;

    public AFb1gSDK(SharedPreferences r1) {
        this.values = r1;
    }

    @Override // com.appsflyer.internal.AFb1fSDK
    public final String AFInAppEventParameterName(String r3, String r4) {
        return this.values.getString(r3, r4);
    L4:
        e = move-exception;
        AFLogger.afErrorLog("Unexpected data type found for key ".concat(String.valueOf(r3)), e);
        return r4;
    }

    @Override // com.appsflyer.internal.AFb1fSDK
    public final boolean AFInAppEventParameterName(String r4) {
        return this.values.getBoolean(r4, false);
    L5:
        e = move-exception;
        AFLogger.afErrorLog("Unexpected data type found for key ".concat(String.valueOf(r4)), e);
        return false;
    }

    @Override // com.appsflyer.internal.AFb1fSDK
    public final long AFInAppEventType(String r3, long r4) {
        return this.values.getLong(r3, r4);
    L4:
        e = move-exception;
        AFLogger.afErrorLog("Unexpected data type found for key ".concat(String.valueOf(r3)), e);
        return r4;
    }

    @Override // com.appsflyer.internal.AFb1fSDK
    public final void AFInAppEventType(String r2, int r3) {
        this.values.edit().putInt(r2, r3).apply();
    }

    @Override // com.appsflyer.internal.AFb1fSDK
    public final int AFKeystoreWrapper(String r3, int r4) {
        return this.values.getInt(r3, r4);
    L4:
        e = move-exception;
        AFLogger.afErrorLog("Unexpected data type found for key ".concat(String.valueOf(r3)), e);
        return r4;
    }

    @Override // com.appsflyer.internal.AFb1fSDK
    public final void AFKeystoreWrapper(String r2, long r3) {
        this.values.edit().putLong(r2, r3).apply();
    }

    @Override // com.appsflyer.internal.AFb1fSDK
    public final void AFKeystoreWrapper(String r2, boolean r3) {
        this.values.edit().putBoolean(r2, r3).apply();
    }

    @Override // com.appsflyer.internal.AFb1fSDK
    public final void valueOf(String r2) {
        this.values.edit().remove(r2).apply();
    }

    @Override // com.appsflyer.internal.AFb1fSDK
    public final void valueOf(String r2, String r3) {
        this.values.edit().putString(r2, r3).apply();
    }
}
