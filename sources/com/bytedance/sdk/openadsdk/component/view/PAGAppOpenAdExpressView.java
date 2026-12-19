package com.bytedance.sdk.openadsdk.component.view;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.bykv.vk.openvk.component.video.api.Jd.vG;
import com.bytedance.sdk.component.adexpress.icD.IP;
import com.bytedance.sdk.component.adexpress.icD.Jd;
import com.bytedance.sdk.component.adexpress.icD.Ju;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.core.mnm;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView;
import com.bytedance.sdk.openadsdk.core.ugen.vG.icD;
import com.bytedance.sdk.openadsdk.utils.Pj;
import com.bytedance.sdk.openadsdk.utils.ae;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class PAGAppOpenAdExpressView extends NativeExpressView {
    private vG.pvs Jd;
    private FrameLayout icD;
    boolean pvs;
    private com.bytedance.sdk.openadsdk.component.sUS.pvs vG;

    public PAGAppOpenAdExpressView(@NonNull Context r8, cR r9, AdSlot r10, String r11) {
        super(r8, r9, r10, r11, true, true);
        this.pvs = true;
    }

    static /* synthetic */ void pvs(PAGAppOpenAdExpressView r0, IP r1) {
        r0.vG(r1);
    }

    private void vG(IP r14) {
        if (r14 != null) goto L5;
        return;
    L5:
        if (r14.pvs() != null) goto L7;
        double r2 = r14.sUS();
        double r4 = r14.yiw();
        double r6 = r14.so();
        double r8 = r14.Mxy();
        int r0 = Pj.icD(this.so, (float) r2);
        int r3 = Pj.icD(this.so, (float) r4);
        int r5 = Pj.icD(this.so, (float) r6);
        int r7 = Pj.icD(this.so, (float) r8);
        if (r8 == 0.0d) goto L15;
        if (r6 == 0.0d) goto L15;
    L18:
        if (this.Gp.vG() == 7) goto L20;
    L25:
        FrameLayout.LayoutParams r15 = (FrameLayout.LayoutParams) this.icD.getLayoutParams();
        if (r15 != null) goto L28;
        r15 = new FrameLayout.LayoutParams(r5, r7);
    L28:
        r15.width = r5;
        r15.height = r7;
        r15.topMargin = r3;
        r15.leftMargin = r0;
        r15.setMarginStart(r0);
        r15.setMarginEnd(r15.rightMargin);
        this.icD.setLayoutParams(r15);
        return;
    L20:
        if ((r14 instanceof icD) == false) goto L25;
        FrameLayout r16 = ((icD) r14).mnm();
        if (r16 == null) goto L31;
        FrameLayout.LayoutParams r1 = new FrameLayout.LayoutParams(-1, -1);
        r1.gravity = 17;
        r16.addView(this.icD, r1);
        return;
    L31:
        return;
    L15:
        if (this.Gp.vG() == 7) goto L18;
        return;
    L7:
        if (this.pvs == false) goto L30;
        r14.pvs().setTag(com.bytedance.sdk.component.adexpress.dynamic.pvs.sUS, 1);
        ((FrameLayout) r14.pvs()).removeAllViews();
        FrameLayout r17 = (FrameLayout) r14.pvs();
        this.icD = r17;
        ((FrameLayout.LayoutParams) r17.getLayoutParams()).gravity = 17;
        this.pvs = false;
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.openadsdk.core.nativeexpress.kj
    public void NB() {
        com.bytedance.sdk.openadsdk.component.sUS.pvs r0 = this.vG;
        if (r0 == null) goto L6;
        r0.icD(this);
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView
    public int getDynamicShowType() {
        if (this.Gp != null) goto L7;
        return 1;
    L7:
        return super.getDynamicShowType();
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView
    protected int getRenderTimeout() {
        return com.bytedance.sdk.openadsdk.component.yiw.pvs.pvs(this.qh, mnm.Jd().yiw(String.valueOf(this.qh.yTz())));
    }

    public FrameLayout getVideoFrameLayout() {
        return this.icD;
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.openadsdk.core.nativeexpress.kj
    public void icD() {
        super.icD();
    }

    public void icD(final IP r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        ae.pvs(new AnonymousClass1(this, r2));
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.openadsdk.core.nativeexpress.kj
    public void pvs() {
        com.bytedance.sdk.openadsdk.component.sUS.pvs r0 = this.vG;
        if (r0 == null) goto L6;
        r0.pvs(this);
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.openadsdk.core.nativeexpress.kj
    public void pvs(int r1) {
        super.pvs(r1);
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.openadsdk.core.nativeexpress.kj
    public void pvs(int r1, String r2) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.component.adexpress.icD.so
    public void pvs(View r2, int r3, com.bytedance.sdk.component.adexpress.vG r4) {
        if (r3 == (-1)) goto L9;
        if (r4 == null) goto L9;
        if (r3 != 3) goto L9;
        NB();
        return;
    L9:
        super.pvs(r2, r3, r4);
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.component.adexpress.icD.bNS
    public void pvs(Jd<? extends View> r2, IP r3) {
        this.Gp = r2;
        if (r3 != null) goto L5;
    L7:
        super.pvs(r2, r3);
        return;
    L5:
        if (r3.vG() == false) goto L7;
        icD(r3);
        goto L7
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView
    protected void pvs(Ju.pvs r2) {
        r2.NB(com.bytedance.sdk.openadsdk.component.yiw.pvs.icD());
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView
    protected void pvs(JSONObject r2) {
        cR r0 = this.qh;
        if (r0 != null) goto L5;
        int r1 = 0;
    L6:
        com.bytedance.sdk.openadsdk.component.yiw.pvs.pvs(r2, r1);
        return;
    L5:
        r1 = r0.yTz();
        goto L6
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView
    protected void sUS() {
        this.IP = true;
        this.icD = new FrameLayout(this.so);
        if (com.bytedance.sdk.openadsdk.core.ugen.vG.pvs(this.qh) == true) goto L5;
        addView(this.icD, new FrameLayout.LayoutParams(-1, -1));
    L5:
        super.sUS();
    }

    public void setExpressVideoListenerProxy(vG.pvs r1) {
        this.Jd = r1;
    }

    public void setTopListener(com.bytedance.sdk.openadsdk.component.sUS.pvs r1) {
        this.vG = r1;
    }
}
