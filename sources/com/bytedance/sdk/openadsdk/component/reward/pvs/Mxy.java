package com.bytedance.sdk.openadsdk.component.reward.pvs;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.os.Build;
import android.util.Log;
import android.view.View;
import com.bytedance.sdk.component.utils.dyT;
import com.bytedance.sdk.openadsdk.utils.Pj;
import okio.Segment;

/* JADX INFO: loaded from: classes2.dex */
public class Mxy {
    private pvs Jd;
    private final com.bytedance.sdk.openadsdk.component.reward.pvs.pvs icD;
    protected int pvs;
    private boolean vG;

    private static abstract class pvs implements View.OnLayoutChangeListener {
        private int icD;
        private int pvs;

        private pvs() {
        }

        /* synthetic */ pvs(AnonymousClass1 r1) {
            this();
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9) {
            int r10 = r4 - r2;
            int r11 = r5 - r3;
            if (r10 == this.pvs) goto L5;
        L6:
            this.pvs = r10;
            this.icD = r11;
            pvs(r10, r11);
            return;
        L5:
            if (r11 != this.icD) goto L6;
        }

        abstract void pvs(int r1, int r2);
    }

    public Mxy(com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r5) {
        this.vG = true;
        this.icD = r5;
        vG();
        if (r5.pvs != 2) goto L17;
        return;
    L17:
        this.pvs = Pj.vG(r5.od, Pj.pvs());     // Catch: Throwable -> L14
        if (r5.od.getWindow().hasFeature(1) == true) goto L8;
        r5.od.requestWindowFeature(1);     // Catch: Throwable -> L14
    L8:
        r5.od.getWindow().addFlags(16777344);     // Catch: Throwable -> L14
        if (r5.cnN != 2) goto L11;
    L12:
        r5.od.getWindow().addFlags(Segment.SHARE_MINIMUM);     // Catch: Throwable -> L14
        return;
    L11:
        if (Pj.vG(r5.od) == false) goto L12;
        return;
    L14:
        th = move-exception;
        Log.e("TTAD.RFSM", "init: ", th);
    }

    @SuppressLint({"SourceLockedOrientationActivity"})
    private void Jd() {
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r0 = this.icD;
        if (r0.cnN != 2) goto L10;
        boolean r1 = r0.qd;
        Activity r2 = r0.od;
        if (r1 == false) goto L9;
        int r3 = 8;
    L7:
        r2.setRequestedOrientation(r3);
        return;
    L9:
        r3 = 0;
        goto L7
    L10:
        r2 = r0.od;
        r3 = 1;
        goto L7
    }

    private float NB() {
        return Pj.vG(this.icD.od, Pj.Wyp(this.icD.od));
    }

    private float[] icD(int r8) {
        float r0 = sUS();
        float r1 = NB();
        int r2 = this.icD.cnN;
        if (r2 != 1) goto L5;
        boolean r5 = true;
    L7:
        if (r0 <= r1) goto L9;
        boolean r6 = true;
    L10:
        if (r5 == r6) goto L12;
        float r3 = r0 + r1;
        r1 = r3 - r1;
        r0 = r3 - r1;
    L12:
        float r9 = r8;
        if (r2 != 1) goto L15;
        r0 = r0 - r9;
    L17:
        return new float[]{r1, r0};
    L15:
        r1 = r1 - r9;
        goto L17
    L9:
        r6 = false;
        goto L10
    L5:
        r5 = false;
        goto L7
    }

    static /* synthetic */ com.bytedance.sdk.openadsdk.component.reward.pvs.pvs pvs(Mxy r0) {
        return r0.icD;
    }

    private float sUS() {
        return Pj.vG(this.icD.od, Pj.Mxy(this.icD.od));
    }

    private void vG() {
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r0 = this.icD;
        r0.OyE = r0.icD.UYh();
        if (26 != Build.VERSION.SDK_INT) goto L10;
        int r1 = 1;
        if (this.icD.od.getResources().getConfiguration().orientation != 1) goto L9;
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r2 = this.icD;
    L7:
        r2.cnN = r1;
        return;
    L9:
        r2 = this.icD;
        r1 = 2;
        goto L7
    L10:
        r2 = this.icD;
        r1 = r2.icD.rcB();
        goto L7
    }

    public void icD() {
        if (this.Jd == null) goto L6;
        this.icD.od.getWindow().getDecorView().removeOnLayoutChangeListener(this.Jd);
        this.Jd = null;
        return;
    }

