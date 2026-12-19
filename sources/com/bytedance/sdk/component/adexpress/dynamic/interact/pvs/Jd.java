package com.bytedance.sdk.component.adexpress.dynamic.interact.pvs;

import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.component.adexpress.dynamic.interact.Mxy;

/* JADX INFO: loaded from: classes.dex */
public class Jd implements View.OnTouchListener {
    private float Jd;
    private Mxy Mxy;
    private boolean NB;
    private int Wyp;
    private float icD;
    private float pvs;
    private boolean qh;
    private float sUS;
    private boolean so;
    private float vG;
    private float yiw;

    public Jd(Mxy r2, int r3, boolean r4) {
        this.NB = true;
        this.Mxy = r2;
        this.Wyp = r3;
        this.qh = r4;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View r4, MotionEvent r5) {
        int r6 = r5.getAction();
        if (r6 != 0) goto L5;
        this.pvs = r5.getX();
        this.icD = r5.getY();
        this.sUS = r5.getY();
        this.NB = true;
    L40:
        return true;
    L5:
        if (r6 == 1) goto L18;
        if (r6 != 2) goto L40;
        float r7 = r5.getY();
        this.yiw = r7;
        if (Math.abs(r7 - this.sUS) <= 10.0f) goto L12;
        this.so = true;
    L12:
        this.Jd = r5.getX();
        this.vG = r5.getY();
        if (Math.abs(this.Jd - this.pvs) <= 8.0f) goto L15;
    L16:
        this.NB = false;
        goto L40
    L15:
        if (Math.abs(this.vG - this.icD) <= 8.0f) goto L40;
    L18:
        if (this.so == true) goto L23;
        if (this.NB == true) goto L23;
        return false;
    L23:
        if (this.qh == true) goto L27;
        Mxy r8 = this.Mxy;
        if (r8 == null) goto L27;
    L26:
        r8.pvs();
    L27:
        int r9 = com.bytedance.sdk.component.adexpress.Jd.yiw.icD(com.bytedance.sdk.component.adexpress.Jd.pvs(), Math.abs(this.yiw - this.sUS));
        if ((this.yiw - this.sUS) >= 0.0f) goto L35;
        if (r9 <= this.Wyp) goto L35;
        r8 = this.Mxy;
        if (r8 != null) goto L26;
    L35:
        if (this.NB == false) goto L40;
        r8 = this.Mxy;
        if (r8 == null) goto L40;
        goto L40
    }
}
