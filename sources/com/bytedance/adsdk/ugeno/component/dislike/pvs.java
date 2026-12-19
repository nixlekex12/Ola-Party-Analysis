package com.bytedance.adsdk.ugeno.component.dislike;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.adsdk.ugeno.component.icD;
import com.bytedance.adsdk.ugeno.icD.so;

/* JADX INFO: loaded from: classes.dex */
public class pvs extends icD<DislikeView> {
    private int ZsW;
    private int ea;
    private int pvs;

    public pvs(Context r1) {
        super(r1);
    }

    @Override // com.bytedance.adsdk.ugeno.component.icD
    public void icD() {
        super.icD();
        ((DislikeView) this.NB).setRadius(this.gA);
        ((DislikeView) this.NB).setStrokeWidth((int) this.sP);
        ((DislikeView) this.NB).setDislikeColor(this.pvs);
        ((DislikeView) this.NB).setStrokeColor(this.gSd);
        ((DislikeView) this.NB).setDislikeWidth(this.ea);
        ((DislikeView) this.NB).setBgColor(this.ZsW);
    }

    public DislikeView pvs() {
        DislikeView r0 = new DislikeView(this.icD);
        r0.pvs(this);
        return r0;
    }

    @Override // com.bytedance.adsdk.ugeno.component.icD
    public void pvs(String r3, String r4) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return;
    L5:
        super.pvs(r3, r4);
        r3.hashCode();
        byte r0 = -1;
        switch(r3.hashCode()) {
            case -991792834: goto L17;
            case -973508703: goto L13;
            case 95494139: goto L9;
            default: goto L20;
        };
    L20:
        switch(r0) {
            case 0: goto L26;
            case 1: goto L24;
            case 2: goto L22;
            default: goto L28;
        };
    L22:
        this.ZsW = com.bytedance.adsdk.ugeno.icD.pvs.pvs(r4);
        return;
    L24:
        this.ea = (int) so.pvs(this.icD, Integer.parseInt(r4));
        return;
    L26:
        this.pvs = com.bytedance.adsdk.ugeno.icD.pvs.pvs(r4);
        return;
    L28:
        return;
    L9:
        if (r3.equals("dislikeFillColor") == false) goto L20;
        r0 = 2;
        goto L20
    L13:
        if (r3.equals("dislikeWidth") == false) goto L20;
        r0 = 1;
        goto L20
    L17:
        if (r3.equals("dislikeColor") == false) goto L20;
        r0 = 0;
        goto L20
    }

    @Override // com.bytedance.adsdk.ugeno.component.icD
    public /* synthetic */ View vG() {
        return pvs();
    }
}
