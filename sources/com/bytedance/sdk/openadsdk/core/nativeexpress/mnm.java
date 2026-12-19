package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.openadsdk.utils.Pj;

/* JADX INFO: loaded from: classes2.dex */
public class mnm extends GestureDetector {
    private final com.bytedance.sdk.openadsdk.core.icD.sUS icD;
    private final pvs pvs;

    static class pvs extends GestureDetector.SimpleOnGestureListener {
        boolean pvs;

        pvs() {
        }

        boolean icD() {
            return this.pvs;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent r2) {
            this.pvs = true;
            return super.onSingleTapUp(r2);
        }

        void pvs() {
            this.pvs = false;
        }
    }

    public mnm(Context r2) {
        this(r2, new pvs());
    }

    public mnm(Context r1, pvs r2) {
        super(r1, r2);
        this.pvs = r2;
        this.icD = new com.bytedance.sdk.openadsdk.core.icD.sUS();
        setIsLongpressEnabled(false);
    }

    public boolean icD() {
        return this.pvs.icD();
    }

    @Override // android.view.GestureDetector
    public boolean onTouchEvent(MotionEvent r2) {
        this.icD.pvs(r2);
        return super.onTouchEvent(r2);
    }

    public com.bytedance.sdk.openadsdk.core.model.Wyp pvs(Context r4, View r5, View r6) {
        if (this.icD != null) goto L7;
        com.bytedance.sdk.openadsdk.core.model.Wyp.pvs r7 = new com.bytedance.sdk.openadsdk.core.model.Wyp.pvs();
    L6:
        return r7.pvs();
    L7:
        com.bytedance.sdk.openadsdk.core.model.Wyp.pvs r8 = new com.bytedance.sdk.openadsdk.core.model.Wyp.pvs().sUS(this.icD.pvs).NB(this.icD.icD).Jd(this.icD.vG).vG(this.icD.Jd).icD(this.icD.NB).pvs(this.icD.sUS).icD(Pj.pvs(r5)).pvs(Pj.pvs(r6)).vG(Pj.vG(r5)).Jd(Pj.vG(r6)).Jd(this.icD.yiw).NB(this.icD.so).sUS(this.icD.Mxy).pvs(this.icD.kj);
        if (com.bytedance.sdk.openadsdk.core.so.icD().pvs() == false) goto L10;
        int r9 = 1;
    L11:
        r7 = r8.icD(r9).pvs("vessel").pvs(Pj.NB(r4)).vG(Pj.yiw(r4)).icD(Pj.sUS(r4));
        goto L6
    L10:
        r9 = 2;
        goto L11
    }

    void pvs() {
        this.pvs.pvs();
    }
}
