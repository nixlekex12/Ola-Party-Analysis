package com.bytedance.adsdk.ugeno.component.scroll;

import android.content.Context;
import android.view.View;
import android.widget.ScrollView;

/* JADX INFO: loaded from: classes.dex */
public class pvs extends com.bytedance.adsdk.ugeno.component.pvs<ScrollView> {
    public pvs(Context r1) {
        super(r1);
    }

    public ScrollView cR() {
        UGScrollView r0 = new UGScrollView(this.icD);
        r0.pvs(this);
        return r0;
    }

    @Override // com.bytedance.adsdk.ugeno.component.pvs
    public com.bytedance.adsdk.ugeno.component.pvs.C0197pvs so() {
        return new com.bytedance.adsdk.ugeno.component.frame.pvs.C0196pvs();
    }

    @Override // com.bytedance.adsdk.ugeno.component.icD
    public /* synthetic */ View vG() {
        return cR();
    }
}
