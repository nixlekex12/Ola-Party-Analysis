package com.applovin.sdk;

import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class AppLovinAdSize {
    public static final AppLovinAdSize BANNER = null;
    public static final AppLovinAdSize INTERSTITIAL = null;
    public static final AppLovinAdSize LEADER = null;
    public static final AppLovinAdSize MREC = null;
    public static final AppLovinAdSize NATIVE = null;
    private final String a;
    private final int b;
    private final int c;

    static {
        BANNER = new AppLovinAdSize(-1, 50, "BANNER");
        LEADER = new AppLovinAdSize(-1, 90, "LEADER");
        MREC = new AppLovinAdSize(300, 250, "MREC");
        INTERSTITIAL = new AppLovinAdSize(-1, -1, "INTER");
        NATIVE = new AppLovinAdSize(-1, -1, "NATIVE");
    }

    private AppLovinAdSize(int r1, int r2, String r3) {
        this.b = r1;
        this.c = r2;
        this.a = r3;
    }

    public static AppLovinAdSize fromString(String r3) {
        if ("BANNER".equalsIgnoreCase(r3) == false) goto L7;
        return BANNER;
    L7:
        if ("MREC".equalsIgnoreCase(r3) == false) goto L11;
        return MREC;
    L11:
        if ("LEADER".equalsIgnoreCase(r3) == false) goto L15;
        return LEADER;
    L15:
        if ("INTERSTITIAL".equalsIgnoreCase(r3) == true) goto L26;
        if ("INTER".equalsIgnoreCase(r3) == true) goto L26;
        if ("NATIVE".equalsIgnoreCase(r3) == false) goto L24;
        return NATIVE;
    L24:
        throw new IllegalArgumentException("Unknown Ad Size: " + r3);
    L26:
        return INTERSTITIAL;
    }

    public int getHeight() {
        return this.c;
    }

    public String getLabel() {
        return this.a.toUpperCase(Locale.ENGLISH);
    }

    public int getWidth() {
        return this.b;
    }

    public String toString() {
        return getLabel();
    }
}
