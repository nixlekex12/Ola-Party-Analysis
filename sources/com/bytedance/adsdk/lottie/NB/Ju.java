package com.bytedance.adsdk.lottie.NB;

import android.util.JsonReader;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
class Ju {
    static com.bytedance.adsdk.lottie.vG.Jd pvs(JsonReader r12, com.bytedance.adsdk.lottie.sUS r13) throws IOException {
        ArrayList r1 = new ArrayList();
        r12.beginObject();
        String r9 = null;
        String r10 = null;
        double r5 = 0.0d;
        double r7 = 0.0d;
        char r2 = 0;
    L4:
        if (r12.hasNext() == false) goto L51;
        String r0 = r12.nextName();
        r0.hashCode();
        byte r3 = -1;
        switch(r0.hashCode()) {
            case -1866931350: goto L29;
            case 119: goto L25;
            case 3173: goto L21;
            case 3076010: goto L17;
            case 3530753: goto L13;
            case 109780401: goto L9;
            default: goto L32;
        };
    L32:
        switch(r3) {
            case 0: goto L50;
            case 1: goto L49;
            case 2: goto L48;
            case 3: goto L36;
            case 4: goto L35;
            case 5: goto L34;
            default: goto L33;
        };
    L34:
        r9 = r12.nextString();
        goto L4
    L35:
        r5 = r12.nextDouble();
        goto L4
    L36:
        r12.beginObject();
    L38:
        if (r12.hasNext() == false) goto L47;
        if ("shapes".equals(r12.nextName()) == true) goto L41;
        r12.skipValue();
        goto L38
    L41:
        r12.beginArray();
    L43:
        if (r12.hasNext() == false) goto L45;
        r1.add((com.bytedance.adsdk.lottie.vG.icD.mnm) so.pvs(r12, r13));
        goto L43
    L45:
        r12.endArray();
        goto L38
    L47:
        r12.endObject();
        goto L4
    L48:
        r2 = r12.nextString().charAt(0);
        goto L4
    L49:
        r7 = r12.nextDouble();
        goto L4
    L50:
        r10 = r12.nextString();
        goto L4
    L33:
        r12.skipValue();
        goto L4
    L9:
        if (r0.equals("style") == false) goto L32;
        r3 = 5;
        goto L32
    L13:
        if (r0.equals("size") == false) goto L32;
        r3 = 4;
        goto L32
    L17:
        if (r0.equals(RemoteMessageConst.DATA) == false) goto L32;
        r3 = 3;
        goto L32
    L21:
        if (r0.equals("ch") == false) goto L32;
        r3 = 2;
        goto L32
    L25:
        if (r0.equals("w") == false) goto L32;
        r3 = 1;
        goto L32
    L29:
        if (r0.equals("fFamily") == false) goto L32;
        r3 = 0;
        goto L32
    L51:
        r12.endObject();
        return new com.bytedance.adsdk.lottie.vG.Jd(r1, r2, r5, r7, r9, r10);
    }
}
