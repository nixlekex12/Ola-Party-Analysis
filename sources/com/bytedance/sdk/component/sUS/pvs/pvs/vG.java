package com.bytedance.sdk.component.sUS.pvs.pvs;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.sUS.pvs.pvs.pvs.pvs.yiw;
import com.bytedance.sdk.component.sUS.pvs.so;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
public class vG implements Jd {
    private yiw Jd;
    private com.bytedance.sdk.component.sUS.pvs.Jd.icD.pvs Mxy;
    private com.bytedance.sdk.component.sUS.pvs.pvs.pvs.pvs.sUS NB;
    private com.bytedance.sdk.component.sUS.pvs.Jd.icD.pvs Wyp;
    private com.bytedance.sdk.component.sUS.pvs.pvs.pvs.pvs.pvs icD;
    private com.bytedance.sdk.component.sUS.pvs.Jd.icD.pvs kj;
    private com.bytedance.sdk.component.sUS.pvs.pvs.pvs.pvs.Jd pvs;
    private com.bytedance.sdk.component.sUS.pvs.Jd.icD.pvs qh;
    private com.bytedance.sdk.component.sUS.pvs.pvs.pvs.pvs.NB sUS;
    private com.bytedance.sdk.component.sUS.pvs.Jd.icD.pvs so;
    private com.bytedance.sdk.component.sUS.pvs.pvs.pvs.pvs.icD vG;
    private com.bytedance.sdk.component.sUS.pvs.Jd.icD.pvs yiw;

    public vG() {
        Context r0 = so.yiw().sUS();
        if (com.bytedance.sdk.component.sUS.pvs.icD.pvs.pvs() == false) goto L6;
        com.bytedance.sdk.component.sUS.pvs.Jd.icD.pvs r1 = so.yiw().kj();
        this.yiw = r1;
        this.pvs = new com.bytedance.sdk.component.sUS.pvs.pvs.pvs.pvs.Jd(r0, r1);
    L6:
        if (com.bytedance.sdk.component.sUS.pvs.icD.pvs.NB() == false) goto L13;
        if (so.yiw().Wyp() == null) goto L10;
        com.bytedance.sdk.component.sUS.pvs.Jd.icD.pvs r2 = so.yiw().Wyp();
    L11:
        this.Mxy = r2;
        this.vG = new com.bytedance.sdk.component.sUS.pvs.pvs.pvs.pvs.icD(r0, this.Mxy);
        goto L13
    L10:
        r2 = so.yiw().Ju();
    L13:
        if (com.bytedance.sdk.component.sUS.pvs.icD.pvs.icD() == false) goto L16;
        com.bytedance.sdk.component.sUS.pvs.Jd.icD.pvs r3 = so.yiw().Ju();
        this.so = r3;
        this.icD = new com.bytedance.sdk.component.sUS.pvs.pvs.pvs.pvs.pvs(r0, r3);
    L16:
        if (com.bytedance.sdk.component.sUS.pvs.icD.pvs.vG() == false) goto L19;
        com.bytedance.sdk.component.sUS.pvs.Jd.icD.pvs r4 = so.yiw().Ju();
        this.Wyp = r4;
        this.Jd = new yiw(r0, r4);
    L19:
        if (com.bytedance.sdk.component.sUS.pvs.icD.pvs.Jd() == false) goto L22;
        com.bytedance.sdk.component.sUS.pvs.Jd.icD.pvs r5 = so.yiw().IP();
        this.qh = r5;
        this.NB = new com.bytedance.sdk.component.sUS.pvs.pvs.pvs.pvs.sUS(r0, r5);
    L22:
        if (com.bytedance.sdk.component.sUS.pvs.icD.pvs.sUS() == false) goto L25;
        com.bytedance.sdk.component.sUS.pvs.Jd.icD.pvs r6 = so.yiw().bNS();
        this.kj = r6;
        this.sUS = new com.bytedance.sdk.component.sUS.pvs.pvs.pvs.pvs.NB(r0, r6);
        return;
    }

