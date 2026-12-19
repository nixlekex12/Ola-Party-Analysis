package com.bytedance.adsdk.lottie.pvs.pvs;

import android.graphics.Path;
import android.graphics.PointF;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class IP implements com.bytedance.adsdk.lottie.pvs.icD.pvs.InterfaceC0194pvs, Ju, qh {
    private final icD IP;
    private final com.bytedance.adsdk.lottie.vG.icD.Wyp.pvs Jd;
    private final com.bytedance.adsdk.lottie.pvs.icD.pvs<?, Float> Ju;
    private final com.bytedance.adsdk.lottie.pvs.icD.pvs<?, Float> Mxy;
    private final boolean NB;
    private final com.bytedance.adsdk.lottie.pvs.icD.pvs<?, Float> Wyp;
    private boolean bNS;
    private final String icD;
    private final com.bytedance.adsdk.lottie.pvs.icD.pvs<?, Float> kj;
    private final Path pvs;
    private final com.bytedance.adsdk.lottie.pvs.icD.pvs<?, Float> qh;
    private final boolean sUS;
    private final com.bytedance.adsdk.lottie.pvs.icD.pvs<?, PointF> so;
    private final com.bytedance.adsdk.lottie.so vG;
    private final com.bytedance.adsdk.lottie.pvs.icD.pvs<?, Float> yiw;

    /* JADX INFO: renamed from: com.bytedance.adsdk.lottie.pvs.pvs.IP$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] pvs = null;

        static {
            int[] r0 = new int[com.bytedance.adsdk.lottie.vG.icD.Wyp.pvs.values().length];
            pvs = r0;
            r0[com.bytedance.adsdk.lottie.vG.icD.Wyp.pvs.pvs.ordinal()] = 1;     // Catch: NoSuchFieldError -> L6
        L8:
            pvs[com.bytedance.adsdk.lottie.vG.icD.Wyp.pvs.icD.ordinal()] = 2;     // Catch: NoSuchFieldError -> L7
            return;
        }
    }

    public IP(com.bytedance.adsdk.lottie.so r8, com.bytedance.adsdk.lottie.vG.vG.pvs r9, com.bytedance.adsdk.lottie.vG.icD.Wyp r10) {
        this.pvs = new Path();
        this.IP = new icD();
        this.vG = r8;
        this.icD = r10.pvs();
        com.bytedance.adsdk.lottie.vG.icD.Wyp.pvs r11 = r10.icD();
        this.Jd = r11;
        this.NB = r10.Wyp();
        this.sUS = r10.qh();
        com.bytedance.adsdk.lottie.pvs.icD.pvs<Float, Float> r0 = r10.vG().pvs();
        this.yiw = r0;
        com.bytedance.adsdk.lottie.pvs.icD.pvs<PointF, PointF> r1 = r10.Jd().pvs();
        this.so = r1;
        com.bytedance.adsdk.lottie.pvs.icD.pvs<Float, Float> r2 = r10.NB().pvs();
        this.Mxy = r2;
        com.bytedance.adsdk.lottie.pvs.icD.pvs<Float, Float> r3 = r10.yiw().pvs();
        this.qh = r3;
        com.bytedance.adsdk.lottie.pvs.icD.pvs<Float, Float> r4 = r10.Mxy().pvs();
        this.Ju = r4;
        com.bytedance.adsdk.lottie.vG.icD.Wyp.pvs r5 = com.bytedance.adsdk.lottie.vG.icD.Wyp.pvs.pvs;
        if (r11 != r5) goto L5;
        this.Wyp = r10.sUS().pvs();
        com.bytedance.adsdk.lottie.pvs.icD.pvs<Float, Float> r12 = r10.so().pvs();
    L6:
        this.kj = r12;
        r9.pvs(r0);
        r9.pvs(r1);
        r9.pvs(r2);
        r9.pvs(r3);
        r9.pvs(r4);
        if (r11 != r5) goto L9;
        r9.pvs(this.Wyp);
        r9.pvs(this.kj);
    L9:
        r0.pvs(this);
        r1.pvs(this);
        r2.pvs(this);
        r3.pvs(this);
        r4.pvs(this);
        if (r11 != r5) goto L13;
        this.Wyp.pvs(this);
        this.kj.pvs(this);
        return;
    L13:
        return;
    L5:
        r12 = null;
        this.Wyp = null;
        goto L6
    }

    private void NB() {
        int r1 = (int) Math.floor(this.yiw.yiw().floatValue());
        com.bytedance.adsdk.lottie.pvs.icD.pvs<?, Float> r2 = this.Mxy;
        if (r2 != null) goto L5;
        double r3 = 0.0d;
    L6:
        double r4 = Math.toRadians(r3 - 90.0d);
        double r6 = r1;
        float r5 = this.Ju.yiw().floatValue() / 100.0f;
        float r7 = this.qh.yiw().floatValue();
        double r8 = r7;
        float r10 = (float) (Math.cos(r4) * r8);
        float r11 = (float) (Math.sin(r4) * r8);
        this.pvs.moveTo(r10, r11);
        double r12 = (float) (6.283185307179586d / r6);
        double r9 = r4 + r12;
        double r13 = Math.ceil(r6);
        int r14 = 0;
    L8:
        if (r14 >= r13) goto L14;
        float r15 = (float) (Math.cos(r9) * r8);
        double r23 = r13;
        float r16 = (float) (r8 * Math.sin(r9));
        if (r5 == 0.0f) goto L12;
        double r17 = (float) (Math.atan2(r11, r10) - 1.5707963267948966d);
        float r18 = (float) Math.cos(r17);
        float r19 = (float) Math.sin(r17);
        double r20 = (float) (Math.atan2(r16, r15) - 1.5707963267948966d);
        float r21 = (r7 * r5) * 0.25f;
        this.pvs.cubicTo(r10 - (r18 * r21), r11 - (r19 * r21), r15 + (((float) Math.cos(r20)) * r21), r16 + (r21 * ((float) Math.sin(r20))), r15, r16);
    L13:
        r9 = r9 + r12;
        r14 = r14 + 1;
        r11 = r16;
        r10 = r15;
        r13 = r23;
        r8 = r8;
        r12 = r12;
        goto L8
    L12:
        this.pvs.lineTo(r15, r16);
        goto L13
    L14:
        PointF r22 = this.so.yiw();
        this.pvs.offset(r22.x, r22.y);
        this.pvs.close();
        return;
    L5:
        r3 = r2.yiw().floatValue();
        goto L6
    }

    private void icD() {
        this.bNS = false;
        this.vG.invalidateSelf();
    }

    private void vG() {
        float r1 = this.yiw.yiw().floatValue();
        com.bytedance.adsdk.lottie.pvs.icD.pvs<?, Float> r2 = this.Mxy;
        if (r2 != null) goto L5;
        double r3 = 0.0d;
    L6:
        double r4 = Math.toRadians(r3 - 90.0d);
        double r6 = r1;
        float r5 = (float) (6.283185307179586d / r6);
        if (this.sUS == false) goto L9;
        r5 = r5 * (-1.0f);
    L9:
        float r8 = r5 / 2.0f;
        float r7 = r1 - ((int) r1);
        if (r7 == 0.0f) goto L12;
        r4 = r4 + ((double) ((1.0f - r7) * r8));
    L12:
        float r11 = this.qh.yiw().floatValue();
        float r12 = this.Wyp.yiw().floatValue();
        com.bytedance.adsdk.lottie.pvs.icD.pvs<?, Float> r13 = this.kj;
        if (r13 == null) goto L15;
        float r14 = r13.yiw().floatValue() / 100.0f;
    L16:
        com.bytedance.adsdk.lottie.pvs.icD.pvs<?, Float> r15 = this.Ju;
        if (r15 == null) goto L19;
        float r16 = r15.yiw().floatValue() / 100.0f;
    L20:
        if (r7 == 0.0f) goto L22;
        float r17 = ((r11 - r12) * r7) + r12;
        double r9 = r17;
        float r10 = (float) (r9 * Math.cos(r4));
        float r18 = (float) (r9 * Math.sin(r4));
        this.pvs.moveTo(r10, r18);
        double r19 = r4 + ((double) ((r5 * r7) / 2.0f));
    L23:
        double r20 = Math.ceil(r6) * 2.0d;
        int r21 = 0;
        boolean r22 = false;
    L24:
        double r110 = r21;
        if (r110 >= r20) goto L68;
        if (r22 == false) goto L28;
        float r24 = r11;
    L30:
        if (r17 != 0.0f) goto L32;
    L34:
        float r23 = r8;
    L36:
        if (r17 != 0.0f) goto L38;
    L40:
        float r25 = r24;
    L41:
        double r111 = r25;
        double r33 = r20;
        float r26 = (float) (r111 * Math.cos(r19));
        float r27 = (float) (r111 * Math.sin(r19));
        if (r14 == 0.0f) goto L44;
    L46:
        float r112 = r14;
        double r113 = (float) (Math.atan2(r18, r10) - 1.5707963267948966d);
        float r114 = (float) Math.cos(r113);
        float r115 = (float) Math.sin(r113);
        double r116 = (float) (Math.atan2(r27, r26) - 1.5707963267948966d);
        float r117 = (float) Math.cos(r116);
        float r118 = (float) Math.sin(r116);
        if (r22 == false) goto L49;
        float r119 = r112;
    L50:
        if (r22 == false) goto L52;
        float r120 = r16;
    L53:
        if (r22 == false) goto L55;
        float r31 = r12;
    L56:
        if (r22 == false) goto L58;
        float r32 = r11;
    L59:
        float r34 = (r31 * r119) * 0.47829f;
        float r35 = r114 * r34;
        float r36 = r34 * r115;
        float r37 = (r32 * r120) * 0.47829f;
        float r121 = r117 * r37;
        float r38 = r37 * r118;
        if (r7 == 0.0f) goto L66;
        if (r21 != 0) goto L64;
        r35 = r35 * r7;
        r36 = r36 * r7;
        goto L66
    L64:
        if (r110 != (r33 - 1.0d)) goto L66;
        r121 = r121 * r7;
        r38 = r38 * r7;
    L66:
        this.pvs.cubicTo(r10 - r35, r18 - r36, r26 + r121, r27 + r38, r26, r27);
    L67:
        r19 = r19 + ((double) r23);
        r22 = !r22;
        r21 = r21 + 1;
        r10 = r26;
        r18 = r27;
        r14 = r112;
        r17 = r17;
        r8 = r8;
        r5 = r5;
        r20 = r33;
        goto L24
    L58:
        r32 = r12;
        goto L59
    L55:
        r31 = r11;
        goto L56
    L52:
        r120 = r112;
        goto L53
    L49:
        r119 = r16;
        goto L50
    L44:
        if (r16 != 0.0f) goto L46;
        this.pvs.lineTo(r26, r27);
        r112 = r14;
        goto L67
    L38:
        if (r110 != (r20 - 1.0d)) goto L40;
        r25 = r17;
        goto L41
    L32:
        if (r110 != (r20 - 2.0d)) goto L34;
        r23 = (r5 * r7) / 2.0f;
        goto L36
    L28:
        r24 = r12;
        goto L30
    L68:
        PointF r28 = this.so.yiw();
        this.pvs.offset(r28.x, r28.y);
        this.pvs.close();
        return;
    L22:
        double r29 = r11;
        float r30 = (float) (Math.cos(r4) * r29);
        float r39 = (float) (r29 * Math.sin(r4));
        this.pvs.moveTo(r30, r39);
        r19 = r4 + ((double) r8);
        r10 = r30;
        r18 = r39;
        r17 = 0.0f;
        goto L23
    L19:
        r16 = 0.0f;
        goto L20
    L15:
        r14 = 0.0f;
        goto L16
    L5:
        r3 = r2.yiw().floatValue();
        goto L6
    }

    @Override // com.bytedance.adsdk.lottie.pvs.pvs.Ju
    public Path Jd() {
        if (this.bNS == true) goto L5;
        this.pvs.reset();
        if (this.NB == false) goto L10;
    L8:
        this.bNS = true;
        return this.pvs;
    L10:
        int r0 = AnonymousClass1.pvs[this.Jd.ordinal()];
        if (r0 != 1) goto L13;
        vG();
    L17:
        this.pvs.close();
        this.IP.pvs(this.pvs);
        goto L8
    L13:
        if (r0 != 2) goto L17;
        NB();
        goto L17
    L5:
        return this.pvs;
    }

    @Override // com.bytedance.adsdk.lottie.pvs.icD.pvs.InterfaceC0194pvs
    public void pvs() {
        icD();
    }

    @Override // com.bytedance.adsdk.lottie.pvs.pvs.vG
    public void pvs(List<vG> r4, List<vG> r5) {
        int r6 = 0;
    L4:
        if (r6 >= r4.size()) goto L11;
        vG r0 = r4.get(r6);
        if ((r0 instanceof rCZ) == false) goto L10;
        rCZ r1 = (rCZ) r0;
        if (r1.icD() != com.bytedance.adsdk.lottie.vG.icD.zM.pvs.pvs) goto L10;
        this.IP.pvs(r1);
        r1.pvs(this);
    L10:
        r6 = r6 + 1;
        goto L4
    }
}
