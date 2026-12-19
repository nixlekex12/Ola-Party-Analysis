package com.bytedance.sdk.component.adexpress.dynamic.interact.pvs;

import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.component.adexpress.dynamic.interact.Mxy;
import com.inmobi.commons.core.configs.CrashConfig;
import java.lang.ref.SoftReference;

/* JADX INFO: loaded from: classes.dex */
public class yiw implements View.OnTouchListener {
    private static int vG = 10;
    private Mxy Jd;
    private final int Mxy;
    private int NB;
    private SoftReference<View> Wyp;
    private float icD;
    private float pvs;
    private RectF sUS;
    private final int so;
    private long yiw;

    static {
    }

    public yiw(Mxy r3, int r4, final ViewGroup r5) {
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

    static /* synthetic */ SoftReference pvs(yiw r0, SoftReference r1) {
        r0.Wyp = r1;
        return r1;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View r7, MotionEvent r8) {
        int r9 = r8.getAction();
        if (r9 == 0) goto L33;
        if (r9 != 1) goto L34;
        RectF r10 = this.sUS;
        if (r10 != null) goto L9;
    L12:
        float r11 = r8.getRawX();
        float r12 = r8.getRawY();
        float r1 = Math.abs(r11 - this.pvs);
        float r13 = Math.abs(r12 - this.icD);
        int r2 = com.bytedance.sdk.component.adexpress.Jd.yiw.icD(com.bytedance.sdk.component.adexpress.Jd.pvs(), Math.abs(r11 - this.pvs));
        int r3 = vG;
        if (r1 < r3) goto L25;
        if (r13 < r3) goto L25;
        if (r11 <= this.pvs) goto L34;
        if (r2 <= this.NB) goto L34;
        Mxy r14 = this.Jd;
        if (r14 == null) goto L34;
    L23:
        r14.pvs();
    L25:
        if ((System.currentTimeMillis() - this.yiw) >= 200) goto L27;
    L30:
        r14 = this.Jd;
        if (r14 == null) goto L34;
    L27:
        if (r1 >= 3.0f) goto L34;
        if (r13 >= 3.0f) goto L34;
    L9:
        if (r10.contains(this.pvs, this.icD) == true) goto L12;
        return false;
    L34:
        return true;
    L33:
        this.sUS = pvs(this.Wyp.get());
        this.pvs = r8.getRawX();
        this.icD = r8.getRawY();
        this.yiw = System.currentTimeMillis();
        goto L34
    }
}
