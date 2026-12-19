package com.bytedance.sdk.openadsdk.utils;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public class sUS implements qh, Runnable {
    private long Jd;
    private final AtomicBoolean Mxy;
    private long NB;
    private final Activity icD;
    private View pvs;
    private boolean sUS;
    private boolean so;
    private final Handler vG;
    private final pvs yiw;

    public interface pvs {
        void icD();

        View pvs();
    }

    private sUS(Activity r3, int r4, pvs r5) {
        this.Mxy = new AtomicBoolean(false);
        this.yiw = r5;
        this.icD = r3;
        this.vG = new Handler(Looper.getMainLooper());
        this.Jd = r4;
        this.pvs = Jd();
    }

    private View Jd() {
        pvs r0 = this.yiw;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.pvs();
    }

    private void NB() {
        this.so = false;
        this.NB = SystemClock.elapsedRealtime();
        Handler r0 = this.vG;
        if (r0 == null) goto L6;
        r0.postDelayed(this, this.Jd);
        return;
    }

    private boolean icD(View r6) {
        if (r6 != null) goto L5;
        return true;
    L5:
        boolean r1 = r6.isShown();
        float r7 = r6.getAlpha();
        if (r1 == true) goto L8;
    L12:
        return true;
    L8:
        if (r7 <= 0.9d) goto L12;
        return false;
    }

    public static qh pvs(Activity r2, pvs r3) {
        int r0 = com.bytedance.sdk.openadsdk.core.settings.mnm.Lxj().RKd();
        if (r0 >= 0) goto L7;
        return new AnonymousClass1();
    L7:
        return new sUS(r2, Math.min(r0, 50) * 1000, r3);
    }

    private void pvs(View r2) {
        r2.setVisibility(0);
        r2.setAlpha(1.0f);
    }

    private void sUS() {
        if (this.sUS == false) goto L5;
        return;
    L5:
        Activity r0 = this.icD;
        if (r0 != null) goto L8;
        return;
    L8:
        if (r0.isFinishing() == false) goto L11;
        return;
    L11:
        if (this.icD.isDestroyed() == false) goto L14;
        return;
    L14:
        if (this.pvs != null) goto L16;
        this.pvs = Jd();
    L16:
        View r1 = this.pvs;
        if (r1 != null) goto L19;
    L33:
        this.sUS = true;
        return;
    L19:
        if (icD(r1) == false) goto L32;
        pvs(this.pvs);
        View r2 = this.pvs;
        if ((r2 instanceof ViewGroup) == true) goto L23;
    L29:
        pvs r3 = this.yiw;
        if (r3 == null) goto L32;
        r3.icD();
        goto L32
    L23:
        if (((ViewGroup) r2).getChildCount() <= 0) goto L29;
        View r4 = ((ViewGroup) this.pvs).getChildAt(0);
        if (r4 == null) goto L29;
        if (icD(r4) == false) goto L29;
        pvs(r4);
    L32:
        yiw();
        goto L33
    }

    private void yiw() {
        ViewParent r0 = this.pvs.getParent();
        if ((r0 instanceof ViewGroup) == false) goto L8;
        ViewGroup r1 = (ViewGroup) r0;
        if (r1.indexOfChild(this.pvs) == (r1.getChildCount() - 1)) goto L9;
        this.pvs.bringToFront();
        return;
    L9:
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.utils.qh
    public void icD() {
        if (this.NB > 0) goto L5;
        return;
    L5:
        if (this.sUS == false) goto L8;
        return;
    L8:
        if (this.so == true) goto L10;
        this.Jd -= SystemClock.elapsedRealtime() - this.NB;
    L10:
        this.so = true;
        if (this.Jd > 0) goto L14;
        sUS();
        return;
    L14:
        Handler r0 = this.vG;
        if (r0 == null) goto L24;
        r0.removeCallbacks(this);     // Catch: Throwable -> L18
        return;
    L18:
        th = move-exception;
        com.bytedance.sdk.component.utils.Ju.icD(th.getMessage());
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.utils.qh
    public void pvs() {
        if (this.NB != 0) goto L5;
        return;
    L5:
        if (this.so == false) goto L10;
        NB();
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.utils.qh
    public void pvs(long r4) {
        if (this.Mxy.compareAndSet(false, true) == true) goto L6;
        return;
    L6:
        if (r4 >= 0) goto L8;
        r4 = 0;
    L8:
        this.Jd += r4;
        NB();
    }

    @Override // java.lang.Runnable
    public void run() {
        sUS();
    }

    @Override // com.bytedance.sdk.openadsdk.utils.qh
    public void vG() {
        if (this.sUS == false) goto L5;
        return;
    L5:
        this.sUS = true;
        Handler r0 = this.vG;
        if (r0 == null) goto L14;
        r0.removeCallbacks(this);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        com.bytedance.sdk.component.utils.Ju.icD(th.getMessage());
        return;
    }
}
