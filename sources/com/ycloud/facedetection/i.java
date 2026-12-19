package com.ycloud.facedetection;

import android.content.Context;
import com.venus.Venus;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public class i {
    private String[] a;
    private int b;
    private boolean c;
    private AtomicBoolean d;
    private boolean e;
    private Venus.VN_ImageData f;

    public i(Context r6) {
        this.b = -1;
        this.d = new AtomicBoolean(false);
        this.e = false;
        this.f = null;
        String[] r0 = com.ycloud.common.d.d().o();
        this.a = r0;
        if (r0 != null) goto L6;
        com.ycloud.toolbox.log.c.v("VenusHairSegmentWrapper", "Paths of venus hair segment model is null.");
        this.a = new String[]{r6.getApplicationContext().getFilesDir().getPath() + "/run39hair_seg_2019_08_02_17_29_22_BaseHW_384_256.vnmodel"};
        com.ycloud.toolbox.log.c.v("VenusHairSegmentWrapper", "Use default Path: " + this.a[0]);
    L6:
        if (com.ycloud.toolbox.file.a.d(this.a[0]) == true) goto L8;
        com.ycloud.toolbox.log.c.e("VenusHairSegmentWrapper", "Hair segment model can not read:" + this.a[0]);
        return;
    L8:
        this.e = true;
    }

    public void a() {
        if (this.d.get() == true) goto L6;
        return;
    L6:
        if (this.c == false) goto L8;
        com.ycloud.toolbox.log.c.v("VenusHairSegmentWrapper", "The GPU hair segment is currently not supported.");
    L8:
        this.b = -1;
        com.ycloud.toolbox.log.c.l("VenusHairSegmentWrapper", "deInit hair segmentId=" + this.b + ",detectWithGPU=" + this.c);
    }

    public void b(boolean r4) {
        if (this.d.get() == false) goto L5;
        return;
    L5:
        if (this.e == true) goto L8;
        return;
    L8:
        if (r4 == false) goto L11;
        com.ycloud.toolbox.log.c.v("VenusHairSegmentWrapper", "The GPU hair segment is currently not supported.");
    L11:
        if (this.b != (-1)) goto L14;
        com.ycloud.toolbox.log.c.e("VenusHairSegmentWrapper", "Hair segment initialize failed!");
        return;
    L14:
        this.c = r4;
        this.d.set(true);
        com.ycloud.toolbox.log.c.l("VenusHairSegmentWrapper", "init hair segmentId=" + this.b + ",detectWithGPU=" + r4);
    }

    public Venus.VN_ImageData c(byte[] r1, int r2, int r3, int r4, com.ycloud.toolbox.camera.core.g r5) {
        if (this.d.get() == true) goto L7;
        return this.f;
    L7:
        return this.f;
    }
}
