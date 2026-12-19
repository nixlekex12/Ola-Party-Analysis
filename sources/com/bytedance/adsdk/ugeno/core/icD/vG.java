package com.bytedance.adsdk.ugeno.core.icD;

import android.content.Context;
import android.view.MotionEvent;
import com.bytedance.adsdk.ugeno.core.Ju;
import com.bytedance.adsdk.ugeno.core.qh;

/* JADX INFO: loaded from: classes.dex */
public class vG {
    private Context Jd;
    private boolean NB;
    private float icD;
    private float pvs;
    private qh vG;

    public vG(Context r1, qh r2) {
        this.Jd = r1;
        this.vG = r2;
    }

    public boolean pvs(Ju r6, com.bytedance.adsdk.ugeno.component.icD r7, MotionEvent r8) {
        int r0 = r8.getAction();
        if (r0 != 0) goto L5;
        this.pvs = r8.getX();
        this.icD = r8.getY();
    L30:
        return true;
    L5:
        if (r0 == 1) goto L18;
        if (r0 != 2) goto L9;
        float r9 = r8.getX();
        float r10 = r8.getY();
        if (Math.abs(r9 - this.pvs) < 15.0f) goto L15;
    L16:
        this.NB = true;
        goto L30
    L15:
        if (Math.abs(r10 - this.icD) < 15.0f) goto L30;
    L9:
        if (r0 != 3) goto L30;
    L11:
        this.NB = false;
        goto L30
    L18:
        if (this.NB == false) goto L21;
        this.NB = false;
        return false;
    L21:
        float r1 = r8.getX();
        float r11 = r8.getY();
        if (Math.abs(r1 - this.pvs) >= 15.0f) goto L11;
        if (Math.abs(r11 - this.icD) >= 15.0f) goto L11;
        if (r6 == null) goto L30;
        r6.pvs(this.vG, r7, r7);
        return true;
    }
}
