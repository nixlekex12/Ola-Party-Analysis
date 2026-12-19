package tv.athena.live.utils;

import android.util.Log;
import tv.athena.live.api.ILogDelegate;

/* JADX INFO: loaded from: classes12.dex */
public final class a {
    private static ILogDelegate a;

    public static void a(String r3, String r4) {
        if (e() == null) goto L6;
        a.d("AthLive " + r3, r4);
        return;
    }

    public static void b(String r3, String r4, Throwable r5) {
        if (e() == null) goto L6;
        a.d("AthLive " + r3, r4, r5);
        return;
    }

    public static void c(String r3, String r4) {
        if (e() == null) goto L5;
        a.e("AthLive " + r3, r4);
        return;
    L5:
        Log.e("AthLive " + r3, r4);
    }

    public static void d(String r3, String r4, Throwable r5) {
        if (e() == null) goto L5;
        a.e("AthLive " + r3, r4, r5);
        return;
    L5:
        Log.e("AthLive " + r3, r4, r5);
    }

    public static ILogDelegate e() {
        if (a != null) goto L6;
        a = tv.athena.live.basesdk.liveroom.b.k().m();
    L6:
        return a;
    }

    public static void f(String r3, String r4) {
        if (e() == null) goto L5;
        a.i("AthLive " + r3, r4);
        return;
    L5:
        Log.i("AthLive " + r3, r4);
    }

    public static void g(String r3, String r4) {
        if (e() == null) goto L5;
        a.w("AthLive " + r3, r4);
        return;
    L5:
        Log.w("AthLive " + r3, r4);
    }
}
