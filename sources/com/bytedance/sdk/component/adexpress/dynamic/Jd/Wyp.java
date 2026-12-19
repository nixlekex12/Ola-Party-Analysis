package com.bytedance.sdk.component.adexpress.dynamic.Jd;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class Wyp {
    public static float pvs(float r2) {
        return (float) Math.ceil((r2 * 16.0f) / 16.0f);
    }

    public static List<icD.pvs> pvs(float r13, List<icD.pvs> r14) {
        ArrayList r0 = new ArrayList();
        Iterator<icD.pvs> r15 = r14.iterator();
    L4:
        if (r15.hasNext() == false) goto L6;
        r0.add((icD.pvs) r15.next().clone());
        goto L4
    L6:
        Iterator r16 = r0.iterator();
        int r2 = 0;
        boolean r3 = true;
        int r4 = 0;
        int r5 = 0;
    L8:
        if (r16.hasNext() == false) goto L13;
        icD.pvs r6 = (icD.pvs) r16.next();
        if (r6.icD == true) goto L11;
        r5 = (int) (r5 + r6.pvs);
        r3 = false;
        goto L8
    L11:
        r4 = (int) (r4 + r6.pvs);
        goto L8
    L13:
        if (r3 == true) goto L15;
    L17:
        float r17 = r4;
        if (r13 >= r17) goto L20;
        float r7 = r13 / r17;
    L22:
        if (r13 <= r17) goto L24;
        float r18 = (r13 - r17) / r5;
    L26:
        if (r18 <= 1.0f) goto L41;
        ArrayList r8 = new ArrayList();
        Iterator r9 = r0.iterator();
        boolean r10 = false;
    L29:
        if (r9.hasNext() == false) goto L38;
        icD.pvs r11 = (icD.pvs) r9.next();
        if (r11.icD == true) goto L37;
        float r12 = r11.vG;
        if (r12 == 0.0f) goto L37;
        if ((r11.pvs * r18) <= r12) goto L37;
        r11.pvs = r12;
        r11.icD = true;
        r10 = true;
    L37:
        r8.add(r11);
        goto L29
    L38:
        if (r10 == false) goto L41;
        return pvs(r13, r8);
    L41:
        Iterator r1 = r0.iterator();
        int r19 = 0;
    L43:
        if (r1.hasNext() == false) goto L49;
        icD.pvs r20 = (icD.pvs) r1.next();
        if (r20.icD == false) goto L47;
        float r21 = r20.pvs * r7;
    L48:
        r20.pvs = pvs(r21);
        r19 = (int) (r19 + r20.pvs);
        goto L43
    L47:
        r21 = r20.pvs * r18;
        goto L48
    L49:
        float r110 = r19;
        if (r110 >= r13) goto L65;
        float r111 = r13 - r110;
    L53:
        if (r2 >= r0.size()) goto L65;
        if (r111 <= 0.0f) goto L65;
        icD.pvs r112 = (icD.pvs) r0.get(r2);
        if (r13 < r17) goto L59;
    L60:
        if (r13 <= r17) goto L64;
        if (r112.icD == true) goto L64;
    L63:
        r112.pvs += 0.0625f;
        r111 = r111 - 0.0625f;
    L64:
        r2 = (r2 + 1) % r0.size();
        goto L53
    L59:
        if (r112.icD == true) goto L63;
    L65:
        return r0;
    L24:
        r18 = 0.0f;
        goto L26
    L20:
        r7 = 1.0f;
        goto L22
    L15:
        if (r13 <= r4) goto L17;
        return r0;
    }
}
