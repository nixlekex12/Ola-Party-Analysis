package com.ycloud.facedetection;

import android.content.Context;
import com.venus.Venus;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public class h {
    private static final String g = "h";
    private int a;
    private String[] b;
    private AtomicBoolean c;
    private Venus.VN_GestureFrameDataArr d;
    private boolean e;
    private boolean f;

    static {
    }

    public h(Context r7) {
        this.a = -1;
        this.c = new AtomicBoolean(false);
        this.d = null;
        this.e = true;
        this.f = false;
        String[] r2 = com.ycloud.common.d.d().n();
        this.b = r2;
        if (r2 != null) goto L5;
        com.ycloud.toolbox.log.c.l(g, "Use default gesture model path.");
        this.b = new String[3];
        String r8 = r7.getApplicationContext().getFilesDir().getPath();
        this.b[0] = r8 + "/gesture_detection_20200210.vnmodel";
        this.b[1] = r8 + "/gesture_tracking_20200210.vnmodel";
        this.b[3] = r8 + "/gesture_classification_20200221.vnmodel";
    L5:
        this.e = a(this.b);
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
        com.ycloud.toolbox.log.c.d(g, "invalid gesture detection model path: " + r3);
        return false;
    L8:
        return true;
    }

    private void d() {
        if (this.c.get() == false) goto L6;
        return;
    L6:
        if (this.e == true) goto L13;
        String[] r0 = com.ycloud.common.d.d().n();
        if (r0 == null) goto L14;
        boolean r1 = a(r0);
        this.e = r1;
        if (r1 == false) goto L15;
        this.b = r0;
        c(this.f);
        return;
    L15:
        return;
    L14:
        return;
    }

    public void b() {
        if (this.c.get() == true) goto L5;
        return;
    L5:
        String r0 = g;
        com.ycloud.toolbox.log.c.l(r0, "Gesture deInit");
        this.c.set(false);
        com.ycloud.toolbox.log.c.l(r0, "destroy");
    }

    public void c(boolean r4) {
        if (this.c.get() == false) goto L5;
        return;
    L5:
        this.f = r4;
        if (this.e == true) goto L8;
        return;
    L8:
        String r0 = g;
        com.ycloud.toolbox.log.c.l(r0, "Gesture init:" + r4);
        if (r4 == false) goto L12;
        com.ycloud.toolbox.log.c.v(r0, "The GPU gesture detection is currently not supported.");
    L15:
        if (this.a != (-1)) goto L18;
        com.ycloud.toolbox.log.c.e(r0, "gesture detection initialize failed!");
        return;
    L18:
        this.c.set(true);
        com.ycloud.toolbox.log.c.l(r0, "init gesture detection=" + this.a + ",detectWithGPU=" + r4);
        return;
    L12:
        if (this.a == (-1)) goto L15;
        this.d = new Venus.VN_GestureFrameDataArr();
        goto L15
    }

    public Venus.VN_GestureFrameDataArr e(byte[] r1, int r2, int r3, int r4, com.ycloud.toolbox.camera.core.g r5) {
        d();
        if (this.c.get() == false) goto L5;
        this.d.count = 0;
        Accelerometer.b();
        r5.f();
        return this.d;
    L5:
        return this.d;
    }
}
