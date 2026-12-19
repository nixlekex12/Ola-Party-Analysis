package com.hiyo.grace;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class v0 {

    @NotNull
    public static final v0 a = null;

    static {
        a = new v0();
    }

    private v0() {
    }

    public static /* synthetic */ boolean d(v0 r0, Context r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L6;
        r1 = b.a.a();
    L6:
        return r0.c(r1);
    }

    public final int a(@Nullable Context r2) {
        if (e(r2) == false) goto L6;
        return 10;
    L6:
        if (f(r2) == false) goto L9;
        return 11;
    L9:
        return b(r2);
    }

    public final int b(@Nullable Context r4) {
        if (r4 != null) goto L26;
        return -1;
    L26:
        Object r5 = r4.getApplicationContext().getSystemService("connectivity");     // Catch: Exception -> L25
        Intrinsics.f(r5, "null cannot be cast to non-null type android.net.ConnectivityManager");     // Catch: Exception -> L25
        NetworkInfo r6 = ((ConnectivityManager) r5).getActiveNetworkInfo();     // Catch: Exception -> L25
        if (r6 == null) goto L28;
        int r2 = r6.getType();     // Catch: Exception -> L25
        if (r2 == 0) goto L15;
        if (r2 == 1) goto L30;
        if (r2 == 6) goto L30;
        return -1;
    L30:
        return 1;
    L15:
        int r7 = r6.getSubtype();     // Catch: Exception -> L25
        if (r7 == 20) goto L24;
        switch(r7) {
            case 1: goto L22;
            case 2: goto L22;
            case 3: goto L21;
            case 4: goto L22;
            case 5: goto L21;
            case 6: goto L21;
            case 7: goto L21;
            case 8: goto L21;
            case 9: goto L21;
            case 10: goto L21;
            case 11: goto L22;
            case 12: goto L21;
            case 13: goto L20;
            case 14: goto L21;
            case 15: goto L21;
            default: goto L34;
        };
    L20:
        return 4;
    L21:
        return 3;
    L22:
        return 2;
    L34:
        return -1;
    L24:
        return 5;
    L28:
        return -1;
    L35:
        return -1;
    }

    public final boolean c(@Nullable Context r4) {
        if (r4 != null) goto L20;
        return true;
    L20:
        Object r5 = r4.getApplicationContext().getSystemService("connectivity");     // Catch: Exception -> L19
        if ((r5 instanceof ConnectivityManager) == false) goto L9;
        ConnectivityManager r6 = (ConnectivityManager) r5;     // Catch: Exception -> L19
    L10:
        if (r6 != null) goto L12;
        return false;
    L12:
        NetworkInfo r7 = r6.getActiveNetworkInfo();     // Catch: Exception -> L19
        if (r7 == null) goto L17;
        if (r7.isConnected() == false) goto L17;
        return true;
    L9:
        r6 = null;
    L17:
        return false;
    }

    public final boolean e(@Nullable Context r4) {
        String r5 = System.getProperty("http.proxyHost");
        String r0 = System.getProperty("https.proxyHost");
        if (r5 != null) goto L5;
    L8:
        boolean r6 = true;
    L9:
        if (r6 == false) goto L17;
        if (r0 != null) goto L12;
    L15:
        boolean r7 = true;
    L16:
        if (r7 == false) goto L17;
        return false;
    L12:
        if (r0.length() == 0) goto L15;
        r7 = false;
    L17:
        return true;
    L5:
        if (r5.length() == 0) goto L8;
        r6 = false;
        goto L9
    }

    public final boolean f(@Nullable Context r4) {
        ConnectivityManager r1 = null;
        if (r4 != null) goto L21;
    L9:
        Object r5 = null;
    L11:
        if ((r5 instanceof ConnectivityManager) == false) goto L13;
        r1 = (ConnectivityManager) r5;     // Catch: Exception -> L7
    L13:
        if (r1 != null) goto L15;
        return false;
    L15:
        NetworkInfo r6 = r1.getNetworkInfo(17);     // Catch: Exception -> L7
        if (r6 == null) goto L20;
        return r6.isConnectedOrConnecting();
    L7:
        e = move-exception;
        e.printStackTrace();
    L20:
        return false;
    L21:
        Context r7 = r4.getApplicationContext();     // Catch: Exception -> L7
        if (r7 == null) goto L9;
        r5 = r7.getSystemService("connectivity");     // Catch: Exception -> L7
        goto L11
    }
}
