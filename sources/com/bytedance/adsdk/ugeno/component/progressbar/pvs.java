package com.bytedance.adsdk.ugeno.component.progressbar;

import android.content.Context;
import android.view.View;
import com.bytedance.adsdk.ugeno.component.icD;
import com.bytedance.adsdk.ugeno.icD.so;
import com.bytedance.adsdk.ugeno.icD.vG;

/* JADX INFO: loaded from: classes.dex */
public class pvs extends icD<UGProgressBar> {
    private float BSi;
    private int CjQ;
    private String ZsW;
    private float cnN;
    private int ea;
    private int pvs;

    public pvs(Context r1) {
        super(r1);
    }

    @Override // com.bytedance.adsdk.ugeno.component.icD
    public void icD() {
        super.icD();
        ((UGProgressBar) this.NB).setBackgroundColor(this.ea);
        ((UGProgressBar) this.NB).setText(this.ZsW);
        ((UGProgressBar) this.NB).setProgressBgColor(this.ea);
        ((UGProgressBar) this.NB).setProgressColor(this.pvs);
        ((UGProgressBar) this.NB).setTextColor(this.CjQ);
    }

    public UGProgressBar pvs() {
        UGProgressBar r0 = new UGProgressBar(this.icD);
        r0.pvs(this);
        return r0;
    }

    @Override // com.bytedance.adsdk.ugeno.component.icD
    public void pvs(String r3, String r4) {
        super.pvs(r3, r4);
        r3.hashCode();
        byte r1 = -1;
        switch(r3.hashCode()) {
            case -1295741135: goto L26;
            case -1063571914: goto L22;
            case -1003668786: goto L18;
            case -1001078227: goto L14;
            case 3556653: goto L10;
            case 755159350: goto L6;
            default: goto L29;
        };
    L29:
        switch(r1) {
            case 0: goto L41;
            case 1: goto L39;
            case 2: goto L37;
            case 3: goto L35;
            case 4: goto L33;
            case 5: goto L31;
            default: goto L43;
        };
    L31:
        this.pvs = com.bytedance.adsdk.ugeno.icD.pvs.pvs(r4);
        return;
    L33:
        this.ZsW = r4;
        return;
    L35:
        this.cnN = vG.pvs(r4, 0.0f);
        return;
    L37:
        this.BSi = so.pvs(this.icD, r4);
        return;
    L39:
        this.CjQ = com.bytedance.adsdk.ugeno.icD.pvs.pvs(r4);
        return;
    L41:
        this.ea = com.bytedance.adsdk.ugeno.icD.pvs.pvs(r4);
        return;
    L43:
        return;
    L6:
        if (r3.equals("progressColor") == false) goto L29;
        r1 = 5;
        goto L29
    L10:
        if (r3.equals("text") == false) goto L29;
        r1 = 4;
        goto L29
    L14:
        if (r3.equals("progress") == false) goto L29;
        r1 = 3;
        goto L29
    L18:
        if (r3.equals("textSize") == false) goto L29;
        r1 = 2;
        goto L29
    L22:
        if (r3.equals("textColor") == false) goto L29;
        r1 = 1;
        goto L29
    L26:
        if (r3.equals("progressBgColor") == false) goto L29;
        r1 = 0;
        goto L29
    }

    @Override // com.bytedance.adsdk.ugeno.component.icD
    public /* synthetic */ View vG() {
        return pvs();
    }
}
