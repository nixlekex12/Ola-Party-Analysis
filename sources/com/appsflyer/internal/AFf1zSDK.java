package com.appsflyer.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.appsflyer.AFLogger;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class AFf1zSDK {

    @NonNull
    public final String AFInAppEventParameterName;

    @NonNull
    public final String AFInAppEventType;

    @Nullable
    public final AFe1kSDK AFKeystoreWrapper;

    @NonNull
    public final AFf1ySDK valueOf;
    private final boolean values;

    public AFf1zSDK(@NonNull String r4) throws JSONException {
        if (r4 == null) goto L17;
        JSONObject r0 = new JSONObject(r4);     // Catch: JSONException -> L13
        String r1 = r0.getString("ver");     // Catch: JSONException -> L13
        this.AFInAppEventParameterName = r1;     // Catch: JSONException -> L13
        this.values = r0.optBoolean("test_mode");     // Catch: JSONException -> L13
        this.AFInAppEventType = r4;     // Catch: JSONException -> L13
        if (r1.startsWith("default") == false) goto L7;
        AFf1ySDK r5 = AFf1ySDK.values;     // Catch: JSONException -> L13
    L8:
        this.valueOf = r5;     // Catch: JSONException -> L13
        AFe1kSDK r6 = null;
        JSONObject r2 = r0.optJSONObject("features");     // Catch: JSONException -> L13
        if (r2 == null) goto L11;
        r6 = new AFe1kSDK(r2);     // Catch: JSONException -> L13
    L11:
        this.AFKeystoreWrapper = r6;     // Catch: JSONException -> L13
        return;
    L7:
        r5 = AFf1ySDK.valueOf;     // Catch: JSONException -> L13
    L13:
        e = move-exception;
        AFLogger.afErrorLogForExcManagerOnly("Error in RC config parsing", e);
        throw new JSONException("Failed to parse remote configuration JSON");
    L17:
        throw new JSONException("Failed to parse remote configuration JSON: originalJson is null");
    }

    public final boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if (r4 != null) goto L8;
    L18:
        return false;
    L8:
        if (AFf1zSDK.class != r4.getClass()) goto L18;
        AFf1zSDK r5 = (AFf1zSDK) r4;
        if (this.values == r5.values) goto L14;
        return false;
    L14:
        if (this.AFInAppEventParameterName.equals(r5.AFInAppEventParameterName) == true) goto L17;
        return false;
    L17:
        return this.AFInAppEventType.equals(r5.AFInAppEventType);
    }

    public final int hashCode() {
        int r0 = ((((this.values ? 1 : 0) * 31) + this.AFInAppEventParameterName.hashCode()) * 31) + this.AFInAppEventType.hashCode();
        AFe1kSDK r1 = this.AFKeystoreWrapper;
        if (r1 != null) goto L5;
        return r0;
    L5:
        return (r0 * 31) + r1.hashCode();
    }
}
