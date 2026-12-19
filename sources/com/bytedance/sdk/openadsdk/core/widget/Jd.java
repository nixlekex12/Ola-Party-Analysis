package com.bytedance.sdk.openadsdk.core.widget;

import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.mnm;
import com.bytedance.sdk.openadsdk.utils.Pj;

/* JADX INFO: loaded from: classes2.dex */
public class Jd {
    private float Jd;
    private boolean Mxy;
    private float NB;
    private final View.OnTouchListener Wyp;
    private final boolean icD;
    private final pvs pvs;
    private boolean qh;
    private int sUS;
    private boolean so;
    private boolean vG;
    private int yiw;

    public interface pvs {
        boolean ny();

        void pvs(View r1, boolean r2);
    }

    public Jd(pvs r2) {
        this.so = true;
        this.Wyp = new AnonymousClass1(this);
        this.pvs = r2;
    }

    static /* synthetic */ int Jd(Jd r0) {
        return r0.yiw;
    }

    static /* synthetic */ boolean NB(Jd r0) {
        return r0.so;
    }

    static /* synthetic */ float icD(Jd r0, float r1) {
        r0.NB = r1;
        return r1;
    }

    static /* synthetic */ int icD(Jd r0, int r1) {
        r0.yiw = r1;
        return r1;
    }

    static /* synthetic */ boolean icD(Jd r0) {
        return r0.vG;
    }

    static /* synthetic */ boolean icD(Jd r0, boolean r1) {
        r0.so = r1;
        return r1;
    }

    static /* synthetic */ float pvs(Jd r0, float r1) {
        r0.Jd = r1;
        return r1;
    }

    static /* synthetic */ int pvs(Jd r0, int r1) {
        r0.sUS = r1;
        return r1;
    }

    static /* synthetic */ pvs pvs(Jd r0) {
        return r0.pvs;
    }

    private boolean pvs(MotionEvent r7) {
        if (r7.getActionMasked() != 0) goto L16;
        int r0 = Pj.vG(mnm.pvs().getApplicationContext());
        int r2 = Pj.Jd(mnm.pvs().getApplicationContext());
        float r3 = r7.getRawX();
        float r8 = r7.getRawY();
        float r1 = r0;
        if (r3 > (r1 * 0.01f)) goto L7;
        return true;
    L7:
        if (r3 >= (r1 * 0.99f)) goto L17;
        float r4 = r2;
        if (r8 > (0.01f * r4)) goto L11;
        return true;
    L11:
        if (r8 >= (r4 * 0.99f)) goto L19;
        return false;
    L19:
        return true;
    L17:
        return true;
    L16:
        return false;
    }

    static /* synthetic */ boolean pvs(Jd r0, MotionEvent r1) {
        return r0.pvs(r1);
    }

    static /* synthetic */ boolean pvs(Jd r0, boolean r1) {
        r0.qh = r1;
        return r1;
    }

    static /* synthetic */ int vG(Jd r0) {
        return r0.sUS;
    }

    static /* synthetic */ boolean vG(Jd r0, boolean r1) {
        r0.Mxy = r1;
        return r1;
    }

    public void pvs(View r2) {
        if (r2 == null) goto L5;
        r2.setOnTouchListener(this.Wyp);
        return;
    }

    public void pvs(boolean r1) {
        this.vG = r1;
    }
}
