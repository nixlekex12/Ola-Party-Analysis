package com.bytedance.adsdk.ugeno.component.pvs;

import android.content.Context;
import com.bytedance.adsdk.ugeno.component.frame.UGFrameLayout;

/* JADX INFO: loaded from: classes.dex */
public abstract class pvs extends com.bytedance.adsdk.ugeno.component.pvs<UGFrameLayout> {
    public pvs(Context r1) {
        super(r1);
    }

    @Override // com.bytedance.adsdk.ugeno.component.pvs, com.bytedance.adsdk.ugeno.component.icD
    public void icD() {
        super.icD();
    }

    @Override // com.bytedance.adsdk.ugeno.component.icD
    public void pvs(String r3, String r4) {
        super.pvs(r3, r4);
        r3.hashCode();
        byte r1 = -1;
        switch(r3.hashCode()) {
            case -411339735: goto L22;
            case 1139576207: goto L18;
            case 1302043440: goto L14;
            case 1479592233: goto L10;
            case 1708332410: goto L6;
            default: goto L25;
        };
    L25:
        switch(r1) {
            case 0: goto L27;
            case 1: goto L27;
            case 2: goto L27;
            case 3: goto L27;
            case 4: goto L27;
            default: goto L29;
        };
    L27:
        icD(r3, r4);
        return;
    L29:
        return;
    L6:
        if (r3.equals("onVideoPause") == false) goto L25;
        r1 = 4;
        goto L25
    L10:
        if (r3.equals("onVideoResume") == false) goto L25;
        r1 = 3;
        goto L25
    L14:
        if (r3.equals("onVideoPlay") == false) goto L25;
        r1 = 2;
        goto L25
    L18:
        if (r3.equals("onVideoFinish") == false) goto L25;
        r1 = 1;
        goto L25
    L22:
        if (r3.equals("onVideoProgress") == false) goto L25;
        r1 = 0;
        goto L25
    }
}
