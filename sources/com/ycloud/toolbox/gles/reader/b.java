package com.ycloud.toolbox.gles.reader;

import android.opengl.GLES20;
import android.os.Build;
import com.ycloud.api.config.h;
import com.ycloud.common.d;
import com.ycloud.toolbox.gles.utils.e;
import com.ycloud.toolbox.log.c;
import com.ycloud.toolbox.yuv.TransRgba2YuvUtil;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes5.dex */
public class b {
    private byte[] a;
    private ByteBuffer b;
    private boolean c;
    private a d;
    private e e;
    private int f;
    private int g;
    private long h;
    private boolean i;
    private boolean j;
    private long k;
    private long l;
    private long m;
    private long n;
    private long o;

    public b(int r3, int r4) {
        this.i = true;
        this.j = true;
        d();
        c.j(this, "[GlUtil] pbo support=" + this.c);
        c(r3, r4);
    }

    public b(int r2, int r3, boolean r4) {
        this.i = true;
        this.j = true;
        if (r4 == true) goto L5;
        boolean r5 = false;
    L6:
        this.c = r5;
        d();
        c.j(this, "[GlUtil] pbo support=" + this.c);
        c(r2, r3);
        return;
    L5:
        r5 = a.f();
        goto L6
    }

    private void c(int r4, int r5) {
        c.j(this, "[reader] init width=" + r4 + " height=" + r5);
        int r0 = (r4 * r5) * 4;
        ByteBuffer r1 = ByteBuffer.allocateDirect(r0);
        this.b = r1;
        if (this.c == false) goto L5;
        this.d = new a(r4, r5);
    L6:
        this.a = new byte[r0];
        this.f = r4;
        this.g = r5;
        return;
    L5:
        r1.order(ByteOrder.nativeOrder());
        goto L6
    }

    private void d() {
        d.d().e();
        if (h.f863J != 1) goto L5;
        this.i = false;
    L8:
        int r3 = Build.VERSION.SDK_INT;
        if (23 >= r3) goto L12;
        this.i = true;
    L12:
        if (26 <= r3) goto L14;
        this.j = true;
    L14:
        this.c = a.f();
        d.d().e();
        if (h.f863J != 3) goto L17;
        this.c = false;
    L17:
        c.j(this, "initUploadTextureType pbo support=" + this.c + " mGraphicBufferNotAllow " + this.i + " mHardwareBufferNotAllow " + this.j);
        return;
    L5:
        d.d().e();
        if (h.f863J != 2) goto L8;
        this.j = false;
        goto L8
    }

    public void a(int r2, int r3) {
        if (this.f == r2) goto L5;
    L7:
        b();
        c(r2, r3);
        return;
    L5:
        if (this.g != r3) goto L7;
    }

    public void b() {
        e r0 = this.e;
        if (r0 == null) goto L6;
        r0.d();
        this.e = null;
    L6:
        if (this.c == false) goto L10;
        a r1 = this.d;
        if (r1 == null) goto L10;
        r1.b();
        this.d = null;
    L10:
        long r2 = this.h;
        if (r2 != 0) goto L13;
    L19:
        c.j(this, "[pbo] readTotalTime=" + this.k + " mByteExtractTime=" + this.m + " mNoPboCount=" + this.l + " mDirectBufferTime=" + this.n + " mGLFinishTime=" + this.o);
        return;
    L13:
        if (this.i == true) goto L16;
        GraphicBuffer.releaseGraphicBufferInstance(r2);
    L16:
        if (this.j == true) goto L18;
        HardwareBuffer.releaseHardwareBufferInstance(this.h);
    L18:
        this.h = 0;
        goto L19
    }

    public byte[] e(int r11, int r12, int r13) {
        long r0 = System.currentTimeMillis();
        a(r12, r13);
        e r2 = this.e;
        if (r2 != null) goto L5;
        this.e = new e(r11);
    L6:
        this.e.a();
        if (this.c == false) goto L19;
        a r14 = this.d;
        if (r14 == null) goto L19;
        ByteBuffer r15 = r14.c();
        long r3 = System.currentTimeMillis();
        if (r15 != null) goto L15;
        this.b.clear();
        GLES20.glReadPixels(0, 0, r12, r13, 6408, 5121, this.b);
        this.b.position(0);
        this.b.get(this.a);
        byte[] r16 = this.a;
        this.e.l();
        this.l++;
        return r16;
    L15:
        if (r15.hasArray() == false) goto L17;
        byte[] r17 = r15.array();
    L18:
        this.m += System.currentTimeMillis() - r3;
    L20:
        this.e.l();
        this.k += System.currentTimeMillis() - r0;
        return r17;
    L17:
        long r18 = System.currentTimeMillis();
        r15.position(0);
        r15.get(this.a);
        r17 = this.a;
        this.n += System.currentTimeMillis() - r18;
    L19:
        this.b.clear();
        GLES20.glReadPixels(0, 0, r12, r13, 6408, 5121, this.b);
        this.b.position(0);
        this.b.get(this.a);
        r17 = this.a;
        goto L20
    L5:
        r2.c(r11);
        goto L6
    }

    public boolean f(int r14, int r15, int r16, ByteBuffer r17) {
        if (this.i == true) goto L9;
        long r5 = GraphicBuffer.readPixelsToYUV(this.h, 515, r14, r15, r16, r17.array());
        this.h = r5;
        if (r5 != 0) goto L7;
        this.i = true;
        goto L9
    L7:
        return true;
    L9:
        if (this.i == false) goto L17;
        if (this.j == true) goto L17;
        long r6 = HardwareBuffer.readPixelsToYUV(this.h, 515, r14, r15, r16, r17.array());
        this.h = r6;
        if (r6 != 0) goto L15;
        this.j = true;
        goto L17
    L15:
        return true;
    L17:
        if (this.i == true) goto L19;
    L25:
        return true;
    L19:
        if (this.j == false) goto L25;
        byte[] r1 = e(r14, r15, r16);
        if (r1 != null) goto L24;
        c.e(this, "GLImageReader error!!!!");
        return false;
    L24:
        TransRgba2YuvUtil.rbga2Yuv(r1, r15, r16, r17.array());
        goto L25
    }
}
