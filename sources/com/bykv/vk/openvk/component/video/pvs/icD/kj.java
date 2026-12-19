package com.bykv.vk.openvk.component.video.pvs.icD;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class kj {
    private static final Set<String> icD = null;
    private static final Set<String> pvs = null;
    private final int Jd;
    private int NB;
    private int sUS;
    private final ArrayList<pvs> vG;
    private final int yiw;

    public class pvs {
        int icD;
        final String pvs;
        final /* synthetic */ kj vG;

        pvs(kj r1, String r2) {
            this.vG = r1;
            this.pvs = r2;
        }

        void icD() {
            kj.Jd().add(this.pvs);
        }

        void pvs() {
            kj.vG().add(this.pvs);
        }

        public String toString() {
            return this.pvs;
        }
    }

    static {
        pvs = new HashSet();
        icD = new HashSet();
    }

    kj(String r4) {
        this.NB = -1;
        ArrayList<pvs> r0 = new ArrayList(1);
        this.vG = r0;
        r0.add(new pvs(this, r4));
        this.Jd = 1;
        this.yiw = 1;
    }

    kj(List<String> r6) {
        this.NB = -1;
        if (r6.isEmpty() == true) goto L35;
        int r0 = r6.size();
        this.Jd = r0;
        this.vG = new ArrayList(r0);
        Iterator<String> r7 = r6.iterator();
        ArrayList r1 = null;
        ArrayList r2 = null;
    L6:
        if (r7.hasNext() == false) goto L18;
        String r3 = r7.next();
        pvs r4 = new pvs(this, r3);
        if (pvs.contains(r3) == true) goto L9;
        if (icD.contains(r3) == true) goto L14;
        this.vG.add(r4);
        goto L6
    L14:
        if (r1 != null) goto L16;
        r1 = new ArrayList();
    L16:
        r1.add(r4);
        goto L6
    L9:
        if (r2 != null) goto L11;
        r2 = new ArrayList();
    L11:
        r2.add(r4);
        goto L6
    L18:
        if (r1 == null) goto L20;
        this.vG.addAll(r1);
    L20:
        if (r2 == null) goto L22;
        this.vG.addAll(r2);
    L22:
        Integer r8 = NB.Mxy;
        if (r8 == null) goto L29;
        if (r8.intValue() <= 0) goto L29;
        int r9 = r8.intValue();
    L32:
        this.yiw = r9;
        return;
    L29:
        if (this.Jd < 2) goto L31;
        r9 = 1;
        goto L32
    L31:
        r9 = 2;
        goto L32
    L35:
        throw new IllegalArgumentException("urls can't be empty");
    }

    static /* synthetic */ Set Jd() {
        return icD;
    }

    static /* synthetic */ Set vG() {
        return pvs;
    }

    pvs icD() {
        if (pvs() == false) goto L11;
        int r0 = this.NB + 1;
        if (r0 < (this.Jd - 1)) goto L7;
        this.NB = -1;
        this.sUS++;
    L8:
        pvs r1 = this.vG.get(r0);
        r1.icD = (this.sUS * this.Jd) + this.NB;
        return r1;
    L7:
        this.NB = r0;
        goto L8
    L11:
        throw new NoSuchElementException();
    }

    boolean pvs() {
        if (this.sUS >= this.yiw) goto L6;
        return true;
    L6:
        return false;
    }
}
