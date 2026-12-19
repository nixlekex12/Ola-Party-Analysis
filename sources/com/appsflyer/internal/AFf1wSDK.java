package com.appsflyer.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class AFf1wSDK {

    @NonNull
    public final String AFInAppEventParameterName;
    public final long AFInAppEventType;
    public final long AFKeystoreWrapper;

    @Nullable
    public final AFf1uSDK AFLogger;

    @Nullable
    public final String afDebugLog;

    @Nullable
    public final Throwable afRDLog;

    @Nullable
    public final String valueOf;
    public final int values;

    public AFf1wSDK(@Nullable String r1, @NonNull String r2, long r3, long r5, int r7, @Nullable AFf1uSDK r8, @Nullable String r9, Throwable r10) {
        this.valueOf = r1;
        this.AFInAppEventParameterName = r2;
        this.AFKeystoreWrapper = r3;
        this.AFInAppEventType = r5;
        this.values = r7;
        this.AFLogger = r8;
        this.afDebugLog = r9;
        this.afRDLog = r10;
    }
}
