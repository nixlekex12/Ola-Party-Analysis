package com.bytedance.sdk.component.adexpress.dynamic.animation.pvs;

import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ScheduledFuture;

/* JADX INFO: loaded from: classes.dex */
public abstract class Jd implements com.bytedance.sdk.component.adexpress.dynamic.dynamicview.NB {
    private Set<ScheduledFuture<?>> Jd;
    com.bytedance.sdk.component.adexpress.dynamic.vG.pvs icD;
    public List<ObjectAnimator> pvs;
    public View vG;

    public class pvs implements Runnable {
        ScheduledFuture<?> icD;
        ObjectAnimator pvs;
        final /* synthetic */ Jd vG;

        pvs(Jd r1, ObjectAnimator r2) {
            this.vG = r1;
            this.pvs = r2;
        }

        public void pvs(ScheduledFuture<?> r1) {
            this.icD = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (com.bytedance.sdk.component.adexpress.pvs.pvs.pvs.pvs().vG() == null) goto L8;
            com.bytedance.sdk.component.adexpress.pvs.pvs.pvs.pvs().vG().vG().post(new AnonymousClass1(this));
            if (this.icD == null) goto L9;
            Jd.pvs(this.vG).remove(this.icD);
            return;
        L9:
            return;
        }
    }

    public Jd(View r1, com.bytedance.sdk.component.adexpress.dynamic.vG.pvs r2) {
        this.vG = r1;
        this.icD = r2;
        this.Jd = new HashSet();
        this.pvs = pvs();
    }

    static /* synthetic */ Set pvs(Jd r0) {
        return r0.Jd;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.NB
    public void icD() {
        List<ObjectAnimator> r0 = this.pvs;
        if (r0 != null) goto L5;
        return;
    L5:
        Iterator<ObjectAnimator> r1 = r0.iterator();
    L7:
        if (r1.hasNext() == false) goto L9;
        ObjectAnimator r2 = r1.next();
        r2.cancel();
        r2.removeAllUpdateListeners();
        goto L7
    L9:
        Iterator<ScheduledFuture<?>> r3 = this.Jd.iterator();
    L11:
        if (r3.hasNext() == false) goto L13;
        r3.next().cancel(true);
        goto L11
    }

    ObjectAnimator pvs(final ObjectAnimator r5) {
        r5.setStartDelay((long) (this.icD.IP() * 1000.0d));
        if (this.icD.bNS() <= 0) goto L5;
        int r0 = this.icD.bNS() - 1;
    L6:
        r5.setRepeatCount(r0);
        if ("normal".equals(this.icD.mnm()) == true) goto L16;
        if ("alternate".equals(this.icD.mnm()) == false) goto L11;
    L14:
        r5.setRepeatMode(2);
        goto L16
    L11:
        if ("alternate-reverse".equals(this.icD.mnm()) == true) goto L14;
        r5.setRepeatMode(1);
    L16:
        if ("ease-in-out".equals(this.icD.Ju()) == false) goto L20;
        TimeInterpolator r1 = new AccelerateDecelerateInterpolator();
    L18:
        r5.setInterpolator(r1);
        r5.addUpdateListener(new AnonymousClass2(this, r5));
        return r5;
    L20:
        if ("ease-in".equals(this.icD.mnm()) == false) goto L23;
        r1 = new AccelerateInterpolator();
        goto L18
    L23:
        if ("ease-out".equals(this.icD.mnm()) == false) goto L25;
        r1 = new DecelerateInterpolator();
        goto L18
    L25:
        r1 = new LinearInterpolator();
        goto L18
    L5:
        r0 = -1;
        goto L6
    }

    abstract List<ObjectAnimator> pvs();

    public void vG() {
        List<ObjectAnimator> r0 = this.pvs;
        if (r0 != null) goto L5;
        return;
    L5:
        Iterator<ObjectAnimator> r1 = r0.iterator();
    L7:
        if (r1.hasNext() == false) goto L11;
        final ObjectAnimator r2 = r1.next();
        r2.start();
        if (this.icD.vA() <= 0.0d) goto L7;
        r2.addListener(new AnonymousClass1(this, r2));
        goto L7
    }
}
