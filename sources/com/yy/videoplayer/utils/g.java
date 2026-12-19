package com.yy.videoplayer.utils;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.view.Display;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes10.dex */
public class g {
    private static g f;
    private boolean a;
    private final ArrayList<Integer> b;
    private float c;
    private float d;
    private float e;

    static {
    }

    private g() {
        this.b = new ArrayList();
        this.c = 0.0f;
        this.d = 0.0f;
        this.e = 0.0f;
    }

    public static g a() {
        monitor-enter(g.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (f != null) goto L7;
        f = new g();     // Catch: Throwable -> L10
    L7:
        g r1 = f;     // Catch: Throwable -> L10
        monitor-exit(g.class);     // Catch: Throwable -> L10
        return r1;
    }

    private void b(Context r7) {
        ArrayList r1 = null;
        if (Build.VERSION.SDK_INT < 24) goto L21;
        int r0 = 0;
        Display.HdrCapabilities r8 = com.google.android.gms.internal.ads.b.a(((DisplayManager) r7.getSystemService("display")).getDisplay(0));
        int[] r2 = com.google.android.gms.internal.ads.c.a(r8);
        if (r2 != null) goto L7;
    L20:
        this.e = d.a(r8);
        this.c = e.a(r8);
        this.d = f.a(r8);
        goto L21
    L7:
        if (r2.length <= 0) goto L20;
        r1 = new ArrayList();
        int r3 = r2.length;
    L9:
        if (r0 >= r3) goto L20;
        int r4 = r2[r0];
        int r5 = 1;
        if (r4 != 1) goto L13;
    L12:
        r1.add(Integer.valueOf(r5));
    L19:
        r0 = r0 + 1;
        goto L9
    L13:
        r5 = 2;
        if (r4 == 2) goto L12;
        r5 = 3;
        if (r4 != 3) goto L19;
    L21:
        if (r1 == null) goto L27;
        this.b.clear();
        this.b.addAll(r1);
        n.e(this, "[Api     ]", "*** DisplaySupportHdrType : " + this.b.toString());
        n.e(this, "[Api     ]", "*** DesiredMaxAverageLuminance : " + this.e);
        n.e(this, "[Api     ]", "*** DesiredMaxLuminance : " + this.c);
        n.e(this, "[Api     ]", "*** DesiredMinLuminance : " + this.d);
        return;
    }

    public static void c(Context r3) {
        g r0 = a();
        monitor-enter(g.class);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (r0.a == true) goto L7;
        r0.b(r3);     // Catch: Throwable -> L9
        r0.a = true;     // Catch: Throwable -> L9
    L7:
        monitor-exit(g.class);     // Catch: Throwable -> L9
    }
}
