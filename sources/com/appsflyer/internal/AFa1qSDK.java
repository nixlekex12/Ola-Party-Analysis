package com.appsflyer.internal;

import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.appsflyer.attribution.AppsFlyerRequestListener;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class AFa1qSDK {
    public String AFInAppEventParameterName;
    public final Map<String, Object> AFInAppEventType;

    @Nullable
    String AFKeystoreWrapper;
    private final boolean AFLogger;
    String afDebugLog;
    public String afErrorLog;
    private byte[] afErrorLogForExcManagerOnly;
    public int afInfoLog;
    String afRDLog;

    @Nullable
    public AppsFlyerRequestListener valueOf;

    @Nullable
    Map<String, Object> values;

    public AFa1qSDK() {
        this(null, null, null);
    }

    public AFa1qSDK(@Nullable String r2, @Nullable String r3, @Nullable Boolean r4) {
        this.AFInAppEventType = new HashMap();
        this.afRDLog = r2;
        this.afErrorLog = r3;
        if (r4 == null) goto L5;
        boolean r5 = r4.booleanValue();
    L6:
        this.AFLogger = r5;
        return;
    L5:
        r5 = true;
        goto L6
    }

    @NonNull
    protected static String AFKeystoreWrapper(String r2) {
        String r0 = AFa1dSDK.AFInAppEventType().AFInAppEventParameterName().AFInAppEventParameterName().values();
        if (r0 != null) goto L5;
        return r2;
    L5:
        return Uri.parse(r2).buildUpon().appendQueryParameter("channel", r0).build().toString();
    }

    public static boolean values(double r8) {
        if (r8 >= 0.0d) goto L5;
    L18:
        return false;
    L5:
        if (r8 >= 1.0d) goto L18;
        if (r8 != 0.0d) goto L10;
        return true;
    L10:
        int r9 = (int) (1.0d / r8);
        int r10 = r9 + 1;
        if (r10 <= 0) goto L17;
        if (((int) ((Math.random() * ((double) (r10 - 1))) + 1.0d)) == r9) goto L15;
        return true;
    L15:
        return false;
    L17:
        throw new IllegalArgumentException("Unsupported max value");
    }

    public AFa1qSDK AFInAppEventParameterName(String r1) {
        this.afErrorLog = r1;
        return this;
    }

    public final byte[] AFInAppEventParameterName() {
        return this.afErrorLogForExcManagerOnly;
    }

    public final AFa1qSDK AFInAppEventType(Map<String, ?> r2) {
        monitor-enter(r2);
        this.AFInAppEventType.putAll(r2);     // Catch: Throwable -> L6
        monitor-exit(r2);     // Catch: Throwable -> L6
        return this;
    L6:
        th = move-exception;
        throw th;
    }

    public abstract AFd1tSDK AFInAppEventType();

    public final AFa1qSDK AFKeystoreWrapper(int r5) {
        this.afInfoLog = r5;
        Map<String, Object> r0 = this.AFInAppEventType;
        monitor-enter(r0);
    L12:
        th = move-exception;
        throw th;
    L5:
        if (this.AFInAppEventType.containsKey("counter") == false) goto L8;
        this.AFInAppEventType.put("counter", Integer.toString(r5));     // Catch: Throwable -> L12
    L8:
        if (this.AFInAppEventType.containsKey("launch_counter") == false) goto L10;
        this.AFInAppEventType.put("launch_counter", Integer.toString(r5));     // Catch: Throwable -> L12
    L10:
        monitor-exit(r0);     // Catch: Throwable -> L12
        return this;
    }

    public final AFa1qSDK AFKeystoreWrapper(byte[] r1) {
        this.afErrorLogForExcManagerOnly = r1;
        return this;
    }

    public final boolean AFKeystoreWrapper() {
        if (this.afRDLog == null) goto L5;
        return false;
    L5:
        if (this.AFInAppEventParameterName != null) goto L10;
        return true;
    L10:
        return false;
    }

    public boolean AFLogger() {
        return true;
    }

    public boolean afErrorLog() {
        return true;
    }

    public boolean afInfoLog() {
        return true;
    }

    public boolean afRDLog() {
        return false;
    }

    public final Map<String, Object> valueOf() {
        return this.AFInAppEventType;
    }

    public final AFa1qSDK values(String r3, Object r4) {
        Map<String, Object> r0 = this.AFInAppEventType;
        monitor-enter(r0);
        this.AFInAppEventType.put(r3, r4);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return this;
    L7:
        th = move-exception;
        throw th;
    }

    public final boolean values() {
        return this.AFLogger;
    }
}
