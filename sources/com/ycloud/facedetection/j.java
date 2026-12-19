package com.ycloud.facedetection;

import android.content.Context;
import com.orangefilter.OrangeFilter;
import com.venus.Venus;
import com.ycloud.ymrmodel.YYMediaSample;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public class j {
    private String[] a;
    private int b;
    private boolean c;
    private AtomicBoolean d;
    private boolean e;
    private Venus.VN_ImageData f;

    public j(Context r5) {
        this.b = -1;
        this.d = new AtomicBoolean(false);
        this.f = null;
        this.a = com.ycloud.common.d.d().p();
        if (com.ycloud.common.d.d().p() != null) goto L5;
        this.a = new String[2];
        String r6 = r5.getApplicationContext().getFilesDir().getPath();
        this.a[0] = r6 + "/cache_seg.dat0";
        this.a[1] = r6 + "/cache_seg.dat1";
    L5:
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
        com.ycloud.toolbox.log.c.d("VenusSegmentWrapper", "invalid segment model path: " + r3);
        return false;
    L8:
        return true;
    }

    private void e() {
        if (this.e == true) goto L10;
        String[] r0 = com.ycloud.common.d.d().p();
        if (r0 == null) goto L11;
        boolean r1 = a(r0);
        this.e = r1;
        if (r1 == false) goto L12;
        this.a = r0;
        c(this.c);
        return;
    L12:
        return;
    L11:
        return;
    }

    public void b() {
        if (this.d.get() == true) goto L5;
        return;
    L5:
        this.b = -1;
        this.d.set(false);
        com.ycloud.toolbox.log.c.l("VenusSegmentWrapper", "deInit segmentId=" + this.b + ",detectWithGPU=" + this.c);
    }

    public void c(boolean r2) {
        if (this.d.get() == false) goto L5;
        return;
    L5:
        this.c = false;
        if (this.e == true) goto L8;
        return;
    L8:
        this.f = new Venus.VN_ImageData();
        this.d.set(true);
        com.ycloud.toolbox.log.c.l("VenusSegmentWrapper", "init segmentId=" + this.b + ",detectWithGPU=" + this.c);
    }

    public void d(YYMediaSample r8, byte[] r9, int r10, int r11) {
        if (this.d.get() == true) goto L5;
        return;
    L5:
        com.ycloud.toolbox.gles.utils.d.a("updateSegmentDataWithCacheCpu begin");
        com.ycloud.toolbox.gles.utils.h r0 = new com.ycloud.toolbox.gles.utils.h(ByteBuffer.wrap(r9), r10, r11, 6409, 5121);
        com.ycloud.toolbox.gles.utils.d.a("updateSegmentDataWithCacheCpu end");
        OrangeFilter.OF_Texture r12 = r8.mSegmentFrameData.bodyTexture;
        r12.textureID = r0.f();
        OrangeFilter.OF_Texture r13 = r8.mSegmentFrameData.bodyTexture;
        r13.target = 3553;
        Venus.VN_ImageData r14 = this.f;
        r13.width = r14.width;
        r13.height = r14.height;
    }

    public Venus.VN_ImageData f(byte[] r1, int r2, int r3, int r4, com.ycloud.toolbox.camera.core.g r5) {
        e();
        if (this.d.get() == false) goto L5;
        Accelerometer.b();
        r5.f();
        return this.f;
    L5:
        return this.f;
    }

    public void g(YYMediaSample r1, byte[] r2, Venus.VN_ImageData r3, int r4, int r5) {
        e();
        this.d.get();
    }
}
