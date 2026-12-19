package com.bytedance.sdk.component.adexpress.dynamic.interact.pvs;

import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.component.adexpress.dynamic.interact.InteractViewContainer;
import com.bytedance.sdk.component.adexpress.dynamic.interact.Mxy;

/* JADX INFO: loaded from: classes.dex */
public class icD implements View.OnTouchListener {
    private boolean Jd;
    private InteractViewContainer NB;
    private float icD;
    private float pvs;
    private Mxy sUS;
    private long vG;

    public icD(InteractViewContainer r1, Mxy r2) {
        this.NB = r1;
        this.sUS = r2;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View r5, MotionEvent r6) {
        int r7 = r6.getAction();
        if (r7 == 0) goto L23;
        if (r7 == 1) goto L14;
        if (r7 != 2) goto L24;
        float r8 = r6.getX();
        float r9 = r6.getY();
        if (Math.abs(r8 - this.pvs) < com.bytedance.sdk.component.adexpress.Jd.yiw.pvs(com.bytedance.sdk.component.adexpress.Jd.pvs(), 10.0f)) goto L11;
    L12:
        this.Jd = true;
    L22:
        this.NB.sUS();
        goto L24
    L11:
        if (Math.abs(r9 - this.icD) >= com.bytedance.sdk.component.adexpress.Jd.yiw.pvs(com.bytedance.sdk.component.adexpress.Jd.pvs(), 10.0f)) goto L12;
    L24:
        return true;
    L14:
        if (this.Jd == false) goto L18;
        return false;
    L18:
        if ((System.currentTimeMillis() - this.vG) < 1500) goto L22;
        Mxy r10 = this.sUS;
        if (r10 == null) goto L24;
        r10.pvs();
        goto L24
    L23:
        this.vG = System.currentTimeMillis();
        this.pvs = r6.getX();
        this.icD = r6.getY();
        this.NB.NB();
        goto L24
    }
}
