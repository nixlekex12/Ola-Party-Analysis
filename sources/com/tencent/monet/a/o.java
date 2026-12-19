package com.tencent.monet.a;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tencent.monet.api.MonetContext;
import com.tencent.monet.api.data.MonetGLTexturePacket;
import com.tencent.monet.api.data.MonetPacketDescriptor;
import com.tencent.monet.api.inputstream.MonetSurfaceTexture;
import com.tencent.monet.api.inputstream.MonetTextureCropInfo;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* JADX INFO: loaded from: classes4.dex */
public class o {
    private com.tencent.monet.e.a a;
    private MonetSurfaceTexture b;
    private int c;
    private MonetGLTexturePacket d;
    private f e;
    private int f;
    private int g;
    private p h;
    private FloatBuffer i;
    private MonetTextureCropInfo j;
    private MonetPacketDescriptor k;
    private float[] l;

    public o(@NonNull MonetContext r3) {
        this.l = new float[]{0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f};
        this.a = new com.tencent.monet.e.a(r3.looper());     // Catch: OutOfMemoryError -> L5
        return;
    L5:
        e = move-exception;
        com.tencent.monet.e.b.c("MonetOESRender", "MonetOESRender, ex=" + e.toString());
    }

    public static /* synthetic */ void a(o r0, MonetSurfaceTexture r1) {
        r0.v(r1);
    }

    public static /* synthetic */ void b(o r0) {
        r0.y();
    }

    public static /* synthetic */ void c(o r0, MonetPacketDescriptor r1) {
        r0.n(r1);
    }

    public static /* synthetic */ void d(MonetSurfaceTexture r0) {
        r(r0);
    }

    public static /* synthetic */ void e(MonetSurfaceTexture r0) {
        t(r0);
    }

    public static /* synthetic */ void f(o r0) {
        r0.z();
    }

    private p g(int r5, int r6) {
        int r0 = h.c(35678);
        MonetPacketDescriptor r1 = this.k;
        if (r1 != null) goto L5;
        int r2 = 6408;
    L6:
        int r3 = h.a(r0, r5, r6, r2);
        MonetPacketDescriptor r4 = new MonetPacketDescriptor(r5, r6, r2);
        MonetGLTexturePacket r7 = this.d;
        if (r7 == null) goto L9;
        h.b(r7.textureId());
        this.d = null;
    L9:
        this.d = new MonetGLTexturePacket(r0, r3, r4);
        return new p(r5, r6, r3);
    L5:
        r2 = r1.format();
        goto L6
    }

    private boolean k(MonetTextureCropInfo r4) {
        if (r4 != null) goto L6;
        return false;
    L6:
        if (com.tencent.monet.d.a.b() == true) goto L9;
        return false;
    L9:
        if (r4.cropBottom() != 0) goto L18;
        if (r4.cropTop() != 0) goto L18;
        if (r4.cropRight() != 0) goto L18;
        if (r4.cropLeft() != 0) goto L18;
        return false;
    L18:
        if (this.j != null) goto L20;
        return true;
    L20:
        if (r4.cropBottom() == this.j.cropBottom()) goto L22;
        return true;
    L22:
        if (r4.cropTop() == this.j.cropTop()) goto L24;
        return true;
    L24:
        if (r4.cropRight() == this.j.cropRight()) goto L26;
        return true;
    L26:
        if (r4.cropLeft() != this.j.cropLeft()) goto L33;
        return false;
    L33:
        return true;
    }

    private float[] l(@NonNull MonetTextureCropInfo r6, int r7, int r8) {
        float r1 = r8;
        float r0 = r6.cropTop() / r1;
        float r9 = ((r8 - r6.cropBottom()) - 1) / r1;
        float r3 = r7;
        float r2 = r6.cropLeft() / r3;
        float r10 = ((r7 - r6.cropRight()) - 1) / r3;
        float[] r11 = {0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f};
        float r4 = r2 + 0.0f;
        r11[0] = r4;
        float r12 = 1.0f - r9;
        r11[1] = r12;
        r11[2] = r4;
        float r5 = r0 + 0.0f;
        r11[3] = r5;
        float r13 = 1.0f - r10;
        r11[4] = r13;
        r11[5] = r12;
        r11[6] = r13;
        r11[7] = r5;
        return r11;
    }

