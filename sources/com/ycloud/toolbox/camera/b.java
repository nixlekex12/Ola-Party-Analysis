package com.ycloud.toolbox.camera;

import android.app.Activity;
import android.content.Context;
import android.graphics.SurfaceTexture;
import com.ycloud.api.config.TakePictureConfig;
import com.ycloud.api.config.TakePictureParam;
import com.ycloud.api.videorecord.CameraDataUtils;
import com.ycloud.api.videorecord.g;
import com.ycloud.toolbox.camera.core.h;
import com.ycloud.toolbox.camera.core.i;
import com.ycloud.toolbox.camera.core.j;
import com.ycloud.toolbox.log.c;

/* JADX INFO: loaded from: classes5.dex */
public class b {
    private static volatile b b;
    private com.ycloud.toolbox.camera.core.a a;

    private b() {
        this.a = a.a();
    }

    public static int f(Activity r2) {
        int r3 = r2.getWindowManager().getDefaultDisplay().getRotation();
        int r0 = 0;
        if (r3 != 0) goto L5;
    L14:
        c.l("CameraManagerX", "getDisplayRotation from activity:" + r0);
        return r0;
    L5:
        if (r3 != 1) goto L7;
        r0 = 90;
        goto L14
    L7:
        if (r3 != 2) goto L9;
        r0 = 180;
        goto L14
    L9:
        if (r3 != 3) goto L14;
        r0 = 270;
        goto L14
    }

    public static b g() {
        if (b != null) goto L15;
        monitor-enter(b.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (b != null) goto L9;
        b = new b();     // Catch: Throwable -> L11
    L9:
        monitor-exit(b.class);     // Catch: Throwable -> L11
    L15:
        return b;
    }

    public static void n(Context r4) {
        com.ycloud.toolbox.statistics.b.b().d(4, System.currentTimeMillis());
        a.c(r4);
        com.ycloud.toolbox.statistics.b.b().c(4, System.currentTimeMillis());
    }

    public static void o() {
        if (b != null) goto L5;
        return;
    L5:
        monitor-enter(b.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (b == null) goto L9;
        b = null;     // Catch: Throwable -> L11
    L9:
        monitor-exit(b.class);     // Catch: Throwable -> L11
    }

    public void A(CameraDataUtils.a r2, TakePictureConfig r3) {
        this.a.x(r2, r3);
    }

    public void B(TakePictureParam r2) {
        this.a.z(r2);
    }

    public void a(h r2) {
        this.a.a(r2);
    }

    public void b() {
        this.a.b();
    }

    public void c(float r7, float r8, int r9, int r10, boolean r11) {
        this.a.d(r7, r8, r9, r10, r11);
    }

    public int d() {
        return this.a.f();
    }

    public CameraDataUtils.CameraFacing e() {
        return this.a.g();
    }

    public String h() {
        if (b != null) goto L7;
        return null;
    L7:
        return b.toString();
    }

    public int i() {
        return this.a.h();
    }

    public int j() {
        return this.a.i();
    }

    public void k(Context r2) {
        if (r2 == null) goto L6;
        this.a.j(r2.getApplicationContext());
        return;
    L6:
        throw new RuntimeException("init camera with null context");
    }

    public void l(boolean r2) {
        this.a.k(r2);
    }

    public void m(boolean r2) {
        this.a.l(r2);
    }

    public void p(i r2) {
        this.a.m(r2);
    }

    public void q(j r2) {
        this.a.n(r2);
    }

    public void r(CameraDataUtils.CameraFacing r2) {
        this.a.o(r2);
    }

    public void s(int r2) {
        this.a.p(r2);
    }

    public boolean t(CameraDataUtils.FlashMode r2) {
        return this.a.q(r2);
    }

    public void u(g r2) {
        this.a.r(r2);
    }

    public void v(TakePictureConfig r2) {
        this.a.s(r2);
    }

    public void w(int r2) {
        this.a.t(r2);
    }

    public long x(CameraDataUtils.a r5) {
        com.ycloud.toolbox.statistics.b.b().d(0, System.currentTimeMillis());
        return this.a.u(r5);
    }

    public void y(SurfaceTexture r5) {
        com.ycloud.toolbox.statistics.b.b().d(1, System.currentTimeMillis());
        this.a.v(r5);
        com.ycloud.toolbox.statistics.b.b().c(1, System.currentTimeMillis());
    }

    public void z() {
        this.a.w();
    }
}
