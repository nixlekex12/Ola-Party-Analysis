package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.Jd.yiw;
import com.bytedance.sdk.component.adexpress.dynamic.vG.so;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DynamicSkipCountDownContainer extends DynamicBaseWidgetImp implements com.bytedance.sdk.component.adexpress.dynamic.vG {
    private int icD;
    private int pvs;
    private int uc;

    public DynamicSkipCountDownContainer(Context r1, DynamicRootView r2, so r3) {
        super(r1, r2, r3);
        setTag(Integer.valueOf(getClickArea()));
        r2.setTimeOutListener(this);
        pvs();
    }

    private void pvs() {
        List<so> r0 = this.Ju.qh();
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.size() <= 0) goto L22;
        Iterator<so> r1 = r0.iterator();
    L9:
        if (r1.hasNext() == false) goto L23;
        so r2 = r1.next();
        if (r2.Wyp().pvs() != 21) goto L14;
        this.pvs = (int) (this.yiw - yiw.pvs(this.qh, r2.so()));
    L14:
        if (r2.Wyp().pvs() != 20) goto L9;
        this.icD = (int) (this.yiw - yiw.pvs(this.qh, r2.so()));
        goto L9
    L23:
        return;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Jd
    public boolean Mxy() {
        setBackground(getBackgroundDrawable());
        setPadding((int) yiw.pvs(com.bytedance.sdk.component.adexpress.Jd.pvs(), this.kj.vG()), (int) yiw.pvs(com.bytedance.sdk.component.adexpress.Jd.pvs(), this.kj.icD()), (int) yiw.pvs(com.bytedance.sdk.component.adexpress.Jd.pvs(), this.kj.Jd()), (int) yiw.pvs(com.bytedance.sdk.component.adexpress.Jd.pvs(), this.kj.pvs()));
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp
    protected FrameLayout.LayoutParams getWidgetLayoutParams() {
        return new FrameLayout.LayoutParams(-2, -2);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int r1, int r2) {
        super.onMeasure(r1, r2);
        if (this.uc != 0) goto L7;
        int r3 = this.icD;
    L5:
        setMeasuredDimension(r3, this.so);
        return;
    L7:
        r3 = this.pvs;
        goto L5
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.vG
    public void pvs(CharSequence r1, boolean r2, int r3, boolean r4) {
        this.uc = r3;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget
    public void sUS() {
        FrameLayout.LayoutParams r0 = new FrameLayout.LayoutParams(-2, -2);
        int r1 = this.Mxy;
        r0.leftMargin = r1;
        r0.topMargin = this.Wyp;
        r0.setMarginStart(r1);
        r0.setMarginEnd(r0.rightMargin);
        setLayoutParams(r0);
    }
}
