package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.component.adexpress.Jd.yiw;
import com.bytedance.sdk.component.adexpress.dynamic.vG.so;
import com.bytedance.sdk.component.adexpress.widget.DislikeView;

/* JADX INFO: loaded from: classes.dex */
public class DynamicDislike extends DynamicBaseWidgetImp {
    public DynamicDislike(Context r1, DynamicRootView r2, so r3) {
        super(r1, r2, r3);
        DislikeView r4 = new DislikeView(r1);
        this.bNS = r4;
        r4.setTag(3);
        addView(this.bNS, getWidgetLayoutParams());
        r2.setDislikeView(this.bNS);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Jd
    public boolean Mxy() {
        super.Mxy();
        int r0 = (int) yiw.pvs(this.qh, this.kj.vA());
        View r1 = this.bNS;
        if ((r1 instanceof DislikeView) == false) goto L7;
        ((DislikeView) r1).setRadius((int) yiw.pvs(this.qh, this.kj.bNS()));
        ((DislikeView) this.bNS).setStrokeWidth(r0);
        ((DislikeView) this.bNS).setStrokeColor(this.kj.mnm());
        ((DislikeView) this.bNS).setBgColor(this.kj.Gp());
        ((DislikeView) this.bNS).setDislikeColor(this.kj.yiw());
        ((DislikeView) this.bNS).setDislikeWidth((int) yiw.pvs(this.qh, 1.0f));
        return true;
    L7:
        return true;
    }
}
