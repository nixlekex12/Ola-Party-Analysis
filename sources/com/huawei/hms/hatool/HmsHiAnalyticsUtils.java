package com.huawei.hms.hatool;

import android.content.Context;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class HmsHiAnalyticsUtils {
    public HmsHiAnalyticsUtils() {
    }

    public static void enableLog() {
        n1.a();
    }

    public static boolean getInitFlag() {
        return l1.b();
    }

    public static void init(Context r1, boolean r2, boolean r3, boolean r4, String r5, String r6) {
        new m1(r1).a(r2).c(r3).b(r4).a(0, r5).a(1, r5).a(r6).a();
    }

    public static void onEvent(int r0, String r1, LinkedHashMap<String, String> r2) {
        l1.a(r0, r1, r2);
    }

    public static void onEvent(Context r0, String r1, String r2) {
        l1.a(r0, r1, r2);
    }

    public static void onReport() {
        l1.c();
    }
}