    private /* synthetic */ void n(MonetPacketDescriptor r2) {
        this.h = g(r2.width(), r2.height());
    }

    private void o(@NonNull MonetTextureCropInfo r3, int r4, int r5) {
        com.tencent.monet.e.b.f("MonetOESRender", "Monet set parameter");
        float[] r6 = l(r3, r4, r5);
        if (this.i != null) goto L5;
        ByteBuffer r7 = ByteBuffer.allocateDirect(r6.length * 4);
        r7.order(ByteOrder.nativeOrder());
        this.i = r7.asFloatBuffer();
    L5:
        this.i.put(r6);
        this.i.position(0);
    }

    private boolean p(@NonNull final MonetSurfaceTexture r3) {
        if (this.c > 0) goto L5;
    L13:
        com.tencent.monet.e.d.a(this.a, new n(r3));
        return false;
    L5:
        if (r3.width() <= 0) goto L13;
        if (r3.height() <= 0) goto L13;
        if (this.e == null) goto L13;
        return true;
    }

    private static /* synthetic */ void r(MonetSurfaceTexture r0) {
        r0.updateTexImage();
    }

    private void s() {
        w();     // Catch: IllegalStateException -> L6
        int r0 = h.c(36198);     // Catch: IllegalStateException -> L6
        if (r0 > 0) goto L13;
    L8:
        this.c = r0;
        return;
    L13:
        this.b = new MonetSurfaceTexture(r0);     // Catch: IllegalStateException -> L10
    L7:
        com.tencent.monet.e.b.c("MonetOESRender", "getOESTextureId failed!");
        this.e = null;
    L6:
        r0 = 0;
        goto L7
    }

    private static /* synthetic */ void t(MonetSurfaceTexture r0) {
        r0.updateTexImage();
    }

    private void u() {
        int r0 = this.c;
        if (r0 <= 0) goto L6;
        h.b(r0);
        return;
    }

    private /* synthetic */ void v(MonetSurfaceTexture r1) {
        x(r1);
    }

    private void w() {
        this.e = new f();
        q r0 = new q.b().b("#extension GL_OES_EGL_image_external:require\nprecision mediump float;\nuniform samplerExternalOES vTexture;\nvarying vec2 v_TexCoordinate;\nvoid main () {\n    vec4 color = texture2D(vTexture, v_TexCoordinate);\n    gl_FragColor = color;\n}").g("attribute vec4 vPosition;\nattribute vec4 vTexCoordinate;\nvarying vec2 v_TexCoordinate;\nvoid main () {\n    v_TexCoordinate = vTexCoordinate.xy;\n    gl_Position = vPosition;\n}").e("vTexture").d("vTexCoordinate").f("vPosition").a(36198).c();
        this.e.f(r0);
        ByteBuffer r1 = ByteBuffer.allocateDirect(this.l.length * 4);
        r1.order(ByteOrder.nativeOrder());
        FloatBuffer r2 = r1.asFloatBuffer();
        this.i = r2;
        r2.put(this.l);
        this.i.position(0);
    }

    private void x(@NonNull MonetSurfaceTexture r4) {
        r4.updateTexImage();
        if (this.f == r4.width()) goto L5;
    L6:
        this.h = g(r4.width(), r4.height());
        this.g = r4.height();
        this.f = r4.width();
    L15:
    L12:
        e = move-exception;
        com.tencent.monet.e.b.c("MonetOESRender", "render failed!" + e.toString());
        return;
    L8:
        if (k(r4.textureCropInfo()) == false) goto L10;
        o(r4.textureCropInfo(), this.f, this.g);     // Catch: IllegalStateException -> L12
        this.j = r4.textureCropInfo();     // Catch: IllegalStateException -> L12
    L10:
        this.e.d(this.c, this.h, this.i);     // Catch: IllegalStateException -> L12
        return;
    L5:
        if (this.g == r4.height()) goto L15;
        goto L6
    }

