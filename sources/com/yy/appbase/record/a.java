package com.yy.appbase.record;

import android.util.Base64;
import androidx.annotation.NonNull;
import com.yy.appbase.account.b;
import com.yy.base.g;
import com.yy.base.utils.p1;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    private static long a;

    @NonNull
    public static String a(@NonNull String r4, @NonNull String r5) {
        return Base64.encodeToString(p1.p("%s|%s|%s", new Object[]{r4, r5, Long.valueOf(b.n() + b())}).getBytes(), 2).trim();
    }

    private static synchronized long b() {
        monitor-enter(a.class);
        long r1 = System.currentTimeMillis();     // Catch: Throwable -> L10
        if (r1 != a) goto L7;
        r1 = r1 + 1;     // Catch: Throwable -> L10
    L7:
        a = r1;     // Catch: Throwable -> L10
        monitor-exit(a.class);
        return r1;
    L10:
        th = move-exception;
        throw th;
    }

    public static String c(@NonNull String r6) {
        String r1 = "unknown";
        if (r6.contains("record/") == false) goto L13;
        String[] r7 = r6.split("/");
        int r0 = r7.length;
        int r2 = 0;
        int r3 = 0;
    L5:
        if (r2 >= r0) goto L10;
        r3 = r3 + 1;
        if ("record".equals(r7[r2]) == true) goto L10;
        r2 = r2 + 1;
    L10:
        int r4 = r3 + 1;
        if (r7.length <= r4) goto L13;
        r1 = r7[r3];
        String r8 = r7[r4];
    L15:
        return g(r1, r8);
    L13:
        r8 = "unknown";
        goto L15
    }

    public static String d(@NonNull String r2) {
        return e() + "/" + r2;
    }

    public static String e() {
        return f() + "recordtmp";
    }

    public static String f() {
        return g.b.getCacheDir().getAbsolutePath() + "/record/" + b.n() + "/";
    }

    private static String g(String r2, String r3) {
        return f() + r2 + "/" + r3 + "/";
    }

    public static String h(@NonNull String r4) {
        String[] r0 = i(r4);
        if (r0 == null) goto L9;
        if (r0.length <= 2) goto L9;
        return "record/" + r0[0] + "/" + r0[1] + "/" + r0[2];
    L9:
        return "record/" + r4;
    }

    private static String[] i(@NonNull String r2) {
        return new String(Base64.decode(r2, 2)).split("[|]");
    }
}
