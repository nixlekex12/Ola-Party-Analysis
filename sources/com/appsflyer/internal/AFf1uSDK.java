package com.appsflyer.internal;

import androidx.annotation.NonNull;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final enum AFf1uSDK extends Enum<AFf1uSDK> {
    public static final AFf1uSDK AFInAppEventParameterName = null;
    public static final AFf1uSDK AFInAppEventType = null;
    private static final /* synthetic */ AFf1uSDK[] AFKeystoreWrapper = null;
    public static final AFf1uSDK valueOf = null;
    public static final AFf1uSDK values = null;

    static {
        AFf1uSDK r0 = new AFf1uSDK("SUCCESS", 0);
        values = r0;
        AFf1uSDK r1 = new AFf1uSDK("FAILURE", 1);
        AFInAppEventParameterName = r1;
        AFf1uSDK r3 = new AFf1uSDK("NA", 2);
        AFInAppEventType = r3;
        AFf1uSDK r5 = new AFf1uSDK("INTERNAL_ERROR", 3);
        valueOf = r5;
        AFKeystoreWrapper = new AFf1uSDK[]{r0, r1, r3, r5};
    }

    private AFf1uSDK(String r1, int r2) {
        super(r1, r2);
    }

    public static AFf1uSDK valueOf(String r1) {
        return (AFf1uSDK) Enum.valueOf(AFf1uSDK.class, r1);
    }

    public static AFf1uSDK[] values() {
        return (AFf1uSDK[]) AFKeystoreWrapper.clone();
    }

    @Override // java.lang.Enum
    @NonNull
    public final String toString() {
        return super.toString().toLowerCase(Locale.getDefault());
    }
}
