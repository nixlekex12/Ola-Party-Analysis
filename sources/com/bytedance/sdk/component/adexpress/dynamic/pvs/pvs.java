package com.bytedance.sdk.component.adexpress.dynamic.pvs;

import android.content.Context;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicRootView;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.NB;
import com.bytedance.sdk.component.adexpress.icD.IP;
import com.bytedance.sdk.component.adexpress.icD.Jd;
import com.bytedance.sdk.component.adexpress.icD.Ju;
import com.bytedance.sdk.component.adexpress.icD.qh;
import com.bytedance.sdk.component.adexpress.icD.so;
import com.bytedance.sdk.component.adexpress.icD.yiw;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import com.bytedance.sdk.component.adexpress.vG;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes.dex */
public class pvs implements Jd<DynamicRootView>, qh {
    private yiw Jd;
    private so NB;
    private com.bytedance.sdk.component.adexpress.dynamic.Jd.so icD;
    private DynamicRootView pvs;
    private Ju sUS;
    private AtomicBoolean so;
    private Context vG;
    private ScheduledFuture<?> yiw;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.dynamic.pvs.pvs$pvs, reason: collision with other inner class name */
    private class RunnableC0205pvs implements Runnable {
        private int icD;
        final /* synthetic */ pvs pvs;

        public RunnableC0205pvs(pvs r1, int r2) {
            this.pvs = r1;
            this.icD = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.icD == 2) goto L5;
            return;
        L5:
            if ((pvs.NB(this.pvs) instanceof com.bytedance.sdk.component.adexpress.dynamic.Jd.yiw) == false) goto L7;
            int r0 = 127;
        L8:
            pvs.Jd(this.pvs).pvs(r0, null);
            return;
        L7:
            r0 = 117;
            goto L8
        }
    }

    public pvs(Context r9, ThemeStatusBroadcastReceiver r10, boolean r11, com.bytedance.sdk.component.adexpress.dynamic.Jd.so r12, Ju r13, com.bytedance.sdk.component.adexpress.dynamic.NB.pvs r14) {
        this.so = new AtomicBoolean(false);
        this.vG = r9;
        DynamicRootView r0 = new DynamicRootView(r9, r10, r11, r13, r14);
        this.pvs = r0;
        this.icD = r12;
        this.sUS = r13;
        r0.setRenderListener(this);
        this.sUS = r13;
    }

    static /* synthetic */ DynamicRootView Jd(pvs r0) {
        return r0.pvs;
    }

    static /* synthetic */ com.bytedance.sdk.component.adexpress.dynamic.Jd.so NB(pvs r0) {
        return r0.icD;
    }

    static /* synthetic */ void icD(pvs r0) {
        r0.so();
    }

    static /* synthetic */ void icD(pvs r0, com.bytedance.sdk.component.adexpress.dynamic.vG.so r1) {
        r0.icD(r1);
    }

    private void icD(com.bytedance.sdk.component.adexpress.dynamic.vG.so r10) {
        if (r10 != null) goto L4;
        return;
    L4:
        List<com.bytedance.sdk.component.adexpress.dynamic.vG.so> r0 = r10.qh();
        if (r0 != null) goto L7;
    L30:
        float r2 = 0.0f;
    L31:
        com.bytedance.sdk.component.adexpress.dynamic.vG.so r1 = r10.kj();
        if (r1 != null) goto L34;
        return;
    L34:
        float r3 = r10.sUS() - r1.sUS();
        float r4 = r10.yiw() - r1.yiw();
        r10.vG(r3);
        r10.Jd(r4);
        if (r2 <= 0.0f) goto L40;
        r10.Jd(r10.yiw() - r2);
        r10.sUS(r10.Mxy() + r2);
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.vG.so> r11 = r10.qh().iterator();
    L38:
        if (r11.hasNext() == false) goto L52;
        com.bytedance.sdk.component.adexpress.dynamic.vG.so r5 = r11.next();
        r5.Jd(r5.yiw() + r2);
        goto L38
    L52:
        return;
    L40:
        return;
    L7:
        if (r0.size() <= 0) goto L30;
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.vG.so> r6 = r0.iterator();
        r2 = 0.0f;
    L10:
        if (r6.hasNext() == false) goto L31;
        com.bytedance.sdk.component.adexpress.dynamic.vG.so r7 = r6.next();
        if (r7.yiw() > (r10.yiw() - r7.Mxy())) goto L23;
        List<com.bytedance.sdk.component.adexpress.dynamic.vG.so> r8 = r7.qh();
        if (r8 == null) goto L23;
        if (r8.size() <= 0) goto L23;
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.vG.so> r9 = r8.iterator();
        float r12 = 0.0f;
    L19:
        if (r9.hasNext() == false) goto L24;
        com.bytedance.sdk.component.adexpress.dynamic.vG.so r13 = r9.next();
        if (r13.Wyp().icD().equals("logo-union") == false) goto L19;
        r12 = r13.Wyp().sUS();
        r2 = (((-r12) + r10.yiw()) - r7.yiw()) + r7.Wyp().NB().RKd();
    L24:
        icD(r7);
        if (r12 > (-15.0f)) goto L10;
        r7.sUS(r7.Mxy() - r12);
        r7.Jd(r7.yiw() + r12);
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.vG.so> r14 = r7.qh().iterator();
    L28:
        if (r14.hasNext() == false) goto L10;
        com.bytedance.sdk.component.adexpress.dynamic.vG.so r15 = r14.next();
        r15.Jd(r15.yiw() - r12);
    L23:
        r12 = 0.0f;
        goto L24
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void pvs(View r4) {
        if (r4 != 0) goto L5;
        return;
    L5:
        if ((r4 instanceof ViewGroup) == false) goto L11;
        int r0 = 0;
    L7:
        ViewGroup r1 = (ViewGroup) r4;
        if (r0 >= r1.getChildCount()) goto L11;
        pvs(r1.getChildAt(r0));
        r0 = r0 + 1;
    L11:
        if ((r4 instanceof NB) == false) goto L15;
        ((NB) r4).icD();
        return;
    }

    static /* synthetic */ void pvs(pvs r0) {
        r0.sUS();
    }

    static /* synthetic */ void pvs(pvs r0, com.bytedance.sdk.component.adexpress.dynamic.vG.so r1) {
        r0.pvs(r1);
    }

    private void pvs(com.bytedance.sdk.component.adexpress.dynamic.vG.so r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        List<com.bytedance.sdk.component.adexpress.dynamic.vG.so> r3 = r2.qh();
        if (r3 != null) goto L7;
        return;
    L7:
        if (r3.size() <= 0) goto L21;
        Collections.sort(r3, new AnonymousClass3(this));
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.vG.so> r4 = r3.iterator();
    L11:
        if (r4.hasNext() == false) goto L22;
        com.bytedance.sdk.component.adexpress.dynamic.vG.so r0 = r4.next();
        if (r0 == null) goto L11;
        pvs(r0);
        goto L11
    L22:
        return;
    }

    private void sUS() {
        this.sUS.NB().icD(vG());
        JSONObject r0 = this.sUS.vG();
        if (com.bytedance.sdk.component.adexpress.pvs.icD.icD.pvs(r0) == false) goto L5;
        this.icD.pvs(new AnonymousClass2(this));
        this.icD.pvs(this.sUS);
        return;
    L5:
        if ((this.icD instanceof com.bytedance.sdk.component.adexpress.dynamic.Jd.yiw) == false) goto L7;
        int r1 = 123;
    L8:
        DynamicRootView r2 = this.pvs;
        StringBuilder r3 = new StringBuilder("data null is ");
        if (r0 != null) goto L11;
        boolean r4 = true;
    L12:
        r3.append(r4);
        r2.pvs(r1, r3.toString());
        return;
    L11:
        r4 = false;
        goto L12
    L7:
        r1 = 113;
        goto L8
    }

    private void so() {
        ScheduledFuture<?> r0 = this.yiw;     // Catch: Throwable -> L8
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isCancelled() == true) goto L12;
        this.yiw.cancel(false);     // Catch: Throwable -> L8
        this.yiw = null;     // Catch: Throwable -> L8
        return;
    L12:
        return;
    }

    static /* synthetic */ Ju vG(pvs r0) {
        return r0.sUS;
    }

    static /* synthetic */ void vG(pvs r0, com.bytedance.sdk.component.adexpress.dynamic.vG.so r1) {
        r0.vG(r1);
    }

    private void vG(com.bytedance.sdk.component.adexpress.dynamic.vG.so r5) {
        if (r5 == null) goto L4;
        this.sUS.NB().Jd(vG());
        this.pvs.pvs(r5, vG());     // Catch: Exception -> L12
        return;
    L12:
        e = move-exception;
        if ((this.icD instanceof com.bytedance.sdk.component.adexpress.dynamic.Jd.yiw) == false) goto L16;
        int r0 = TJ.FLAG_FORCESSE3;
    L17:
        this.pvs.pvs(r0, "exception is " + e.getMessage());
        return;
    L16:
        r0 = 118;
        goto L17
    L4:
        if ((this.icD instanceof com.bytedance.sdk.component.adexpress.dynamic.Jd.yiw) == false) goto L6;
        int r6 = 123;
    L7:
        this.pvs.pvs(r6, "layoutUnit is null");
        return;
    L6:
        r6 = 113;
        goto L7
    }

    private boolean yiw() {
        DynamicRootView r0 = this.pvs;
        if (r0 != null) goto L6;
        return false;
    L6:
        if (r0.getChildCount() != 0) goto L8;
        return false;
    L8:
        return true;
    }

    public DynamicRootView Jd() {
        return this.pvs;
    }

    @Override // com.bytedance.sdk.component.adexpress.icD.Jd
    public /* synthetic */ View NB() {
        return pvs();
    }

    public void icD() {
        pvs(pvs());
    }

    public DynamicRootView pvs() {
        return Jd();
    }

    @Override // com.bytedance.sdk.component.adexpress.icD.qh
    public void pvs(View r2, int r3, vG r4) {
        so r0 = this.NB;
        if (r0 == null) goto L6;
        r0.pvs(r2, r3, r4);
        return;
    }

    @Override // com.bytedance.sdk.component.adexpress.icD.qh
    public void pvs(IP r3) {
        if (this.so.get() == false) goto L5;
        return;
    L5:
        this.so.set(true);
        if (r3.vG() == true) goto L8;
    L11:
        this.Jd.pvs(r3.qh(), r3.Wyp());
        return;
    L8:
        if (yiw() == false) goto L11;
        FrameLayout.LayoutParams r0 = new FrameLayout.LayoutParams(-1, -1);
        this.pvs.setLayoutParams(r0);
        this.Jd.pvs(pvs(), r3);
    }

    public void pvs(so r1) {
        this.NB = r1;
    }

    @Override // com.bytedance.sdk.component.adexpress.icD.Jd
    public void pvs(yiw r5) {
        this.Jd = r5;
        int r6 = this.sUS.sUS();
        if (r6 < 0) goto L5;
        this.yiw = com.bytedance.sdk.component.adexpress.Jd.vG.pvs(new RunnableC0205pvs(this, 2), r6, TimeUnit.MILLISECONDS);
        if (Looper.getMainLooper() == Looper.myLooper()) goto L13;
    L16:
        com.bytedance.sdk.component.utils.so.icD().postDelayed(new AnonymousClass1(this), this.sUS.Mxy());
        return;
    L13:
        if (this.sUS.Mxy() > 0) goto L16;
        sUS();
        return;
    L5:
        if ((this.icD instanceof com.bytedance.sdk.component.adexpress.dynamic.Jd.yiw) == false) goto L7;
        int r0 = 127;
    L8:
        this.pvs.pvs(r0, "time is ".concat(String.valueOf(r6)));
        return;
    L7:
        r0 = 117;
        goto L8
    }

    @Override // com.bytedance.sdk.component.adexpress.icD.Jd
    public int vG() {
        if ((this.icD instanceof com.bytedance.sdk.component.adexpress.dynamic.Jd.yiw) == false) goto L6;
        return 3;
    L6:
        return 2;
    }
}
