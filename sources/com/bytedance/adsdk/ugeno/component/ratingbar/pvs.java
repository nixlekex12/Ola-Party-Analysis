package com.bytedance.adsdk.ugeno.component.ratingbar;

import android.content.Context;
import android.view.View;
import com.bytedance.adsdk.ugeno.component.icD;

/* JADX INFO: loaded from: classes.dex */
public class pvs extends icD<UGRatingBar> {
    private int CjQ;
    private float ZsW;
    private int ea;
    private int pvs;

    public pvs(Context r1) {
        super(r1);
    }

    @Override // com.bytedance.adsdk.ugeno.component.icD
    public void icD() {
        super.icD();
        ((UGRatingBar) this.NB).pvs(this.ZsW, this.pvs, this.CjQ, 5);
    }

    public UGRatingBar pvs() {
        UGRatingBar r0 = new UGRatingBar(this.icD);
        r0.pvs(this);
        return r0;
    }

    @Override // com.bytedance.adsdk.ugeno.component.icD
    public void pvs(String r3, String r4) {
        super.pvs(r3, r4);
        r3.hashCode();
        byte r1 = -1;
        switch(r3.hashCode()) {
            case -1810866385: goto L18;
            case -1804390815: goto L14;
            case 3530753: goto L10;
            case 109264530: goto L6;
            default: goto L21;
        };
    L21:
        switch(r1) {
            case 0: goto L31;
            case 1: goto L29;
            case 2: goto L36;
            case 3: goto L34;
            default: goto L38;
        };
    L29:
        this.ea = com.bytedance.adsdk.ugeno.icD.pvs.pvs(r4);
        return;
    L31:
        this.pvs = com.bytedance.adsdk.ugeno.icD.pvs.pvs(r4);
        return;
    L34:
        this.ZsW = Float.parseFloat(r4);     // Catch: NumberFormatException -> L25
        return;
    L25:
        this.ZsW = 5.0f;
        return;
    L36:
        this.CjQ = Integer.parseInt(r4);     // Catch: NumberFormatException -> L33
        return;
    L39:
        return;
    L38:
        return;
    L6:
        if (r3.equals("score") == false) goto L21;
        r1 = 3;
        goto L21
    L10:
        if (r3.equals("size") == false) goto L21;
        r1 = 2;
        goto L21
    L14:
        if (r3.equals("lowLightColor") == false) goto L21;
        r1 = 1;
        goto L21
    L18:
        if (r3.equals("highLightColor") == false) goto L21;
        r1 = 0;
        goto L21
    }

    @Override // com.bytedance.adsdk.ugeno.component.icD
    public /* synthetic */ View vG() {
        return pvs();
    }
}
