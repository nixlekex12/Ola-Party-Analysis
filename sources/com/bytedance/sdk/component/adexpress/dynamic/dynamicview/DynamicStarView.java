package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.Jd.yiw;
import com.bytedance.sdk.component.adexpress.dynamic.vG.so;
import com.bytedance.sdk.component.adexpress.widget.TTRatingBar2;

/* JADX INFO: loaded from: classes.dex */
public class DynamicStarView extends DynamicBaseWidgetImp {
    private int pvs;

    public DynamicStarView(Context r1, DynamicRootView r2, so r3) {
        super(r1, r2, r3);
        TTRatingBar2 r4 = new TTRatingBar2(r1, null);
        this.bNS = r4;
        r4.setTag(Integer.valueOf(getClickArea()));
        addView(this.bNS, getWidgetLayoutParams());
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Jd
    public boolean Mxy() {
        super.Mxy();
        double r0 = this.kj.Ju();
        if (com.bytedance.sdk.component.adexpress.Jd.icD() == false) goto L17;
        if (r0 >= 0.0d) goto L7;
    L14:
        this.bNS.setVisibility(8);
        return true;
    L7:
        if (r0 > 5.0d) goto L14;
        DynamicRootView r2 = this.IP;
        if (r2 == null) goto L17;
        if (r2.getRenderRequest() == null) goto L17;
        if (this.IP.getRenderRequest().Wyp() != 4) goto L14;
    L17:
        if (r0 >= 0.0d) goto L19;
    L22:
        double r9 = 5.0d;
    L23:
        this.bNS.setVisibility(0);
        ((TTRatingBar2) this.bNS).pvs(r9, this.kj.yiw(), (int) this.kj.NB(), (((int) yiw.pvs(this.qh, this.kj.icD())) + ((int) yiw.pvs(this.qh, this.kj.pvs()))) + ((int) yiw.pvs(this.qh, this.kj.NB())));
        return true;
    L19:
        if (r0 > 5.0d) goto L22;
        r9 = r0;
        goto L23
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp
    protected FrameLayout.LayoutParams getWidgetLayoutParams() {
        int r0 = (int) ((yiw.pvs(com.bytedance.sdk.component.adexpress.Jd.pvs(), this.kj.NB()) * 5.0f) + yiw.pvs(com.bytedance.sdk.component.adexpress.Jd.pvs(), this.kj.vG() + yiw.pvs(com.bytedance.sdk.component.adexpress.Jd.pvs(), this.kj.Jd())));
        if (this.yiw > r0) goto L5;
    L7:
        this.yiw = r0;
        return new FrameLayout.LayoutParams(this.yiw, this.so);
    L5:
        if (4 != this.kj.so()) goto L7;
        this.pvs = (this.yiw - r0) / 2;
        goto L7
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget
    public void sUS() {
        FrameLayout.LayoutParams r0 = new FrameLayout.LayoutParams(this.yiw, this.so);
        r0.topMargin = this.Wyp;
        int r1 = this.Mxy + this.pvs;
        r0.leftMargin = r1;
        r0.setMarginStart(r1);
        r0.setMarginEnd(r0.rightMargin);
        setLayoutParams(r0);
    }
}
