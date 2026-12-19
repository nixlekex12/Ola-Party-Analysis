package com.applovin.sdk;

import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class AppLovinAdType {
    public static final AppLovinAdType APP_OPEN = null;
    public static final AppLovinAdType AUTO_INCENTIVIZED = null;
    public static final AppLovinAdType INCENTIVIZED = null;
    public static final AppLovinAdType NATIVE = null;
    public static final AppLovinAdType REGULAR = null;
    private final String a;

    static {
        REGULAR = new AppLovinAdType("REGULAR");
        APP_OPEN = new AppLovinAdType("APPOPEN");
        INCENTIVIZED = new AppLovinAdType("VIDEOA");
        AUTO_INCENTIVIZED = new AppLovinAdType("AUTOREW");
        NATIVE = new AppLovinAdType("NATIVE");
    }

    private AppLovinAdType(String r1) {
        this.a = r1;
    }

    public static AppLovinAdType fromString(String r3) {
        if ("REGULAR".equalsIgnoreCase(r3) == false) goto L7;
        return REGULAR;
    L7:
        if ("APPOPEN".equalsIgnoreCase(r3) == false) goto L11;
        return APP_OPEN;
    L11:
        if ("VIDEOA".equalsIgnoreCase(r3) == false) goto L15;
        return INCENTIVIZED;
    L15:
        if ("AUTOREW".equalsIgnoreCase(r3) == false) goto L19;
        return AUTO_INCENTIVIZED;
    L19:
        if ("NATIVE".equalsIgnoreCase(r3) == false) goto L23;
        return NATIVE;
    L23:
        throw new IllegalArgumentException("Unknown Ad Type: " + r3);
    }

    public String getLabel() {
        return this.a.toUpperCase(Locale.ENGLISH);
    }

    public String toString() {
        return getLabel();
    }
}
