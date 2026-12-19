package com.bytedance.adsdk.pvs.icD.vG.pvs;

import java.util.Deque;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes.dex */
public class Mxy extends sUS {
    public Mxy() {
    }

    @Override // com.bytedance.adsdk.pvs.icD.vG.pvs.sUS
    public int pvs(String r7, int r8, Deque<com.bytedance.adsdk.pvs.icD.icD.pvs> r9, com.bytedance.adsdk.pvs.icD.vG.pvs r10) {
        if (')' != pvs(r8, r7)) goto L5;
        LinkedList r11 = new LinkedList();
    L7:
        com.bytedance.adsdk.pvs.icD.icD.pvs r0 = r9.pollFirst();
        if (r0 == null) goto L14;
        if (r0.pvs() == com.bytedance.adsdk.pvs.icD.Jd.icD.pvs) goto L14;
        if (r0.pvs() == com.bytedance.adsdk.pvs.icD.Jd.Jd.pvs) goto L14;
        r11.addFirst(r0);
    L14:
        if (r0 == null) goto L31;
        if (r0.pvs() != com.bytedance.adsdk.pvs.icD.Jd.icD.pvs) goto L28;
        com.bytedance.adsdk.pvs.icD.icD.pvs.Wyp r1 = (com.bytedance.adsdk.pvs.icD.icD.pvs.Wyp) r0;
        LinkedList r2 = new LinkedList();
        LinkedList r3 = new LinkedList();
        Iterator r12 = r11.iterator();
    L19:
        if (r12.hasNext() == false) goto L25;
        com.bytedance.adsdk.pvs.icD.icD.pvs r4 = (com.bytedance.adsdk.pvs.icD.icD.pvs) r12.next();
        if (r4.pvs() == com.bytedance.adsdk.pvs.icD.Jd.Jd.NB) goto L22;
        r3.addLast(r4);
        goto L19
    L22:
        r2.add(com.bytedance.adsdk.pvs.icD.NB.icD.pvs(r3, r7, r8));
        r3.clear();
        goto L19
    L25:
        if (r3.isEmpty() == true) goto L27;
        r2.add(com.bytedance.adsdk.pvs.icD.NB.icD.pvs(r3, r7, r8));
    L27:
        r1.pvs((com.bytedance.adsdk.pvs.icD.icD.pvs[]) r2.toArray(new com.bytedance.adsdk.pvs.icD.icD.pvs[r2.size()]));
        int r13 = r8 + 1;
        r9.push(r1);
        return r13;
    L28:
        r9.push(com.bytedance.adsdk.pvs.icD.NB.icD.pvs(r11, r7, r8));
        return r8 + 1;
    L31:
        throw new IllegalArgumentException(r7.substring(0, r8));
    L5:
        return r10.pvs(r7, r8, r9);
    }
}
