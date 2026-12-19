package com.ycloud.toolbox.camera.core;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.media.ExifInterface;
import com.ycloud.api.config.AspectRatioType;
import com.ycloud.api.config.TakePictureConfig;
import com.ycloud.api.config.TakePictureParam;
import com.ycloud.api.videorecord.CameraDataUtils;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes5.dex */
public abstract class b {
    protected static AtomicLong s;
    protected Context a;
    protected g b;
    protected Object c;
    protected int d;
    protected int e;
    protected int f;
    protected CameraDataUtils.CameraResolutionMode g;
    protected String h;
    protected WeakReference<j> i;
    protected WeakReference<i> j;
    protected WeakReference<h> k;
    protected int l;
    protected CameraDataUtils.FlashMode m;
    protected TakePictureParam n;
    protected TakePictureConfig o;
    protected ExecutorService p;
    protected boolean q;
    com.ycloud.api.videorecord.g r;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[AspectRatioType.values().length];
            a = r0;
            r0[AspectRatioType.ASPECT_RATIO_4_3.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L10:
            a[AspectRatioType.ASPECT_RATIO_16_9.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L12:
            a[AspectRatioType.ASPECT_RATIO_1_1.ordinal()] = 3;     // Catch: NoSuchFieldError -> L9
            return;
        }
    }

    static {
        s = new AtomicLong(0);
    }

    public b(Context r4, CameraDataUtils.CameraFacing r5, j r6) {
        this.c = new Object();
        this.d = 0;
        this.e = 0;
        this.f = 0;
        this.g = CameraDataUtils.CameraResolutionMode.CAMERA_RESOLUTION_PRECISE_MODE;
        this.i = new WeakReference(null);
        this.j = new WeakReference(null);
        this.k = new WeakReference(null);
        this.l = 150;
        this.m = CameraDataUtils.FlashMode.FlashOff;
        this.p = null;
        this.q = false;
        this.r = null;
        this.a = r4;
        this.b = new g(r5);
        this.i = new WeakReference(r6);
        this.q = com.ycloud.api.common.g.c();
    }

    private Rect f(int r12, int r13, AspectRatioType r14) {
        Rect r0 = new Rect(0, 0, r12, r13);
        float r1 = r12;
        float r2 = r13;
        float r3 = r1 / r2;
        if (r12 <= r13) goto L18;
        int r15 = a.a[r14.ordinal()];
        if (r15 == 1) goto L16;
        if (r15 == 2) goto L13;
        if (r15 == 3) goto L10;
    L36:
        return r0;
    L10:
        if (Float.compare(r3, 1.0f) == 0) goto L36;
    L30:
        int r16 = (r12 - r13) / 2;
        r0.left += r16;
        r0.right -= r16;
        goto L36
    L13:
        if (Float.compare(r3, 1.7777778f) == 0) goto L36;
        float r4 = r1 / 1.7777778f;
    L34:
        r12 = (int) r4;
    L35:
        int r17 = (r13 - r12) / 2;
        r0.top += r17;
        r0.bottom -= r17;
        goto L36
    L16:
        if (Float.compare(r3, 1.3333334f) == 0) goto L36;
        float r5 = r2 * 1.3333334f;
    L29:
        r13 = (int) r5;
        goto L30
    L18:
        int r18 = a.a[r14.ordinal()];
        if (r18 == 1) goto L32;
        if (r18 == 2) goto L27;
        if (r18 != 3) goto L36;
        if (Float.compare(r3, 1.0f) == 0) goto L36;
    L27:
        if (Float.compare(r3, 0.5625f) == 0) goto L36;
        r5 = r2 * 0.5625f;
        goto L29
    L32:
        if (Float.compare(r3, 0.75f) == 0) goto L36;
        r4 = r1 / 0.75f;
        goto L34
    }

