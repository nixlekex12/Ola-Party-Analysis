package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.Jd.sUS;
import com.bytedance.sdk.component.adexpress.Jd.yiw;
import com.bytedance.sdk.component.adexpress.dynamic.vG.so;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DynamicTimeOuterContainerWidgetImp extends DynamicBaseWidgetImp implements com.bytedance.sdk.component.adexpress.dynamic.vG {
    private boolean OT;
    boolean icD;
    int pvs;
    private int rCZ;
    private int uc;

    public DynamicTimeOuterContainerWidgetImp(Context r1, DynamicRootView r2, so r3) {
        super(r1, r2, r3);
        setTag(Integer.valueOf(getClickArea()));
        pvs();
        r2.setTimeOutListener(this);
        if (r2.getRenderRequest() != null) goto L5;
        return;
    L5:
        if (r2.getRenderRequest().dyT() == true) goto L12;
        View r4 = this.bNS;
        if (r4 == null) goto L9;
        r4.setVisibility(8);
    L9:
        setVisibility(8);
        return;
    }

    private void pvs() {
        List<so> r0 = this.Ju.qh();
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.size() <= 0) goto L22;
        Iterator<so> r1 = r0.iterator();
    L9:
        if (r1.hasNext() == false) goto L16;
        so r2 = r1.next();
        if (TextUtils.equals("skip-with-time-skip-btn", r2.Wyp().icD()) == false) goto L9;
        int r3 = 0;
        if (com.bytedance.sdk.component.adexpress.Jd.icD() == false) goto L15;
        r3 = r2.Ju();
    L15:
        int r4 = (int) yiw.pvs(this.qh, r2.so() + r3);
        this.uc = r4;
        this.pvs = this.yiw - r4;
    L16:
        this.rCZ = this.yiw - this.pvs;
        return;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Jd
    public boolean Mxy() {
        if (sUS.icD(this.IP.getRenderRequest().Jd()) == false) goto L5;
        return true;
    L5:
        super.Mxy();
        setPadding((int) yiw.pvs(com.bytedance.sdk.component.adexpress.Jd.pvs(), this.kj.vG()), (int) yiw.pvs(com.bytedance.sdk.component.adexpress.Jd.pvs(), this.kj.icD()), (int) yiw.pvs(com.bytedance.sdk.component.adexpress.Jd.pvs(), this.kj.Jd()), (int) yiw.pvs(com.bytedance.sdk.component.adexpress.Jd.pvs(), this.kj.pvs()));
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp
    protected FrameLayout.LayoutParams getWidgetLayoutParams() {
        return new FrameLayout.LayoutParams(-2, -2);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int r2, int r3) {
        super.onMeasure(r2, r3);
        if (this.OT == false) goto L10;
        if (this.kj == null) goto L10;
        int r4 = (this.uc + ((int) yiw.pvs(com.bytedance.sdk.component.adexpress.Jd.pvs(), this.kj.vG()))) + ((int) yiw.pvs(com.bytedance.sdk.component.adexpress.Jd.pvs(), this.kj.Jd()));
    L7:
        setMeasuredDimension(r4, this.so);
        return;
    L10:
        if (this.icD == false) goto L12;
        r4 = this.yiw;
        goto L7
    L12:
        r4 = this.pvs;
        goto L7
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.vG
    public void pvs(CharSequence r1, boolean r2, int r3, boolean r4) {
        if (r4 == true) goto L4;
    L7:
        if (r2 == true) goto L9;
    L11:
        this.icD = r2;
        return;
    L9:
        if (this.icD == r2) goto L11;
        this.icD = r2;
        sUS();
        goto L11
    L4:
        if (this.OT == r4) goto L7;
        this.OT = r4;
        sUS();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget
    public void sUS() {
        FrameLayout.LayoutParams r0 = new FrameLayout.LayoutParams(-2, -2);
        if (this.icD == false) goto L5;
        int r1 = this.Mxy;
    L6:
        r0.leftMargin = r1;
        if (this.OT == false) goto L12;
        if (this.kj == null) goto L12;
        r0.leftMargin = ((this.Mxy + this.rCZ) - ((int) yiw.pvs(com.bytedance.sdk.component.adexpress.Jd.pvs(), this.kj.vG()))) - ((int) yiw.pvs(com.bytedance.sdk.component.adexpress.Jd.pvs(), this.kj.Jd()));
    L12:
        if (com.bytedance.sdk.component.adexpress.Jd.icD() == false) goto L14;
        int r2 = this.Wyp - ((int) yiw.pvs(com.bytedance.sdk.component.adexpress.Jd.pvs(), this.kj.icD()));
    L15:
        r0.topMargin = r2;
        r0.setMarginStart(r0.leftMargin);
        r0.setMarginEnd(r0.rightMargin);
        setLayoutParams(r0);
        return;
    L14:
        r2 = this.Wyp;
        goto L15
    L5:
        r1 = this.Mxy + this.rCZ;
        goto L6
    }
}
