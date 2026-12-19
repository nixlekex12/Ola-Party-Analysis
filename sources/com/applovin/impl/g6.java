package com.applovin.impl;

import android.content.Context;
import android.util.SparseArray;

/* JADX INFO: loaded from: classes.dex */
public final class g6 implements yd {
    private final g5.a a;
    private final SparseArray b;
    private final int[] c;
    private long d;
    private long e;
    private long f;
    private float g;
    private float h;

    public g6(Context r2, m8 r3) {
        this(new t5.a(r2), r3);
    }

    public g6(g5.a r2, m8 r3) {
        this.a = r2;
        SparseArray r4 = a(r2, r3);
        this.b = r4;
        this.c = new int[r4.size()];
        int r5 = 0;
    L4:
        if (r5 >= this.b.size()) goto L6;
        this.c[r5] = this.b.keyAt(r5);
        r5 = r5 + 1;
        goto L4
    L6:
        this.d = -9223372036854775807L;
        this.e = -9223372036854775807L;
        this.f = -9223372036854775807L;
        this.g = -3.4028235E38f;
        this.h = -3.4028235E38f;
    }

    private static SparseArray a(g5.a r8, m8 r9) {
        SparseArray r2 = new SparseArray();
        r2.put(0, (yd) Class.forName("com.applovin.exoplayer2.source.dash.DashMediaSource$Factory").asSubclass(yd.class).getConstructor(new Class[]{g5.a.class}).newInstance(new Object[]{r8}));     // Catch: Exception -> L9
    L17:
        r2.put(1, (yd) Class.forName("com.applovin.exoplayer2.source.smoothstreaming.SsMediaSource$Factory").asSubclass(yd.class).getConstructor(new Class[]{g5.a.class}).newInstance(new Object[]{r8}));     // Catch: Exception -> L10
    L15:
        r2.put(2, (yd) Class.forName("com.applovin.exoplayer2.source.hls.HlsMediaSource$Factory").asSubclass(yd.class).getConstructor(new Class[]{g5.a.class}).newInstance(new Object[]{r8}));     // Catch: Exception -> L11
    L19:
        r2.put(3, (yd) Class.forName("com.applovin.exoplayer2.source.rtsp.RtspMediaSource$Factory").asSubclass(yd.class).getConstructor(new Class[0]).newInstance(new Object[0]));     // Catch: Exception -> L12
    L7:
        r2.put(4, new yh.b(r8, r9));
        return r2;
    }
}
