package com.tencent.monet.a;

import android.opengl.EGLSurface;
import android.util.Size;
import android.view.Surface;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tencent.monet.api.MonetContext;

/* JADX INFO: loaded from: classes4.dex */
public class x {
    private com.tencent.monet.e.a a;
    private MonetContext b;
    private f c;
    private Surface d;
    private EGLSurface e;
    private int f;
    private int g;

    public x(@NonNull MonetContext r3) {
        this.f = 0;
        this.g = 0;
        this.b = r3;
        this.a = new com.tencent.monet.e.a(r3.looper());     // Catch: OutOfMemoryError -> L5
        return;
    L5:
        e = move-exception;
        com.tencent.monet.e.b.c("MonetSurfaceRender", "MonetSurfaceRender, ex=" + e.toString());
    }

    private /* synthetic */ void A() {
        w();
    }

    public static /* synthetic */ void a(x r0) {
        r0.z();
    }

    public static /* synthetic */ void b(x r0) {
        r0.A();
    }

    public static /* synthetic */ void c(x r0, int r1) {
        r0.o(r1);
    }

    public static /* synthetic */ void d(x r0) {
        r0.y();
    }

    public static /* synthetic */ void e(x r0) {
        r0.x();
    }

    public static /* synthetic */ void f(x r0, Surface r1) {
        r0.s(r1);
    }

    private int g(@NonNull b r3) {
        return d.a(r3.d(), r3.e(), 12374);
    }

    private int k(@NonNull b r3) {
        return d.a(r3.d(), r3.e(), 12375);
    }

    private EGLSurface l(@NonNull Surface r4) {
        b r0 = this.b.context();
        if (r4 != null) goto L5;
    L7:
        EGLSurface r5 = d.f(r0.d(), r0.a());
    L9:
        if (d.k(r0.d(), r0.c(), r0.e(), r5) == false) goto L11;
        this.b.context().b(r5);
        return r5;
    L11:
        com.tencent.monet.e.b.c("MonetSurfaceRender", "updateSurface failed!");
        return this.b.context().e();
    L5:
        if (r4.isValid() == false) goto L7;
        r5 = d.g(r0.d(), r0.a(), r4);
        goto L9
    }

    private void n(@IntRange int r6) {
        if (this.c == null) goto L15;
        MonetContext r0 = this.b;
        if (r0 == null) goto L15;
        if (r0.context() == null) goto L15;
        b r1 = this.b.context();
        this.c.b(r6, k(r1), g(r1));     // Catch: IllegalStateException -> L12
        d.i(r1.d(), r1.e());     // Catch: IllegalStateException -> L12
        return;
    L12:
        e = move-exception;
        com.tencent.monet.e.b.c("MonetSurfaceRender", "renderToScreen failed. ex=" + e.toString());
        return;
    L15:
        com.tencent.monet.e.b.c("MonetSurfaceRender", "renderToScreen failed. monetRender is null.");
    }

    private /* synthetic */ void o(int r1) {
        n(r1);
    }

    private void p(@Nullable Surface r4) {
        MonetContext r0 = this.b;
        if (r0 != null) goto L5;
    L17:
        com.tencent.monet.e.b.c("MonetSurfaceRender", "context is invalid!");
        return;
    L5:
        if (r0.context() == null) goto L17;
        if (r4 != this.d) goto L11;
        com.tencent.monet.e.b.f("MonetSurfaceRender", "same with current surface, surface=" + r4);
        return;
    L11:
        this.d = r4;
        if (this.e != null) goto L15;
        com.tencent.monet.e.b.f("MonetSurfaceRender", "updateSurface before render, address:" + r4);
        return;
    L15:
        l(r4);
        com.tencent.monet.e.b.f("MonetSurfaceRender", "updateSurface, address:" + r4);
    }

    private /* synthetic */ void s(Surface r1) {
        p(r1);
    }

    private void t() {
        f r0 = this.c;
        if (r0 == null) goto L5;
        r0.a();
    L5:
        this.c = null;
    }

    private void u() {
        if (this.c == null) goto L11;
        MonetContext r0 = this.b;
        if (r0 == null) goto L11;
        if (r0.context() == null) goto L11;
        b r1 = this.b.context();
        this.f = k(r1);
        this.g = g(r1);
        return;
    L11:
        com.tencent.monet.e.b.c("MonetSurfaceRender", "getSurfaceSize failed. monetRender is null.");
    }

    private void v() {
        if (this.c == null) goto L5;
        return;
    L5:
        this.c = new f();
        this.c.f(new q.b().b("precision mediump float;\nuniform sampler2D vTexture;\nvarying vec2 v_TexCoordinate;\nvoid main () {\n    vec4 color = texture2D(vTexture, v_TexCoordinate);\n    gl_FragColor = color;\n}").g("attribute vec4 vPosition;\nattribute vec4 vTexCoordinate;\nvarying vec2 v_TexCoordinate;\nvoid main () {\n    v_TexCoordinate = vTexCoordinate.xy;\n    gl_Position = vPosition;\n}").e("vTexture").d("vTexCoordinate").f("vPosition").a(35678).c());     // Catch: IllegalStateException -> L8
        return;
    L8:
        e = move-exception;
        com.tencent.monet.e.b.c("MonetSurfaceRender", "initRender failed. ex=" + e.toString());
        this.c = null;
    }

    private void w() {
        if (this.e != null) goto L6;
        this.e = l(this.d);
        return;
    }

    private /* synthetic */ void x() {
        t();
    }

    private /* synthetic */ void y() {
        u();
    }

    private /* synthetic */ void z() {
        v();
    }

    public void h() {
        com.tencent.monet.e.a r0 = this.a;
        if (r0 != null) goto L6;
        com.tencent.monet.e.b.c("MonetSurfaceRender", "handler create failed");
        return;
    L6:
        com.tencent.monet.e.d.a(r0, new v(this));
        this.a.removeCallbacksAndMessages(null);
        this.a = null;
    }

    public void i(@NonNull final int r3) {
        com.tencent.monet.e.a r0 = this.a;
        if (r0 != null) goto L6;
        com.tencent.monet.e.b.c("MonetSurfaceRender", "handler create failed");
        return;
    L6:
        com.tencent.monet.e.d.a(r0, new u(this, r3));
    }

    public void j(@Nullable final Surface r3) {
        com.tencent.monet.e.a r0 = this.a;
        if (r0 != null) goto L6;
        com.tencent.monet.e.b.c("MonetSurfaceRender", "handler create failed");
        return;
    L6:
        com.tencent.monet.e.d.a(r0, new t(this, r3));
    }

    public Size m() {
        com.tencent.monet.e.a r0 = this.a;
        if (r0 != null) goto L6;
        com.tencent.monet.e.b.c("MonetSurfaceRender", "getSurfaceSize failed");
        return null;
    L6:
        com.tencent.monet.e.d.a(r0, new w(this));
        return new Size(this.f, this.g);
    }

    public boolean q() {
        com.tencent.monet.e.a r0 = this.a;
        if (r0 != null) goto L6;
        com.tencent.monet.e.b.c("MonetSurfaceRender", "handler create failed");
        return false;
    L6:
        com.tencent.monet.e.d.a(r0, new s(this));
        if (this.c == null) goto L10;
        return true;
    L10:
        return false;
    }

    public void r() {
        com.tencent.monet.e.a r0 = this.a;
        if (r0 != null) goto L6;
        com.tencent.monet.e.b.c("MonetSurfaceRender", "handler create failed");
        return;
    L6:
        com.tencent.monet.e.d.a(r0, new r(this));
    }
}
