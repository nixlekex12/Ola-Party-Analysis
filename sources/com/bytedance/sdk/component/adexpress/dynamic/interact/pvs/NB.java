package com.bytedance.sdk.component.adexpress.dynamic.interact.pvs;

import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.component.adexpress.dynamic.interact.Mxy;

/* JADX INFO: loaded from: classes.dex */
public class NB implements View.OnTouchListener {
    private Mxy Jd;
    private int NB;
    private float icD;
    private float pvs;
    private boolean vG;

    public NB(Mxy r1, int r2) {
        this.Jd = r1;
        this.NB = r2;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View r3, MotionEvent r4) {
        int r5 = r4.getAction();
        if (r5 == 0) goto L22;
        if (r5 == 1) goto L12;
        if (r5 != 2) goto L23;
        float r6 = r4.getY();
        this.icD = r6;
        if (Math.abs(r6 - this.pvs) <= 10.0f) goto L23;
        this.vG = true;
    L23:
        return true;
    L12:
        if (this.vG == true) goto L15;
        return false;
    L15:
        int r7 = com.bytedance.sdk.component.adexpress.Jd.yiw.icD(com.bytedance.sdk.component.adexpress.Jd.pvs(), Math.abs(this.icD - this.pvs));
        if ((this.icD - this.pvs) >= 0.0f) goto L23;
        if (r7 <= this.NB) goto L23;
        Mxy r8 = this.Jd;
        if (r8 == null) goto L23;
        r8.pvs();
        goto L23
    L22:
        this.pvs = r4.getY();
        goto L23
    }
}
