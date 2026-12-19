package com.applovin.impl;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class i6 implements oi {
    private final Context a;
    private int b;
    private long c;
    private boolean d;
    private hd e;
    private boolean f;
    private boolean g;
    private boolean h;
    private boolean i;
    private boolean j;
    private boolean k;

    public i6(Context r3) {
        this.a = r3;
        this.b = 0;
        this.c = 5000;
        this.e = hd.a;
    }

    protected q1 a(Context r8, boolean r9, boolean r10, boolean r11) {
        return new q5(m1.a(r8), new q5.d(new o1[0]), r9, r10, r11 ? 1 : 0);
    }

    protected void a(Context r16, int r17, hd r18, boolean r19, Handler r20, xq r21, long r22, ArrayList r24) {
        kd r14 = new kd(r16, r18, r22, r19, r20, r21, 50);
        r14.a(this.f);
        r14.b(this.g);
        r14.c(this.h);
        r24.add(r14);
        if (r17 != 0) goto L5;
        return;
    L5:
        int r2 = r24.size();
        if (r17 != 2) goto L36;
        r2 = r2 - 1;
    L36:
        int r9 = r2 + 1;
        r24.add(r2, (li) Class.forName("com.applovin.exoplayer2.ext.vp9.LibvpxVideoRenderer").getConstructor(new Class[]{Long.TYPE, Handler.class, xq.class, Integer.TYPE}).newInstance(new Object[]{Long.valueOf(r22), r20, r21, 50}));     // Catch: ClassNotFoundException -> L13 Exception -> L14
        kc.c("DefaultRenderersFactory", "Loaded LibvpxVideoRenderer.");     // Catch: ClassNotFoundException -> L13 Exception -> L14
    L41:
        int r8 = r9 + 1;
        r24.add(r9, (li) Class.forName("com.applovin.exoplayer2.ext.av1.Libgav1VideoRenderer").getConstructor(new Class[]{Long.TYPE, Handler.class, xq.class, Integer.TYPE}).newInstance(new Object[]{Long.valueOf(r22), r20, r21, 50}));     // Catch: ClassNotFoundException -> L22 Exception -> L23
        kc.c("DefaultRenderersFactory", "Loaded Libgav1VideoRenderer.");     // Catch: ClassNotFoundException -> L22 Exception -> L23
    L44:
        r24.add(r8, (li) Class.forName("com.applovin.exoplayer2.ext.ffmpeg.FfmpegVideoRenderer").getConstructor(new Class[]{Long.TYPE, Handler.class, xq.class, Integer.TYPE}).newInstance(new Object[]{Long.valueOf(r22), r20, r21, 50}));     // Catch: Exception -> L29 ClassNotFoundException -> L33
        kc.c("DefaultRenderersFactory", "Loaded FfmpegVideoRenderer.");     // Catch: Exception -> L29 ClassNotFoundException -> L33
        return;
    L29:
        e = move-exception;
        throw new RuntimeException("Error instantiating FFmpeg extension", e);
    L46:
        return;
    L22:
        r9 = r8;
    L23:
        e = move-exception;
        throw new RuntimeException("Error instantiating AV1 extension", e);
    L26:
        r8 = r9;
    L13:
        r2 = r9;
    L14:
        e = move-exception;
        throw new RuntimeException("Error instantiating VP9 extension", e);
    L17:
        r9 = r2;
        goto L41
    }

    protected void a(Context r15, int r16, hd r17, boolean r18, q1 r19, Handler r20, p1 r21, ArrayList r22) {
        dd r13 = new dd(r15, r17, r18, r20, r21, r19);
        r13.a(this.f);
        r13.b(this.g);
        r13.c(this.h);
        r22.add(r13);
        if (r16 != 0) goto L5;
        return;
    L5:
        int r2 = r22.size();
        if (r16 != 2) goto L36;
        r2 = r2 - 1;
    L36:
        int r7 = r2 + 1;
        r22.add(r2, (li) Class.forName("com.applovin.exoplayer2.ext.opus.LibopusAudioRenderer").getConstructor(new Class[]{Handler.class, p1.class, q1.class}).newInstance(new Object[]{r20, r21, r19}));     // Catch: ClassNotFoundException -> L13 Exception -> L14
        kc.c("DefaultRenderersFactory", "Loaded LibopusAudioRenderer.");     // Catch: ClassNotFoundException -> L13 Exception -> L14
    L41:
        int r6 = r7 + 1;
        r22.add(r7, (li) Class.forName("com.applovin.exoplayer2.ext.flac.LibflacAudioRenderer").getConstructor(new Class[]{Handler.class, p1.class, q1.class}).newInstance(new Object[]{r20, r21, r19}));     // Catch: ClassNotFoundException -> L22 Exception -> L23
        kc.c("DefaultRenderersFactory", "Loaded LibflacAudioRenderer.");     // Catch: ClassNotFoundException -> L22 Exception -> L23
    L44:
        r22.add(r6, (li) Class.forName("com.applovin.exoplayer2.ext.ffmpeg.FfmpegAudioRenderer").getConstructor(new Class[]{Handler.class, p1.class, q1.class}).newInstance(new Object[]{r20, r21, r19}));     // Catch: Exception -> L29 ClassNotFoundException -> L33
        kc.c("DefaultRenderersFactory", "Loaded FfmpegAudioRenderer.");     // Catch: Exception -> L29 ClassNotFoundException -> L33
        return;
    L29:
        e = move-exception;
        throw new RuntimeException("Error instantiating FFmpeg extension", e);
    L46:
        return;
    L22:
        r7 = r6;
    L23:
        e = move-exception;
        throw new RuntimeException("Error instantiating FLAC extension", e);
    L26:
        r6 = r7;
    L13:
        r2 = r7;
    L14:
        e = move-exception;
        throw new RuntimeException("Error instantiating Opus extension", e);
    L17:
        r7 = r2;
        goto L41
    }

    protected void a(Context r1, int r2, ArrayList r3) {
        r3.add(new u2());
    }

    protected void a(Context r1, Handler r2, int r3, ArrayList r4) {
    }

    protected void a(Context r1, af r2, Looper r3, int r4, ArrayList r5) {
        r5.add(new bf(r2, r3));
    }

    protected void a(Context r1, bo r2, Looper r3, int r4, ArrayList r5) {
        r5.add(new co(r2, r3));
    }

    @Override // com.applovin.impl.oi
    public li[] a(Handler r13, xq r14, p1 r15, bo r16, af r17) {
        ArrayList r11 = new ArrayList();
        a(this.a, this.b, this.e, this.d, r13, r14, this.c, r11);
        q1 r5 = a(this.a, this.i, this.j, this.k);
        if (r5 == null) goto L5;
        a(this.a, this.b, this.e, this.d, r5, r13, r15, r11);
    L5:
        a(this.a, r16, r13.getLooper(), this.b, r11);
        a(this.a, r17, r13.getLooper(), this.b, r11);
        a(this.a, this.b, r11);
        a(this.a, r13, this.b, r11);
        return (li[]) r11.toArray(new li[0]);
    }
}
