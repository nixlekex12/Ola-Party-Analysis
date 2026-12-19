package com.bytedance.sdk.component.utils;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewConfiguration;

/* JADX INFO: loaded from: classes.dex */
public class yiw extends TouchDelegate {
    private boolean Jd;
    private int NB;
    private Rect icD;
    private View pvs;
    private Rect vG;

    public yiw(Rect r3, View r4) {
        super(r3, r4);
        this.icD = r3;
        this.NB = ViewConfiguration.get(r4.getContext()).getScaledTouchSlop();
        Rect r0 = new Rect(r3);
        this.vG = r0;
        int r5 = this.NB;
        r0.inset(-r5, -r5);
        this.pvs = r4;
    }

    @Override // android.view.TouchDelegate
    public boolean onTouchEvent(MotionEvent r7) {
        int r0 = (int) r7.getX();
        int r1 = (int) r7.getY();
        int r2 = r7.getAction();
        boolean r4 = true;
        if (r2 == 0) goto L16;
        if (r2 == 1) goto L10;
        if (r2 == 2) goto L10;
        if (r2 == 3) goto L9;
    L8:
        boolean r3 = true;
        r4 = false;
    L19:
        if (r4 == false) goto L28;
        View r5 = this.pvs;
        if (r3 == false) goto L23;
        r7.setLocation(r5.getWidth() / 2, r5.getHeight() / 2);
    L25:
        if (r5.getVisibility() == 0) goto L27;
        return false;
    L27:
        return r5.dispatchTouchEvent(r7);
    L23:
        float r6 = -(this.NB * 2);
        r7.setLocation(r6, r6);
        goto L25
    L28:
        return false;
    L9:
        boolean r8 = this.Jd;
        this.Jd = false;
        r4 = r8;
    L14:
        r3 = true;
    L10:
        boolean r9 = this.Jd;
        if (r9 == false) goto L13;
        r3 = this.vG.contains(r0, r1);
        r4 = r9;
        goto L19
    L13:
        r4 = r9;
        goto L14
    L16:
        if (this.icD.contains(r0, r1) == false) goto L18;
        this.Jd = true;
        goto L14
    L18:
        this.Jd = false;
        goto L8
    }
}