    private Bitmap n(String r16, Bitmap r17, AspectRatioType r18, boolean r19) {
    L58:
        e = e;
        Bitmap r14 = r17;
    L60:
        com.ycloud.toolbox.log.c.e("BaseCameraObject", "Exception: " + e.getMessage());
    L61:
        return r14;
    L4:
        if (this.b.f() == false) goto L7;
        if (r19 == true) goto L7;
        boolean r11 = true;
    L8:
        Bitmap r1 = null;
        ExifInterface r12 = new ExifInterface(r16);     // Catch: IOException -> L58
        String r2 = r12.getAttribute("Orientation");     // Catch: IOException -> L58
        if (this.n.c != null) goto L11;
    L14:
        Bitmap r13 = r1;
        com.ycloud.toolbox.log.c.l("BaseCameraObject", " EXIF value TAG_ORIENTATION : " + r2 + " bFlipX " + r19);     // Catch: IOException -> L58
        int r0 = Integer.parseInt(r2);     // Catch: IOException -> L58
        if (r0 == 0) goto L42;
        if (r0 == 1) goto L42;
        if (r0 == 3) goto L36;
        if (r0 == 6) goto L30;
        if (r0 == 8) goto L24;
        r14 = r17;
    L47:
        if (r12.hasThumbnail() == false) goto L61;
        if (r13 == null) goto L61;
        FileOutputStream r3 = new FileOutputStream(this.n.c);     // Catch: IOException -> L56
        TakePictureParam r4 = this.n;     // Catch: IOException -> L56
        if (r4.e != TakePictureParam.PictureCodingType.PICTURE_CODING_TYPE_PNG) goto L53;
        Bitmap.CompressFormat r5 = Bitmap.CompressFormat.PNG;     // Catch: IOException -> L56
        int r6 = r4.d;     // Catch: IOException -> L56
    L52:
        r13.compress(r5, r6, r3);     // Catch: IOException -> L56
        r3.flush();     // Catch: IOException -> L56
        r3.close();     // Catch: IOException -> L56
        l(0, this.n.c, true);     // Catch: IOException -> L56
        goto L61
    L53:
        r5 = Bitmap.CompressFormat.JPEG;     // Catch: IOException -> L56
        r6 = r4.d;     // Catch: IOException -> L56
        goto L52
    L24:
        r14 = q(r17, 270, false, r11, r18);     // Catch: IOException -> L58
        if (r13 == null) goto L47;
        r13 = q(r13, 270, false, r11, r18);     // Catch: IOException -> L56
        goto L47
    L30:
        r14 = q(r17, 90, false, r11, r18);     // Catch: IOException -> L58
        if (r13 == null) goto L47;
        r13 = q(r13, 90, false, r11, r18);     // Catch: IOException -> L56
        goto L47
    L36:
        r14 = q(r17, 180, r11, false, r18);     // Catch: IOException -> L58
        if (r13 == null) goto L47;
        r13 = q(r13, 180, r11, false, r18);     // Catch: IOException -> L56
    L42:
        r14 = q(r17, 0, r11, false, r18);     // Catch: IOException -> L58
        if (r13 == null) goto L47;
        r13 = q(r13, 0, r11, false, r18);     // Catch: IOException -> L56
    L56:
        e = e;
        goto L60
    L11:
        if (r12.hasThumbnail() == false) goto L13;
        byte[] r7 = r12.getThumbnail();     // Catch: IOException -> L58
        r1 = BitmapFactory.decodeByteArray(r7, 0, r7.length);     // Catch: IOException -> L58
        goto L14
    L13:
        l(-1, this.n.c, true);     // Catch: IOException -> L58
    L7:
        r11 = false;
        goto L8
    }

    private void o(Bitmap r12) {
        if (this.a == null) goto L22;
        if (r12 == null) goto L24;
        int r0 = r12.getWidth();
        int r9 = r12.getHeight();
        ByteBuffer r10 = ByteBuffer.allocate((r0 * r9) * 4);
        r10.clear();
        r12.copyPixelsToBuffer(r10);
        int r13 = 3;
        com.ycloud.facedetection.model.a r1 = null;
    L7:
        if (r13 <= 0) goto L12;
        com.ycloud.facedetection.a.r(this.a).y(r10.array(), r0, r9, true, 0, false);
        r1 = com.ycloud.facedetection.a.r(this.a.getApplicationContext()).k();
        r13 = r13 - 1;
        if (r1 == null) goto L7;
        if (r1.d == 0) goto L7;
    L12:
        com.ycloud.api.videorecord.g r14 = this.r;
        if (r14 == null) goto L23;
        r14.onTakenFacePoint(r1);
        return;
    L23:
        return;
    L24:
        return;
    }

