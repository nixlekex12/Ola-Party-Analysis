package com.yy.hiyo.login.stat.metric;

import android.text.TextUtils;
import com.yy.base.logger.m;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public class LoginMetricHelper {

    @Retention(RetentionPolicy.SOURCE)
    public @interface MetricType {
    }

    private static String a(int r1) {
        if (r1 != 2) goto L7;
        return "5000_";
    L7:
        if (r1 != 3) goto L11;
        return "5001_";
    L11:
        if (r1 != 4) goto L15;
        return "5002_";
    L15:
        if (r1 != 5) goto L19;
        return "5003_";
    L19:
        if (r1 != 6) goto L22;
        return "5005_";
    L22:
        return "0000_";
    }

    private static String b(int r1, String r2) {
        if (r1 != 2) goto L7;
        return "login/facebook";
    L7:
        if (r1 != 3) goto L11;
        return "login/google";
    L11:
        if (r1 != 4) goto L15;
        return "login/line";
    L15:
        if (r1 != 5) goto L19;
        return "login/vk";
    L19:
        if (r1 != 6) goto L22;
        return "login/snapchat";
    L22:
        return r2;
    }

    @Deprecated
    public static void c(int r0, long r1, String r3, String r4) {
        a(r0);
        if (TextUtils.isEmpty(b(r0, r4)) == false) goto L5;
        return;
    L5:
        m.o();
    }

    @Deprecated
    public static void d(int r3, String r4) {
        c(r3, 0, r4, "");
    }
}
