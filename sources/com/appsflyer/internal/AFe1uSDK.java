package com.appsflyer.internal;

import com.appsflyer.AFLogger;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class AFe1uSDK {
    private static final long AFInAppEventParameterName = 0;
    private final AFb1dSDK AFInAppEventType;
    private final AFb1uSDK AFKeystoreWrapper;

    static {
        AFInAppEventParameterName = TimeUnit.HOURS.toSeconds(24);
    }

    public AFe1uSDK(AFb1dSDK r1, AFb1uSDK r2) {
        this.AFInAppEventType = r1;
        this.AFKeystoreWrapper = r2;
    }

    public final boolean AFInAppEventType() {
        return Boolean.parseBoolean(this.AFInAppEventType.values("com.appsflyer.rc.staging"));
    }

    public final boolean AFKeystoreWrapper() {
        if (this.AFKeystoreWrapper.AFInAppEventParameterName != null) goto L6;
        AFLogger.afInfoLog("CFG: active config is missing - fetching from CDN");
        return true;
    L6:
        long r2 = System.currentTimeMillis();
        AFb1uSDK r0 = this.AFKeystoreWrapper;
        if ((r2 - r0.values) <= TimeUnit.SECONDS.toMillis(r0.valueOf)) goto L9;
        return true;
    L9:
        return false;
    }

    public final long valueOf() {
        String r0 = this.AFInAppEventType.values("com.appsflyer.rc.cache.max-age-fallback");
        if (r0 == null) goto L10;
        return Long.parseLong(r0);
    L6:
        e = move-exception;
        StringBuilder r1 = new StringBuilder("Can't read maxAgeFallback from Manifest: ");
        r1.append(e.getMessage());
        AFLogger.afErrorLog(r1.toString(), e);
        return AFInAppEventParameterName;
    L10:
        return AFInAppEventParameterName;
    }

    public final boolean values() {
        return Boolean.parseBoolean(this.AFInAppEventType.values("com.appsflyer.rc.sandbox"));
    }
}
