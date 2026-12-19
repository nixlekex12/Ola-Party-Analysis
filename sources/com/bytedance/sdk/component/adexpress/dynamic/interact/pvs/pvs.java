package com.bytedance.sdk.component.adexpress.dynamic.interact.pvs;

import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.component.adexpress.dynamic.interact.Mxy;
import com.inmobi.commons.core.configs.CrashConfig;
import java.lang.ref.SoftReference;

/* JADX INFO: loaded from: classes.dex */
public class pvs implements View.OnTouchListener {
    private static int vG = 10;
    private Mxy Jd;
    private final int Mxy;
    private int NB;
    private SoftReference<ViewGroup> Wyp;
    private float icD;
    private float pvs;
    private RectF sUS;
    private final int so;
    private long yiw;

    static {
    }

    public pvs(Mxy r3, int r4, final ViewGroup r5) {
        this.NB = vG;
        this.sUS = new RectF();
        this.yiw = 0;
        this.so = CrashConfig.DEFAULT_MAX_NO_OF_LINES;
        this.Mxy = 3;
        this.Wyp = new SoftReference(null);
        this.Jd = r3;
        if (r4 <= 0) goto L5;
        this.NB = r4;
    L5:
        if (r5 == null) goto L8;
        r5.post(new AnonymousClass1(this, r5));
        return;
    }

    private RectF pvs(View r8) {
        if (r8 == null) goto L4;
        int[] r0 = new int[2];
        r8.getLocationOnScreen(r0);
        int r2 = r0[0];
        return new RectF(r2, r0[1], r2 + r8.getWidth(), r0[1] + r8.getHeight());
    L4:
        return new RectF();
    }

    static /* synthetic */ SoftReference pvs(pvs r0, SoftReference r1) {
        r0.Wyp = r1;
        return r1;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View r7, MotionEvent r8) {
        int r9 = r8.getAction();
        if (r9 == 0) goto L29;
        if (r9 != 1) goto L30;
        RectF r10 = this.sUS;
        if (r10 != null) goto L9;
    L12:
        float r11 = r8.getRawX();
        float r12 = r8.getRawY();
        float r13 = Math.abs(r11 - this.pvs);
        float r14 = Math.abs(r12 - this.icD);
        int r1 = this.NB;
        if (r13 < r1) goto L21;
        if (r14 < r1) goto L21;
        Mxy r15 = this.Jd;
        if (r15 == null) goto L30;
    L19:
        r15.pvs();
    L21:
        if ((System.currentTimeMillis() - this.yiw) >= 200) goto L23;
    L26:
        r15 = this.Jd;
        if (r15 == null) goto L30;
    L23:
        if (r13 >= 3.0f) goto L30;
        if (r14 >= 3.0f) goto L30;
    L9:
        if (r10.contains(this.pvs, this.icD) == true) goto L12;
        return false;
    L30:
        return true;
    L29:
        this.sUS = pvs(this.Wyp.get());
        this.pvs = r8.getRawX();
        this.icD = r8.getRawY();
        this.yiw = System.currentTimeMillis();
        goto L30
    }
}
