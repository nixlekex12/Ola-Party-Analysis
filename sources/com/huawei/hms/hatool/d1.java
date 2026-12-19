package com.huawei.hms.hatool;

import android.util.Pair;
import com.huawei.secure.android.common.encrypt.hash.SHA;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class d1 extends v {

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[y0.values().length];
            a = r0;
            r0[y0.c.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L10:
            a[y0.a.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L12:
            a[y0.b.ordinal()] = 3;     // Catch: NoSuchFieldError -> L9
            return;
        }
    }

    public static e1 a(String r4, String r5) {
        e1 r0 = v.a(r4, r5);
        x0 r1 = z0.a().c(r4, r5);
        r0.g(z0.a().a(c.c(r4, r5)));
        r0.f(c.o(r4, r5));
        r0.c(z0.a().f(r4, r5));
        y0 r6 = r1.a();
        int r7 = a.a[r6.ordinal()];
        if (r7 != 1) goto L5;
        r0.d(r1.b());
    L12:
        return r0;
    L5:
        if (r7 != 2) goto L7;
        r0.b(r1.b());
        goto L12
    L7:
        if (r7 != 3) goto L12;
        r0.e(r1.b());
        goto L12
    }

    public static f1 a(String r2, String r3, String r4, String r5) {
        f1 r6 = v.a(r2, r3, r4, r5);
        String r7 = z0.a().a(c.c(r3, r4));
        long r8 = System.currentTimeMillis();
        String r9 = SHA.sha256Encrypt(b.f() + r7 + r8);
        r6.f(String.valueOf(r8));
        r6.g(r9);
        return r6;
    }

    public static g1 a(String r2, String r3, String r4) {
        g1 r5 = v.a(r2, r3, r4);
        Pair<String, String> r0 = z0.a().e(r3, r2);
        r5.f((String) r0.first);
        r5.g((String) r0.second);
        r5.h(f.b());
        r5.d(z0.a().d(r3, r2));
        return r5;
    }

    public static r a(List<q> r2, String r3, String r4, String r5, String r6) {
        y.c("hmsSdk", "generate UploadData");
        r r0 = v.b(r3, r4);
        if (r0 != null) goto L6;
        return null;
    L6:
        r0.a(a(x.d().a(), r3, r4, r5));
        r0.a(a(r3, r4));
        r0.a(a(r4, r3, r6));
        r0.a(c.g(r3, r4));
        r0.a(r2);
        return r0;
    }

    public static Map<String, String> b(String r0, String r1, String r2) {
        Map<String, String> r3 = v.c(r0, r2);
        Map<String, String> r4 = c.i(r0, r1);
        if (r4 != null) goto L5;
        return r3;
    L5:
        r3.putAll(r4);
        return r3;
    }
}
