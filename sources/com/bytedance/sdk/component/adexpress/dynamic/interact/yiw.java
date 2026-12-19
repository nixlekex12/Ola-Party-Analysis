package com.bytedance.sdk.component.adexpress.dynamic.interact;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget;
import com.bytedance.sdk.component.adexpress.widget.ClickSlideUpShakeView;
import com.bytedance.sdk.component.adexpress.widget.ShakeClickView;
import com.bytedance.sdk.component.adexpress.widget.SlideUpView;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class yiw extends cR<ClickSlideUpShakeView> {
    public yiw(Context r7, DynamicBaseWidget r8, com.bytedance.sdk.component.adexpress.dynamic.vG.yiw r9, int r10, int r11, int r12, JSONObject r13) {
        super(r7, r8, r9);
        this.icD = r7;
        this.Jd = r9;
        this.vG = r8;
        pvs(r10, r11, r12, r13, r9);
    }

    private void pvs(int r8, int r9, int r10, JSONObject r11, com.bytedance.sdk.component.adexpress.dynamic.vG.yiw r12) {
        this.pvs = new ClickSlideUpShakeView(this.icD, r8, r9, r10, r11);
        FrameLayout.LayoutParams r13 = new FrameLayout.LayoutParams(-1, (int) com.bytedance.sdk.component.adexpress.Jd.yiw.pvs(this.icD, 300.0f));
        r13.gravity = 81;
        Context r14 = this.icD;
        if (r12.ea() <= 0) goto L6;
        int r15 = r12.ea();
    L9:
        r13.bottomMargin = (int) com.bytedance.sdk.component.adexpress.Jd.yiw.pvs(r14, r15);
        this.pvs.setLayoutParams(r13);
        this.pvs.setClipChildren(false);
        this.pvs.setSlideText(this.Jd.cnN());
        SlideUpView r16 = this.pvs;
        if ((r16 instanceof ClickSlideUpShakeView) == false) goto L15;
        ((ClickSlideUpShakeView) r16).setShakeText(this.Jd.joF());
        final ShakeClickView r17 = ((ClickSlideUpShakeView) this.pvs).getShakeView();
        if (r17 == null) goto L16;
        r17.setOnShakeViewListener(new AnonymousClass1(this, r17));
        r17.setOnClickListener((View.OnClickListener) this.vG.getDynamicClickListener());
        return;
    L16:
        return;
    L15:
        return;
    L6:
        if (com.bytedance.sdk.component.adexpress.Jd.icD() == false) goto L8;
        r15 = 0;
        goto L9
    L8:
        r15 = 120;
        goto L9
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.cR
    protected void Jd() {
    }
}
