package com.bytedance.sdk.component.sUS.pvs.pvs;

import com.bytedance.sdk.component.sUS.pvs.pvs.icD.yiw;
import com.bytedance.sdk.component.sUS.pvs.so;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
public class sUS implements Jd {
    private Queue<String> IP;
    private com.bytedance.sdk.component.sUS.pvs.pvs.icD.icD Jd;
    private com.bytedance.sdk.component.sUS.pvs.Jd.icD.pvs Ju;
    private com.bytedance.sdk.component.sUS.pvs.Jd.icD.pvs Mxy;
    private yiw NB;
    private com.bytedance.sdk.component.sUS.pvs.Jd.icD.pvs Wyp;
    private com.bytedance.sdk.component.sUS.pvs.pvs.icD.NB icD;
    private com.bytedance.sdk.component.sUS.pvs.Jd.icD.pvs kj;
    NB pvs;
    private com.bytedance.sdk.component.sUS.pvs.Jd.icD.pvs qh;
    private com.bytedance.sdk.component.sUS.pvs.pvs.icD.vG sUS;
    private com.bytedance.sdk.component.sUS.pvs.Jd.icD.pvs so;
    private com.bytedance.sdk.component.sUS.pvs.pvs.icD.pvs vG;
    private com.bytedance.sdk.component.sUS.pvs.pvs.icD.sUS yiw;

