package com.bytedance.sdk.component.adexpress.dynamic.interact;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget;
import com.bytedance.sdk.component.adexpress.widget.ShakeAnimationView;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class bNS implements so<ShakeAnimationView> {
    private com.bytedance.sdk.component.adexpress.dynamic.vG.yiw Jd;
    private JSONObject Mxy;
    private String NB;
    private Context icD;
    private ShakeAnimationView pvs;
    private int sUS;
    private int so;
    private DynamicBaseWidget vG;
    private int yiw;

    public bNS(Context r1, DynamicBaseWidget r2, com.bytedance.sdk.component.adexpress.dynamic.vG.yiw r3, String r4, int r5, int r6, int r7, JSONObject r8) {
        this.icD = r1;
        this.vG = r2;
        this.Jd = r3;
        this.NB = r4;
        this.sUS = r5;
        this.yiw = r6;
        this.so = r7;
        this.Mxy = r8;
        NB();
    }

    private void NB() {
        final com.bytedance.sdk.component.adexpress.dynamic.NB.pvs r0 = this.vG.getDynamicClickListener();
        new JSONObject().put("convertActionType", 1);     // Catch: Throwable -> L5
    L7:
        if ("16".equals(this.NB) == false) goto L11;
        Context r3 = this.icD;
        ShakeAnimationView r1 = new ShakeAnimationView(r3, com.bytedance.sdk.component.adexpress.vG.pvs.Mxy(r3), this.sUS, this.yiw, this.so, this.Mxy);
        this.pvs = r1;
        if (r1.getShakeLayout() == null) goto L12;
        this.pvs.getShakeLayout().setOnClickListener((View.OnClickListener) r0);
    L12:
        FrameLayout.LayoutParams r2 = new FrameLayout.LayoutParams(-1, -1);
        this.pvs.setGravity(17);
        r2.gravity = 17;
        this.pvs.setLayoutParams(r2);
        this.pvs.setTranslationY(com.bytedance.sdk.component.adexpress.Jd.yiw.pvs(this.icD, this.Jd.Zm()));
        this.pvs.setShakeText(this.Jd.cnN());
        this.pvs.setClipChildren(false);
        this.pvs.setOnShakeViewListener(new AnonymousClass1(this, r0));
        return;
    L11:
        Context r4 = this.icD;
        this.pvs = new ShakeAnimationView(r4, com.bytedance.sdk.component.adexpress.vG.pvs.so(r4), this.sUS, this.yiw, this.so, this.Mxy);
        goto L12
    }

    public ShakeAnimationView Jd() {
        return this.pvs;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.so
    public void icD() {
        this.pvs.clearAnimation();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.so
    public void pvs() {
        this.pvs.pvs();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.so
    public /* synthetic */ ViewGroup vG() {
        return Jd();
    }
}
