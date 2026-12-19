package com.bytedance.adsdk.lottie.NB;

import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class qh {
    private com.bytedance.adsdk.lottie.vG.pvs.icD Jd;
    private com.bytedance.adsdk.lottie.vG.pvs.icD NB;
    private com.bytedance.adsdk.lottie.vG.pvs.icD icD;
    private com.bytedance.adsdk.lottie.vG.pvs.pvs pvs;
    private com.bytedance.adsdk.lottie.vG.pvs.icD vG;

    public qh() {
    }

    private void icD(JsonReader r5, com.bytedance.adsdk.lottie.sUS r6) throws IOException {
        r5.beginObject();
        String r0 = "";
    L4:
        if (r5.hasNext() == false) goto L41;
        String r1 = r5.nextName();
        r1.hashCode();
        if (r1.equals("v") == false) goto L8;
        r0.hashCode();
        byte r2 = -1;
        switch(r0.hashCode()) {
            case 353103893: goto L31;
            case 397447147: goto L27;
            case 1041377119: goto L23;
            case 1379387491: goto L19;
            case 1383710113: goto L15;
            default: goto L34;
        };
    L34:
        switch(r2) {
            case 0: goto L40;
            case 1: goto L39;
            case 2: goto L38;
            case 3: goto L37;
            case 4: goto L36;
            default: goto L9;
        };
    L36:
        this.NB = Jd.pvs(r5, r6);
        goto L4
    L37:
        this.pvs = Jd.yiw(r5, r6);
        goto L4
    L38:
        this.vG = Jd.pvs(r5, r6, false);
        goto L4
    L39:
        this.icD = Jd.pvs(r5, r6, false);
        goto L4
    L40:
        this.Jd = Jd.pvs(r5, r6);
    L9:
        r5.skipValue();
        goto L4
    L15:
        if (r0.equals("Softness") == false) goto L34;
        r2 = 4;
        goto L34
    L19:
        if (r0.equals("Shadow Color") == false) goto L34;
        r2 = 3;
        goto L34
    L23:
        if (r0.equals("Direction") == false) goto L34;
        r2 = 2;
        goto L34
    L27:
        if (r0.equals("Opacity") == false) goto L34;
        r2 = 1;
        goto L34
    L31:
        if (r0.equals("Distance") == false) goto L34;
        r2 = 0;
        goto L34
    L8:
        if (r1.equals("nm") == false) goto L9;
        r0 = r5.nextString();
        goto L4
    L41:
        r5.endObject();
    }

    Wyp pvs(JsonReader r8, com.bytedance.adsdk.lottie.sUS r9) throws IOException {
    L3:
        if (r8.hasNext() == false) goto L12;
        String r0 = r8.nextName();
        r0.hashCode();
        if (r0.equals("ef") == false) goto L6;
        r8.beginArray();
    L9:
        if (r8.hasNext() == false) goto L11;
        icD(r8, r9);
        goto L9
    L11:
        r8.endArray();
        goto L3
    L6:
        r8.skipValue();
        goto L3
    L12:
        com.bytedance.adsdk.lottie.vG.pvs.pvs r2 = this.pvs;
        if (r2 == null) goto L24;
        com.bytedance.adsdk.lottie.vG.pvs.icD r3 = this.icD;
        if (r3 == null) goto L33;
        com.bytedance.adsdk.lottie.vG.pvs.icD r4 = this.vG;
        if (r4 == null) goto L34;
        com.bytedance.adsdk.lottie.vG.pvs.icD r5 = this.Jd;
        if (r5 == null) goto L35;
        com.bytedance.adsdk.lottie.vG.pvs.icD r6 = this.NB;
        if (r6 != null) goto L23;
        return null;
    L23:
        return new Wyp(r2, r3, r4, r5, r6);
    L35:
        return null;
    L34:
        return null;
    L33:
        return null;
    L24:
        return null;
    }
}
