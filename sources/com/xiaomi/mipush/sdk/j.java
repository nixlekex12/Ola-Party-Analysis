package com.xiaomi.mipush.sdk;

import com.xiaomi.push.db;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public class j {
    private static HashMap<c, a> a;

    static class a {
        public String a;
        public String b;

        public a(String r1, String r2) {
            this.a = r1;
            this.b = r2;
        }
    }

    static {
        a = new HashMap();
        a(c.a, new a("com.xiaomi.assemble.control.HmsPushManager", "newInstance"));
        a(c.b, new a("com.xiaomi.assemble.control.FCMPushManager", "newInstance"));
        a(c.c, new a("com.xiaomi.assemble.control.COSPushManager", "newInstance"));
        a(c.d, new a("com.xiaomi.assemble.control.FTOSPushManager", "newInstance"));
    }

    public static am a(c r1) {
        int r2 = k.a[r1.ordinal()];
        if (r2 == 1) goto L15;
        if (r2 == 2) goto L19;
        if (r2 == 3) goto L18;
        if (r2 == 4) goto L17;
        return null;
    L17:
        return am.f;
    L18:
        return am.e;
    L19:
        return am.d;
    L15:
        return am.c;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static a m241a(c r1) {
        return a.get(r1);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static db m242a(c r0) {
        return null;
    }

    private static void a(c r1, a r2) {
        if (r2 == null) goto L5;
        a.put(r1, r2);
        return;
    }
}
