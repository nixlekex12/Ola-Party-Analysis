package com.appsflyer.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.appsflyer.AFLogger;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class AFb1zSDK {

    @NonNull
    public final String AFInAppEventParameterName;
    public boolean AFInAppEventType;
    public boolean AFKeystoreWrapper;

    @Nullable
    private final byte[] AFLogger;
    public int afDebugLog;
    private final boolean afErrorLog;
    private boolean afInfoLog;

    @NonNull
    public final Map<String, String> valueOf;

    @NonNull
    public final String values;

    public AFb1zSDK() {
    }

    public AFb1zSDK(String r7, String r8) {
        this(r7, null, r8, new HashMap(), false);
    }

    public AFb1zSDK(String r2, byte[] r3, String r4, Map<String, String> r5, boolean r6) {
        this.afInfoLog = true;
        this.AFKeystoreWrapper = true;
        this.afDebugLog = -1;
        this.AFInAppEventParameterName = r2;
        this.AFLogger = r3;
        this.values = r4;
        this.valueOf = r5;
        this.afErrorLog = r6;
    }

    public static Map<String, String> values(Map<String, String> r4) {
        HashMap r1 = new HashMap();
        Iterator<Map.Entry<String, String>> r5 = r4.entrySet().iterator();
    L4:
        if (r5.hasNext() == false) goto L10;
        Map.Entry<String, String> r2 = r5.next();
        String r3 = r2.getKey();
        String r6 = r2.getValue();
        r1.put(URLEncoder.encode(r3, "utf-8"), URLEncoder.encode(r6, "utf-8"));     // Catch: UnsupportedEncodingException -> L8
    L8:
        e = move-exception;
        AFLogger.afErrorLogForExcManagerOnly("failed to encode map", e);
        goto L4
    L10:
        return r1;
    }

    public final boolean AFInAppEventParameterName() {
        return this.AFInAppEventType;
    }

    public final AFb1zSDK AFInAppEventType(int r1) {
        this.afDebugLog = r1;
        return this;
    }

    public final boolean AFInAppEventType() {
        return this.AFKeystoreWrapper;
    }

    public final boolean AFKeystoreWrapper() {
        return this.afInfoLog;
    }

    @Nullable
    public final byte[] valueOf() {
        return this.AFLogger;
    }

    public final boolean values() {
        return this.afErrorLog;
    }
}
