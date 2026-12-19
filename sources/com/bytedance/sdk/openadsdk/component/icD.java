package com.bytedance.sdk.openadsdk.component;

import android.app.Activity;
import android.util.Pair;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.utils.Ju;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.component.view.PAGAppOpenAdExpressView;
import com.bytedance.sdk.openadsdk.core.model.cR;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class icD extends vG {
    private PAGAppOpenAdExpressView Wyp;
    private boolean qh;

    public icD(Activity r1, cR r2, FrameLayout r3, pvs r4, int r5, boolean r6, com.bytedance.sdk.openadsdk.component.so.pvs r7) {
        super(r1, r2, r3, r4, r5, r6, r7);
    }

    static /* synthetic */ void icD(icD r0) {
        super.pvs();
    }

    static /* synthetic */ PAGAppOpenAdExpressView pvs(icD r0) {
        return r0.Wyp;
    }

    static /* synthetic */ void pvs(icD r0, ViewGroup r1) {
        super.pvs(r1);
    }

    static /* synthetic */ boolean pvs(icD r0, boolean r1) {
        r0.qh = r1;
        return r1;
    }

    static /* synthetic */ void vG(icD r0) {
        super.icD();
    }

    @Override // com.bytedance.sdk.openadsdk.component.vG
    public int Jd() {
        return this.Wyp.getDynamicShowType();
    }

    @Override // com.bytedance.sdk.openadsdk.component.vG
    public void icD() {
        this.Wyp.Mxy();
    }

    @Override // com.bytedance.sdk.openadsdk.component.vG
    public JSONObject pvs(JSONObject r3) {
        return this.Wyp.pvs(r3, this.icD);
    }

    @Override // com.bytedance.sdk.openadsdk.component.vG
    public void pvs() {
        com.bytedance.sdk.openadsdk.core.nativeexpress.yiw r0 = com.bytedance.sdk.openadsdk.component.pvs.icD.pvs(this.icD, this.pvs, this.Mxy, this.Wyp);
        this.Wyp.setClickListener(r0);
        com.bytedance.sdk.openadsdk.core.nativeexpress.sUS r1 = com.bytedance.sdk.openadsdk.component.pvs.icD.icD(this.icD, this.pvs, this.Mxy, this.Wyp);
        this.Wyp.setClickCreativeListener(r1);
        r1.pvs(new AnonymousClass2(this));
        this.Wyp.setBackupListener(new AnonymousClass3(this));
    }

    @Override // com.bytedance.sdk.openadsdk.component.vG
    public void pvs(int r3, int r4, boolean r5) {
        if (this.qh == false) goto L6;
        super.pvs(r3, r4, r5);
        return;
    L6:
        this.Wyp.pvs(String.valueOf(r3), r4, 0, r5);
    }

    @Override // com.bytedance.sdk.openadsdk.component.vG
    public void pvs(ViewGroup r5) {
        Pair<Float, Float> r6 = com.bytedance.sdk.openadsdk.core.nativeexpress.pvs.pvs.pvs(this.pvs.getWindow(), this.yiw);
        AdSlot r7 = new AdSlot.Builder().setCodeId(String.valueOf(this.icD.yTz())).setExpressViewAcceptedSize(((Float) r6.first).floatValue(), ((Float) r6.second).floatValue()).build();
        if (Ju.Jd() == false) goto L7;
        cR.pvs r0 = this.icD.gSd();
        if (r0 == null) goto L7;
        new StringBuilder("tryDynamicNative: id is ").append(r0.NB());
    L7:
        PAGAppOpenAdExpressView r1 = new PAGAppOpenAdExpressView(this.pvs, this.icD, r7, "open_ad");
        this.Wyp = r1;
        r1.setTopListener(this.NB);
        this.Wyp.setExpressVideoListenerProxy(this.NB);
        this.Wyp.setExpressInteractionListener(new AnonymousClass1(this));
        this.icD.so(1);
        this.Jd.addView(this.Wyp, new FrameLayout.LayoutParams(-1, -1));
    }

    @Override // com.bytedance.sdk.openadsdk.component.vG
    public void vG() {
        super.vG();
        PAGAppOpenAdExpressView r0 = this.Wyp;
        if (r0 == null) goto L6;
        r0.qh();
        return;
    }
}
