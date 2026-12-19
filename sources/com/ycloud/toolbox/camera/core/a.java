package com.ycloud.toolbox.camera.core;

import android.content.Context;
import android.graphics.SurfaceTexture;
import com.ycloud.api.config.TakePictureConfig;
import com.ycloud.api.config.TakePictureParam;
import com.ycloud.api.videorecord.CameraDataUtils;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a implements j {
    protected ConcurrentHashMap<Integer, b> a;
    protected CameraDataUtils.CameraFacing b;
    protected WeakReference<j> c;
    protected Context d;

    public a() {
        this.a = new ConcurrentHashMap(0);
        this.b = CameraDataUtils.CameraFacing.FacingFront;
        this.c = new WeakReference(null);
        this.d = null;
    }

    private void c() {
        Iterator<Map.Entry<Integer, b>> r0 = this.a.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().getValue().c();
        goto L4
    }

    public void a(h r2) {
        e().a(r2);
    }

    public void b() {
        e().b();
    }

    public void d(float r7, float r8, int r9, int r10, boolean r11) {
        e().d(r7, r8, r9, r10, r11);
    }

    abstract b e();

    public int f() {
        return e().e();
    }

    public CameraDataUtils.CameraFacing g() {
        return this.b;
    }

    public int h() {
        return e().g();
    }

    public int i() {
        return e().h();
    }

    public void j(Context r1) {
        this.d = r1;
    }

    public void k(boolean r2) {
        e().j(r2);
    }

    public void l(boolean r2) {
        e().k(r2);
    }

    public void m(i r2) {
        e().r(r2);
    }

    public void n(j r2) {
        this.c = new WeakReference(r2);
    }

    public void o(CameraDataUtils.CameraFacing r3) {
        this.b = r3;
        com.ycloud.toolbox.log.c.l("BaseCameraDominate", "setCameraFacing cameraFacing:" + r3);
    }

    @Override // com.ycloud.toolbox.camera.core.j
    public void onCameraOpenFail(CameraDataUtils.CameraFacing r2, String r3) {
        j r0 = this.c.get();
        if (r0 == null) goto L6;
        r0.onCameraOpenFail(r2, r3);
        return;
    }

    @Override // com.ycloud.toolbox.camera.core.j
    public void onCameraOpenSuccess(CameraDataUtils.CameraFacing r2) {
        j r0 = this.c.get();
        if (r0 == null) goto L6;
        r0.onCameraOpenSuccess(r2);
        return;
    }

    @Override // com.ycloud.toolbox.camera.core.j
    public void onCameraPreviewParameter(CameraDataUtils.CameraFacing r2, g r3) {
        j r0 = this.c.get();
        if (r0 == null) goto L6;
        r0.onCameraPreviewParameter(r2, r3);
        return;
    }

    @Override // com.ycloud.toolbox.camera.core.j
    public void onCameraRelease(CameraDataUtils.CameraFacing r2) {
        j r0 = this.c.get();
        if (r0 == null) goto L6;
        r0.onCameraRelease(r2);
        return;
    }

    public void p(int r2) {
        e().s(r2);
    }

    public boolean q(CameraDataUtils.FlashMode r2) {
        return e().t(r2);
    }

    public void r(com.ycloud.api.videorecord.g r2) {
        e().u(r2);
    }

    public abstract void s(TakePictureConfig r1);

    public void t(int r2) {
        e().w(r2);
    }

    public long u(CameraDataUtils.a r3) {
        return e().m(r3);
    }

    public abstract void v(SurfaceTexture r1);

    public void w() {
        c();
    }

    public void x(CameraDataUtils.a r5, TakePictureConfig r6) {
        b r0 = e();
        if (r0.e() > 1) goto L6;
        com.ycloud.toolbox.log.c.e("BaseCameraDominate", "switchCamera failed");
        return;
    L6:
        y();
        if (r0.i() == false) goto L9;
        w();
        s(r6);
        u(r5);
        return;
    L9:
        com.ycloud.toolbox.log.c.e("BaseCameraDominate", "switchCamera fail : camera is not open");
    }

    protected void y() {
        CameraDataUtils.CameraFacing r0 = this.b;
        CameraDataUtils.CameraFacing r1 = CameraDataUtils.CameraFacing.FacingFront;
        if (r0 != r1) goto L6;
        this.b = CameraDataUtils.CameraFacing.FacingBack;
        return;
    L6:
        if (r0 != CameraDataUtils.CameraFacing.FacingBack) goto L10;
        this.b = r1;
        return;
    }

    public abstract void z(TakePictureParam r1);
}