    private /* synthetic */ void y() {
        u();
    }

    private /* synthetic */ void z() {
        s();
    }

    @Nullable
    public synchronized MonetGLTexturePacket h() {
        monitor-enter(this);
        MonetGLTexturePacket r0 = this.d;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized void i(@NonNull final MonetPacketDescriptor r3) {
        monitor-enter(this);
        MonetPacketDescriptor r0 = this.k;     // Catch: Throwable -> L25
        if (r0 == null) goto L15;
        if (r0.format() != r3.format()) goto L15;
        if (r3.width() <= 0) goto L15;
        if (r3.height() <= 0) goto L15;
        com.tencent.monet.e.b.f("MonetOESRender", "the same format, no need create");     // Catch: Throwable -> L25
        monitor-exit(this);
        return;
    L15:
        if (r3.height() != 0) goto L17;
    L22:
        this.k = r3;     // Catch: Throwable -> L25
        monitor-exit(this);
        return;
    L17:
        if (r3.width() == 0) goto L22;
        com.tencent.monet.e.d.a(this.a, new l(this, r3));     // Catch: Throwable -> L25
        this.f = r3.width();     // Catch: Throwable -> L25
        this.g = r3.height();     // Catch: Throwable -> L25
        this.k = r3;     // Catch: Throwable -> L25
        monitor-exit(this);
        return;
    L25:
        th = move-exception;
        throw th;
    }

    public synchronized void j(@NonNull final MonetSurfaceTexture r4) {
        monitor-enter(this);
    L15:
        th = move-exception;
        throw th;
    L4:
        if (this.a != null) goto L9;
        com.tencent.monet.e.b.f("MonetOESRender", "handler is null, has destroyed");     // Catch: Throwable -> L15
        monitor-exit(this);
        return;
    L9:
        if (p(r4) == false) goto L13;
        com.tencent.monet.e.d.a(this.a, new j(this, r4));     // Catch: Throwable -> L15
        monitor-exit(this);
        return;
    L13:
        com.tencent.monet.e.b.c("MonetOESRender", "render failed. width,height=" + r4.width() + "," + r4.height());     // Catch: Throwable -> L15
        com.tencent.monet.e.d.a(this.a, new k(r4));     // Catch: Throwable -> L15
        throw new IllegalArgumentException("invalid width,height=" + r4.width() + "," + r4.height());     // Catch: Throwable -> L15
    }

    public synchronized void m() {
        monitor-enter(this);
        com.tencent.monet.e.a r0 = this.a;     // Catch: Throwable -> L10
        if (r0 != null) goto L7;
        monitor-exit(this);
        return;
    L7:
        com.tencent.monet.e.d.a(r0, new m(this));     // Catch: Throwable -> L10
        this.a.removeCallbacksAndMessages(null);     // Catch: Throwable -> L10
        this.d = null;     // Catch: Throwable -> L10
        this.a = null;     // Catch: Throwable -> L10
        com.tencent.monet.e.b.f("MonetOESRender", "destroy end!");     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    public synchronized MonetSurfaceTexture q() {
        monitor-enter(this);
    L16:
        th = move-exception;
        throw th;
    L4:
        if (this.b == null) goto L8;
        com.tencent.monet.e.b.f("MonetOESRender", "getOESTextureId,id=" + this.b);     // Catch: Throwable -> L16
        MonetSurfaceTexture r0 = this.b;     // Catch: Throwable -> L16
        monitor-exit(this);
        return r0;
    L8:
        com.tencent.monet.e.a r1 = this.a;     // Catch: Throwable -> L16
        if (r1 == null) goto L11;
        com.tencent.monet.e.d.a(r1, new i(this));     // Catch: Throwable -> L16
        com.tencent.monet.e.b.f("MonetOESRender", "getOESTextureId create id=" + this.c);     // Catch: Throwable -> L16
        MonetSurfaceTexture r2 = this.b;     // Catch: Throwable -> L16
        monitor-exit(this);
        return r2;
    L11:
        monitor-exit(this);
        return null;
    }
}
