package com.bytedance.adsdk.ugeno.core.icD;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import com.bytedance.adsdk.ugeno.core.Ju;
import com.bytedance.adsdk.ugeno.core.qh;
import com.bytedance.adsdk.ugeno.icD.so;

/* JADX INFO: loaded from: classes.dex */
public class Jd {
    private qh Jd;
    private boolean Mxy;
    private qh NB;
    private float icD;
    private float pvs;
    private String sUS;
    private boolean so;
    private int vG;
    private Context yiw;

    public Jd(Context r1, qh r2, qh r3, boolean r4) {
        this.yiw = r1;
        this.Jd = r2;
        this.NB = r3;
        this.Mxy = r4;
        pvs();
    }

    public Jd(Context r1, qh r2, boolean r3) {
        this.yiw = r1;
        this.Jd = r2;
        this.Mxy = r3;
        pvs();
    }

    private void pvs() {
        qh r0 = this.Jd;
        if (r0 != null) goto L5;
        return;
    L5:
        this.vG = r0.vG().optInt("slideThreshold");
        this.sUS = this.Jd.vG().optString("slideDirection", "up");
    }

    public boolean pvs(Ju r6, com.bytedance.adsdk.ugeno.component.icD r7, MotionEvent r8) {
        if (this.so == false) goto L5;
        return true;
    L5:
        int r0 = r8.getAction();
        if (r0 == 0) goto L44;
        if (r0 != 1) goto L9;
    L11:
        float r1 = r8.getX();
        float r9 = r8.getY();
        if (this.Mxy == false) goto L21;
        if (Math.abs(r1 - this.pvs) > 10.0f) goto L21;
        if (Math.abs(r9 - this.icD) > 10.0f) goto L21;
        if (r6 == null) goto L21;
        r6.pvs(this.NB, r7, r7);
        return true;
    L21:
        if (this.vG != 0) goto L25;
        if (r6 == null) goto L25;
        r6.pvs(this.Jd, r7, r7);
        this.so = true;
        return true;
    L25:
        int r2 = so.icD(this.yiw, r1 - this.pvs);
        int r10 = so.icD(this.yiw, r9 - this.icD);
        if (TextUtils.equals(this.sUS, "up") == false) goto L29;
        r2 = -r10;
    L39:
        if (r2 < this.vG) goto L43;
        if (r6 == null) goto L45;
        r6.pvs(this.Jd, r7, r7);
        this.so = true;
        return true;
    L45:
        return true;
    L43:
        return false;
    L29:
        if (TextUtils.equals(this.sUS, "down") == false) goto L32;
        r2 = r10;
        goto L39
    L32:
        if (TextUtils.equals(this.sUS, "left") == false) goto L35;
        r2 = -r2;
        goto L39
    L35:
        if (TextUtils.equals(this.sUS, "right") == true) goto L39;
        r2 = 0;
        goto L39
    L9:
        if (r0 == 3) goto L11;
    L44:
        this.pvs = r8.getX();
        this.icD = r8.getY();
        goto L45
    }
}