    public void icD(dyT r4) {
        final boolean r0 = true;
        if (this.vG == true) goto L5;
    L7:
        final boolean r5 = false;
    L9:
        if (this.vG == true) goto L11;
    L13:
        r0 = false;
    L14:
        if (r0 == true) goto L17;
        if (r5 == true) goto L17;
    L20:
        this.vG = false;     // Catch: Exception -> L22
        return;
    L17:
        if (this.Jd != null) goto L19;
        this.Jd = new AnonymousClass2(this, r0, r5);     // Catch: Exception -> L22
    L19:
        this.icD.od.getWindow().getDecorView().addOnLayoutChangeListener(this.Jd);     // Catch: Exception -> L22
        goto L20
    L11:
        if (Pj.vG(this.icD.od) == false) goto L13;
    L5:
        if (com.bytedance.sdk.openadsdk.core.mnm.Jd().qD() != 1) goto L7;
        r5 = true;
    }

    public void pvs() {
        Pj.pvs(this.icD.od);
        this.icD.od.getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(new AnonymousClass3(this));
    }

    public void pvs(dyT r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        r4.postDelayed(new AnonymousClass1(this), 300);
    }

    public void pvs(boolean r12) {
        int r0 = Build.VERSION.SDK_INT;
        if (r0 != 26) goto L5;
    L10:
        float r1 = NB();
        float r2 = sUS();
        if (this.icD.cnN != 2) goto L13;
        float r3 = Math.max(r1, r2);
        float r4 = Math.min(r1, r2);
    L14:
        Activity r5 = this.icD.od;
        int r6 = Pj.vG(r5, Pj.pvs());
        if (this.icD.cnN == 2) goto L20;
        if (Pj.vG(r5) == false) goto L22;
        r4 = r4 - r6;
    L22:
        if (r12 == false) goto L25;
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r13 = this.icD;
        r13.joF = (int) r3;
        r13.thO = (int) r4;
        return;
    L25:
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r14 = this.icD;
        int r7 = r14.cnN;
        int r8 = 20;
        int r10 = 0;
        float r15 = r14.OyE;
        if (r7 == 2) goto L33;
        if (r15 != 0.0f) goto L30;
    L37:
        int r16 = 0;
        int r9 = 0;
        r8 = 0;
    L38:
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r11 = this.icD;
        float r17 = r8;
        float r18 = r16;
        r11.joF = (int) ((r3 - r17) - r18);
        float r19 = r10;
        float r20 = r9;
        r11.thO = (int) ((r4 - r19) - r20);
        int r21 = Pj.icD(r5, r19);
        int r22 = Pj.icD(r5, r20);
        r5.getWindow().getDecorView().setPadding(Pj.icD(r5, r17), r21, Pj.icD(r5, r18), r22);
        return;
    L30:
        if (r15 == 100.0f) goto L37;
        r9 = (int) Math.max((r4 - (((r3 - 20.0f) - 20.0f) / r15)) / 2.0f, 0.0f);
        r10 = r9;
        r16 = 20;
        goto L38
    L33:
        if (r15 == 0.0f) goto L37;
        if (r15 == 100.0f) goto L37;
        r16 = (int) Math.max((r3 - (((r4 - 20.0f) - 20.0f) * r15)) / 2.0f, 0.0f);
        r8 = r16;
        r9 = 20;
        r10 = 20;
        goto L38
    L20:
        if (Pj.vG(r5) == false) goto L22;
        r3 = r3 - r6;
        goto L22
    L13:
        r3 = Math.min(r1, r2);
        r4 = Math.max(r1, r2);
        goto L14
    L5:
        if (r0 == 27) goto L40;
        Jd();
        goto L10
    L40:
        Jd();     // Catch: Throwable -> L8
        goto L10
    }

    public float[] pvs(int r9) {
        Activity r2 = this.icD.od;
        View r3 = r2.getWindow().getDecorView();
        float[] r1 = {r3.getWidth() - (r3.getPaddingLeft() * 2), r3.getHeight() - (r3.getPaddingTop() * 2)};
        r1[0] = Pj.vG(r2, r1[0]);
        float r4 = Pj.vG(r2, r1[1]);
        r1[1] = r4;
        if (r1[0] >= 10.0f) goto L5;
    L6:
        r1 = icD(this.pvs);
    L7:
        int r5 = Build.VERSION.SDK_INT;
        if (r5 != 26) goto L10;
    L28:
        return r1;
    L10:
        if (r5 == 27) goto L28;
        if (r2.getResources() == null) goto L28;
        if (r2.getResources().getConfiguration() == null) goto L28;
        if (r2.getResources().getConfiguration().orientation != 2) goto L19;
        int r6 = 2;
    L20:
        if (r6 == r9) goto L28;
        if (r9 != 2) goto L25;
        float r10 = r1[0];
        float r0 = r1[1];
        if (r10 >= r0) goto L28;
        r1[1] = r10;
        r1[0] = r0;
        goto L28
    L25:
        float r11 = r1[0];
        float r7 = r1[1];
        if (r11 <= r7) goto L28;
        r1[1] = r11;
        r1[0] = r7;
        goto L28
    L19:
        r6 = 1;
        goto L20
    L5:
        if (r4 >= 10.0f) goto L7;
        goto L6
    }
}
