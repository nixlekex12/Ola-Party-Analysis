package com.applovin.impl;

import android.net.Uri;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class a6 implements m8 {
    private static final int[] n = null;
    private static final Constructor o = null;
    private boolean b;
    private boolean c;
    private int d;
    private int e;
    private int f;
    private int g;
    private int h;
    private int i;
    private int j;
    private int k;
    private int l;
    private int m;

    static {
        n = new int[]{5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 14};
        Constructor r0 = null;
    L7:
        e = move-exception;
        throw new RuntimeException("Error instantiating FLAC extension", e);
    L4:
        if (Boolean.TRUE.equals(Class.forName("com.applovin.exoplayer2.ext.flac.FlacLibrary").getMethod("isAvailable", new Class[0]).invoke(null, new Object[0])) == false) goto L10;
        r0 = Class.forName("com.applovin.exoplayer2.ext.flac.FlacExtractor").asSubclass(i8.class).getConstructor(new Class[]{Integer.TYPE});     // Catch: Exception -> L7 ClassNotFoundException -> L12
    L10:
        o = r0;
    }

    public a6() {
        this.k = 1;
        this.m = 112800;
    }

    private void a(int r5, List r6) {
        int r0 = 2;
        switch(r5) {
            case 0: goto L38;
            case 1: goto L37;
            case 2: goto L32;
            case 3: goto L27;
            case 4: goto L18;
            case 5: goto L17;
            case 6: goto L16;
            case 7: goto L11;
            case 8: goto L10;
            case 9: goto L9;
            case 10: goto L8;
            case 11: goto L7;
            case 12: goto L6;
            case 13: goto L43;
            case 14: goto L5;
            default: goto L43;
        };
    L5:
        Object r7 = new tb();
    L39:
        r6.add(r7);
        return;
    L6:
        r7 = new mr();
        goto L39
    L7:
        r7 = new dp(this.k, this.l, this.m);
        goto L39
    L8:
        r7 = new ei();
        goto L39
    L9:
        r7 = new dg();
        goto L39
    L10:
        r6.add(new h9(this.i));
        r7 = new kf(this.h);
        goto L39
    L11:
        int r2 = this.j | (this.b ? 1 : 0);
        if (this.c == true) goto L15;
        r0 = 0;
    L15:
        r7 = new jf(r0 | r2);
        goto L39
    L16:
        r7 = new tc(this.g);
        goto L39
    L17:
        r7 = new c9();
        goto L39
    L18:
        Constructor r8 = o;
        if (r8 != null) goto L41;
        r7 = new t8(this.f);
        goto L39
    L41:
        r6.add((i8) r8.newInstance(new Object[]{Integer.valueOf(this.f)}));     // Catch: Exception -> L23
        return;
    L23:
        e = move-exception;
        throw new IllegalStateException("Unexpected error creating FLAC extractor", e);
    L27:
        int r3 = this.e | (this.b ? 1 : 0);
        if (this.c == true) goto L31;
        r0 = 0;
    L31:
        r7 = new q0(r0 | r3);
        goto L39
    L32:
        int r4 = this.d | (this.b ? 1 : 0);
        if (this.c == true) goto L36;
        r0 = 0;
    L36:
        r7 = new j0(r0 | (r4 == true ? 1 : 0));
        goto L39
    L37:
        r7 = new l();
        goto L39
    L38:
        r7 = new i();
        goto L39
    }

    @Override // com.applovin.impl.m8
    public synchronized i8[] a() {
        monitor-enter(this);
        i8[] r0 = a(Uri.EMPTY, new HashMap());     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.applovin.impl.m8
    public synchronized i8[] a(Uri r6, Map r7) {
        monitor-enter(this);
        ArrayList r0 = new ArrayList(14);     // Catch: Throwable -> L20
        int r8 = o8.a(r7);     // Catch: Throwable -> L20
        if (r8 == (-1)) goto L6;
        a(r8, r0);     // Catch: Throwable -> L20
    L6:
        int r9 = o8.a(r6);     // Catch: Throwable -> L20
        if (r9 == (-1)) goto L10;
        if (r9 == r8) goto L10;
        a(r9, r0);     // Catch: Throwable -> L20
    L10:
        int[] r1 = n;     // Catch: Throwable -> L20
        int r2 = r1.length;     // Catch: Throwable -> L20
        int r3 = 0;
    L11:
        if (r3 >= r2) goto L17;
        int r4 = r1[r3];     // Catch: Throwable -> L20
        if (r4 == r8) goto L16;
        if (r4 == r9) goto L16;
        a(r4, r0);     // Catch: Throwable -> L20
    L16:
        r3 = r3 + 1;     // Catch: Throwable -> L20
        goto L11
    L17:
        i8[] r10 = (i8[]) r0.toArray(new i8[r0.size()]);     // Catch: Throwable -> L20
        monitor-exit(this);
        return r10;
    L20:
        th = move-exception;
        throw th;
    }
}
