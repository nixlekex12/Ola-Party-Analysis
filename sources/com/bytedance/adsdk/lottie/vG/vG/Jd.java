package com.bytedance.adsdk.lottie.vG.vG;

import com.bytedance.adsdk.lottie.NB.Wyp;
import com.bytedance.adsdk.lottie.vG.pvs.kj;
import com.bytedance.adsdk.lottie.vG.pvs.qh;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class Jd {
    private final float IP;
    private final long Jd;
    private final float Ju;
    private final kj Mxy;
    private final pvs NB;
    private final boolean OT;
    private final int Wyp;
    private final Wyp ZhG;
    private final float bNS;
    private final qh cR;
    private final com.bytedance.adsdk.lottie.sUS icD;
    private final int kj;
    private final float mnm;
    private final com.bytedance.adsdk.lottie.vG.icD.pvs ny;
    private final List<com.bytedance.adsdk.lottie.vG.icD.vG> pvs;
    private final int qh;
    private final icD rCZ;
    private final long sUS;
    private final List<com.bytedance.adsdk.lottie.vG.icD.so> so;
    private final List<com.bytedance.adsdk.lottie.yiw.pvs<Float>> uc;
    private final com.bytedance.adsdk.lottie.vG.pvs.Wyp vA;
    private final String vG;
    private final String yiw;
    private final com.bytedance.adsdk.lottie.vG.pvs.icD zM;

    public static final enum icD extends Enum<icD> {
        public static final icD Jd = null;
        public static final icD NB = null;
        public static final icD icD = null;
        public static final icD pvs = null;
        public static final icD sUS = null;
        public static final icD vG = null;
        private static final /* synthetic */ icD[] yiw = null;

        static {
            icD r0 = new icD("NONE", 0);
            pvs = r0;
            icD r1 = new icD("ADD", 1);
            icD = r1;
            icD r3 = new icD("INVERT", 2);
            vG = r3;
            icD r5 = new icD("LUMA", 3);
            Jd = r5;
            icD r7 = new icD("LUMA_INVERTED", 4);
            NB = r7;
            icD r9 = new icD(GrsBaseInfo.CountryCodeSource.UNKNOWN, 5);
            sUS = r9;
            yiw = new icD[]{r0, r1, r3, r5, r7, r9};
        }

        private icD(String r1, int r2) {
            super(r1, r2);
        }

        public static icD valueOf(String r1) {
            return (icD) Enum.valueOf(icD.class, r1);
        }

        public static icD[] values() {
            return (icD[]) yiw.clone();
        }
    }

    public static final enum pvs extends Enum<pvs> {
        public static final pvs Jd = null;
        public static final pvs NB = null;
        public static final pvs icD = null;
        public static final pvs pvs = null;
        public static final pvs sUS = null;
        private static final /* synthetic */ pvs[] so = null;
        public static final pvs vG = null;
        public static final pvs yiw = null;

        static {
            pvs r0 = new pvs("PRE_COMP", 0);
            pvs = r0;
            pvs r1 = new pvs("SOLID", 1);
            icD = r1;
            pvs r3 = new pvs("IMAGE", 2);
            vG = r3;
            pvs r5 = new pvs("NULL", 3);
            Jd = r5;
            pvs r7 = new pvs("SHAPE", 4);
            NB = r7;
            pvs r9 = new pvs("TEXT", 5);
            sUS = r9;
            pvs r11 = new pvs(GrsBaseInfo.CountryCodeSource.UNKNOWN, 6);
            yiw = r11;
            so = new pvs[]{r0, r1, r3, r5, r7, r9, r11};
        }

        private pvs(String r1, int r2) {
            super(r1, r2);
        }

        public static pvs valueOf(String r1) {
            return (pvs) Enum.valueOf(pvs.class, r1);
        }

        public static pvs[] values() {
            return (pvs[]) so.clone();
        }
    }

    public Jd(List<com.bytedance.adsdk.lottie.vG.icD.vG> r4, com.bytedance.adsdk.lottie.sUS r5, String r6, long r7, pvs r9, long r10, String r12, List<com.bytedance.adsdk.lottie.vG.icD.so> r13, kj r14, int r15, int r16, int r17, float r18, float r19, float r20, float r21, com.bytedance.adsdk.lottie.vG.pvs.Wyp r22, qh r23, List<com.bytedance.adsdk.lottie.yiw.pvs<Float>> r24, icD r25, com.bytedance.adsdk.lottie.vG.pvs.icD r26, boolean r27, com.bytedance.adsdk.lottie.vG.icD.pvs r28, Wyp r29) {
        this.pvs = r4;
        this.icD = r5;
        this.vG = r6;
        this.Jd = r7;
        this.NB = r9;
        this.sUS = r10;
        this.yiw = r12;
        this.so = r13;
        this.Mxy = r14;
        this.Wyp = r15;
        this.qh = r16;
        this.kj = r17;
        this.Ju = r18;
        this.IP = r19;
        this.bNS = r20;
        this.mnm = r21;
        this.vA = r22;
        this.cR = r23;
        this.uc = r24;
        this.rCZ = r25;
        this.zM = r26;
        this.OT = r27;
        this.ny = r28;
        this.ZhG = r29;
    }

    List<com.bytedance.adsdk.lottie.vG.icD.vG> IP() {
        return this.pvs;
    }

    List<com.bytedance.adsdk.lottie.yiw.pvs<Float>> Jd() {
        return this.uc;
    }

    long Ju() {
        return this.sUS;
    }

    float Mxy() {
        return this.mnm;
    }

    public long NB() {
        return this.Jd;
    }

    public boolean OT() {
        return this.OT;
    }

    List<com.bytedance.adsdk.lottie.vG.icD.so> Wyp() {
        return this.so;
    }

    public Wyp ZhG() {
        return this.ZhG;
    }

    kj bNS() {
        return this.Mxy;
    }

    int cR() {
        return this.Wyp;
    }

    float icD() {
        return this.Ju;
    }

    icD kj() {
        return this.rCZ;
    }

    int mnm() {
        return this.kj;
    }

    public com.bytedance.adsdk.lottie.vG.icD.pvs ny() {
        return this.ny;
    }

    com.bytedance.adsdk.lottie.sUS pvs() {
        return this.icD;
    }

    public String pvs(String r7) {
        StringBuilder r0 = new StringBuilder();
        r0.append(r7);
        r0.append(sUS());
        r0.append("\n");
        Jd r2 = this.icD.pvs(Ju());
        if (r2 == null) goto L10;
        String r3 = "\t\tParents: ";
    L5:
        r0.append(r3);
        r0.append(r2.sUS());
        r2 = this.icD.pvs(r2.Ju());
        if (r2 == null) goto L8;
        r3 = "->";
        goto L5
    L8:
        r0.append(r7);
        r0.append("\n");
    L10:
        if (Wyp().isEmpty() == true) goto L13;
        r0.append(r7);
        r0.append("\tMasks: ");
        r0.append(Wyp().size());
        r0.append("\n");
    L13:
        if (cR() == 0) goto L18;
        if (vA() == 0) goto L18;
        r0.append(r7);
        r0.append("\tBackground: ");
        r0.append(String.format(Locale.US, "%dx%d %X\n", new Object[]{Integer.valueOf(cR()), Integer.valueOf(vA()), Integer.valueOf(mnm())}));
    L18:
        if (this.pvs.isEmpty() == true) goto L24;
        r0.append(r7);
        r0.append("\tShapes:\n");
        Iterator<com.bytedance.adsdk.lottie.vG.icD.vG> r4 = this.pvs.iterator();
    L21:
        if (r4.hasNext() == false) goto L24;
        com.bytedance.adsdk.lottie.vG.icD.vG r5 = r4.next();
        r0.append(r7);
        r0.append("\t\t");
        r0.append(r5);
        r0.append("\n");
    L24:
        return r0.toString();
    }

    public pvs qh() {
        return this.NB;
    }

    com.bytedance.adsdk.lottie.vG.pvs.icD rCZ() {
        return this.zM;
    }

    public String sUS() {
        return this.vG;
    }

    float so() {
        return this.bNS;
    }

    public String toString() {
        return pvs("");
    }

    qh uc() {
        return this.cR;
    }

    int vA() {
        return this.qh;
    }

    float vG() {
        return this.IP / this.icD.Ju();
    }

    public String yiw() {
        return this.yiw;
    }

    com.bytedance.adsdk.lottie.vG.pvs.Wyp zM() {
        return this.vA;
    }
}
