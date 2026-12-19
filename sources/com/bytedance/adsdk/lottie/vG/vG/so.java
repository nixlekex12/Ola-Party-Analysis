package com.bytedance.adsdk.lottie.vG.vG;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.util.LongSparseArray;
import com.bytedance.adsdk.lottie.pvs.icD.bNS;
import com.bytedance.adsdk.lottie.vG.icD.mnm;
import com.bytedance.adsdk.lottie.vG.pvs.qh;
import com.bytedance.adsdk.lottie.zM;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class so extends com.bytedance.adsdk.lottie.vG.vG.pvs {
    private com.bytedance.adsdk.lottie.pvs.icD.pvs<Typeface, Typeface> CvL;
    private final List<pvs> IP;
    private final LongSparseArray<String> Ju;
    private final Matrix Mxy;
    private com.bytedance.adsdk.lottie.pvs.icD.pvs<Float, Float> OT;
    private final Paint Wyp;
    private com.bytedance.adsdk.lottie.pvs.icD.pvs<Float, Float> ZhG;
    private final bNS bNS;
    private com.bytedance.adsdk.lottie.pvs.icD.pvs<Integer, Integer> cR;
    private com.bytedance.adsdk.lottie.pvs.icD.pvs<Float, Float> dX;
    private com.bytedance.adsdk.lottie.pvs.icD.pvs<Float, Float> dyT;
    private final Map<com.bytedance.adsdk.lottie.vG.Jd, List<com.bytedance.adsdk.lottie.pvs.pvs.Jd>> kj;
    private final com.bytedance.adsdk.lottie.so mnm;
    private com.bytedance.adsdk.lottie.pvs.icD.pvs<Float, Float> ny;
    private final Paint qh;
    private com.bytedance.adsdk.lottie.pvs.icD.pvs<Integer, Integer> rCZ;
    private final RectF so;
    private com.bytedance.adsdk.lottie.pvs.icD.pvs<Integer, Integer> uc;
    private final com.bytedance.adsdk.lottie.sUS vA;
    private final StringBuilder yiw;
    private com.bytedance.adsdk.lottie.pvs.icD.pvs<Integer, Integer> zM;

    /* JADX INFO: renamed from: com.bytedance.adsdk.lottie.vG.vG.so$3, reason: invalid class name */
    static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] pvs = null;

        static {
            int[] r0 = new int[com.bytedance.adsdk.lottie.vG.icD.pvs.values().length];
            pvs = r0;
            r0[com.bytedance.adsdk.lottie.vG.icD.pvs.pvs.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L10:
            pvs[com.bytedance.adsdk.lottie.vG.icD.pvs.icD.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L12:
            pvs[com.bytedance.adsdk.lottie.vG.icD.pvs.vG.ordinal()] = 3;     // Catch: NoSuchFieldError -> L9
            return;
        }
    }

    private static class pvs {
        private float icD;
        private String pvs;

        private pvs() {
            this.pvs = "";
        }

        /* synthetic */ pvs(AnonymousClass1 r1) {
            this();
        }

        static /* synthetic */ String icD(pvs r0) {
            return r0.pvs;
        }

        static /* synthetic */ float pvs(pvs r0) {
            return r0.icD;
        }

        void pvs(String r1, float r2) {
            this.pvs = r1;
            this.icD = r2;
        }
    }

    so(com.bytedance.adsdk.lottie.so r3, Jd r4) {
        super(r3, r4);
        this.yiw = new StringBuilder(2);
        this.so = new RectF();
        this.Mxy = new Matrix();
        final int r1 = 1;
        this.Wyp = new AnonymousClass1(this, r1);
        this.qh = new AnonymousClass2(this, r1);
        this.kj = new HashMap();
        this.Ju = new LongSparseArray();
        this.IP = new ArrayList();
        this.mnm = r3;
        this.vA = r4.pvs();
        bNS r5 = r4.zM().Jd();
        this.bNS = r5;
        r5.pvs(this);
        pvs(r5);
        qh r6 = r4.uc();
        if (r6 == null) goto L7;
        com.bytedance.adsdk.lottie.vG.pvs.pvs r7 = r6.pvs;
        if (r7 == null) goto L7;
        com.bytedance.adsdk.lottie.pvs.icD.pvs<Integer, Integer> r8 = r7.pvs();
        this.cR = r8;
        r8.pvs(this);
        pvs(this.cR);
    L7:
        if (r6 == null) goto L11;
        com.bytedance.adsdk.lottie.vG.pvs.pvs r9 = r6.icD;
        if (r9 == null) goto L11;
        com.bytedance.adsdk.lottie.pvs.icD.pvs<Integer, Integer> r10 = r9.pvs();
        this.uc = r10;
        r10.pvs(this);
        pvs(this.uc);
    L11:
        if (r6 == null) goto L15;
        com.bytedance.adsdk.lottie.vG.pvs.icD r11 = r6.vG;
        if (r11 == null) goto L15;
        com.bytedance.adsdk.lottie.pvs.icD.pvs<Float, Float> r12 = r11.pvs();
        this.OT = r12;
        r12.pvs(this);
        pvs(this.OT);
    L15:
        if (r6 == null) goto L20;
        com.bytedance.adsdk.lottie.vG.pvs.icD r13 = r6.Jd;
        if (r13 == null) goto L21;
        com.bytedance.adsdk.lottie.pvs.icD.pvs<Float, Float> r14 = r13.pvs();
        this.ZhG = r14;
        r14.pvs(this);
        pvs(this.ZhG);
        return;
    L21:
        return;
    }

    private boolean icD(int r3) {
        if (Character.getType(r3) != 16) goto L5;
        return true;
    L5:
        if (Character.getType(r3) != 27) goto L7;
        return true;
    L7:
        if (Character.getType(r3) != 6) goto L9;
        return true;
    L9:
        if (Character.getType(r3) != 28) goto L11;
        return true;
    L11:
        if (Character.getType(r3) != 8) goto L13;
        return true;
    L13:
        if (Character.getType(r3) == 19) goto L23;
        return false;
    L23:
        return true;
    }

    private Typeface pvs(com.bytedance.adsdk.lottie.vG.vG r2) {
        com.bytedance.adsdk.lottie.pvs.icD.pvs<Typeface, Typeface> r0 = this.CvL;
        if (r0 == null) goto L7;
        Typeface r1 = r0.yiw();
        if (r1 == null) goto L7;
        return r1;
    L7:
        Typeface r3 = this.mnm.pvs(r2);
        if (r3 == null) goto L11;
        return r3;
    L11:
        return r2.Jd();
    }

    private pvs pvs(int r5) {
        int r0 = this.IP.size();
    L3:
        if (r0 >= r5) goto L6;
        this.IP.add(new pvs(null));
        r0 = r0 + 1;
        goto L3
    L6:
        return this.IP.get(r5 - 1);
    }

    private String pvs(String r6, int r7) {
        int r0 = r6.codePointAt(r7);
        int r1 = Character.charCount(r0) + r7;
    L4:
        if (r1 >= r6.length()) goto L8;
        int r2 = r6.codePointAt(r1);
        if (icD(r2) == false) goto L8;
        r1 = r1 + Character.charCount(r2);
        r0 = (r0 * 31) + r2;
    L8:
        long r3 = r0;
        if (this.Ju.indexOfKey(r3) >= 0) goto L11;
        this.yiw.setLength(0);
    L13:
        if (r7 >= r1) goto L15;
        int r4 = r6.codePointAt(r7);
        this.yiw.appendCodePoint(r4);
        r7 = r7 + Character.charCount(r4);
        goto L13
    L15:
        String r8 = this.yiw.toString();
        this.Ju.put(r3, r8);
        return r8;
    L11:
        return this.Ju.get(r3);
    }

    private List<com.bytedance.adsdk.lottie.pvs.pvs.Jd> pvs(com.bytedance.adsdk.lottie.vG.Jd r9) {
        if (this.kj.containsKey(r9) == true) goto L5;
        List<mnm> r0 = r9.pvs();
        int r1 = r0.size();
        ArrayList r2 = new ArrayList(r1);
        int r3 = 0;
    L7:
        if (r3 >= r1) goto L9;
        mnm r4 = r0.get(r3);
        r2.add(new com.bytedance.adsdk.lottie.pvs.pvs.Jd(this.mnm, this, r4, this.vA));
        r3 = r3 + 1;
        goto L7
    L9:
        this.kj.put(r9, r2);
        return r2;
    L5:
        return this.kj.get(r9);
    }

    private List<String> pvs(String r3) {
        return Arrays.asList(r3.replaceAll("\r\n", "\r").replaceAll("\u0003", "\r").replaceAll("\n", "\r").split("\r"));
    }

    private List<pvs> pvs(String r17, float r18, com.bytedance.adsdk.lottie.vG.vG r19, float r20, float r21, boolean r22) {
        int r4 = 0;
        float r5 = 0.0f;
        int r6 = 0;
        int r7 = 0;
        boolean r8 = false;
        float r9 = 0.0f;
        int r10 = 0;
        float r11 = 0.0f;
    L4:
        if (r4 >= r17.length()) goto L28;
        char r12 = r17.charAt(r4);
        if (r22 == false) goto L10;
        com.bytedance.adsdk.lottie.vG.Jd r13 = this.vA.Wyp().get(com.bytedance.adsdk.lottie.vG.Jd.pvs(r12, r19.pvs(), r19.vG()));
        if (r13 == null) goto L26;
        float r14 = (((float) r13.icD()) * r20) * com.bytedance.adsdk.lottie.sUS.sUS.pvs();
    L11:
        float r15 = r14 + r21;
        if (r12 != ' ') goto L14;
        r8 = true;
        r11 = r15;
    L17:
        r5 = r5 + r15;
        if (r18 <= 0.0f) goto L26;
        if (r5 < r18) goto L26;
        if (r12 == ' ') goto L26;
        r6 = r6 + 1;
        pvs r16 = pvs(r6);
        if (r10 != r7) goto L25;
        String r23 = r17.substring(r7, r4);
        String r24 = r23.trim();
        r16.pvs(r24, (r5 - r15) - ((r24.length() - r23.length()) * r11));
        r7 = r4;
        r10 = r7;
        r5 = r15;
        r9 = r5;
        goto L26
    L25:
        String r25 = r17.substring(r7, r10 - 1);
        String r110 = r25.trim();
        r16.pvs(r110, ((r5 - r9) - ((r25.length() - r110.length()) * r11)) - r11);
        r5 = r9;
        r7 = r10;
        goto L26
    L14:
        if (r8 == false) goto L16;
        r10 = r4;
        r9 = r15;
        r8 = false;
        goto L17
    L16:
        r9 = r9 + r15;
    L26:
        r4 = r4 + 1;
        goto L4
    L10:
        r14 = this.Wyp.measureText(r17.substring(r4, r4 + 1));
        goto L11
    L28:
        if (r5 <= 0.0f) goto L31;
        r6 = r6 + 1;
        pvs(r6).pvs(r17.substring(r7), r5);
    L31:
        return this.IP.subList(0, r6);
    }

    private void pvs(Canvas r7, com.bytedance.adsdk.lottie.vG.icD r8, int r9, float r10) {
        PointF r0 = r8.kj;
        PointF r1 = r8.Ju;
        float r2 = com.bytedance.adsdk.lottie.sUS.sUS.pvs();
        float r3 = 0.0f;
        if (r0 != null) goto L5;
        float r4 = 0.0f;
    L6:
        float r11 = ((r9 * r8.sUS) * r2) + r4;
        if (r0 != null) goto L9;
        float r5 = 0.0f;
    L10:
        if (r1 == null) goto L13;
        r3 = r1.x;
    L13:
        int r12 = AnonymousClass3.pvs[r8.Jd.ordinal()];
        if (r12 != 1) goto L16;
        r7.translate(r5, r11);
        return;
    L16:
        if (r12 != 2) goto L18;
        r7.translate((r5 + r3) - r10, r11);
        return;
    L18:
        if (r12 != 3) goto L26;
        r7.translate((r5 + (r3 / 2.0f)) - (r10 / 2.0f), r11);
        return;
    L26:
        return;
    L9:
        r5 = r0.x;
        goto L10
    L5:
        r4 = ((r8.sUS * 0.6f) * r2) + r0.y;
        goto L6
    }

    private void pvs(Path r3, Paint r4, Canvas r5) {
        if (r4.getColor() != 0) goto L6;
        return;
    L6:
        if (r4.getStyle() == Paint.Style.STROKE) goto L8;
    L10:
        r5.drawPath(r3, r4);
        return;
    L8:
        if (r4.getStrokeWidth() != 0.0f) goto L10;
    }

    private void pvs(com.bytedance.adsdk.lottie.vG.Jd r8, float r9, com.bytedance.adsdk.lottie.vG.icD r10, Canvas r11) {
        List<com.bytedance.adsdk.lottie.pvs.pvs.Jd> r12 = pvs(r8);
        int r1 = 0;
    L4:
        if (r1 >= r12.size()) goto L10;
        Path r2 = r12.get(r1).Jd();
        r2.computeBounds(this.so, false);
        this.Mxy.reset();
        this.Mxy.preTranslate(0.0f, (-r10.yiw) * com.bytedance.adsdk.lottie.sUS.sUS.pvs());
        this.Mxy.preScale(r9, r9);
        r2.transform(this.Mxy);
        if (r10.qh == false) goto L8;
        pvs(r2, this.Wyp, r11);
        Paint r3 = this.qh;
    L9:
        pvs(r2, r3, r11);
        r1 = r1 + 1;
        goto L4
    L8:
        pvs(r2, this.qh, r11);
        r3 = this.Wyp;
        goto L9
    }

    private void pvs(com.bytedance.adsdk.lottie.vG.icD r2, Matrix r3) {
        com.bytedance.adsdk.lottie.pvs.icD.pvs<Integer, Integer> r4 = this.zM;
        if (r4 == null) goto L5;
    L4:
        this.Wyp.setColor(r4.yiw().intValue());
    L9:
        com.bytedance.adsdk.lottie.pvs.icD.pvs<Integer, Integer> r5 = this.rCZ;
        if (r5 == null) goto L12;
    L11:
        this.qh.setColor(r5.yiw().intValue());
    L17:
        if (this.Jd.pvs() != null) goto L19;
        int r6 = 100;
    L20:
        int r7 = (r6 * 255) / 100;
        this.Wyp.setAlpha(r7);
        this.qh.setAlpha(r7);
        com.bytedance.adsdk.lottie.pvs.icD.pvs<Float, Float> r8 = this.ny;
        if (r8 == null) goto L24;
        this.qh.setStrokeWidth(r8.yiw().floatValue());
        return;
    L24:
        com.bytedance.adsdk.lottie.pvs.icD.pvs<Float, Float> r9 = this.OT;
        if (r9 == null) goto L28;
        this.qh.setStrokeWidth(r9.yiw().floatValue());
        return;
    L28:
        this.qh.setStrokeWidth(r2.Wyp * com.bytedance.adsdk.lottie.sUS.sUS.pvs());
        return;
    L19:
        r6 = this.Jd.pvs().yiw().intValue();
        goto L20
    L12:
        r5 = this.uc;
        if (r5 != null) goto L11;
        this.qh.setColor(r2.Mxy);
        goto L17
    L5:
        r4 = this.cR;
        if (r4 != null) goto L4;
        this.Wyp.setColor(r2.so);
        goto L9
    }

    private void pvs(com.bytedance.adsdk.lottie.vG.icD r21, Matrix r22, com.bytedance.adsdk.lottie.vG.vG r23, Canvas r24) {
        com.bytedance.adsdk.lottie.pvs.icD.pvs<Float, Float> r0 = this.dX;
        if (r0 == null) goto L5;
        float r1 = r0.yiw().floatValue();
    L6:
        float r10 = r1 / 100.0f;
        float r11 = com.bytedance.adsdk.lottie.sUS.sUS.pvs(r22);
        List<String> r12 = pvs(r21.pvs);
        int r13 = r12.size();
        float r2 = r21.NB / 10.0f;
        com.bytedance.adsdk.lottie.pvs.icD.pvs<Float, Float> r3 = this.dyT;
        if (r3 == null) goto L9;
    L8:
        r2 = r2 + r3.yiw().floatValue();
    L12:
        float r14 = r2;
        int r6 = 0;
        int r7 = -1;
    L13:
        if (r6 >= r13) goto L23;
        String r4 = r12.get(r6);
        PointF r5 = r21.Ju;
        if (r5 != null) goto L17;
        float r8 = 0.0f;
    L18:
        int r17 = r6;
        List<pvs> r9 = pvs(r4, r8, r23, r10, r14, true);
        int r15 = 0;
    L20:
        if (r15 >= r9.size()) goto L22;
        pvs r16 = r9.get(r15);
        int r18 = r7 + 1;
        r24.save();
        pvs(r24, r21, r18, pvs.pvs(r16));
        pvs(pvs.icD(r16), r21, r23, r24, r11, r10, r14);
        r24.restore();
        r15 = r15 + 1;
        r9 = r9;
        r7 = r18;
        goto L20
    L22:
        r6 = r17 + 1;
        goto L13
    L17:
        r8 = r5.x;
        goto L18
    L23:
        return;
    L9:
        r3 = this.ZhG;
        if (r3 == null) goto L12;
    L5:
        r1 = r21.vG;
        goto L6
    }

    private void pvs(com.bytedance.adsdk.lottie.vG.icD r19, com.bytedance.adsdk.lottie.vG.vG r20, Canvas r21) {
        Typeface r0 = pvs(r20);
        if (r0 != null) goto L5;
        return;
    L5:
        String r1 = r19.pvs;
        zM r2 = this.mnm.uc();
        if (r2 == null) goto L8;
        r1 = r2.icD(NB(), r1);
    L8:
        this.Wyp.setTypeface(r0);
        com.bytedance.adsdk.lottie.pvs.icD.pvs<Float, Float> r3 = this.dX;
        if (r3 == null) goto L11;
        float r4 = r3.yiw().floatValue();
    L12:
        this.Wyp.setTextSize(com.bytedance.adsdk.lottie.sUS.sUS.pvs() * r4);
        this.qh.setTypeface(this.Wyp.getTypeface());
        this.qh.setTextSize(this.Wyp.getTextSize());
        float r5 = r19.NB / 10.0f;
        com.bytedance.adsdk.lottie.pvs.icD.pvs<Float, Float> r6 = this.dyT;
        if (r6 == null) goto L15;
    L14:
        r5 = r5 + r6.yiw().floatValue();
    L18:
        float r11 = ((r5 * com.bytedance.adsdk.lottie.sUS.sUS.pvs()) * r4) / 100.0f;
        List<String> r12 = pvs(r1);
        int r13 = r12.size();
        int r7 = 0;
        int r15 = -1;
    L19:
        if (r7 >= r13) goto L29;
        String r8 = r12.get(r7);
        PointF r9 = r19.Ju;
        if (r9 != null) goto L23;
        float r10 = 0.0f;
    L24:
        int r17 = r7;
        List<pvs> r14 = pvs(r8, r10, r20, 0.0f, r11, false);
        int r16 = 0;
    L26:
        if (r16 >= r14.size()) goto L28;
        pvs r18 = r14.get(r16);
        r15 = r15 + 1;
        r21.save();
        pvs(r21, r19, r15, pvs.pvs(r18));
        pvs(pvs.icD(r18), r19, r21, r11);
        r21.restore();
        r16 = r16 + 1;
        goto L26
    L28:
        r7 = r17 + 1;
        goto L19
    L23:
        r10 = r9.x;
        goto L24
    L29:
        return;
    L15:
        r6 = this.ZhG;
        if (r6 == null) goto L18;
    L11:
        r4 = r19.vG;
        goto L12
    }

    private void pvs(String r9, Paint r10, Canvas r11) {
        if (r10.getColor() != 0) goto L6;
        return;
    L6:
        if (r10.getStyle() == Paint.Style.STROKE) goto L8;
    L10:
        r11.drawText(r9, 0, r9.length(), 0.0f, 0.0f, r10);
        return;
    L8:
        if (r10.getStrokeWidth() != 0.0f) goto L10;
    }

    private void pvs(String r1, com.bytedance.adsdk.lottie.vG.icD r2, Canvas r3) {
        if (r2.qh == false) goto L7;
        pvs(r1, this.Wyp, r3);
        Paint r4 = this.qh;
    L5:
        pvs(r1, r4, r3);
        return;
    L7:
        pvs(r1, this.qh, r3);
        r4 = this.Wyp;
        goto L5
    }

    private void pvs(String r4, com.bytedance.adsdk.lottie.vG.icD r5, Canvas r6, float r7) {
        int r0 = 0;
    L4:
        if (r0 >= r4.length()) goto L6;
        String r1 = pvs(r4, r0);
        r0 = r0 + r1.length();
        pvs(r1, r5, r6);
        r6.translate(this.Wyp.measureText(r1) + r7, 0.0f);
        goto L4
    }

    private void pvs(String r4, com.bytedance.adsdk.lottie.vG.icD r5, com.bytedance.adsdk.lottie.vG.vG r6, Canvas r7, float r8, float r9, float r10) {
        int r11 = 0;
    L4:
        if (r11 >= r4.length()) goto L9;
        int r0 = com.bytedance.adsdk.lottie.vG.Jd.pvs(r4.charAt(r11), r6.pvs(), r6.vG());
        com.bytedance.adsdk.lottie.vG.Jd r1 = this.vA.Wyp().get(r0);
        if (r1 == null) goto L8;
        pvs(r1, r9, r5, r7);
        r7.translate(((((float) r1.icD()) * r9) * com.bytedance.adsdk.lottie.sUS.sUS.pvs()) + r10, 0.0f);
    L8:
        r11 = r11 + 1;
        goto L4
    }

    @Override // com.bytedance.adsdk.lottie.vG.vG.pvs
    void icD(Canvas r3, Matrix r4, int r5) {
        com.bytedance.adsdk.lottie.vG.icD r6 = this.bNS.yiw();
        com.bytedance.adsdk.lottie.vG.vG r0 = this.vA.qh().get(r6.icD);
        if (r0 != null) goto L5;
        return;
    L5:
        r3.save();
        r3.concat(r4);
        pvs(r6, r4);
        if (this.mnm.rCZ() == false) goto L8;
        pvs(r6, r4, r0, r3);
    L9:
        r3.restore();
        return;
    L8:
        pvs(r6, r0, r3);
        goto L9
    }

    @Override // com.bytedance.adsdk.lottie.vG.vG.pvs, com.bytedance.adsdk.lottie.pvs.pvs.NB
    public void pvs(RectF r2, Matrix r3, boolean r4) {
        super.pvs(r2, r3, r4);
        r2.set(0.0f, 0.0f, this.vA.Jd().width(), this.vA.Jd().height());
    }
}
