package com.bytedance.sdk.component.adexpress.dynamic.interact.pvs;

import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.component.adexpress.dynamic.interact.Mxy;

/* JADX INFO: loaded from: classes.dex */
public class sUS implements View.OnTouchListener {
    private static int vG = 10;
    private boolean Jd;
    private Mxy NB;
    private float icD;
    private float pvs;

    static {
    }

    public sUS(Mxy r1) {
        this.NB = r1;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View r4, MotionEvent r5) {
        int r6 = r5.getAction();
        if (r6 != 0) goto L5;
        this.pvs = r5.getX();
        this.icD = r5.getY();
    L30:
        return true;
    L5:
        if (r6 == 1) goto L18;
        if (r6 != 2) goto L9;
        float r7 = r5.getX();
        float r8 = r5.getY();
        if (Math.abs(r7 - this.pvs) < vG) goto L15;
    L16:
        this.Jd = true;
        goto L30
    L15:
        if (Math.abs(r8 - this.icD) < vG) goto L30;
    L9:
        if (r6 != 3) goto L30;
    L11:
        this.Jd = false;
        goto L30
    L18:
        if (this.Jd == false) goto L21;
        this.Jd = false;
        return false;
    L21:
        float r9 = r5.getX();
        float r10 = r5.getY();
        if (Math.abs(r9 - this.pvs) >= vG) goto L11;
        if (Math.abs(r10 - this.icD) >= vG) goto L11;
        Mxy r11 = this.NB;
        if (r11 == null) goto L30;
        r11.pvs();
        goto L30
    }
}
