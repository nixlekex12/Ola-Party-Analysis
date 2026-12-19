package com.ycloud.imageprocess;

import android.content.Context;
import android.media.ExifInterface;
import android.view.SurfaceHolder;
import com.ycloud.api.common.BaseImageView;
import com.ycloud.facedetection.b;
import com.ycloud.gpuimagefilter.filter.m;
import com.ycloud.svplayer.surface.ImgProGLManager;
import com.ycloud.toolbox.log.c;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public class a implements SurfaceHolder.Callback {
    private Context a;
    private String b;
    private int c;
    private ImgProGLManager d;
    private m f;
    private BaseImageView g;
    private boolean h;
    private SurfaceHolder i;
    private boolean j;

    public a(Context r2) {
        this.a = r2.getApplicationContext();
        this.f = new m();
        ImgProGLManager r3 = new ImgProGLManager();
        this.d = r3;
        r3.setContext(this.a);
        this.d.setFilterSessionId(this.f.b());
        c.l("ImageViewInternal", "Construct ImageViewInternal for Process mode .");
    }

    public a(BaseImageView r1, Context r2) {
        this.a = r2;
        this.g = r1;
        this.h = true;
        this.f = new m();
        ImgProGLManager r3 = new ImgProGLManager();
        this.d = r3;
        r3.setContext(this.a);
        this.d.setFilterSessionId(this.f.b());
        this.d.setViewMode(this.h);
        this.g.getHolder().addCallback(this);
        c.l("ImageViewInternal", "Construct ImageViewInternal for view mode .");
    }

    private int b(String r3) {
        ExifInterface r0 = new ExifInterface(r3);     // Catch: IOException -> L4
    L6:
        if (r0 == null) goto L19;
        int r4 = r0.getAttributeInt("Orientation", -1);
        if (r4 == (-1)) goto L19;
        if (r4 != 3) goto L12;
        return 180;
    L12:
        if (r4 != 6) goto L14;
        return 90;
    L14:
        if (r4 != 8) goto L19;
        return 270;
    L19:
        return 0;
    L4:
        e = move-exception;
        c.e("ImageViewInternal", "can't read image exif information." + e);
        r0 = null;
        goto L6
    }

    public m a() {
        return this.f;
    }

    public void c() {
        ImgProGLManager r0 = this.d;
        if (r0 == null) goto L6;
        r0.unInit();
        this.d = null;
    L6:
        if (this.f == null) goto L9;
        this.f = null;
        return;
    }

    public void d(b r2) {
        ImgProGLManager r0 = this.d;
        if (r0 == null) goto L6;
        r0.setFaceDetectionListener(r2);
        return;
    }

    public boolean e(String r4) {
        c.l("ImageViewInternal", "setImagePath " + r4);
        if (new File(r4).exists() == true) goto L6;
        c.e("ImageViewInternal", "File : " + r4 + " not exist !");
        return false;
    L6:
        this.b = r4;
        this.d.setImageRotationAngle(b(r4));
        return true;
    }

    public void f(com.ycloud.api.process.c r2) {
        ImgProGLManager r0 = this.d;
        if (r0 == null) goto L6;
        r0.setImageProcessListener(r2);
        return;
    }

    public void g() {
        ImgProGLManager r0 = this.d;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.h == true) goto L11;
        String r1 = this.b;
        if (r1 == null) goto L12;
        r0.processImage(r1, this.c, this.j);
        return;
    L12:
        return;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder r2, int r3, int r4, int r5) {
        c.l("ImageViewInternal", "surfaceChanged .width " + r4 + " height " + r5);
        this.i = r2;
        this.d.setOutputSurface(r2.getSurface());
        this.d.init(r4, r5, this.a);
        if (this.d == null) goto L10;
        String r6 = this.b;
        if (r6 != null) goto L7;
        return;
    L7:
        if (r6.isEmpty() == true) goto L12;
        this.d.processImage(this.b, this.c, this.j);
        return;
    L12:
        return;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder r2) {
        c.l("ImageViewInternal", "surfaceCreated .");
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder r2) {
        c.l("ImageViewInternal", "surfaceDestroyed .");
    }
}
