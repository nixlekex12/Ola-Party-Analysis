package com.yy.videoplayer;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import com.yy.videoplayer.decoder.VideoConstant;

/* JADX INFO: loaded from: classes10.dex */
public final class YMFPlayerAPI {
    private com.yy.videoplayer.view.c a;
    private Object b;

    public YMFPlayerAPI() {
        this.b = new Object();
        this.a = new com.yy.videoplayer.view.c();
    }

    private native long[] GetCFunctionPoints();

    public static YMFPlayerAPI d() {
        monitor-enter(YMFPlayerAPI.class);
        YMFPlayerAPI r1 = new YMFPlayerAPI();     // Catch: Throwable -> L7
        monitor-exit(YMFPlayerAPI.class);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    public View a(Context r3) {
        if (this.a == null) goto L12;
        Object r0 = this.b;
        monitor-enter(r0);
        View r4 = this.a.a(r3);     // Catch: Throwable -> L9
        monitor-exit(r0);     // Catch: Throwable -> L9
        return r4;
    L9:
        th = move-exception;
        throw th;
    L12:
        return null;
    }

    public Bitmap b(View r3, int r4) {
        if (this.a == null) goto L13;
        if (r3 == null) goto L17;
        Object r0 = this.b;
        monitor-enter(r0);
        Bitmap r5 = this.a.b(r3, r4);     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
        return r5;
    L10:
        th = move-exception;
        throw th;
    L17:
        return null;
    L13:
        return null;
    }

    public int c(View r2, long r3, int r5, int r6) {
        if (this.a == null) goto L13;
        if (r2 == null) goto L17;
        Object r7 = this.b;
        monitor-enter(r7);
        int r4 = this.a.c(r2, r3, r5);     // Catch: Throwable -> L10
        monitor-exit(r7);     // Catch: Throwable -> L10
        return r4;
    L10:
        th = move-exception;
        throw th;
    L17:
        return -1;
    L13:
        return -1;
    }

    public void e(View r3, VideoConstant.MirrorMode r4, int r5) {
        if (this.a == null) goto L13;
        if (r3 == null) goto L16;
        Object r0 = this.b;
        monitor-enter(r0);
        this.a.d(r3, r4, r5);     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    L16:
        return;
    }

    public void f(View r3, VideoConstant.ScaleMode r4, int r5) {
        if (this.a == null) goto L13;
        if (r3 == null) goto L16;
        Object r0 = this.b;
        monitor-enter(r0);
        this.a.e(r3, r4, r5);     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    L16:
        return;
    }

    public void g(boolean r3) {
        if (this.a == null) goto L12;
        Object r0 = this.b;
        monitor-enter(r0);
        this.a.f(r3);     // Catch: Throwable -> L9
        monitor-exit(r0);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }

    public int h(View r3, com.yy.videoplayer.view.a r4) {
        if (this.a == null) goto L13;
        if (r3 == null) goto L17;
        Object r0 = this.b;
        monitor-enter(r0);
        int r5 = this.a.g(r3, r4);     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
        return r5;
    L10:
        th = move-exception;
        throw th;
    L17:
        return -1;
    L13:
        return -1;
    }

    public int i(View r9, long r10, long r12, int r14) {
        if (this.a == null) goto L13;
        if (r9 == null) goto L17;
        Object r0 = this.b;
        monitor-enter(r0);
        int r11 = this.a.h(r9, r10, r12, r14);     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
        return r11;
    L10:
        th = move-exception;
        throw th;
    L17:
        return -1;
    L13:
        return -1;
    }

    public int j(View r8, long r9, int r11, boolean r12) {
        if (this.a == null) goto L13;
        if (r8 == null) goto L17;
        Object r0 = this.b;
        monitor-enter(r0);
        int r10 = this.a.i(r8, r9, r11, r12);     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
        return r10;
    L10:
        th = move-exception;
        throw th;
    L17:
        return -1;
    L13:
        return -1;
    }
}
