package com.ycloud.facedetection;

import android.content.Context;
import com.venus.Venus;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public class g {
    private String[] a;
    private int b;
    private boolean c;
    private AtomicBoolean d;
    private boolean e;
    private int f;
    private Venus.VN_FaceFrameDataArr g;

    public g(Context r10) {
        this.b = -1;
        this.d = new AtomicBoolean(false);
        this.e = true;
        this.f = -1;
        this.g = null;
        String[] r0 = com.ycloud.common.d.d().m();
        this.a = r0;
        if (r0 != null) goto L7;
        com.ycloud.toolbox.log.c.v("VenusFaceDetectionWrapper", "Paths of venus face detection model is null.");
        this.a = new String[7];
        String r11 = r10.getApplicationContext().getFilesDir().getPath();
        int r4 = 0;
    L5:
        if (r4 >= 7) goto L7;
        this.a[r4] = r11 + String.format("/model%d.vnmodel", new Object[]{Integer.valueOf(r4)});
        com.ycloud.toolbox.log.c.v("VenusFaceDetectionWrapper", "Use default Path: " + this.a[r4]);
        r4 = r4 + 1;
    L7:
        this.e = a(this.a);
    }

    private boolean a(String[] r6) {
        int r0 = r6.length;
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L8;
        String r3 = r6[r2];
        if (com.ycloud.toolbox.file.a.d(r3) == false) goto L6;
        r2 = r2 + 1;
        goto L3
    L6:
        com.ycloud.toolbox.log.c.d("VenusFaceDetectionWrapper", "invalid face detection model path: " + r3);
        return false;
    L8:
        return true;
    }

    private void c() {
        if (this.d.get() == false) goto L6;
        return;
    L6:
        if (this.e == true) goto L13;
        String[] r0 = com.ycloud.common.d.d().m();
        if (r0 == null) goto L14;
        boolean r1 = a(r0);
        this.e = r1;
        if (r1 == false) goto L15;
        this.a = r0;
        b(this.c, this.f);
        return;
    L15:
        return;
    L14:
        return;
    }

    public void b(boolean r4, int r5) {
        if (this.d.get() == false) goto L5;
        return;
    L5:
        this.c = r4;
        this.f = r5;
        if (this.e == true) goto L9;
        return;
    L9:
        if (r4 == false) goto L11;
        com.ycloud.toolbox.log.c.v("VenusFaceDetectionWrapper", "The GPU face detection is currently not supported.");
    L15:
        if (this.b != (-1)) goto L18;
        com.ycloud.toolbox.log.c.e("VenusFaceDetectionWrapper", "face detection initialize failed!");
        return;
    L18:
        this.d.set(true);
        com.ycloud.toolbox.log.c.l("VenusFaceDetectionWrapper", "init face detection with mode: " + r5);
        com.ycloud.toolbox.log.c.l("VenusFaceDetectionWrapper", "init face detection=" + this.b + ",detectWithGPU=" + r4);
        return;
    L11:
        int r2 = Venus.createFaceCpu(this.a, r5);
        this.b = r2;
        if (r2 == (-1)) goto L15;
        this.g = new Venus.VN_FaceFrameDataArr();
        goto L15
    }

    public Venus.VN_FaceFrameDataArr d(byte[] r14, int r15, int r16, int r17, com.ycloud.toolbox.camera.core.g r18, int r19) {
        c();
        if (this.d.get() == false) goto L5;
        int r2 = 0;
        if (this.f != 0) goto L26;
        int r1 = Accelerometer.b();
        boolean r4 = r18.f();
        if (r4 == true) goto L12;
        if (r1 != 0) goto L12;
        r2 = 2;
    L16:
        int r5 = r18.m;
        if (r5 != 270) goto L21;
        if ((r2 & 1) != 1) goto L21;
    L24:
        r2 = r2 ^ 2;
    L25:
        Venus.applyFaceCpu2(this.b, r17, r2, r16, r15, r14, this.g);
        Venus.processFaceResult(this.g, r4, r1);
    L28:
        return this.g;
    L21:
        if (r5 != 90) goto L25;
        if ((r2 & 1) != 0) goto L25;
    L12:
        if (r4 == true) goto L15;
        if (r1 == 2) goto L16;
    L15:
        r2 = r1;
        goto L16
    L26:
        Venus.applyFaceCpu(this.b, r17, r19, r15, r16, r14, this.g);
        Venus.processFaceResult(this.g, false, 1);
        goto L28
    L5:
        return this.g;
    }
}
