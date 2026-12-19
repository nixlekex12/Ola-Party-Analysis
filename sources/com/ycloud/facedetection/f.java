package com.ycloud.facedetection;

import android.content.Context;
import com.venus.Venus;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public class f {
    private static AtomicBoolean o;
    private static AtomicBoolean p;
    private Context a;
    private j b;
    private Venus.VN_ImageData c;
    private AtomicBoolean d;
    private int e;
    private i f;
    private Venus.VN_ImageData g;
    private int h;
    private g i;
    private Venus.VN_FaceFrameDataArr j;
    private AtomicBoolean k;
    private int l;
    private h m;
    private Venus.VN_GestureFrameDataArr n;

    static {
        o = new AtomicBoolean(false);
        p = new AtomicBoolean(false);
    }

    public f(Context r4) {
        this.d = new AtomicBoolean(false);
        this.e = 0;
        this.f = null;
        this.g = null;
        this.h = 0;
        this.i = null;
        this.j = null;
        this.k = new AtomicBoolean(false);
        this.l = 0;
        this.m = null;
        this.n = null;
        this.a = r4.getApplicationContext();
    }

    private void e(int r3) {
        if (this.k.get() == true) goto L6;
        g r0 = new g(this.a);
        this.i = r0;
        r0.b(false, r3);
        this.k.set(true);
        return;
    }

    private void f() {
        if (p.get() == true) goto L6;
        h r0 = new h(this.a);
        this.m = r0;
        r0.c(false);
        p.set(true);
        return;
    }

    private void g() {
        if (o.get() == true) goto L6;
        i r0 = new i(this.a);
        this.f = r0;
        r0.b(false);
        o.set(true);
        return;
    }

    private void h() {
        if (this.d.get() == true) goto L6;
        j r0 = new j(this.a);
        this.b = r0;
        r0.c(false);
        this.d.set(true);
        return;
    }

    public void a() {
        this.j = null;
    }

    public void b() {
        if (p.get() == false) goto L9;
        h r0 = this.m;
        if (r0 == null) goto L7;
        r0.b();
        this.m = null;
    L7:
        this.n = null;
        p.set(false);
        return;
    }

    public void c() {
        if (o.get() == false) goto L9;
        i r0 = this.f;
        if (r0 == null) goto L7;
        r0.a();
        this.f = null;
    L7:
        this.g = null;
        o.set(false);
        return;
    }

    public void d() {
        if (this.d.get() == false) goto L9;
        j r0 = this.b;
        if (r0 == null) goto L7;
        r0.b();
        this.b = null;
    L7:
        this.c = null;
        this.d.set(false);
        return;
    }

    public Venus.VN_FaceFrameDataArr i() {
        return this.j;
    }

    public Venus.VN_ImageData j() {
        return this.g;
    }

    public Venus.VN_ImageData k() {
        return this.c;
    }

    public Venus.VN_GestureFrameDataArr l() {
        return this.n;
    }

    public void m(byte[] r8, int r9, int r10, com.ycloud.toolbox.camera.core.g r11, int r12, int r13, int r14) {
        e(r12);
        if (this.k.get() == false) goto L6;
        this.j = this.i.d(r8, r9, r10, r13, r11, r14);
        return;
    }

    public void n(byte[] r8, int r9, int r10, int r11, com.ycloud.toolbox.camera.core.g r12) {
        f();
        if (p.get() == false) goto L6;
        this.n = this.m.e(r8, r9, r10, r11, r12);
        return;
    }

    public void o(byte[] r8, int r9, int r10, int r11, com.ycloud.toolbox.camera.core.g r12) {
        g();
        if (o.get() == false) goto L6;
        this.g = this.f.c(r8, r9, r10, r11, r12);
        return;
    }

    public void p(byte[] r8, int r9, int r10, int r11, com.ycloud.toolbox.camera.core.g r12) {
        h();
        if (this.d.get() == false) goto L6;
        this.c = this.b.f(r8, r9, r10, r11, r12);
        return;
    }
}
