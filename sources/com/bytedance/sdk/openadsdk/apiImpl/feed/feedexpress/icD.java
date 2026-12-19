package com.bytedance.sdk.openadsdk.apiImpl.feed.feedexpress;

import android.content.Context;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.apiImpl.feed.so;
import com.bytedance.sdk.openadsdk.core.bNS;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView;
import com.bytedance.sdk.openadsdk.utils.Pj;

/* JADX INFO: loaded from: classes2.dex */
public class icD extends so {
    protected AdSlot Mxy;
    protected NativeExpressView Wyp;
    private boolean kj;
    protected String qh;
    protected final Context so;

    public icD(@NonNull Context r3, cR r4, AdSlot r5) {
        super(r3, r4, 5, true);
        this.qh = "embeded_ad";
        this.icD.so(1);
        this.Jd.pvs(this);
        this.so = r3;
        this.Mxy = r5;
        pvs();
        icD();
    }

    static /* synthetic */ bNS Jd(icD r0) {
        return r0.pvs;
    }

    static /* synthetic */ com.bytedance.sdk.openadsdk.apiImpl.feed.pvs NB(icD r0) {
        return r0.Jd;
    }

    static /* synthetic */ cR icD(icD r0) {
        return r0.icD;
    }

    private void icD() {
        NativeExpressView r0 = this.Wyp;
        if (r0 == null) goto L6;
        r0.setBackupListener(new AnonymousClass1(this));
        return;
    }

    static /* synthetic */ com.bytedance.sdk.openadsdk.apiImpl.feed.pvs pvs(icD r0) {
        return r0.Jd;
    }

    private void pvs(float r2, float r3) {
        int r4 = Pj.icD(this.so, r2);
        int r5 = Pj.icD(this.so, r3);
        ViewGroup.LayoutParams r0 = this.Wyp.getLayoutParams();
        if (r0 != null) goto L5;
        r0 = new ViewGroup.LayoutParams(r4, r5);
    L5:
        r0.width = r4;
        r0.height = r5;
        this.Wyp.setLayoutParams(r0);
    }

    static /* synthetic */ void pvs(icD r0, float r1, float r2) {
        r0.pvs(r1, r2);
    }

    static /* synthetic */ com.bytedance.sdk.openadsdk.apiImpl.feed.pvs sUS(icD r0) {
        return r0.Jd;
    }

    static /* synthetic */ com.bytedance.sdk.openadsdk.apiImpl.feed.pvs vG(icD r0) {
        return r0.Jd;
    }

    static /* synthetic */ boolean yiw(icD r0) {
        return r0.kj;
    }

    public NativeExpressView Jd() {
        return this.Wyp;
    }

    public void NB() {
        NativeExpressView r0 = this.Wyp;
        if (r0 == null) goto L6;
        r0.Mxy();
        return;
    }

    protected void pvs() {
        this.Wyp = new NativeExpressView(this.so, this.icD, this.Mxy, this.qh);
        vG();
    }

    public void pvs(boolean r1) {
        this.kj = r1;
    }

    protected void vG() {
        NativeExpressView r0 = this.Wyp;
        if (r0 == null) goto L6;
        r0.setExpressInteractionListener(new AnonymousClass2(this));
        return;
    }
}
