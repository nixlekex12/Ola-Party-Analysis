package com.bytedance.sdk.openadsdk.core.yiw.pvs.pvs;

import android.content.Context;
import android.text.TextUtils;
import java.io.IOException;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes2.dex */
public class icD {
    public static com.bytedance.sdk.openadsdk.core.yiw.pvs pvs(Context r10, XmlPullParser r11, List<com.bytedance.sdk.openadsdk.core.yiw.icD.vG> r12, int r13, double r14) throws IOException, XmlPullParserException {
        r11.require(2, NB.yiw, "InLine");
        com.bytedance.sdk.openadsdk.core.yiw.pvs r0 = new com.bytedance.sdk.openadsdk.core.yiw.pvs();
    L4:
        if (r11.next() != 3) goto L11;
        if ("InLine".equals(r11.getName()) == false) goto L11;
        r0.pvs().Wyp(r12);
        return r0;
    L11:
        if (r11.getEventType() != 2) goto L4;
        String r3 = r11.getName();
        r3.hashCode();
        byte r4 = -1;
        switch(r3.hashCode()) {
            case -2077435339: goto L40;
            case -1692490108: goto L36;
            case -56677412: goto L32;
            case 67232232: goto L28;
            case 184043572: goto L24;
            case 501930965: goto L20;
            case 2114088489: goto L16;
            default: goto L43;
        };
    L43:
        switch(r4) {
            case 0: goto L72;
            case 1: goto L59;
            case 2: goto L57;
            case 3: goto L56;
            case 4: goto L48;
            case 5: goto L46;
            case 6: goto L45;
            default: goto L63;
        };
    L46:
        r0.pvs(NB.icD(r11, r3));
    L48:
        if (r11.getEventType() == 3) goto L50;
    L51:
        r11.next();
        if (r11.getEventType() != 2) goto L48;
        if ("AdVerifications".equals(r11.getName()) == false) goto L48;
        r0.pvs(Jd.pvs(r11));
        goto L48
    L50:
        if ("Extensions".equals(r11.getName()) == true) goto L4;
    L56:
        r12.addAll(NB.pvs(r11, r3));
        goto L4
    L57:
        r0.icD(NB.icD(r11, r3));
        goto L4
    L59:
        if (TextUtils.isEmpty(r0.yiw()) == true) goto L65;
        if (r0.vG() != null) goto L63;
    L65:
        if (r11.next() == 3) goto L4;
        if (r11.getEventType() != 2) goto L65;
        if ("Creative".equals(r11.getName()) == true) goto L70;
        NB.pvs(r11);
        goto L65
    L70:
        pvs(r10, r11, r0, r13, r14);
        goto L65
    L72:
        r0.pvs(Jd.pvs(r11));
    L63:
        NB.pvs(r11);
        goto L4
    L45:
        r0.pvs().pvs(NB.pvs(r11, r3));
        goto L4
    L16:
        if (r3.equals("Impression") == false) goto L43;
        r4 = 6;
        goto L43
    L20:
        if (r3.equals("AdTitle") == false) goto L43;
        r4 = 5;
        goto L43
    L24:
        if (r3.equals("Extensions") == false) goto L43;
        r4 = 4;
        goto L43
    L28:
        if (r3.equals("Error") == false) goto L43;
        r4 = 3;
        goto L43
    L32:
        if (r3.equals("Description") == false) goto L43;
        r4 = 2;
        goto L43
    L36:
        if (r3.equals("Creatives") == false) goto L43;
        r4 = 1;
        goto L43
    L40:
        if (r3.equals("AdVerifications") == false) goto L43;
        r4 = 0;
        goto L43
    }

    public static void pvs(Context r2, XmlPullParser r3, com.bytedance.sdk.openadsdk.core.yiw.pvs r4, int r5, double r6) throws IOException, XmlPullParserException {
    L3:
        if (r3.next() == 3) goto L17;
        if (r3.getEventType() != 2) goto L3;
        if ("Linear".equals(r3.getName()) == false) goto L12;
        if (TextUtils.isEmpty(r4.yiw()) == false) goto L12;
        vG.pvs(r3, r4, r5, r6);
    L12:
        if ("CompanionAds".equals(r3.getName()) == false) goto L16;
        if (r4.vG() != null) goto L16;
        r4.pvs(pvs.pvs(r2, r3));
    L16:
        NB.pvs(r3);
        goto L3
    }
}
