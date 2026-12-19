package org.chromium.base.compat;

import android.annotation.TargetApi;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkInfo;
import androidx.appcompat.widget.j0;
import org.chromium.base.annotations.VerifiesOnM;

/* JADX INFO: loaded from: classes10.dex */
@VerifiesOnM
@TargetApi(23)
public final class d {
    public static Network a(ConnectivityManager r0) {
        return androidx.work.impl.constraints.trackers.e.a(r0);
    }

    public static Network b(ConnectivityManager r0) {
        return a.a(r0);
    }

    public static long c(Network r2) {
        return c.a(r2);
    }

    public static NetworkInfo d(ConnectivityManager r0, Network r1) {
        return r0.getNetworkInfo(r1);
    }

    public static <T> T e(Context r0, Class<T> r1) {
        return (T) j0.a(r0, r1);
    }

    public static boolean f() {
        return com.google.android.gms.ads.internal.util.c.a(com.google.android.gms.ads.internal.util.b.a());
    }

    public static void g(ConnectivityManager r0, Network r1, boolean r2) {
        b.a(r0, r1, r2);
    }
}
