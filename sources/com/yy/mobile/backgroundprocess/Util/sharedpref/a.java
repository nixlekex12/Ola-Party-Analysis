package com.yy.mobile.backgroundprocess.Util.sharedpref;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.utils.g1;

/* JADX INFO: loaded from: classes10.dex */
public class a {
    private static volatile SharedPreferences a;
    private static volatile a b;

    private a() {
        c();
    }

    private static synchronized void c() {
        monitor-enter(a.class);
    L17:
        th = move-exception;
        throw th;
    L5:
        if (a != null) goto L15;
        monitor-enter(a.class);     // Catch: Throwable -> L17
    L12:
        th = move-exception;
        throw th;     // Catch: Throwable -> L17
    L8:
        if (a != null) goto L10;
        a = g1.a.e(g.b, "BackGroundProcessPref", 4);     // Catch: Throwable -> L12
    L10:
        monitor-exit(a.class);     // Catch: Throwable -> L12
    L15:
        monitor-exit(a.class);
    }

    public static a d() {
        if (b != null) goto L15;
        monitor-enter(a.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (b != null) goto L9;
        b = new a();     // Catch: Throwable -> L11
    L9:
        monitor-exit(a.class);     // Catch: Throwable -> L11
    L15:
        return b;
    }

    public final String a(String r3) {
        return a.getString(r3, null);
    }

    public long b(String r5, long r6) {
        String r0 = a(r5);
        if (TextUtils.isEmpty(r0) == false) goto L10;
        return r6;
    L10:
        return Long.parseLong(r0);
    L7:
        e = move-exception;
        m.d("BgProcessPref", "lcy failed to parse %s as long, for key %s, ex : %s", new Object[]{r0, r5, e});
        return r6;
    }
}
