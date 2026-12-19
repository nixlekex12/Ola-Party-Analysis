package com.bytedance.adsdk.lottie.NB;

import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
class so {
    static com.bytedance.adsdk.lottie.vG.icD.vG pvs(JsonReader r6, com.bytedance.adsdk.lottie.sUS r7) throws IOException {
        r6.beginObject();
        byte r0 = 2;
        int r1 = 2;
    L3:
        com.bytedance.adsdk.lottie.vG.icD.vG r3 = null;
        if (r6.hasNext() == false) goto L12;
        String r2 = r6.nextName();
        r2.hashCode();
        if (r2.equals("d") == false) goto L8;
        r1 = r6.nextInt();
        goto L3
    L8:
        if (r2.equals("ty") == true) goto L10;
        r6.skipValue();
        goto L3
    L10:
        String r4 = r6.nextString();
    L13:
        if (r4 != null) goto L16;
        return null;
    L16:
        switch(r4.hashCode()) {
            case 3239: goto L70;
            case 3270: goto L66;
            case 3295: goto L63;
            case 3307: goto L59;
            case 3308: goto L55;
            case 3488: goto L51;
            case 3633: goto L47;
            case 3634: goto L43;
            case 3646: goto L39;
            case 3669: goto L35;
            case 3679: goto L31;
            case 3681: goto L27;
            case 3705: goto L23;
            case 3710: goto L19;
            default: goto L17;
        };
    L17:
        r0 = -1;
    L73:
        switch(r0) {
            case 0: goto L88;
            case 1: goto L87;
            case 2: goto L86;
            case 3: goto L85;
            case 4: goto L84;
            case 5: goto L83;
            case 6: goto L82;
            case 7: goto L81;
            case 8: goto L80;
            case 9: goto L79;
            case 10: goto L78;
            case 11: goto L77;
            case 12: goto L76;
            case 13: goto L75;
            default: goto L90;
        };
    L75:
        r3 = vG.pvs(r6, r7);
        goto L90
    L76:
        r3 = jhZ.pvs(r6, r7);
        goto L90
    L77:
        r3 = OhP.pvs(r6, r7);
        goto L90
    L78:
        r3 = ae.pvs(r6, r7, r1);
        goto L90
    L79:
        r3 = od.pvs(r6, r7);
        goto L90
    L80:
        r3 = jlb.pvs(r6, r7);
        goto L90
    L81:
        r3 = Pj.pvs(r6, r7);
        goto L90
    L82:
        r3 = gA.pvs(r6, r7);
        goto L90
    L83:
        r3 = dyT.pvs(r6);
        r7.pvs("Animation contains merge paths. Merge paths are only supported on KitKat+ and must be manually enabled by calling enableMergePathsForKitKatAndAbove().");
        goto L90
    L84:
        r3 = vA.pvs(r6, r7);
        goto L90
    L85:
        r3 = qD.pvs(r6, r7);
        goto L90
    L86:
        r3 = mnm.pvs(r6, r7);
        goto L90
    L87:
        r3 = gSd.pvs(r6, r7);
        goto L90
    L88:
        r3 = sUS.pvs(r6, r7, r1);
    L90:
        if (r6.hasNext() == false) goto L92;
        r6.skipValue();
        goto L90
    L92:
        r6.endObject();
        return r3;
    L19:
        if (r4.equals("tr") == false) goto L17;
        r0 = 13;
        goto L73
    L23:
        if (r4.equals("tm") == false) goto L17;
        r0 = 12;
        goto L73
    L27:
        if (r4.equals("st") == false) goto L17;
        r0 = 11;
        goto L73
    L31:
        if (r4.equals("sr") == false) goto L17;
        r0 = 10;
        goto L73
    L35:
        if (r4.equals("sh") == false) goto L17;
        r0 = 9;
        goto L73
    L39:
        if (r4.equals("rp") == false) goto L17;
        r0 = 8;
        goto L73
    L43:
        if (r4.equals("rd") == false) goto L17;
        r0 = 7;
        goto L73
    L47:
        if (r4.equals("rc") == false) goto L17;
        r0 = 6;
        goto L73
    L51:
        if (r4.equals("mm") == false) goto L17;
        r0 = 5;
        goto L73
    L55:
        if (r4.equals("gs") == false) goto L17;
        r0 = 4;
        goto L73
    L59:
        if (r4.equals("gr") == false) goto L17;
        r0 = 3;
        goto L73
    L63:
        if (r4.equals("gf") == true) goto L73;
    L66:
        if (r4.equals("fl") == false) goto L17;
        r0 = 1;
        goto L73
    L70:
        if (r4.equals("el") == false) goto L17;
        r0 = 0;
        goto L73
    L12:
        r4 = null;
        goto L13
    }
}
