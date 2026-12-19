package com.bytedance.sdk.openadsdk.mnm.pvs;

import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.cR;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes2.dex */
public abstract class icD {
    private final AtomicLong Jd;
    private volatile boolean Mxy;
    private final AtomicBoolean NB;
    protected cR icD;
    protected WeakReference<View> pvs;
    private final NB.pvs sUS;
    private final Integer so;
    protected final AtomicBoolean vG;
    private final int yiw;

    public icD(Integer r1, View r2, cR r3, int r4, NB.pvs r5) {
        this.so = r1;
        this.yiw = r4;
        this.icD = r3;
        this.sUS = r5;
        pvs(r2);
        this.vG = new AtomicBoolean(false);
        this.Jd = new AtomicLong(-1);
        this.NB = new AtomicBoolean(false);
    }

    public static icD pvs(boolean r0, Integer r1, View r2, cR r3, NB.pvs r4) {
        if (r0 == false) goto L6;
        return new so(r1, r2, r3, r4);
    L6:
        return new vG(r1, r2, r3, r4);
    }

    protected void Jd() {
        if (this.NB.compareAndSet(false, true) == false) goto L6;
        Jd.pvs(this.icD, NB(), this.sUS);
        return;
    }

    public void Ju() {
        this.vG.set(false);
        so();
    }

    public boolean Mxy() {
        return this.NB.get();
    }

    protected pvs NB() {
        WeakReference<View> r0 = this.pvs;
        if (r0 == null) goto L5;
        View r1 = r0.get();
        if (r1 != null) goto L11;
        return new pvs(0, 0, 0.0f);
    L11:
        return new pvs(r1.getWidth(), r1.getHeight(), r1.getAlpha());
    L5:
        return new pvs(-1, -1, -1.0f);
    }

    public void Wyp() {
        this.Mxy = true;
        yiw.icD(this);
    }

    public int icD() {
        if (Mxy() == false) goto L5;
        return 1;
    L5:
        WeakReference<View> r0 = this.pvs;
        if (r0 == null) goto L8;
        View r1 = r0.get();
    L10:
        if (r1 != null) goto L12;
    L28:
        return 3;
    L12:
        if (this.Mxy == true) goto L28;
        if (qh().equals(r1.getTag(33554433)) == true) goto L19;
        Wyp();
        NB.icD(qh());
        return 3;
    L19:
        if (qh().equals(r1.getTag(33554433)) == true) goto L21;
    L23:
        boolean r2 = false;
    L24:
        if (r2 == false) goto L26;
        return 1;
    L26:
        return 2;
    L21:
        if (vG() == false) goto L23;
        r2 = true;
        goto L24
    L8:
        r1 = null;
        goto L10
    }

    protected abstract void icD(int r1);

    public boolean kj() {
        return this.vG.get();
    }

    public void pvs() {
        if (this.vG.compareAndSet(false, true) == false) goto L6;
        yiw.pvs(this);
        return;
    }

    public void pvs(int r2) {
        if (r2 != 4) goto L7;
        pvs();
        return;
    L7:
        if (r2 != 8) goto L11;
        Ju();
        return;
    L11:
        if (r2 != 9) goto L14;
        Jd();
        return;
    L14:
        icD(r2);
    }

    public void pvs(View r3) {
        if (r3 == null) goto L4;
        r3.setTag(33554433, qh());
    L4:
        this.pvs = new WeakReference(r3);
    }

    public Integer qh() {
        return this.so;
    }

    public abstract int sUS();

    public void so() {
        this.Jd.set(-1);
    }

    protected abstract boolean vG();

    public void yiw() {
        if (Mxy() == false) goto L6;
        return;
    L6:
        if (this.vG.get() == true) goto L10;
        so();
        return;
    L10:
        if (this.Jd.compareAndSet(-1, System.currentTimeMillis()) == false) goto L13;
        return;
    L13:
        if ((System.currentTimeMillis() - this.Jd.get()) < this.yiw) goto L16;
        Jd();
        return;
    }
}