    private boolean pvs(List<com.bytedance.sdk.component.sUS.pvs.Jd.pvs> r4, List<String> r5) {
        if (r4 != null) goto L4;
    L21:
        if (r4 != null) goto L23;
        return false;
    L23:
        if (r4.isEmpty() == true) goto L39;
        return true;
    L39:
        return false;
    L4:
        if (r4.isEmpty() == true) goto L21;
        if (r5 == null) goto L21;
        if (r5.isEmpty() == true) goto L21;
        Iterator<com.bytedance.sdk.component.sUS.pvs.Jd.pvs> r0 = r4.iterator();     // Catch: Throwable -> L19
    L10:
        if (r0.hasNext() == false) goto L21;
        com.bytedance.sdk.component.sUS.pvs.Jd.pvs r1 = r0.next();     // Catch: Throwable -> L19
        if (r1 == null) goto L10;
        String r2 = r1.vG();     // Catch: Throwable -> L19
        if (TextUtils.isEmpty(r2) == true) goto L10;
        if (r5.contains(r2) == false) goto L10;
        r0.remove();     // Catch: Throwable -> L19
    L19:
        th = move-exception;
        th.getMessage();
        goto L21
    }

    public List<com.bytedance.sdk.component.sUS.pvs.Jd.pvs> icD(com.bytedance.sdk.component.sUS.pvs.Jd.pvs r7, int r8) {
        if (r7.Jd() != 0) goto L18;
        if (r7.NB() != 1) goto L18;
        if (com.bytedance.sdk.component.sUS.pvs.icD.pvs.pvs() == false) goto L18;
        if (this.yiw.icD() <= r8) goto L16;
        int r9 = this.yiw.icD() - r8;
        List<com.bytedance.sdk.component.sUS.pvs.Jd.pvs> r10 = this.pvs.pvs(r9, "_id");
        if (r10 != null) goto L13;
    L15:
        return r10;
    L13:
        if (r10.size() == 0) goto L15;
        com.bytedance.sdk.component.sUS.pvs.vG.icD.pvs(com.bytedance.sdk.component.sUS.pvs.icD.Jd.Jd.CvL(), 1);
        goto L15
    L16:
        return null;
    L18:
        if (r7.Jd() != 3) goto L28;
        if (r7.NB() != 2) goto L28;
        if (com.bytedance.sdk.component.sUS.pvs.icD.pvs.NB() == false) goto L28;
        if (this.Mxy.icD() <= r8) goto L79;
        int r11 = this.Mxy.icD() - r8;
        return this.vG.pvs(r11, "_id");
    L79:
        return null;
    L28:
        if (r7.Jd() != 0) goto L42;
        if (r7.NB() != 2) goto L42;
        if (com.bytedance.sdk.component.sUS.pvs.icD.pvs.icD() == false) goto L42;
        if (this.so.icD() <= r8) goto L79;
        int r12 = this.so.icD() - r8;
        List<com.bytedance.sdk.component.sUS.pvs.Jd.pvs> r13 = this.icD.pvs(r12, "_id");
        if (r13 != null) goto L38;
    L40:
        return r13;
    L38:
        if (r13.size() == 0) goto L40;
        com.bytedance.sdk.component.sUS.pvs.vG.icD.pvs(com.bytedance.sdk.component.sUS.pvs.icD.Jd.Jd.Gp(), 1);
    L42:
        if (r7.Jd() != 1) goto L56;
        if (r7.NB() != 2) goto L56;
        if (com.bytedance.sdk.component.sUS.pvs.icD.pvs.vG() == false) goto L56;
        if (this.Wyp.icD() <= r8) goto L79;
        int r14 = this.Wyp.icD() - r8;
        List<com.bytedance.sdk.component.sUS.pvs.Jd.pvs> r15 = this.Jd.pvs(r14, "_id");
        if (r15 != null) goto L52;
    L54:
        return r15;
    L52:
        if (r15.size() == 0) goto L54;
        com.bytedance.sdk.component.sUS.pvs.vG.icD.pvs(com.bytedance.sdk.component.sUS.pvs.icD.Jd.Jd.ae(), 1);
    L56:
        if (r7.Jd() != 1) goto L70;
        if (r7.NB() != 3) goto L70;
        if (com.bytedance.sdk.component.sUS.pvs.icD.pvs.Jd() == false) goto L70;
        if (this.qh.icD() <= r8) goto L79;
        int r16 = this.qh.icD() - r8;
        List<com.bytedance.sdk.component.sUS.pvs.Jd.pvs> r17 = this.NB.pvs(r16, "_id");
        if (r17 != null) goto L66;
    L68:
        return r17;
    L66:
        if (r17.size() == 0) goto L68;
        com.bytedance.sdk.component.sUS.pvs.vG.icD.pvs(com.bytedance.sdk.component.sUS.pvs.icD.Jd.Jd.gA(), 1);
    L70:
        if (r7.Jd() != 2) goto L79;
        if (r7.NB() != 3) goto L79;
        if (com.bytedance.sdk.component.sUS.pvs.icD.pvs.sUS() == false) goto L79;
        if (this.kj.icD() <= r8) goto L79;
        int r18 = this.kj.icD() - r8;
        return this.sUS.pvs(r18, "_id");
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.pvs.Jd
    public List<com.bytedance.sdk.component.sUS.pvs.Jd.pvs> pvs(int r3, int r4, List<String> r5) {
        if (com.bytedance.sdk.component.sUS.pvs.icD.pvs.pvs() == false) goto L10;
        List<com.bytedance.sdk.component.sUS.pvs.Jd.pvs> r6 = this.pvs.pvs("_id");
        if (pvs(r6, r5) == false) goto L10;
        r6.size();
        AtomicLong r7 = com.bytedance.sdk.component.sUS.pvs.icD.Jd.Jd.ny();
    L7:
        com.bytedance.sdk.component.sUS.pvs.vG.icD.pvs(r7, 1);
        return r6;
    L10:
        if (com.bytedance.sdk.component.sUS.pvs.icD.pvs.NB() == false) goto L16;
        List<com.bytedance.sdk.component.sUS.pvs.Jd.pvs> r8 = this.vG.pvs("_id");
        if (pvs(r8, r5) == false) goto L16;
        r8.size();
        return r8;
    L16:
        if (com.bytedance.sdk.component.sUS.pvs.icD.pvs.icD() == false) goto L21;
        r6 = this.icD.pvs("_id");
        if (pvs(r6, r5) == false) goto L21;
        r6.size();
        r7 = com.bytedance.sdk.component.sUS.pvs.icD.Jd.Jd.ZhG();
    L21:
        if (com.bytedance.sdk.component.sUS.pvs.icD.pvs.vG() == false) goto L26;
        r6 = this.Jd.icD("_id");
        if (pvs(r6, r5) == false) goto L26;
        r6.size();
        r7 = com.bytedance.sdk.component.sUS.pvs.icD.Jd.Jd.dyT();
    L26:
        if (com.bytedance.sdk.component.sUS.pvs.icD.pvs.Jd() == false) goto L31;
        r6 = this.NB.icD("_id");
        if (pvs(r6, r5) == false) goto L31;
        r6.size();
        r7 = com.bytedance.sdk.component.sUS.pvs.icD.Jd.Jd.dX();
    L31:
        if (com.bytedance.sdk.component.sUS.pvs.icD.pvs.sUS() == false) goto L36;
        List<com.bytedance.sdk.component.sUS.pvs.Jd.pvs> r9 = this.sUS.icD("_id");
        if (pvs(r9, r5) == false) goto L38;
        r9.size();
        return r9;
    L38:
        return null;
    L36:
        return null;
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.pvs.Jd
    public void pvs(int r2, long r3) {
        com.bytedance.sdk.component.sUS.pvs.pvs.pvs.pvs.Jd r0 = this.pvs;
        if (r0 == null) goto L5;
        r0.pvs(r2, r3);
    L5:
        com.bytedance.sdk.component.sUS.pvs.pvs.pvs.pvs.icD r1 = this.vG;
        if (r1 == null) goto L8;
        r1.pvs(r2, r3);
    L8:
        com.bytedance.sdk.component.sUS.pvs.pvs.pvs.pvs.pvs r4 = this.icD;
        if (r4 == null) goto L11;
        r4.pvs(r2, r3);
    L11:
        yiw r5 = this.Jd;
        if (r5 == null) goto L14;
        r5.pvs(r2, r3);
    L14:
        com.bytedance.sdk.component.sUS.pvs.pvs.pvs.pvs.sUS r6 = this.NB;
        if (r6 == null) goto L17;
        r6.pvs(r2, r3);
    L17:
        com.bytedance.sdk.component.sUS.pvs.pvs.pvs.pvs.NB r7 = this.sUS;
        if (r7 == null) goto L21;
        r7.pvs(r2, r3);
        return;
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.pvs.Jd
    public void pvs(int r6, List<com.bytedance.sdk.component.sUS.pvs.Jd.pvs> r7) {
        if (r7 != null) goto L4;
        return;
    L4:
        if (r7.size() != 0) goto L6;
        return;
    L6:
        if (r7.get(0) == null) goto L64;
        com.bytedance.sdk.component.sUS.pvs.Jd.pvs r0 = r7.get(0);
        if (r6 != 200) goto L10;
    L11:
        com.bytedance.sdk.component.sUS.pvs.icD.pvs.pvs r2 = com.bytedance.sdk.component.sUS.pvs.icD.Jd.Jd;
        com.bytedance.sdk.component.sUS.pvs.vG.icD.pvs(r2.joF(), r7.size());
        if (r6 == 200) goto L15;
        com.bytedance.sdk.component.sUS.pvs.vG.icD.pvs(r2.qd(), r7.size());
    L15:
        if (r0.Jd() != 0) goto L23;
        if (r0.NB() != 1) goto L23;
        if (com.bytedance.sdk.component.sUS.pvs.icD.pvs.pvs() == false) goto L66;
        this.pvs.icD(r7);
        return;
    L66:
        return;
    L23:
        if (r0.Jd() != 3) goto L31;
        if (r0.NB() != 2) goto L31;
        if (com.bytedance.sdk.component.sUS.pvs.icD.pvs.NB() == false) goto L67;
        this.vG.icD(r7);
        return;
    L67:
        return;
    L31:
        if (r0.Jd() != 0) goto L39;
        if (r0.NB() != 2) goto L39;
        if (com.bytedance.sdk.component.sUS.pvs.icD.pvs.icD() == false) goto L68;
        this.icD.icD(r7);
        return;
    L68:
        return;
    L39:
        if (r0.Jd() != 1) goto L47;
        if (r0.NB() != 2) goto L47;
        if (com.bytedance.sdk.component.sUS.pvs.icD.pvs.vG() == false) goto L69;
        this.Jd.icD(r7);
        return;
    L69:
        return;
    L47:
        if (r0.Jd() != 1) goto L55;
        if (r0.NB() != 3) goto L55;
        if (com.bytedance.sdk.component.sUS.pvs.icD.pvs.Jd() == false) goto L70;
        this.NB.icD(r7);
        return;
    L70:
        return;
    L55:
        if (r0.Jd() == 2) goto L57;
        return;
    L57:
        if (r0.NB() == 3) goto L59;
        return;
    L59:
        if (com.bytedance.sdk.component.sUS.pvs.icD.pvs.sUS() == false) goto L73;
        this.sUS.icD(r7);
        return;
    L73:
        return;
    L10:
        if (r6 == (-1)) goto L11;
        return;
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.pvs.Jd
    public void pvs(com.bytedance.sdk.component.sUS.pvs.Jd.pvs r4, int r5) {
        if (r4 != null) goto L55;
        return;
    L55:
        r4.icD(System.currentTimeMillis());     // Catch: Throwable -> L53
        if (r4.Jd() != 0) goto L14;
        if (r4.NB() != 1) goto L14;
        if (com.bytedance.sdk.component.sUS.pvs.icD.pvs.pvs() == false) goto L56;
        this.pvs.pvs(r4);     // Catch: Throwable -> L53
        return;
    L56:
        return;
    L14:
        if (r4.Jd() != 3) goto L22;
        if (r4.NB() != 2) goto L22;
        if (com.bytedance.sdk.component.sUS.pvs.icD.pvs.NB() == false) goto L57;
        this.vG.pvs(r4);     // Catch: Throwable -> L53
        return;
    L57:
        return;
    L22:
        if (r4.Jd() != 0) goto L30;
        if (r4.NB() != 2) goto L30;
        if (com.bytedance.sdk.component.sUS.pvs.icD.pvs.icD() == false) goto L58;
        this.icD.pvs(r4);     // Catch: Throwable -> L53
        return;
    L58:
        return;
    L30:
        if (r4.Jd() != 1) goto L38;
        if (r4.NB() != 2) goto L38;
        if (com.bytedance.sdk.component.sUS.pvs.icD.pvs.vG() == false) goto L59;
        this.Jd.pvs(r4);     // Catch: Throwable -> L53
        return;
    L59:
        return;
    L38:
        if (r4.Jd() != 1) goto L46;
        if (r4.NB() != 3) goto L46;
        if (com.bytedance.sdk.component.sUS.pvs.icD.pvs.Jd() == false) goto L60;
        this.NB.pvs(r4);     // Catch: Throwable -> L53
        return;
    L60:
        return;
    L46:
        if (r4.Jd() == 2) goto L48;
        return;
    L48:
        if (r4.NB() == 3) goto L50;
        return;
    L50:
        if (com.bytedance.sdk.component.sUS.pvs.icD.pvs.sUS() == false) goto L63;
        this.sUS.pvs(r4);     // Catch: Throwable -> L53
        return;
    L63:
        return;
    L53:
        com.bytedance.sdk.component.sUS.pvs.vG.icD.pvs(com.bytedance.sdk.component.sUS.pvs.icD.Jd.Jd.Pj(), 1);
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.pvs.Jd
    public boolean pvs(int r2, boolean r3) {
        if (com.bytedance.sdk.component.sUS.pvs.icD.pvs.pvs() == false) goto L12;
        com.bytedance.sdk.component.sUS.pvs.pvs.pvs.pvs.Jd r4 = this.pvs;
        if (r4 == null) goto L12;
        if (r4.pvs(r2) == false) goto L12;
        AtomicLong r5 = com.bytedance.sdk.component.sUS.pvs.icD.Jd.Jd.IP();
    L9:
        com.bytedance.sdk.component.sUS.pvs.vG.icD.pvs(r5, 1);
        return true;
    L12:
        if (com.bytedance.sdk.component.sUS.pvs.icD.pvs.NB() == false) goto L19;
        com.bytedance.sdk.component.sUS.pvs.pvs.pvs.pvs.icD r6 = this.vG;
        if (r6 == null) goto L19;
        if (r6.pvs(r2) == false) goto L19;
        return true;
    L19:
        if (com.bytedance.sdk.component.sUS.pvs.icD.pvs.icD() == false) goto L26;
        com.bytedance.sdk.component.sUS.pvs.pvs.pvs.pvs.pvs r7 = this.icD;
        if (r7 == null) goto L26;
        if (r7.pvs(r2) == false) goto L26;
        r5 = com.bytedance.sdk.component.sUS.pvs.icD.Jd.Jd.bNS();
    L26:
        if (com.bytedance.sdk.component.sUS.pvs.icD.pvs.vG() == false) goto L33;
        yiw r8 = this.Jd;
        if (r8 == null) goto L33;
        if (r8.pvs(r2) == false) goto L33;
        r5 = com.bytedance.sdk.component.sUS.pvs.icD.Jd.Jd.mnm();
    L33:
        if (com.bytedance.sdk.component.sUS.pvs.icD.pvs.Jd() == false) goto L40;
        com.bytedance.sdk.component.sUS.pvs.pvs.pvs.pvs.sUS r9 = this.NB;
        if (r9 == null) goto L40;
        if (r9.pvs(r2) == false) goto L40;
        r5 = com.bytedance.sdk.component.sUS.pvs.icD.Jd.Jd.vA();
    L40:
        if (com.bytedance.sdk.component.sUS.pvs.icD.pvs.sUS() == false) goto L46;
        com.bytedance.sdk.component.sUS.pvs.pvs.pvs.pvs.NB r10 = this.sUS;
        if (r10 != null) goto L44;
        return false;
    L44:
        if (r10.pvs(r2) == false) goto L49;
        return true;
    L49:
        return false;
    L46:
        return false;
    }
}