    public sUS(Queue<String> r3) {
        this.IP = r3;
        this.pvs = so.yiw().Jd();
        if (com.bytedance.sdk.component.sUS.pvs.icD.pvs.pvs() == false) goto L6;
        com.bytedance.sdk.component.sUS.pvs.Jd.icD.pvs r0 = so.yiw().kj();
        this.so = r0;
        this.icD = new com.bytedance.sdk.component.sUS.pvs.pvs.icD.NB(r0, r3);
    L6:
        if (com.bytedance.sdk.component.sUS.pvs.icD.pvs.NB() == false) goto L13;
        if (so.yiw().Wyp() == null) goto L10;
        com.bytedance.sdk.component.sUS.pvs.Jd.icD.pvs r1 = so.yiw().Wyp();
    L11:
        this.Wyp = r1;
        this.Jd = new com.bytedance.sdk.component.sUS.pvs.pvs.icD.icD(this.Wyp, r3);
        goto L13
    L10:
        r1 = so.yiw().Ju();
    L13:
        if (com.bytedance.sdk.component.sUS.pvs.icD.pvs.icD() == false) goto L16;
        com.bytedance.sdk.component.sUS.pvs.Jd.icD.pvs r2 = so.yiw().Ju();
        this.Mxy = r2;
        this.vG = new com.bytedance.sdk.component.sUS.pvs.pvs.icD.pvs(r2, r3);
    L16:
        if (com.bytedance.sdk.component.sUS.pvs.icD.pvs.vG() == false) goto L19;
        com.bytedance.sdk.component.sUS.pvs.Jd.icD.pvs r4 = so.yiw().Ju();
        this.qh = r4;
        this.NB = new yiw(r4, r3);
    L19:
        if (com.bytedance.sdk.component.sUS.pvs.icD.pvs.Jd() == false) goto L22;
        com.bytedance.sdk.component.sUS.pvs.Jd.icD.pvs r5 = so.yiw().IP();
        this.kj = r5;
        this.sUS = new com.bytedance.sdk.component.sUS.pvs.pvs.icD.vG(r5, r3);
    L22:
        if (com.bytedance.sdk.component.sUS.pvs.icD.pvs.sUS() == false) goto L25;
        com.bytedance.sdk.component.sUS.pvs.Jd.icD.pvs r6 = so.yiw().bNS();
        this.Ju = r6;
        this.yiw = new com.bytedance.sdk.component.sUS.pvs.pvs.icD.sUS(r6, r3);
        return;
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.pvs.Jd
    public List<com.bytedance.sdk.component.sUS.pvs.Jd.pvs> pvs(int r3, int r4, List<String> r5) {
        if (com.bytedance.sdk.component.sUS.pvs.icD.pvs.pvs() == false) goto L14;
        if (this.icD.icD(r3, r4) == false) goto L14;
        List<com.bytedance.sdk.component.sUS.pvs.Jd.pvs> r6 = this.icD.pvs(r3, r4);
        if (r6 == null) goto L14;
        if (r6.size() == 0) goto L14;
        AtomicLong r7 = com.bytedance.sdk.component.sUS.pvs.icD.Jd.Jd.cR();
    L11:
        com.bytedance.sdk.component.sUS.pvs.vG.icD.pvs(r7, 1);
        return r6;
    L14:
        if (com.bytedance.sdk.component.sUS.pvs.icD.pvs.NB() == false) goto L23;
        if (this.Jd.icD(r3, r4) == false) goto L23;
        List<com.bytedance.sdk.component.sUS.pvs.Jd.pvs> r8 = this.Jd.pvs(r3, r4);
        if (r8 == null) goto L23;
        if (r8.size() == 0) goto L23;
        return r8;
    L23:
        if (com.bytedance.sdk.component.sUS.pvs.icD.pvs.icD() == false) goto L32;
        if (this.vG.icD(r3, r4) == false) goto L32;
        r6 = this.vG.pvs(r3, r4);
        if (r6 == null) goto L32;
        if (r6.size() == 0) goto L32;
        r7 = com.bytedance.sdk.component.sUS.pvs.icD.Jd.Jd.zM();
    L32:
        if (com.bytedance.sdk.component.sUS.pvs.icD.pvs.vG() == false) goto L41;
        if (this.NB.icD(r3, r4) == false) goto L41;
        r6 = this.NB.pvs(r3, r4);
        if (r6 == null) goto L41;
        if (r6.size() == 0) goto L41;
        r7 = com.bytedance.sdk.component.sUS.pvs.icD.Jd.Jd.uc();
    L41:
        if (com.bytedance.sdk.component.sUS.pvs.icD.pvs.Jd() == false) goto L50;
        if (this.sUS.icD(r3, r4) == false) goto L50;
        r6 = this.sUS.pvs(r3, r4);
        if (r6 == null) goto L50;
        if (r6.size() == 0) goto L50;
        r7 = com.bytedance.sdk.component.sUS.pvs.icD.Jd.Jd.rCZ();
    L50:
        if (com.bytedance.sdk.component.sUS.pvs.icD.pvs.sUS() == true) goto L52;
        return null;
    L52:
        if (this.yiw.icD(r3, r4) == false) goto L60;
        List<com.bytedance.sdk.component.sUS.pvs.Jd.pvs> r9 = this.yiw.pvs(r3, r4);
        if (r9 != null) goto L56;
        return null;
    L56:
        if (r9.size() == 0) goto L62;
        return r9;
    L62:
        return null;
    L60:
        return null;
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.pvs.Jd
    public void pvs(int r1, long r2) {
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.pvs.Jd
    public void pvs(int r7, List<com.bytedance.sdk.component.sUS.pvs.Jd.pvs> r8) {
        if (r8 != null) goto L4;
        return;
    L4:
        if (r8.size() != 0) goto L6;
        return;
    L6:
        if (r8.get(0) == null) goto L44;
        com.bytedance.sdk.component.sUS.pvs.Jd.pvs r0 = r8.get(0);
        byte r1 = r0.NB();
        byte r2 = r0.Jd();
        if (r2 != 0) goto L16;
        if (r1 != 1) goto L16;
        if (com.bytedance.sdk.component.sUS.pvs.icD.pvs.pvs() == false) goto L16;
        com.bytedance.sdk.component.sUS.pvs.pvs.icD.Jd r3 = this.icD;
    L13:
        r3.pvs(r7, r8);
        return;
    L16:
        if (r2 != 3) goto L21;
        if (r1 != 2) goto L21;
        if (com.bytedance.sdk.component.sUS.pvs.icD.pvs.NB() == false) goto L21;
        r3 = this.Jd;
    L21:
        if (r2 != 0) goto L26;
        if (r1 != 2) goto L26;
        if (com.bytedance.sdk.component.sUS.pvs.icD.pvs.icD() == false) goto L26;
        r3 = this.vG;
    L26:
        if (r2 != 1) goto L31;
        if (r1 != 2) goto L31;
        if (com.bytedance.sdk.component.sUS.pvs.icD.pvs.vG() == false) goto L31;
        r3 = this.NB;
    L31:
        if (r2 != 1) goto L36;
        if (r1 != 3) goto L36;
        if (com.bytedance.sdk.component.sUS.pvs.icD.pvs.Jd() == false) goto L36;
        r3 = this.sUS;
    L36:
        if (r2 != 2) goto L45;
        if (r1 == 3) goto L39;
        return;
    L39:
        if (com.bytedance.sdk.component.sUS.pvs.icD.pvs.sUS() == false) goto L47;
        this.yiw.pvs(r7, r8);
        return;
    L47:
        return;
    L45:
        return;
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.pvs.Jd
    public void pvs(com.bytedance.sdk.component.sUS.pvs.Jd.pvs r6, int r7) {
        byte r8 = r6.Jd();     // Catch: Throwable -> L40
        byte r0 = r6.NB();     // Catch: Throwable -> L40
        if (r8 != 0) goto L10;
        if (r0 != 1) goto L10;
        if (com.bytedance.sdk.component.sUS.pvs.icD.pvs.pvs() == false) goto L10;
        this.icD.pvs(r6);     // Catch: Throwable -> L40
        return;
    L10:
        if (r8 != 3) goto L16;
        if (r0 != 2) goto L16;
        if (com.bytedance.sdk.component.sUS.pvs.icD.pvs.NB() == false) goto L16;
        this.Jd.pvs(r6);     // Catch: Throwable -> L40
        return;
    L16:
        if (r8 != 0) goto L22;
        if (r0 != 2) goto L22;
        if (com.bytedance.sdk.component.sUS.pvs.icD.pvs.icD() == false) goto L22;
        this.vG.pvs(r6);     // Catch: Throwable -> L40
        return;
    L22:
        if (r8 != 1) goto L28;
        if (r0 != 2) goto L28;
        if (com.bytedance.sdk.component.sUS.pvs.icD.pvs.vG() == false) goto L28;
        this.NB.pvs(r6);     // Catch: Throwable -> L40
        return;
    L28:
        if (r8 != 1) goto L34;
        if (r0 != 3) goto L34;
        if (com.bytedance.sdk.component.sUS.pvs.icD.pvs.Jd() == false) goto L34;
        this.sUS.pvs(r6);     // Catch: Throwable -> L40
        return;
    L34:
        if (r8 != 2) goto L42;
        if (r0 == 3) goto L37;
        return;
    L37:
        if (com.bytedance.sdk.component.sUS.pvs.icD.pvs.sUS() == false) goto L44;
        this.yiw.pvs(r6);     // Catch: Throwable -> L40
        return;
    L44:
        return;
    L42:
        return;
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.pvs.Jd
    public boolean pvs(int r2, boolean r3) {
        if (com.bytedance.sdk.component.sUS.pvs.icD.pvs.pvs() == false) goto L11;
        com.bytedance.sdk.component.sUS.pvs.pvs.icD.NB r4 = this.icD;
        if (r4 == null) goto L11;
        com.bytedance.sdk.component.sUS.pvs.Jd.icD.pvs r0 = this.so;
        if (r0 == null) goto L11;
        if (r4.icD(r2, r0.pvs()) == false) goto L11;
        return true;
    L11:
        if (com.bytedance.sdk.component.sUS.pvs.icD.pvs.NB() == false) goto L19;
        com.bytedance.sdk.component.sUS.pvs.pvs.icD.icD r5 = this.Jd;
        if (r5 == null) goto L19;
        com.bytedance.sdk.component.sUS.pvs.Jd.icD.pvs r1 = this.Wyp;
        if (r1 == null) goto L19;
        if (r5.icD(r2, r1.pvs()) == false) goto L19;
        return true;
    L19:
        if (com.bytedance.sdk.component.sUS.pvs.icD.pvs.icD() == false) goto L27;
        com.bytedance.sdk.component.sUS.pvs.pvs.icD.pvs r6 = this.vG;
        if (r6 == null) goto L27;
        com.bytedance.sdk.component.sUS.pvs.Jd.icD.pvs r7 = this.Mxy;
        if (r7 == null) goto L27;
        if (r6.icD(r2, r7.pvs()) == false) goto L27;
        return true;
    L27:
        if (com.bytedance.sdk.component.sUS.pvs.icD.pvs.vG() == false) goto L35;
        yiw r8 = this.NB;
        if (r8 == null) goto L35;
        com.bytedance.sdk.component.sUS.pvs.Jd.icD.pvs r9 = this.qh;
        if (r9 == null) goto L35;
        if (r8.icD(r2, r9.pvs()) == false) goto L35;
        return true;
    L35:
        if (com.bytedance.sdk.component.sUS.pvs.icD.pvs.Jd() == false) goto L43;
        com.bytedance.sdk.component.sUS.pvs.pvs.icD.vG r10 = this.sUS;
        if (r10 == null) goto L43;
        com.bytedance.sdk.component.sUS.pvs.Jd.icD.pvs r11 = this.kj;
        if (r11 == null) goto L43;
        if (r10.icD(r2, r11.pvs()) == false) goto L43;
        return true;
    L43:
        if (com.bytedance.sdk.component.sUS.pvs.icD.pvs.sUS() == false) goto L52;
        com.bytedance.sdk.component.sUS.pvs.pvs.icD.sUS r12 = this.yiw;
        if (r12 == null) goto L59;
        com.bytedance.sdk.component.sUS.pvs.Jd.icD.pvs r13 = this.Ju;
        if (r13 != null) goto L49;
        return false;
    L49:
        if (r12.icD(r2, r13.pvs()) == false) goto L61;
        return true;
    L61:
        return false;
    L59:
        return false;
    L52:
        return false;
    }
}
