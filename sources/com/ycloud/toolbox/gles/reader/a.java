package com.ycloud.toolbox.gles.reader;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.content.Context;
import android.opengl.GLES20;
import android.opengl.GLES30;
import com.ycloud.toolbox.log.c;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes5.dex */
@TargetApi(18)
public class a {
    private static boolean n;
    private int[] a;
    private int b;
    private int c;
    private int d;
    private int e;
    private AtomicBoolean f;
    private long g;
    private long h;
    private long i;
    private long j;
    private long k;
    private int l;
    private int m;

    static {
    }

    public a(int r3, int r4) {
        this.c = 2;
        this.f = new AtomicBoolean(false);
        this.g = 0;
        this.h = 0;
        this.i = 0;
        this.j = 0;
        this.k = 0;
        d(r3, r4);
    }

    public static void a(Context r1) {
        if (((ActivityManager) r1.getSystemService("activity")).getDeviceConfigurationInfo().reqGlEsVersion < 196608) goto L5;
        boolean r2 = true;
    L6:
        n = r2;
        return;
    L5:
        r2 = false;
        goto L6
    }

    private void d(int r1, int r2) {
        this.l = r1;
        this.m = r2;
        this.d = (r1 * r2) * 4;
        e();
    }

    private void e() {
        long r0 = System.currentTimeMillis();
        int[] r3 = new int[2];
        this.a = r3;
        GLES20.glGenBuffers(2, r3, 0);
        int r4 = 0;
    L4:
        if (r4 >= 2) goto L6;
        GLES20.glBindBuffer(35051, this.a[r4]);
        GLES20.glBufferData(35051, this.d, null, 35040);
        r4 = r4 + 1;
        goto L4
    L6:
        GLES20.glBindBuffer(35051, 0);
        this.f.set(true);
        this.j += System.currentTimeMillis() - r0;
    }

    public static boolean f() {
        return n;
    }

    public void b() {
        c.j(this, "[pbo] mMAPWaitTimeMs = " + this.g + " mReadWaitTimeMs=" + this.h + " downloadTims=" + this.i + " pboInitTimes=" + this.j + "  glFinishTimes=" + this.k);
        GLES20.glDeleteBuffers(2, this.a, 0);
    }

    public ByteBuffer c() {
        long r1 = System.currentTimeMillis();
        int r3 = this.b + 1;
        int r5 = this.c;
        int r4 = r3 % r5;
        this.b = r4;
        int r6 = (r4 + 1) % r5;
        if (this.e >= r5) goto L5;
        GLES20.glBindBuffer(35051, this.a[r4]);
        GLESNativeTools.glReadPixelWithJni(0, 0, this.l, this.m, 6408, 5121, 0);
        ByteBuffer r7 = null;
    L6:
        int r8 = this.e + 1;
        this.e = r8;
        if (r8 != Integer.MAX_VALUE) goto L9;
        this.e = this.c;
    L9:
        GLES20.glBindBuffer(35051, 0);
        this.i += System.currentTimeMillis() - r1;
        return r7;
    L5:
        this.k += System.currentTimeMillis() - System.currentTimeMillis();
        long r10 = System.currentTimeMillis();
        GLES20.glBindBuffer(35051, this.a[this.b]);
        GLESNativeTools.glReadPixelWithJni(0, 0, this.l, this.m, 6408, 5121, 0);
        GLES20.glBindBuffer(35051, this.a[r6]);
        long r9 = System.currentTimeMillis();
        this.h += r9 - r10;
        r7 = (ByteBuffer) GLES30.glMapBufferRange(35051, 0, this.d, 1);
        this.g += System.currentTimeMillis() - r9;
        GLES30.glUnmapBuffer(35051);
        GLES20.glBindBuffer(35051, 0);
        goto L6
    }
}
