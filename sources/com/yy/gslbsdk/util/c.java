package com.yy.gslbsdk.util;

import android.content.Context;
import com.facebook.ads.AdError;
import com.inmobi.commons.core.configs.AdConfig;

/* JADX INFO: loaded from: classes5.dex */
public class c {
    public static int A = 900000;
    public static String B = "test-httpdns.gslb.duowan.com";
    public static String C = null;
    public static String D = null;
    public static String E = null;
    public static volatile int F = 0;
    public static volatile int G = 0;
    public static volatile int H = 0;
    public static int I = 0;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static int f906J = 0;
    public static int K = 0;
    public static String L = null;
    public static boolean M = false;
    public static int N = 0;
    public static long O = 0;
    public static int P = 0;
    public static int Q = 0;
    public static boolean R = false;
    public static volatile Context a = null;
    public static volatile String b = null;
    public static volatile String c = "";
    public static volatile String d = null;
    public static volatile String e = null;
    public static volatile String f = null;
    public static volatile String g = "v4";
    public static String h = "yygslbsdk.db";
    public static int i = 11;
    public static int j = 20;
    public static volatile int k = 5;
    public static String l = "GSLB";
    public static int m = 5;
    public static int n = 20;
    public static boolean o = true;
    public static float p = 1.0f;
    public static float q = 0.5f;
    public static int r = 600;
    public static int s = 3600;
    public static int t = 129600;
    public static float u = 0.1f;
    public static String v = "TTL_MONITOR";
    public static int w = 10000;
    public static String x = "QUALITY_MONITOR";
    public static int y = 300000;
    public static String z = "HIJACK_MONITOR";

    static {
        boolean r0 = com.yy.gslbsdk.c.e;
        String r1 = "httpdns.gslb.duowan.com";
        if (r0 == false) goto L5;
        String r2 = B;
    L6:
        C = r2;
        if (r0 == false) goto L9;
        String r3 = B;
    L10:
        D = r3;
        if (r0 == false) goto L13;
        r1 = B;
    L13:
        E = r1;
        F = 3000;
        G = AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL;
        H = AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL;
        I = 15189;
        f906J = AdError.SERVER_ERROR_CODE;
        K = 2;
        L = "getprop net.dns1";
        M = false;
        N = 0;
        O = 86400000;
        P = 0;
        Q = 180;
        R = false;
        return;
    L9:
        r3 = "httpdns.gslb.duowan.com";
        goto L10
    L5:
        r2 = "httpdns.gslb.duowan.com";
        goto L6
    }

    public static String a() {
        String r0 = e;
        if (r0 != null) goto L5;
    L6:
        return "";
    L5:
        if (r0.trim().length() < 1) goto L6;
        return r0;
    }

    public static String b() {
        String r0 = f;
        if (r0 != null) goto L5;
    L6:
        return "";
    L5:
        if (r0.trim().length() < 1) goto L6;
        return r0;
    }
}
