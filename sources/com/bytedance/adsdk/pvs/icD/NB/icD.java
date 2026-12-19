package com.bytedance.adsdk.pvs.icD.NB;

import com.bytedance.adsdk.pvs.icD.Jd.vG;
import com.bytedance.adsdk.pvs.icD.icD.pvs.IP;
import com.bytedance.adsdk.pvs.icD.icD.pvs.Jd;
import com.bytedance.adsdk.pvs.icD.icD.pvs.Ju;
import com.bytedance.adsdk.pvs.icD.icD.pvs.Mxy;
import com.bytedance.adsdk.pvs.icD.icD.pvs.NB;
import com.bytedance.adsdk.pvs.icD.icD.pvs.cR;
import com.bytedance.adsdk.pvs.icD.icD.pvs.kj;
import com.bytedance.adsdk.pvs.icD.icD.pvs.qh;
import com.bytedance.adsdk.pvs.icD.icD.pvs.sUS;
import com.bytedance.adsdk.pvs.icD.icD.pvs.so;
import com.bytedance.adsdk.pvs.icD.icD.pvs.vA;
import com.bytedance.adsdk.pvs.icD.icD.pvs.zM;
import java.util.Deque;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class icD {

    /* JADX INFO: renamed from: com.bytedance.adsdk.pvs.icD.NB.icD$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] pvs = null;

        static {
            int[] r0 = new int[vG.values().length];
            pvs = r0;
            r0[vG.kj.ordinal()] = 1;     // Catch: NoSuchFieldError -> L17
        L34:
            pvs[vG.qh.ordinal()] = 2;     // Catch: NoSuchFieldError -> L18
        L40:
            pvs[vG.IP.ordinal()] = 3;     // Catch: NoSuchFieldError -> L19
        L54:
            pvs[vG.Ju.ordinal()] = 4;     // Catch: NoSuchFieldError -> L20
        L36:
            pvs[vG.bNS.ordinal()] = 5;     // Catch: NoSuchFieldError -> L21
        L42:
            pvs[vG.NB.ordinal()] = 6;     // Catch: NoSuchFieldError -> L22
        L46:
            pvs[vG.Wyp.ordinal()] = 7;     // Catch: NoSuchFieldError -> L23
        L50:
            pvs[vG.sUS.ordinal()] = 8;     // Catch: NoSuchFieldError -> L24
        L32:
            pvs[vG.yiw.ordinal()] = 9;     // Catch: NoSuchFieldError -> L25
        L38:
            pvs[vG.Mxy.ordinal()] = 10;     // Catch: NoSuchFieldError -> L26
        L44:
            pvs[vG.so.ordinal()] = 11;     // Catch: NoSuchFieldError -> L27
        L48:
            pvs[vG.vG.ordinal()] = 12;     // Catch: NoSuchFieldError -> L28
        L30:
            pvs[vG.Jd.ordinal()] = 13;     // Catch: NoSuchFieldError -> L29
            return;
        }
    }

    private static Deque<com.bytedance.adsdk.pvs.icD.icD.pvs> icD(List<com.bytedance.adsdk.pvs.icD.icD.pvs> r6, String r7, int r8) {
        LinkedList r0 = new LinkedList(r6);
        int r9 = 5;
    L3:
        if (r9 <= 0) goto L22;
        LinkedList r1 = new LinkedList();
        Iterator r2 = r0.iterator();
    L6:
        if (r2.hasNext() == false) goto L21;
        com.bytedance.adsdk.pvs.icD.icD.pvs r3 = (com.bytedance.adsdk.pvs.icD.icD.pvs) r2.next();
        if (r1.isEmpty() == true) goto L20;
        if (vG.pvs(((com.bytedance.adsdk.pvs.icD.icD.pvs) r1.peekLast()).pvs()) == false) goto L20;
        if (((vG) ((com.bytedance.adsdk.pvs.icD.icD.pvs) r1.peekLast()).pvs()).icD() != r9) goto L20;
        com.bytedance.adsdk.pvs.icD.icD.pvs r4 = (com.bytedance.adsdk.pvs.icD.icD.pvs) r1.pollLast();
        com.bytedance.adsdk.pvs.icD.icD.pvs r5 = (com.bytedance.adsdk.pvs.icD.icD.pvs) r1.pollLast();
        if (vG.pvs(r5.pvs()) == true) goto L19;
        if (vG.pvs(r3.pvs()) == true) goto L19;
        r3 = pvs(r5, r4, r3);
    L19:
        throw new IllegalArgumentException(r7.substring(0, r8));
    L20:
        r1.addLast(r3);
        goto L6
    L21:
        r9 = r9 - 1;
        r0 = r1;
        goto L3
    L22:
        return r0;
    }

    private static com.bytedance.adsdk.pvs.icD.icD.pvs pvs(com.bytedance.adsdk.pvs.icD.icD.pvs r2, com.bytedance.adsdk.pvs.icD.icD.pvs r3, com.bytedance.adsdk.pvs.icD.icD.pvs r4) {
        switch(AnonymousClass1.pvs[((vG) r3.pvs()).ordinal()]) {
            case 1: goto L18;
            case 2: goto L17;
            case 3: goto L16;
            case 4: goto L15;
            case 5: goto L14;
            case 6: goto L13;
            case 7: goto L12;
            case 8: goto L11;
            case 9: goto L10;
            case 10: goto L9;
            case 11: goto L8;
            case 12: goto L7;
            case 13: goto L6;
            default: goto L5;
        };
    L6:
        vA r5 = new com.bytedance.adsdk.pvs.icD.icD.pvs.vG();
    L19:
        r5.pvs(r2);
        r5.icD(r4);
        return r5;
    L7:
        r5 = new com.bytedance.adsdk.pvs.icD.icD.pvs.icD();
        goto L19
    L8:
        r5 = new so();
        goto L19
    L9:
        r5 = new NB();
        goto L19
    L10:
        r5 = new Mxy();
        goto L19
    L11:
        r5 = new sUS();
        goto L19
    L12:
        r5 = new IP();
        goto L19
    L13:
        r5 = new Jd();
        goto L19
    L14:
        r5 = new kj();
        goto L19
    L15:
        r5 = new Ju();
        goto L19
    L16:
        r5 = new com.bytedance.adsdk.pvs.icD.icD.pvs.pvs();
        goto L19
    L17:
        r5 = new cR();
        goto L19
    L18:
        r5 = new qh();
        goto L19
    L5:
        throw new UnsupportedOperationException(r3.pvs().toString());
    }

    public static com.bytedance.adsdk.pvs.icD.icD.pvs pvs(List<com.bytedance.adsdk.pvs.icD.icD.pvs> r0, String r1, int r2) {
        vG(r0, r1, r2);
        Deque<com.bytedance.adsdk.pvs.icD.icD.pvs> r3 = pvs(icD(r0, r1, r2));
        if (r3.size() != 1) goto L7;
        return r3.getFirst();
    L7:
        throw new IllegalStateException();
    }

    private static Deque<com.bytedance.adsdk.pvs.icD.icD.pvs> pvs(Deque<com.bytedance.adsdk.pvs.icD.icD.pvs> r5) {
        LinkedList r0 = new LinkedList();
        Iterator<com.bytedance.adsdk.pvs.icD.icD.pvs> r6 = r5.iterator();
    L4:
        if (r6.hasNext() == false) goto L15;
        com.bytedance.adsdk.pvs.icD.icD.pvs r1 = r6.next();
        if (r0.isEmpty() == true) goto L14;
        if (((com.bytedance.adsdk.pvs.icD.icD.pvs) r0.peekLast()).pvs() != vG.icD) goto L14;
        r0.pollLast();
        com.bytedance.adsdk.pvs.icD.icD.pvs r2 = (com.bytedance.adsdk.pvs.icD.icD.pvs) r0.pollLast();
        if (((com.bytedance.adsdk.pvs.icD.icD.pvs) r0.pollLast()).pvs() != vG.pvs) goto L13;
        com.bytedance.adsdk.pvs.icD.icD.pvs r3 = (com.bytedance.adsdk.pvs.icD.icD.pvs) r0.pollLast();
        zM r4 = new zM();
        r4.pvs(r3);
        r4.icD(r2);
        r4.vG(r1);
        r0.addLast(r4);
        goto L4
    L13:
        throw new IllegalStateException();
    L14:
        r0.addLast(r1);
        goto L4
    L15:
        return r0;
    }

    public static boolean pvs(Object r2) {
        if (r2 != null) goto L6;
        return false;
    L6:
        if ((r2 instanceof Boolean) == false) goto L11;
        if (((Boolean) r2).booleanValue() == true) goto L11;
        return false;
    L11:
        if ((r2 instanceof Number) == true) goto L13;
        return true;
    L13:
        if (((Number) r2).floatValue() >= 0.0f) goto L18;
        return false;
    L18:
        return true;
    }

    private static void vG(List<com.bytedance.adsdk.pvs.icD.icD.pvs> r1, String r2, int r3) {
        Iterator<com.bytedance.adsdk.pvs.icD.icD.pvs> r4 = r1.iterator();
    L4:
        if (r4.hasNext() == false) goto L10;
        if (com.bytedance.adsdk.pvs.icD.Jd.Jd.pvs(r4.next().pvs()) == false) goto L4;
        throw new IllegalArgumentException(r2.substring(0, r3));
    }
}
