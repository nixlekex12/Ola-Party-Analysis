package com.bytedance.sdk.component.adexpress.dynamic.interact.pvs;

import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.component.adexpress.dynamic.interact.Mxy;

/* JADX INFO: loaded from: classes.dex */
public class so implements View.OnTouchListener {
    private float Jd;
    private float NB;
    private final boolean icD;
    private final Mxy pvs;
    private float sUS;
    private final int vG;
    private float yiw;

    public so(Mxy r2, boolean r3) {
        this.vG = 10;
        this.pvs = r2;
        this.icD = r3;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View r3, MotionEvent r4) {
        int r5 = r4.getAction();
        if (r5 == 0) goto L16;
        if (r5 != 1) goto L17;
        this.sUS = r4.getX();
        this.yiw = r4.getY();
        new StringBuilder(", mEndY: ").append(this.yiw);
        if (this.icD == true) goto L11;
        Mxy r6 = this.pvs;
        if (r6 == null) goto L11;
    L10:
        r6.pvs();
    L11:
        float r7 = this.sUS - this.Jd;
        float r8 = this.yiw - this.NB;
        if (com.bytedance.sdk.component.adexpress.Jd.yiw.icD(com.bytedance.sdk.component.adexpress.Jd.pvs(), Math.abs((float) Math.sqrt((r7 * r7) + (r8 * r8)))) <= 10.0f) goto L17;
        r6 = this.pvs;
        if (r6 != null) goto L10;
    L17:
        return true;
    L16:
        this.Jd = r4.getX();
        this.NB = r4.getY();
        new StringBuilder(", mStartY: ").append(this.NB);
        goto L17
    }
}