    private Bitmap q(Bitmap r10, int r11, boolean r12, boolean r13, AspectRatioType r14) {
        int r0 = r10.getWidth();
        int r1 = r10.getHeight();
        Matrix r7 = new Matrix();
        if (r11 != 90) goto L5;
    L8:
        r7.setRotate(r11);
    L10:
        if (r13 == false) goto L12;
        r7.preScale(1.0f, -1.0f);
    L12:
        if (r12 == false) goto L14;
        r7.preScale(-1.0f, 1.0f);
    L14:
        Rect r15 = f(r0, r1, r14);
        int r3 = r15.left;
        int r4 = r15.top;
        return Bitmap.createBitmap(r10, r3, r4, r15.right - r3, r15.bottom - r4, r7, true);
    L5:
        if (r11 == 180) goto L8;
        if (r11 != 270) goto L10;
        goto L8
    }

    public void a(h r2) {
        this.k = new WeakReference(r2);
    }

    public abstract void b();

    public abstract void c();

    public abstract void d(float r1, float r2, int r3, int r4, boolean r5);

    public abstract int e();

    public abstract int g();

    public abstract int h();

    public abstract boolean i();

    public abstract void j(boolean r1);

    public abstract void k(boolean r1);

    protected void l(int r1, String r2, boolean r3) {
        if (r3 == true) goto L6;
        com.ycloud.api.videorecord.g r4 = this.r;
        if (r4 == null) goto L10;
        r4.onTakenPicture(r1, r2);
        return;
    L10:
        return;
    L6:
        com.ycloud.api.videorecord.g r5 = this.r;
        if (r5 == null) goto L12;
        r5.onTakenThumbnailPicture(r1, r2);
        return;
    }

    public abstract long m(CameraDataUtils.a r1);

    protected void p(String r10) {
        long r3 = System.currentTimeMillis();     // Catch: IOException -> L16
        Bitmap r5 = BitmapFactory.decodeFile(r10);     // Catch: IOException -> L16
        if (r5 != null) goto L7;
        l(-1, r10, false);     // Catch: IOException -> L16
        return;
    L7:
        TakePictureParam r6 = this.n;     // Catch: IOException -> L16
        Bitmap r7 = n(r10, r5, r6.g, r6.h);     // Catch: IOException -> L16
        if (this.n.f == false) goto L10;
        o(r7);     // Catch: IOException -> L16
    L10:
        FileOutputStream r8 = new FileOutputStream(r10);     // Catch: IOException -> L16
        boolean r9 = r7.compress(Bitmap.CompressFormat.JPEG, this.n.a, r8);     // Catch: IOException -> L16
        r8.flush();     // Catch: IOException -> L16
        r8.close();     // Catch: IOException -> L16
        if (r9 == false) goto L13;
        int r11 = 0;
    L14:
        l(r11, r10, false);     // Catch: IOException -> L16
        r7.recycle();     // Catch: IOException -> L16
        com.ycloud.toolbox.log.c.l("BaseCameraObject", "onPictureTaken cost : " + (System.currentTimeMillis() - r3));     // Catch: IOException -> L16
        return;
    L13:
        r11 = -1;
    L16:
        e = move-exception;
        com.ycloud.toolbox.log.c.e("BaseCameraObject", "Exception:" + e.getMessage());
        l(-1, r10, false);
    }

    public void r(i r2) {
        this.j = new WeakReference(r2);
    }

    public abstract void s(int r1);

    public abstract boolean t(CameraDataUtils.FlashMode r1);

    public void u(com.ycloud.api.videorecord.g r1) {
        this.r = r1;
    }

    public void v(TakePictureConfig r2) {
        Object r0 = this.c;
        monitor-enter(r0);
        this.o = r2;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public abstract void w(int r1);

    public abstract void x(SurfaceTexture r1);

    public abstract void y(TakePictureParam r1);
}
