package com.bytedance.sdk.component.adexpress.dynamic.Jd;

import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.icD.Ju;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class NB {
    private pvs Jd;
    protected icD icD;
    public com.bytedance.sdk.component.adexpress.dynamic.vG.icD pvs;
    private com.bytedance.sdk.component.adexpress.dynamic.vG.so vG;

    static class pvs {
        float icD;
        float pvs;
        float vG;

        pvs() {
        }
    }

    public NB(double r10, int r12, double r13, String r15, Ju r16) {
        this.icD = new icD(r10, r12, r13, r15, r16);
    }

    private com.bytedance.sdk.component.adexpress.dynamic.vG.Mxy pvs(com.bytedance.sdk.component.adexpress.dynamic.vG.icD r17, com.bytedance.sdk.component.adexpress.dynamic.vG.sUS r18, float r19, float r20) {
        float r1 = r17.pvs;
        float r2 = r17.icD;
        float r3 = r18.tCd();
        float r4 = r18.MY();
        float r5 = r18.Wby();
        float r6 = r18.rcB();
        boolean r7 = r18.Cwg();
        boolean r8 = r18.neB();
        boolean r9 = r18.cGU();
        boolean r10 = r18.Ca();
        String r11 = r18.rW();
        float r12 = r17.vG;
        float r13 = r17.Jd;
        if (TextUtils.equals(r11, "0") == false) goto L13;
        if (r7 == false) goto L6;
        r1 = r17.pvs + r3;
    L8:
        if (r9 == true) goto L16;
        if (r10 == false) goto L30;
    L18:
        r2 = ((r17.icD + r13) - r6) - r20;
    L30:
        return new com.bytedance.sdk.component.adexpress.dynamic.vG.Mxy(r1, r2);
    L16:
        r2 = r17.icD + r4;
        goto L30
    L6:
        if (r8 == false) goto L8;
        r1 = ((r17.pvs + r12) - r5) - r19;
        goto L8
    L13:
        if (TextUtils.equals(r11, "1") == false) goto L20;
        r1 = r17.pvs + ((r12 - r19) / 2.0f);
        if (r9 == true) goto L16;
        if (r10 == false) goto L30;
    L20:
        if (TextUtils.equals(r11, "2") == false) goto L27;
        r2 = r17.icD + ((r13 - r20) / 2.0f);
        if (r7 == false) goto L24;
        r1 = r17.pvs + r3;
        goto L30
    L24:
        if (r8 == false) goto L30;
        r1 = ((r17.pvs + r12) - r5) - r19;
        goto L30
    L27:
        if (TextUtils.equals(r11, "3") == false) goto L30;
        r1 = r17.pvs + ((r12 - r19) / 2.0f);
        r2 = r17.icD + ((r13 - r20) / 2.0f);
        goto L30
    }

    private com.bytedance.sdk.component.adexpress.dynamic.vG.Mxy pvs(com.bytedance.sdk.component.adexpress.dynamic.vG.sUS r9, icD.vG r10, icD.vG r11) {
        float r0 = r9.tCd();
        float r1 = r9.MY();
        float r2 = r9.Wby();
        float r3 = r9.rcB();
        boolean r4 = r9.Cwg();
        boolean r5 = r9.neB();
        boolean r6 = r9.cGU();
        boolean r12 = r9.Ca();
        if (r4 == true) goto L12;
        if (r5 == false) goto L11;
        float r7 = this.Jd.pvs;
        if (r7 == 0.0f) goto L9;
        float r8 = Math.min(r7, r10.pvs);
    L10:
        r0 = (r8 - r2) - r11.pvs;
        goto L12
    L9:
        r8 = r10.pvs;
        goto L10
    L11:
        r0 = 0.0f;
    L12:
        if (r6 == true) goto L22;
        if (r12 == false) goto L20;
        float r13 = this.Jd.icD;
        if (r13 != 0.0f) goto L19;
        r13 = r10.icD;
    L19:
        r1 = (r13 - r3) - r11.icD;
        goto L22
    L20:
        r1 = 0.0f;
    L22:
        return new com.bytedance.sdk.component.adexpress.dynamic.vG.Mxy(r0, r1);
    }

    public com.bytedance.sdk.component.adexpress.dynamic.vG.icD pvs(com.bytedance.sdk.component.adexpress.dynamic.vG.icD r37, float r38) {
        com.bytedance.sdk.component.adexpress.dynamic.vG.icD r1 = r37;
        com.bytedance.sdk.component.adexpress.dynamic.vG.so r2 = r1.sUS;
        if (r2 != null) goto L5;
        return r1;
    L5:
        r2.rCZ();
        List<List<com.bytedance.sdk.component.adexpress.dynamic.vG.so>> r3 = r2.vA();
        if (r3 == null) goto L150;
        if (r3.size() <= 0) goto L150;
        com.bytedance.sdk.component.adexpress.dynamic.vG.sUS r4 = r2.Wyp().NB();
        float r5 = r4.vA();
        float r6 = r4.mnm();
        float r7 = r4.IP();
        float r8 = r4.bNS();
        float r9 = r4.kj();
        String r10 = r4.OhP();
        String r11 = r4.jhZ();
        float r12 = r1.pvs + r8;
        float r13 = r1.icD + r5;
        float r14 = r9 * 2.0f;
        float r15 = ((r1.vG - r8) - r6) - r14;
        float r16 = ((r1.Jd - r5) - r7) - r14;
        com.bytedance.sdk.component.adexpress.dynamic.vG.Mxy r17 = new com.bytedance.sdk.component.adexpress.dynamic.vG.Mxy(r12, r13);
        if (r1.yiw != null) goto L13;
        r1.yiw = new ArrayList();
    L13:
        Iterator<List<com.bytedance.sdk.component.adexpress.dynamic.vG.so>> r18 = r3.iterator();
        float r19 = 0.0f;
    L15:
        if (r18.hasNext() == false) goto L19;
        icD.vG r20 = this.icD.pvs(r18.next());
        if (r20 == null) goto L15;
        r19 = r19 + r20.icD;
        goto L15
    L19:
        String r21 = "space-between";
        String r22 = "space-around";
        if (r19 < r16) goto L22;
    L35:
        float r23 = 0.0f;
    L36:
        float r110 = 0.0f;
    L37:
        r17.icD += r23;
        float r111 = r38;
        int r24 = 0;
    L39:
        if (r24 >= r3.size()) goto L148;
        List<com.bytedance.sdk.component.adexpress.dynamic.vG.so> r112 = r3.get(r24);
        int r25 = r24 + 1;
        List<List<com.bytedance.sdk.component.adexpress.dynamic.vG.so>> r26 = r3;
        if (r25 < r1.yiw.size()) goto L46;
        int r27 = (r25 - r1.yiw.size()) + 1;
        int r113 = 0;
    L43:
        if (r113 >= r27) goto L45;
        r1.yiw.add(new ArrayList());
        r113 = r113 + 1;
        r27 = r27;
        r110 = r110;
        goto L43
    L45:
        float r28 = r110;
    L47:
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.vG.so> r29 = r112.iterator();
        float r114 = 0.0f;
    L48:
        com.bytedance.sdk.component.adexpress.dynamic.vG.sUS r210 = r4;
        if (r29.hasNext() == false) goto L60;
        com.bytedance.sdk.component.adexpress.dynamic.vG.so r115 = r29.next();
        com.bytedance.sdk.component.adexpress.dynamic.vG.sUS r211 = r115.Wyp().NB();
        String r30 = r211.Gp();
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.vG.so> r212 = r29;
        int r31 = r211.qd();
        if (TextUtils.equals(r30, "flex") == true) goto L59;
        if (r31 == 1) goto L59;
        if (r31 == 2) goto L59;
        icD.vG r32 = this.icD.pvs(r115);
        if (r32 == null) goto L59;
        r114 = r114 + r32.pvs;
    L59:
        r4 = r210;
        r29 = r212;
        goto L48
    L60:
        float r33 = Math.max(r15 - r114, 0.0f);
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.vG.so> r34 = r112.iterator();
        float r116 = 0.0f;
    L62:
        if (r34.hasNext() == false) goto L72;
        com.bytedance.sdk.component.adexpress.dynamic.vG.so r117 = r34.next();
        com.bytedance.sdk.component.adexpress.dynamic.vG.sUS r118 = r117.Wyp().NB();
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.vG.so> r213 = r34;
        if (r118.qd() == 1) goto L70;
        if (r118.qd() == 2) goto L70;
        icD.vG r35 = this.icD.pvs(r117);
        if (r35 == null) goto L70;
        r116 = r116 + r35.pvs;
    L70:
        r34 = r213;
        goto L62
    L72:
        if (r116 < r15) goto L74;
    L87:
        float r36 = 0.0f;
    L88:
        float r39 = 0.0f;
    L89:
        r17.pvs += r36;
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.vG.so> r40 = r112.iterator();
        float r119 = 0.0f;
    L91:
        if (r40.hasNext() == false) goto L104;
        com.bytedance.sdk.component.adexpress.dynamic.vG.so r120 = r40.next();
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.vG.so> r121 = r40;
        if (this.icD.pvs(r120) == null) goto L95;
        float r41 = this.icD.pvs(r120).icD;
    L96:
        com.bytedance.sdk.component.adexpress.dynamic.vG.sUS r122 = r120.Wyp().NB();
        float r214 = r41;
        String r215 = r21;
        if (r122.qd() != 1) goto L99;
    L102:
        float r42 = 0.0f;
    L103:
        r119 = Math.max(r119, r42);
        r40 = r121;
        r21 = r215;
        goto L91
    L99:
        if (r122.qd() == 2) goto L102;
        r42 = r214;
        goto L103
    L95:
        r41 = 0.0f;
        goto L96
    L104:
        String r216 = r21;
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.vG.so> r43 = r112.iterator();
        r111 = r111;
    L106:
        if (r43.hasNext() == false) goto L146;
        com.bytedance.sdk.component.adexpress.dynamic.vG.so r44 = r43.next();
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.vG.so> r310 = r43;
        icD.vG r45 = this.icD.pvs(r44);
        String r217 = r22;
        com.bytedance.sdk.component.adexpress.dynamic.vG.sUS r46 = r44.Wyp().NB();
        String r123 = r10;
        float r124 = r46.sq();
        float r218 = r111;
        float r125 = r46.CjQ();
        float r219 = r15;
        float r126 = r46.ea();
        float r220 = r39;
        float r47 = r46.ZsW();
        com.bytedance.sdk.component.adexpress.dynamic.vG.Mxy r221 = r17;
        if (r45 != null) goto L110;
        float r48 = 0.0f;
    L111:
        if (r45 != null) goto L113;
        float r49 = 0.0f;
    L114:
        com.bytedance.sdk.component.adexpress.dynamic.vG.so r311 = r2;
        if (TextUtils.equals(r2.vG(), "root") == false) goto L117;
        float r50 = r25;
    L118:
        int r312 = r25;
        if (r46.qd() != 1) goto L121;
        com.bytedance.sdk.component.adexpress.dynamic.vG.icD r51 = r37;
        com.bytedance.sdk.component.adexpress.dynamic.vG.Mxy r52 = pvs(r51, r46, (r48 - r125) - r47, (r49 - r124) - r126);
    L122:
        com.bytedance.sdk.component.adexpress.dynamic.vG.Mxy r313 = r52;
        if (r46.qd() != 2) goto L125;
        com.bytedance.sdk.component.adexpress.dynamic.vG.Mxy r53 = pvs(r46, this.icD.pvs(this.vG), new icD.vG((r48 - r125) - r47, (r49 - r124) - r126));
    L126:
        String r54 = r210.UYh();
        if (r119 > r49) goto L129;
    L137:
        float r55 = 0.0f;
    L138:
        com.bytedance.sdk.component.adexpress.dynamic.vG.icD r127 = new com.bytedance.sdk.component.adexpress.dynamic.vG.icD();
        r127.pvs = r53.pvs + r47;
        r127.icD = (r53.icD + r124) + r55;
        r127.vG = (r48 - r125) - r47;
        r127.Jd = (r49 - r124) - r126;
        r127.NB = r51.NB + "." + r44.vG();
        r127.so = r51;
        r127.sUS = r44;
        r33 = r33;
        r127.Mxy = r33;
        List<com.bytedance.sdk.component.adexpress.dynamic.vG.so> r56 = r112;
        r127.Wyp = r56;
        r44.vG(r127.pvs);
        r127.sUS.Jd(r127.icD);
        r127.sUS.NB(r127.vG);
        r127.sUS.sUS(r127.Jd);
        float r57 = r50;
        r51.yiw.get(r312).add(pvs(r127, r57));
        if (r46.qd() != 1) goto L141;
        com.bytedance.sdk.component.adexpress.dynamic.vG.Mxy r58 = r221;
    L145:
        r112 = r56;
        r111 = r57;
        r17 = r58;
        r25 = r312;
        r10 = r123;
        r22 = r217;
        r15 = r219;
        r39 = r220;
        r2 = r311;
        r43 = r310;
        goto L106
    L141:
        if (r46.qd() == 2) goto L143;
        r58 = r221;
        r58.pvs += r48 + r220;
        goto L145
    L143:
        r58 = r221;
        goto L145
    L129:
        if (TextUtils.equals(r54, "flex-start") == true) goto L137;
        r54.hashCode();
        if (r54.equals("center") == false) goto L133;
        r55 = (r119 - r49) / 2.0f;
        goto L138
    L133:
        if (r54.equals("flex-end") == false) goto L137;
        r55 = r119 - r49;
        goto L138
    L125:
        r53 = r313;
        goto L126
    L121:
        r51 = r37;
        r52 = r221;
        goto L122
    L117:
        r50 = r218;
        goto L118
    L113:
        r49 = r45.icD;
        goto L114
    L110:
        r48 = r45.pvs;
        goto L111
    L146:
        com.bytedance.sdk.component.adexpress.dynamic.vG.Mxy r59 = r17;
        r59.pvs = r12;
        r59.icD += r119 + r28;
        r1 = r37;
        r24 = r25;
        r10 = r10;
        r3 = r26;
        r4 = r210;
        r110 = r28;
        r21 = r216;
        r2 = r2;
        goto L39
    L74:
        if (TextUtils.equals(r10, "center") == false) goto L77;
        r36 = (r15 - r116) / 2.0f;
        goto L88
    L77:
        if (TextUtils.equals(r10, "flex-end") == false) goto L80;
        r36 = r15 - r116;
        goto L88
    L80:
        if (TextUtils.equals(r10, r22) == false) goto L83;
        r36 = Wyp.pvs((r15 - r116) / (r112.size() + 1));
        r39 = r36;
        goto L89
    L83:
        if (TextUtils.equals(r10, r21) == false) goto L87;
        if (r112.size() <= 1) goto L87;
        r39 = Wyp.pvs((r15 - r116) / (r112.size() - 1.0f));
        r36 = 0.0f;
        goto L89
    L46:
        r28 = r110;
        goto L47
    L148:
        return r1;
    L22:
        if (TextUtils.equals(r11, "center") == false) goto L25;
        r23 = (r16 - r19) / 2.0f;
        goto L36
    L25:
        if (TextUtils.equals(r11, "flex-end") == false) goto L28;
        r23 = r16 - r19;
        goto L36
    L28:
        if (TextUtils.equals(r11, "space-around") == false) goto L31;
        r23 = Wyp.pvs((r16 - r19) / (r3.size() + 1));
        r110 = r23;
        goto L37
    L31:
        if (TextUtils.equals(r11, "space-between") == false) goto L35;
        if (r3.size() <= 1) goto L35;
        r110 = Wyp.pvs((r16 - r19) / (r3.size() - 1));
        r23 = 0.0f;
    L150:
        return r1;
    }

    public void pvs() {
        this.icD.pvs();
    }

    public void pvs(pvs r1) {
        this.Jd = r1;
    }

    public void pvs(com.bytedance.sdk.component.adexpress.dynamic.vG.icD r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        r3.sUS.Wyp().icD();
        List<List<com.bytedance.sdk.component.adexpress.dynamic.vG.icD>> r4 = r3.yiw;
        if (r4 != null) goto L7;
        return;
    L7:
        if (r4.size() <= 0) goto L28;
        Iterator<List<com.bytedance.sdk.component.adexpress.dynamic.vG.icD>> r5 = r4.iterator();
    L11:
        if (r5.hasNext() == false) goto L29;
        List<com.bytedance.sdk.component.adexpress.dynamic.vG.icD> r0 = r5.next();
        if (r0 == null) goto L11;
        if (r0.size() <= 0) goto L11;
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.vG.icD> r1 = r0.iterator();
    L18:
        if (r1.hasNext() == false) goto L11;
        pvs(r1.next());
        goto L18
    L29:
        return;
    }

    public void pvs(com.bytedance.sdk.component.adexpress.dynamic.vG.so r5, float r6, float r7) {
        if (r5 == null) goto L4;
        this.vG = r5;
    L4:
        com.bytedance.sdk.component.adexpress.dynamic.vG.so r8 = this.vG;
        float r0 = r8.so();
        float r1 = r8.Mxy();
        if (TextUtils.equals(r8.Wyp().NB().CvL(), "fixed") == false) goto L7;
        float r2 = r1;
    L8:
        this.icD.pvs();
        this.icD.vG(r8, r0, r2);
        icD.vG r3 = this.icD.pvs(r8);
        com.bytedance.sdk.component.adexpress.dynamic.vG.icD r4 = new com.bytedance.sdk.component.adexpress.dynamic.vG.icD();
        r4.pvs = r6;
        r4.icD = r7;
        if (r3 == null) goto L12;
        r0 = r3.pvs;
    L12:
        r4.vG = r0;
        if (r3 == null) goto L16;
        r1 = r3.icD;
    L16:
        r4.Jd = r1;
        r4.NB = "root";
        r4.Mxy = 1280.0f;
        r4.sUS = r8;
        r8.vG(r6);
        r4.sUS.Jd(r4.icD);
        r4.sUS.NB(r4.vG);
        r4.sUS.sUS(r4.Jd);
        com.bytedance.sdk.component.adexpress.dynamic.vG.icD r9 = pvs(r4, 0.0f);
        this.pvs = r9;
        pvs(r9);
        return;
    L7:
        r2 = 65536.0f;
        goto L8
    }
}
