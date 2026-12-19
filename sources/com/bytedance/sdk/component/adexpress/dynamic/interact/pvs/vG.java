package com.bytedance.sdk.component.adexpress.dynamic.interact.pvs;

import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.component.adexpress.dynamic.interact.Mxy;

/* JADX INFO: loaded from: classes.dex */
public class vG implements View.OnTouchListener {
    private float Jd;
    private boolean Mxy;
    private boolean NB;
    private float icD;
    private float pvs;
    private Mxy sUS;
    private boolean so;
    private float vG;
    private int yiw;

    public vG(Mxy r2) {
        this(r2, 5);
    }

    public vG(Mxy r2, int r3) {
        this.yiw = 5;
        this.so = true;
        this.sUS = r2;
        if (r3 <= 0) goto L6;
        this.yiw = r3;
        return;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View r6, MotionEvent r7) {
        if (this.Mxy == false) goto L5;
        return true;
    L5:
        int r8 = r7.getAction();
        if (r8 != 0) goto L8;
        this.pvs = r7.getX();
        this.icD = r7.getY();
    L48:
        return true;
    L8:
        if (r8 == 1) goto L28;
        if (r8 != 2) goto L48;
        this.Jd = r7.getX();
        this.vG = r7.getY();
        if (Math.abs(this.Jd - this.pvs) <= 10.0f) goto L16;
        this.NB = true;
    L16:
        if (Math.abs(this.Jd - this.pvs) <= 8.0f) goto L18;
    L19:
        this.so = false;
    L20:
        int r9 = com.bytedance.sdk.component.adexpress.Jd.yiw.icD(com.bytedance.sdk.component.adexpress.Jd.pvs(), Math.abs(this.Jd - this.pvs));
        if (this.Jd <= this.pvs) goto L48;
        if (r9 <= this.yiw) goto L48;
        Mxy r10 = this.sUS;
        if (r10 == null) goto L48;
        r10.pvs();
    L46:
        this.Mxy = true;
        goto L48
    L18:
        if (Math.abs(this.vG - this.icD) <= 8.0f) goto L20;
    L28:
        if (this.NB == false) goto L30;
    L32:
        float r11 = r7.getX();
        float r12 = r7.getY();
        int r1 = com.bytedance.sdk.component.adexpress.Jd.yiw.icD(com.bytedance.sdk.component.adexpress.Jd.pvs(), Math.abs(this.Jd - this.pvs));
        if (this.Jd > this.pvs) goto L35;
    L39:
        float r13 = Math.abs(r11 - this.pvs);
        float r14 = Math.abs(r12 - this.icD);
        if (r13 >= 8.0f) goto L42;
    L43:
        Mxy r15 = this.sUS;
        if (r15 == null) goto L48;
        r15.icD();
        goto L46
    L42:
        if (r14 >= 8.0f) goto L48;
    L35:
        if (r1 <= this.yiw) goto L39;
        Mxy r2 = this.sUS;
        if (r2 == null) goto L39;
        r2.pvs();
        this.Mxy = true;
        goto L39
    L30:
        if (this.so == true) goto L32;
        return false;
    }
}
