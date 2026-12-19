package com.bytedance.adsdk.ugeno.component.flexbox;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import com.bytedance.adsdk.ugeno.icD.sUS;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class Jd {
    static final /* synthetic */ boolean vG = true;
    private final com.bytedance.adsdk.ugeno.component.flexbox.pvs Jd;
    private boolean[] NB;
    long[] icD;
    int[] pvs;
    private long[] sUS;

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.component.flexbox.Jd$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private static class icD implements Comparable<icD> {
        int icD;
        int pvs;

        private icD() {
        }

        /* synthetic */ icD(AnonymousClass1 r1) {
            this();
        }

        @Override // java.lang.Comparable
        public /* synthetic */ int compareTo(icD r1) {
            return pvs(r1);
        }

        public int pvs(icD r3) {
            int r0 = this.icD;
            int r1 = r3.icD;
            if (r0 == r1) goto L7;
            return r0 - r1;
        L7:
            return this.pvs - r3.pvs;
        }

        public String toString() {
            return "Order{order=" + this.icD + ", index=" + this.pvs + '}';
        }
    }

    static class pvs {
        int icD;
        List<vG> pvs;

        pvs() {
        }

        void pvs() {
            this.pvs = null;
            this.icD = 0;
        }
    }

    static {
    }

    Jd(com.bytedance.adsdk.ugeno.component.flexbox.pvs r1) {
        this.Jd = r1;
    }

    private int Jd(com.bytedance.adsdk.ugeno.component.flexbox.icD r1, boolean r2) {
        if (r2 == false) goto L6;
        return r1.bNS();
    L6:
        return r1.mnm();
    }

    private int Jd(boolean r1) {
        if (r1 == false) goto L6;
        return this.Jd.getPaddingBottom();
    L6:
        return this.Jd.getPaddingEnd();
    }

    private int NB(com.bytedance.adsdk.ugeno.component.flexbox.icD r1, boolean r2) {
        if (r2 == false) goto L6;
        return r1.IP();
    L6:
        return r1.Ju();
    }

    private int icD(int r4, com.bytedance.adsdk.ugeno.component.flexbox.icD r5, int r6) {
        com.bytedance.adsdk.ugeno.component.flexbox.pvs r0 = this.Jd;
        int r7 = r0.icD(r4, (((r0.getPaddingTop() + this.Jd.getPaddingBottom()) + r5.IP()) + r5.mnm()) + r6, r5.icD());
        int r8 = View.MeasureSpec.getSize(r7);
        if (r8 <= r5.Wyp()) goto L7;
        int r9 = r5.Wyp();
    L9:
        return View.MeasureSpec.makeMeasureSpec(r9, View.MeasureSpec.getMode(r7));
    L7:
        if (r8 >= r5.so()) goto L10;
        r9 = r5.so();
        goto L9
    L10:
        return r7;
    }

    private int icD(View r1, boolean r2) {
        if (r2 == false) goto L6;
        return r1.getMeasuredHeight();
    L6:
        return r1.getMeasuredWidth();
    }

    private int icD(com.bytedance.adsdk.ugeno.component.flexbox.icD r1, boolean r2) {
        if (r2 == false) goto L6;
        return r1.icD();
    L6:
        return r1.pvs();
    }

    private int icD(boolean r1) {
        if (r1 == false) goto L6;
        return this.Jd.getPaddingEnd();
    L6:
        return this.Jd.getPaddingBottom();
    }

    private List<icD> icD(int r6) {
        ArrayList r0 = new ArrayList(r6);
        int r1 = 0;
    L3:
        if (r1 >= r6) goto L5;
        com.bytedance.adsdk.ugeno.component.flexbox.icD r2 = (com.bytedance.adsdk.ugeno.component.flexbox.icD) this.Jd.pvs(r1).getLayoutParams();
        icD r3 = new icD(null);
        r3.icD = r2.vG();
        r3.pvs = r1;
        r0.add(r3);
        r1 = r1 + 1;
        goto L3
    L5:
        return r0;
    }

    private void icD(int r22, int r23, vG r24, int r25, int r26, boolean r27) {
        int r0 = r24.NB;
        float r1 = r24.qh;
        float r2 = 0.0f;
        if (r1 <= 0.0f) goto L82;
        if (r25 > r0) goto L85;
        float r5 = (r0 - r25) / r1;
        r24.NB = r26 + r24.sUS;
        if (r27 == true) goto L9;
        r24.yiw = Integer.MIN_VALUE;
    L9:
        int r3 = 0;
        boolean r6 = false;
        int r8 = 0;
        float r9 = 0.0f;
    L11:
        if (r3 >= r24.so) goto L73;
        int r10 = r24.bNS + r3;
        View r11 = this.Jd.icD(r10);
        if (r11 != null) goto L15;
    L71:
        int r4 = r0;
        int r15 = r3;
    L72:
        r3 = r15 + 1;
        r0 = r4;
        r2 = 0.0f;
        goto L11
    L15:
        if (r11.getVisibility() == 8) goto L71;
        com.bytedance.adsdk.ugeno.component.flexbox.icD r12 = (com.bytedance.adsdk.ugeno.component.flexbox.icD) r11.getLayoutParams();
        int r13 = this.Jd.getFlexDirection();
        if (r13 == 0) goto L45;
        if (r13 == 1) goto L45;
        int r14 = r11.getMeasuredHeight();
        long[] r16 = this.sUS;
        if (r16 == null) goto L23;
        r14 = icD(r16[r10]);
    L23:
        int r17 = r11.getMeasuredWidth();
        long[] r18 = this.sUS;
        if (r18 == null) goto L27;
        r17 = pvs(r18[r10]);
    L27:
        if (this.NB[r10] == false) goto L29;
    L43:
        r4 = r0;
        r15 = r3;
    L44:
        int r7 = Math.max(r8, ((r17 + r12.Ju()) + r12.bNS()) + this.Jd.pvs(r11));
        r24.NB += (r14 + r12.IP()) + r12.mnm();
    L70:
        r24.yiw = Math.max(r24.yiw, r7);
        r8 = r7;
        goto L72
    L29:
        if (r12.NB() <= r2) goto L43;
        float r19 = r14 - (r12.NB() * r5);
        if (r3 != (r24.so - 1)) goto L33;
        r19 = r19 + r9;
        r9 = 0.0f;
    L33:
        int r110 = Math.round(r19);
        if (r110 >= r12.so()) goto L36;
        r110 = r12.so();
        this.NB[r10] = true;
        r24.qh -= r12.NB();
        r4 = r0;
        r15 = r3;
        r6 = true;
    L42:
        int r20 = pvs(r22, r12, r24.Ju);
        int r111 = View.MeasureSpec.makeMeasureSpec(r110, 1073741824);
        r11.measure(r20, r111);
        r17 = r11.getMeasuredWidth();
        int r112 = r11.getMeasuredHeight();
        pvs(r10, r20, r111, r11);
        r14 = r112;
        goto L44
    L36:
        r9 = r9 + (r19 - r110);
        r4 = r0;
        r15 = r3;
        double r21 = r9;
        if (r21 <= 1.0d) goto L40;
        r110 = r110 + 1;
        r9 = r9 - 1.0f;
        goto L42
    L40:
        if (r21 >= (-1.0d)) goto L42;
        r110 = r110 - 1;
        r9 = r9 + 1.0f;
    L45:
        r4 = r0;
        int r113 = r3;
        int r28 = r11.getMeasuredWidth();
        long[] r114 = this.sUS;
        if (r114 == null) goto L48;
        r28 = pvs(r114[r10]);
    L48:
        int r29 = r11.getMeasuredHeight();
        long[] r115 = this.sUS;
        if (r115 == null) goto L52;
        r29 = icD(r115[r10]);
    L52:
        if (this.NB[r10] == false) goto L54;
    L68:
        r15 = r113;
    L69:
        int r30 = Math.max(r8, ((r29 + r12.IP()) + r12.mnm()) + this.Jd.pvs(r11));
        r24.NB += (r28 + r12.Ju()) + r12.bNS();
        r7 = r30;
        goto L70
    L54:
        if (r12.NB() <= 0.0f) goto L68;
        float r31 = r28 - (r12.NB() * r5);
        r15 = r113;
        if (r15 != (r24.so - 1)) goto L58;
        r31 = r31 + r9;
        r9 = 0.0f;
    L58:
        int r32 = Math.round(r31);
        if (r32 >= r12.yiw()) goto L61;
        r32 = r12.yiw();
        this.NB[r10] = true;
        r24.qh -= r12.NB();
        r6 = true;
    L67:
        int r33 = icD(r23, r12, r24.Ju);
        int r34 = View.MeasureSpec.makeMeasureSpec(r32, 1073741824);
        r11.measure(r34, r33);
        int r116 = r11.getMeasuredWidth();
        int r117 = r11.getMeasuredHeight();
        pvs(r10, r34, r33, r11);
        r28 = r116;
        r29 = r117;
        goto L69
    L61:
        r9 = r9 + (r31 - r32);
        double r118 = r9;
        if (r118 <= 1.0d) goto L65;
        r32 = r32 + 1;
        r9 = r9 - 1.0f;
        goto L67
    L65:
        if (r118 >= (-1.0d)) goto L67;
        r32 = r32 - 1;
        r9 = r9 + 1.0f;
        goto L67
    L73:
        int r35 = r0;
        if (r6 == true) goto L76;
        return;
    L76:
        if (r35 == r24.NB) goto L84;
        icD(r22, r23, r24, r25, r26, true);
        return;
    L84:
        return;
    L85:
        return;
    }

    private void icD(View r4, int r5, int r6) {
        com.bytedance.adsdk.ugeno.component.flexbox.icD r0 = (com.bytedance.adsdk.ugeno.component.flexbox.icD) r4.getLayoutParams();
        int r7 = Math.min(Math.max(((r5 - r0.Ju()) - r0.bNS()) - this.Jd.pvs(r4), r0.yiw()), r0.Mxy());
        long[] r1 = this.sUS;
        if (r1 == null) goto L5;
        int r2 = icD(r1[r6]);
    L6:
        int r3 = View.MeasureSpec.makeMeasureSpec(r2, 1073741824);
        int r8 = View.MeasureSpec.makeMeasureSpec(r7, 1073741824);
        r4.measure(r8, r3);
        pvs(r6, r8, r3, r4);
        return;
    L5:
        r2 = r4.getMeasuredHeight();
        goto L6
    }

    private int pvs(int r4, com.bytedance.adsdk.ugeno.component.flexbox.icD r5, int r6) {
        com.bytedance.adsdk.ugeno.component.flexbox.pvs r0 = this.Jd;
        int r7 = r0.pvs(r4, (((r0.getPaddingLeft() + this.Jd.getPaddingRight()) + r5.Ju()) + r5.bNS()) + r6, r5.pvs());
        int r8 = View.MeasureSpec.getSize(r7);
        if (r8 <= r5.Mxy()) goto L7;
        int r9 = r5.Mxy();
    L9:
        return View.MeasureSpec.makeMeasureSpec(r9, View.MeasureSpec.getMode(r7));
    L7:
        if (r8 >= r5.yiw()) goto L10;
        r9 = r5.yiw();
        goto L9
    L10:
        return r7;
    }

    private int pvs(View r1, boolean r2) {
        if (r2 == false) goto L6;
        return r1.getMeasuredWidth();
    L6:
        return r1.getMeasuredHeight();
    }

    private int pvs(com.bytedance.adsdk.ugeno.component.flexbox.icD r1, boolean r2) {
        if (r2 == false) goto L6;
        return r1.pvs();
    L6:
        return r1.icD();
    }

    private int pvs(boolean r1) {
        if (r1 == false) goto L6;
        return this.Jd.getPaddingStart();
    L6:
        return this.Jd.getPaddingTop();
    }

    private List<vG> pvs(List<vG> r4, int r5, int r6) {
        int r7 = (r5 - r6) / 2;
        ArrayList r8 = new ArrayList();
        vG r0 = new vG();
        r0.yiw = r7;
        int r9 = r4.size();
        int r1 = 0;
    L3:
        if (r1 >= r9) goto L10;
        if (r1 != 0) goto L6;
        r8.add(r0);
    L6:
        r8.add(r4.get(r1));
        if (r1 != (r4.size() - 1)) goto L9;
        r8.add(r0);
    L9:
        r1 = r1 + 1;
        goto L3
    L10:
        return r8;
    }

    private void pvs(int r2, int r3, int r4, View r5) {
        long[] r0 = this.icD;
        if (r0 == null) goto L5;
        r0[r2] = icD(r3, r4);
    L5:
        long[] r6 = this.sUS;
        if (r6 == null) goto L9;
        r6[r2] = icD(r5.getMeasuredWidth(), r5.getMeasuredHeight());
        return;
    }

    private void pvs(int r23, int r24, vG r25, int r26, int r27, boolean r28) {
        float r0 = r25.Wyp;
        float r1 = 0.0f;
        if (r0 <= 0.0f) goto L85;
        int r2 = r25.NB;
        if (r26 < r2) goto L88;
        float r5 = (r26 - r2) / r0;
        r25.NB = r27 + r25.sUS;
        if (r28 == true) goto L10;
        r25.yiw = Integer.MIN_VALUE;
    L10:
        int r3 = 0;
        boolean r6 = false;
        int r8 = 0;
        float r9 = 0.0f;
    L12:
        if (r3 >= r25.so) goto L76;
        int r10 = r25.bNS + r3;
        View r11 = this.Jd.icD(r10);
        if (r11 != null) goto L16;
    L74:
        int r21 = r2;
    L75:
        r3 = r3 + 1;
        r2 = r21;
        r1 = 0.0f;
        goto L12
    L16:
        if (r11.getVisibility() == 8) goto L74;
        com.bytedance.adsdk.ugeno.component.flexbox.icD r12 = (com.bytedance.adsdk.ugeno.component.flexbox.icD) r11.getLayoutParams();
        int r13 = this.Jd.getFlexDirection();
        if (r13 == 0) goto L47;
        if (r13 == 1) goto L47;
        int r14 = r11.getMeasuredHeight();
        long[] r15 = this.sUS;
        if (r15 == null) goto L24;
        r14 = icD(r15[r10]);
    L24:
        int r16 = r11.getMeasuredWidth();
        long[] r17 = this.sUS;
        if (r17 == null) goto L28;
        r16 = pvs(r17[r10]);
    L28:
        if (this.NB[r10] == false) goto L30;
    L45:
        int r18 = r2;
    L46:
        int r4 = Math.max(r8, ((r16 + r12.Ju()) + r12.bNS()) + this.Jd.pvs(r11));
        r25.NB += (r14 + r12.IP()) + r12.mnm();
        r21 = r18;
    L73:
        r25.yiw = Math.max(r25.yiw, r4);
        r8 = r4;
        goto L75
    L30:
        if (r12.Jd() <= r1) goto L45;
        float r19 = r14 + (r12.Jd() * r5);
        if (r3 != (r25.so - 1)) goto L34;
        r19 = r19 + r9;
        r9 = 0.0f;
    L34:
        int r110 = Math.round(r19);
        if (r110 <= r12.Wyp()) goto L37;
        r110 = r12.Wyp();
        this.NB[r10] = true;
        r25.Wyp -= r12.Jd();
        r18 = r2;
        r6 = true;
    L44:
        int r7 = pvs(r23, r12, r25.Ju);
        int r111 = View.MeasureSpec.makeMeasureSpec(r110, 1073741824);
        r11.measure(r7, r111);
        r16 = r11.getMeasuredWidth();
        int r112 = r11.getMeasuredHeight();
        pvs(r10, r7, r111, r11);
        r14 = r112;
        goto L46
    L37:
        r9 = r9 + (r19 - r110);
        r18 = r2;
        double r20 = r9;
        if (r20 <= 1.0d) goto L42;
        r110 = r110 + 1;
        double r22 = r20 - 1.0d;
    L40:
        r9 = (float) r22;
        goto L44
    L42:
        if (r20 >= (-1.0d)) goto L44;
        r110 = r110 - 1;
        r22 = r20 + 1.0d;
    L47:
        int r113 = r2;
        int r29 = r11.getMeasuredWidth();
        long[] r114 = this.sUS;
        if (r114 == null) goto L50;
        r29 = pvs(r114[r10]);
    L50:
        int r30 = r11.getMeasuredHeight();
        long[] r115 = this.sUS;
        r21 = r113;
        if (r115 == null) goto L54;
        r30 = icD(r115[r10]);
    L54:
        if (this.NB[r10] == true) goto L72;
        if (r12.Jd() <= 0.0f) goto L72;
        float r31 = r29 + (r12.Jd() * r5);
        if (r3 != (r25.so - 1)) goto L60;
        r31 = r31 + r9;
        r9 = 0.0f;
    L60:
        int r32 = Math.round(r31);
        if (r32 <= r12.Mxy()) goto L63;
        r32 = r12.Mxy();
        this.NB[r10] = true;
        r25.Wyp -= r12.Jd();
        r6 = true;
    L70:
        int r33 = icD(r24, r12, r25.Ju);
        int r34 = View.MeasureSpec.makeMeasureSpec(r32, 1073741824);
        r11.measure(r34, r33);
        int r116 = r11.getMeasuredWidth();
        int r117 = r11.getMeasuredHeight();
        pvs(r10, r34, r33, r11);
        r29 = r116;
        r30 = r117;
        goto L72
    L63:
        r9 = r9 + (r31 - r32);
        double r118 = r9;
        if (r118 <= 1.0d) goto L68;
        r32 = r32 + 1;
        double r119 = r118 - 1.0d;
    L66:
        r9 = (float) r119;
        goto L70
    L68:
        if (r118 >= (-1.0d)) goto L70;
        r32 = r32 - 1;
        r119 = r118 + 1.0d;
    L72:
        int r35 = Math.max(r8, ((r30 + r12.IP()) + r12.mnm()) + this.Jd.pvs(r11));
        r25.NB += (r29 + r12.Ju()) + r12.bNS();
        r4 = r35;
        goto L73
    L76:
        int r210 = r2;
        if (r6 == true) goto L79;
        return;
    L79:
        if (r210 == r25.NB) goto L87;
        pvs(r23, r24, r25, r26, r27, true);
        return;
    L87:
        return;
    L88:
        return;
    }

    private void pvs(View r7, int r8) {
        com.bytedance.adsdk.ugeno.component.flexbox.icD r0 = (com.bytedance.adsdk.ugeno.component.flexbox.icD) r7.getLayoutParams();
        int r1 = r7.getMeasuredWidth();
        int r2 = r7.getMeasuredHeight();
        boolean r4 = true;
        if (r1 >= r0.yiw()) goto L7;
        r1 = r0.yiw();
    L5:
        boolean r3 = true;
    L11:
        if (r2 >= r0.so()) goto L14;
        r2 = r0.so();
    L17:
        if (r4 == false) goto L20;
        int r5 = View.MeasureSpec.makeMeasureSpec(r1, 1073741824);
        int r6 = View.MeasureSpec.makeMeasureSpec(r2, 1073741824);
        r7.measure(r5, r6);
        pvs(r8, r5, r6, r7);
        return;
    L20:
        return;
    L14:
        if (r2 <= r0.Wyp()) goto L16;
        r2 = r0.Wyp();
        goto L17
    L16:
        r4 = r3;
        goto L17
    L7:
        if (r1 <= r0.Mxy()) goto L9;
        r1 = r0.Mxy();
        goto L5
    L9:
        r3 = false;
        goto L11
    }

    private void pvs(View r4, int r5, int r6) {
        com.bytedance.adsdk.ugeno.component.flexbox.icD r0 = (com.bytedance.adsdk.ugeno.component.flexbox.icD) r4.getLayoutParams();
        int r7 = Math.min(Math.max(((r5 - r0.IP()) - r0.mnm()) - this.Jd.pvs(r4), r0.so()), r0.Wyp());
        long[] r1 = this.sUS;
        if (r1 == null) goto L5;
        int r2 = pvs(r1[r6]);
    L6:
        int r3 = View.MeasureSpec.makeMeasureSpec(r2, 1073741824);
        int r8 = View.MeasureSpec.makeMeasureSpec(r7, 1073741824);
        r4.measure(r3, r8);
        pvs(r6, r3, r8, r4);
        return;
    L5:
        r2 = r4.getMeasuredWidth();
        goto L6
    }

    private void pvs(CompoundButton r6) {
        com.bytedance.adsdk.ugeno.component.flexbox.icD r0 = (com.bytedance.adsdk.ugeno.component.flexbox.icD) r6.getLayoutParams();
        int r1 = r0.yiw();
        int r2 = r0.so();
        Drawable r7 = com.bytedance.adsdk.ugeno.icD.NB.pvs(r6);
        int r3 = 0;
        if (r7 != null) goto L5;
        int r4 = 0;
    L6:
        if (r7 == null) goto L10;
        r3 = r7.getMinimumHeight();
    L10:
        if (r1 != (-1)) goto L12;
        r1 = r4;
    L12:
        r0.pvs(r1);
        if (r2 != (-1)) goto L15;
        r2 = r3;
    L15:
        r0.icD(r2);
        return;
    L5:
        r4 = r7.getMinimumWidth();
        goto L6
    }

    private void pvs(List<vG> r1, vG r2, int r3, int r4) {
        r2.Ju = r4;
        this.Jd.pvs(r2);
        r2.mnm = r3;
        r1.add(r2);
    }

    private boolean pvs(int r2, int r3, vG r4) {
        if (r2 == (r3 - 1)) goto L5;
        return false;
    L5:
        if (r4.icD() == 0) goto L9;
        return true;
    L9:
        return false;
    }

    private boolean pvs(View r3, int r4, int r5, int r6, int r7, com.bytedance.adsdk.ugeno.component.flexbox.icD r8, int r9, int r10, int r11) {
        if (this.Jd.getFlexWrap() != 0) goto L6;
        return false;
    L6:
        if (r8.qh() == false) goto L8;
        return true;
    L8:
        if (r4 != 0) goto L10;
        return false;
    L10:
        int r12 = this.Jd.getMaxLine();
        if (r12 != (-1)) goto L13;
    L15:
        int r13 = this.Jd.pvs(r3, r9, r10);
        if (r13 <= 0) goto L19;
        r7 = r7 + r13;
    L19:
        if (r5 >= (r6 + r7)) goto L21;
        return true;
    L21:
        return false;
    L13:
        if (r12 > (r11 + 1)) goto L15;
        return false;
    }

    private int[] pvs(int r4, List<icD> r5, SparseIntArray r6) {
        Collections.sort(r5);
        r6.clear();
        int[] r7 = new int[r4];
        Iterator<icD> r8 = r5.iterator();
        int r0 = 0;
    L4:
        if (r8.hasNext() == false) goto L6;
        icD r1 = r8.next();
        int r2 = r1.pvs;
        r7[r0] = r2;
        r6.append(r2, r1.icD);
        r0 = r0 + 1;
        goto L4
    L6:
        return r7;
    }

    private int sUS(com.bytedance.adsdk.ugeno.component.flexbox.icD r1, boolean r2) {
        if (r2 == false) goto L6;
        return r1.mnm();
    L6:
        return r1.bNS();
    }

    private int vG(com.bytedance.adsdk.ugeno.component.flexbox.icD r1, boolean r2) {
        if (r2 == false) goto L6;
        return r1.Ju();
    L6:
        return r1.IP();
    }

    private int vG(boolean r1) {
        if (r1 == false) goto L6;
        return this.Jd.getPaddingTop();
    L6:
        return this.Jd.getPaddingStart();
    }

    private void vG(int r3) {
        boolean[] r0 = this.NB;
        if (r0 != null) goto L7;
        this.NB = new boolean[Math.max(r3, 10)];
        return;
    L7:
        if (r0.length >= r3) goto L10;
        this.NB = new boolean[Math.max(r0.length * 2, r3)];
        return;
    L10:
        Arrays.fill(r0, false);
    }

    int icD(long r2) {
        return (int) (r2 >> 32);
    }

    long icD(int r5, int r6) {
        long r7 = ((long) r5) & 4294967295L;
        return r7 | (((long) r6) << 32);
    }

    void icD(int r13, int r14, int r15) {
        int r0 = this.Jd.getFlexDirection();
        if (r0 == 0) goto L11;
        if (r0 == 1) goto L11;
        if (r0 == 2) goto L10;
        if (r0 == 3) goto L10;
        throw new IllegalArgumentException("Invalid flex direction: ".concat(String.valueOf(r0)));
    L10:
        int r16 = View.MeasureSpec.getMode(r13);
        int r17 = View.MeasureSpec.getSize(r13);
    L12:
        List<vG> r1 = this.Jd.getFlexLinesInternal();
        if (r16 != 1073741824) goto L84;
        int r18 = this.Jd.getSumOfCrossSize() + r15;
        int r5 = 0;
        if (r1.size() != 1) goto L19;
        r1.get(0).yiw = r17 - r15;
        return;
    L19:
        if (r1.size() < 2) goto L85;
        int r19 = this.Jd.getAlignContent();
        if (r19 == 1) goto L74;
        if (r19 != 2) goto L24;
        this.Jd.setFlexLines(pvs(r1, r17, r18));
        return;
    L24:
        if (r19 != 3) goto L26;
        if (r18 >= r17) goto L87;
        float r110 = (r17 - r18) / (r1.size() - 1);
        ArrayList r111 = new ArrayList();
        int r112 = r1.size();
        float r2 = 0.0f;
    L55:
        if (r5 >= r112) goto L70;
        r111.add(r1.get(r5));
        if (r5 == (r1.size() - 1)) goto L69;
        vG r8 = new vG();
        if (r5 != (r1.size() - 2)) goto L61;
        r8.yiw = Math.round(r2 + r110);
        r2 = 0.0f;
    L62:
        int r9 = r8.yiw;
        r2 = r2 + (r110 - r9);
        if (r2 <= 1.0f) goto L66;
        r8.yiw = r9 + 1;
        r2 = r2 - 1.0f;
    L68:
        r111.add(r8);
        goto L69
    L66:
        if (r2 >= (-1.0f)) goto L68;
        r8.yiw = r9 - 1;
        r2 = r2 + 1.0f;
        goto L68
    L61:
        r8.yiw = Math.round(r110);
    L69:
        r5 = r5 + 1;
        goto L55
    L70:
        this.Jd.setFlexLines(r111);
        return;
    L87:
        return;
    L26:
        if (r19 != 4) goto L28;
        if (r18 < r17) goto L47;
        this.Jd.setFlexLines(pvs(r1, r17, r18));
        return;
    L47:
        int r113 = (r17 - r18) / (r1.size() * 2);
        ArrayList r114 = new ArrayList();
        vG r115 = new vG();
        r115.yiw = r113;
        Iterator<vG> r116 = r1.iterator();
    L49:
        if (r116.hasNext() == false) goto L51;
        vG r3 = r116.next();
        r114.add(r115);
        r114.add(r3);
        r114.add(r115);
        goto L49
    L51:
        this.Jd.setFlexLines(r114);
        return;
    L28:
        if (r19 != 5) goto L88;
        if (r18 >= r17) goto L86;
        float r117 = (r17 - r18) / r1.size();
        int r118 = r1.size();
        float r119 = 0.0f;
    L32:
        if (r5 >= r118) goto L43;
        vG r4 = r1.get(r5);
        float r6 = r4.yiw + r117;
        if (r5 != (r1.size() - 1)) goto L36;
        r6 = r6 + r119;
        r119 = 0.0f;
    L36:
        int r10 = Math.round(r6);
        r119 = r119 + (r6 - r10);
        if (r119 <= 1.0f) goto L40;
        r10 = r10 + 1;
        r119 = r119 - 1.0f;
    L42:
        r4.yiw = r10;
        r5 = r5 + 1;
        goto L32
    L40:
        if (r119 >= (-1.0f)) goto L42;
        r10 = r10 - 1;
        r119 = r119 + 1.0f;
        goto L42
    L43:
        return;
    L86:
        return;
    L88:
        return;
    L74:
        int r120 = r17 - r18;
        vG r121 = new vG();
        r121.yiw = r120;
        r1.add(0, r121);
        return;
    L85:
        return;
    L84:
        return;
    L11:
        int r122 = View.MeasureSpec.getMode(r14);
        int r123 = View.MeasureSpec.getSize(r14);
        r16 = r122;
        r17 = r123;
        goto L12
    }

    void icD(pvs r9, int r10, int r11) {
        pvs(r9, r11, r10, Integer.MAX_VALUE, 0, -1, null);
    }

    boolean icD(SparseIntArray r7) {
        int r0 = this.Jd.getFlexItemCount();
        if (r7.size() == r0) goto L5;
        return true;
    L5:
        int r3 = 0;
    L6:
        if (r3 >= r0) goto L13;
        View r4 = this.Jd.pvs(r3);
        if (r4 == null) goto L12;
        if (((com.bytedance.adsdk.ugeno.component.flexbox.icD) r4.getLayoutParams()).vG() == r7.get(r3)) goto L12;
        return true;
    L12:
        r3 = r3 + 1;
        goto L6
    L13:
        return false;
    }

    int pvs(long r1) {
        return (int) r1;
    }

    void pvs() {
        pvs(0);
    }

    void pvs(int r17) {
        if (r17 < this.Jd.getFlexItemCount()) goto L5;
        return;
    L5:
        int r2 = this.Jd.getFlexDirection();
        if (this.Jd.getAlignItems() != 4) goto L39;
        int[] r3 = this.pvs;
        if (r3 == null) goto L10;
        int r1 = r3[r17];
    L11:
        List<vG> r4 = this.Jd.getFlexLinesInternal();
        int r10 = r4.size();
    L12:
        if (r1 >= r10) goto L38;
        vG r11 = r4.get(r1);
        int r12 = r11.so;
        int r13 = 0;
    L14:
        if (r13 >= r12) goto L37;
        int r14 = r11.bNS + r13;
        if (r13 >= this.Jd.getFlexItemCount()) goto L36;
        View r15 = this.Jd.icD(r14);
        if (r15 == null) goto L36;
        if (r15.getVisibility() == 8) goto L36;
        com.bytedance.adsdk.ugeno.component.flexbox.icD r5 = (com.bytedance.adsdk.ugeno.component.flexbox.icD) r15.getLayoutParams();
        if (r5.sUS() != (-1)) goto L24;
    L25:
        if (r2 == 0) goto L35;
        if (r2 == 1) goto L35;
        if (r2 != 2) goto L30;
    L34:
        icD(r15, r11.yiw, r14);
        goto L36
    L30:
        if (r2 == 3) goto L34;
        throw new IllegalArgumentException("Invalid flex direction: ".concat(String.valueOf(r2)));
    L35:
        pvs(r15, r11.yiw, r14);
        goto L36
    L24:
        if (r5.sUS() == 4) goto L25;
    L36:
        r13 = r13 + 1;
        goto L14
    L37:
        r1 = r1 + 1;
        goto L12
    L38:
        return;
    L10:
        r1 = 0;
        goto L11
    L39:
        Iterator<vG> r6 = this.Jd.getFlexLinesInternal().iterator();
    L41:
        if (r6.hasNext() == false) goto L56;
        vG r7 = r6.next();
        Iterator<Integer> r8 = r7.IP.iterator();
    L44:
        if (r8.hasNext() == false) goto L41;
        Integer r9 = r8.next();
        View r16 = this.Jd.icD(r9.intValue());
        if (r2 == 0) goto L55;
        if (r2 == 1) goto L55;
        if (r2 == 2) goto L54;
        if (r2 == 3) goto L54;
        throw new IllegalArgumentException("Invalid flex direction: ".concat(String.valueOf(r2)));
    L54:
        icD(r16, r7.yiw, r9.intValue());
    L55:
        pvs(r16, r7.yiw, r9.intValue());
        goto L44
    }

    void pvs(int r2, int r3) {
        pvs(r2, r3, 0);
    }

    void pvs(int r12, int r13, int r14) {
        vG(this.Jd.getFlexItemCount());
        if (r14 < this.Jd.getFlexItemCount()) goto L5;
        return;
    L5:
        int r0 = this.Jd.getFlexDirection();
        int r1 = this.Jd.getFlexDirection();
        if (r1 != 0) goto L8;
    L21:
        int r2 = View.MeasureSpec.getMode(r12);
        int r3 = View.MeasureSpec.getSize(r12);
        int r4 = this.Jd.getLargestMainSize();
        if (r2 == 1073741824) goto L25;
        r3 = Math.min(r4, r3);
    L25:
        int r5 = this.Jd.getPaddingLeft();
        int r6 = this.Jd.getPaddingRight();
    L26:
        int r7 = r5 + r6;
        int r8 = 0;
        int[] r9 = this.pvs;
        if (r9 == null) goto L29;
        r8 = r9[r14];
    L29:
        List<vG> r15 = this.Jd.getFlexLinesInternal();
        int r10 = r15.size();
        int r11 = r8;
    L30:
        if (r11 >= r10) goto L41;
        vG r16 = r15.get(r11);
        int r17 = r16.NB;
        if (r17 < r3) goto L34;
    L36:
        if (r17 <= r3) goto L40;
        if (r16.cR == false) goto L40;
        icD(r12, r13, r16, r3, r7, false);
    L40:
        r11 = r11 + 1;
        goto L30
    L34:
        if (r16.vA == false) goto L36;
        pvs(r12, r13, r16, r3, r7, false);
        goto L40
    L41:
        return;
    L8:
        if (r1 == 1) goto L21;
        if (r1 != 2) goto L12;
    L16:
        int r18 = View.MeasureSpec.getMode(r13);
        r3 = View.MeasureSpec.getSize(r13);
        if (r18 == 1073741824) goto L20;
        r3 = this.Jd.getLargestMainSize();
    L20:
        r5 = this.Jd.getPaddingTop();
        r6 = this.Jd.getPaddingBottom();
        goto L26
    L12:
        if (r1 == 3) goto L16;
        throw new IllegalArgumentException("Invalid flex direction: ".concat(String.valueOf(r0)));
    }

    void pvs(View r6, vG r7, int r8, int r9, int r10, int r11) {
        com.bytedance.adsdk.ugeno.component.flexbox.icD r0 = (com.bytedance.adsdk.ugeno.component.flexbox.icD) r6.getLayoutParams();
        int r1 = this.Jd.getAlignItems();
        if (r0.sUS() == (-1)) goto L5;
        r1 = r0.sUS();
    L5:
        int r2 = r7.yiw;
        if (r1 == 0) goto L34;
        if (r1 == 1) goto L28;
        if (r1 != 2) goto L11;
        int r3 = (((r2 - r6.getMeasuredHeight()) + r0.IP()) - r0.mnm()) / 2;
        if (this.Jd.getFlexWrap() == 2) goto L25;
        int r12 = r9 + r3;
        r6.layout(r8, r12, r10, r6.getMeasuredHeight() + r12);
        return;
    L25:
        int r13 = r9 - r3;
        r6.layout(r8, r13, r10, r6.getMeasuredHeight() + r13);
        return;
    L11:
        if (r1 != 3) goto L13;
        int r4 = this.Jd.getFlexWrap();
        int r14 = r7.kj;
        if (r4 == 2) goto L19;
        int r15 = Math.max(r14 - r6.getBaseline(), r0.IP());
        r6.layout(r8, r9 + r15, r10, r11 + r15);
        return;
    L19:
        int r16 = Math.max((r14 - r6.getMeasuredHeight()) + r6.getBaseline(), r0.mnm());
        r6.layout(r8, r9 - r16, r10, r11 - r16);
        return;
    L13:
        if (r1 == 4) goto L34;
        return;
    L28:
        if (this.Jd.getFlexWrap() == 2) goto L31;
        int r17 = r9 + r2;
        r6.layout(r8, (r17 - r6.getMeasuredHeight()) - r0.mnm(), r10, r17 - r0.mnm());
        return;
    L31:
        r6.layout(r8, ((r9 - r2) + r6.getMeasuredHeight()) + r0.IP(), r10, ((r11 - r2) + r6.getMeasuredHeight()) + r0.IP());
        return;
    L34:
        if (this.Jd.getFlexWrap() == 2) goto L37;
        r6.layout(r8, r9 + r0.IP(), r10, r11 + r0.IP());
        return;
    L37:
        r6.layout(r8, r9 - r0.mnm(), r10, r11 - r0.mnm());
    }

    void pvs(View r5, vG r6, boolean r7, int r8, int r9, int r10, int r11) {
        com.bytedance.adsdk.ugeno.component.flexbox.icD r0 = (com.bytedance.adsdk.ugeno.component.flexbox.icD) r5.getLayoutParams();
        int r1 = this.Jd.getAlignItems();
        if (r0.sUS() == (-1)) goto L5;
        r1 = r0.sUS();
    L5:
        int r12 = r6.yiw;
        if (r1 != 0) goto L8;
    L29:
        if (r7 == true) goto L31;
        int r13 = r8 + r0.Ju();
    L28:
        int r14 = r0.Ju();
    L19:
        int r15 = r10 + r14;
    L20:
        r5.layout(r13, r9, r15, r11);
        return;
    L31:
        r13 = r8 - r0.bNS();
    L26:
        r15 = r10 - r0.bNS();
        goto L20
    L8:
        if (r1 != 1) goto L10;
        if (r7 == true) goto L27;
        r13 = ((r8 + r12) - r5.getMeasuredWidth()) - r0.bNS();
        r10 = (r10 + r12) - r5.getMeasuredWidth();
        goto L26
    L27:
        r13 = ((r8 - r12) + r5.getMeasuredWidth()) + r0.Ju();
        r10 = (r10 - r12) + r5.getMeasuredWidth();
        goto L28
    L10:
        if (r1 != 2) goto L12;
        ViewGroup.MarginLayoutParams r2 = (ViewGroup.MarginLayoutParams) r5.getLayoutParams();
        r14 = (((r12 - r5.getMeasuredWidth()) + sUS.pvs(r2)) - sUS.icD(r2)) / 2;
        if (r7 == true) goto L22;
        r13 = r8 + r14;
        goto L19
    L22:
        r5.layout(r8 - r14, r9, r10 - r14, r11);
        return;
    L12:
        if (r1 == 3) goto L29;
        if (r1 == 4) goto L29;
    }

    void pvs(pvs r9, int r10, int r11) {
        pvs(r9, r10, r11, Integer.MAX_VALUE, 0, -1, null);
    }

    void pvs(pvs r32, int r33, int r34, int r35, int r36, int r37, List<vG> r38) {
        int r13 = r34;
        int r14 = r37;
        boolean r15 = this.Jd.pvs();
        int r9 = View.MeasureSpec.getMode(r33);
        int r8 = View.MeasureSpec.getSize(r33);
        if (r38 != null) goto L5;
        List<vG> r7 = new ArrayList();
    L6:
        r32.pvs = r7;
        if (r14 != (-1)) goto L9;
        boolean r0 = true;
    L10:
        int r1 = pvs(r15);
        int r2 = icD(r15);
        int r16 = vG(r15);
        int r17 = Jd(r15);
        vG r3 = new vG();
        int r6 = r36;
        r3.bNS = r6;
        int r4 = r2 + r1;
        r3.NB = r4;
        int r5 = this.Jd.getFlexItemCount();
        boolean r19 = r0;
        int r10 = 0;
        int r20 = 0;
        int r21 = 0;
        int r22 = Integer.MIN_VALUE;
    L11:
        if (r6 >= r5) goto L95;
        View r11 = this.Jd.icD(r6);
        if (r11 != null) goto L18;
        if (pvs(r6, r5, r3) == false) goto L22;
    L16:
        pvs(r7, r3, r6, r10);
    L22:
        r8 = r8;
        r9 = r9;
        int r12 = r13;
        int r18 = r14;
        List<vG> r110 = r7;
        int r23 = r4;
        int r24 = r5;
    L94:
        r6 = r6 + 1;
        r5 = r24;
        r13 = r12;
        r4 = r23;
        r7 = r110;
        r9 = r9;
        r14 = r18;
        r8 = r8;
        goto L11
    L18:
        if (r11.getVisibility() != 8) goto L24;
        r3.Mxy++;
        r3.so++;
        if (pvs(r6, r5, r3) == false) goto L22;
    L24:
        if ((r11 instanceof CompoundButton) == false) goto L26;
        pvs((CompoundButton) r11);
    L26:
        com.bytedance.adsdk.ugeno.component.flexbox.icD r111 = (com.bytedance.adsdk.ugeno.component.flexbox.icD) r11.getLayoutParams();
        int r25 = r5;
        if (r111.sUS() != 4) goto L29;
        r3.IP.add(Integer.valueOf(r6));
    L29:
        int r26 = pvs(r111, r15);
        if (r111.kj() != (-1.0f)) goto L32;
    L34:
        if (r15 == false) goto L36;
        int r27 = this.Jd.pvs(r33, (r4 + vG(r111, true)) + Jd(r111, true), r26);
        int r28 = this.Jd.icD(r13, (((r16 + r17) + NB(r111, true)) + sUS(r111, true)) + r10, icD(r111, true));
        r11.measure(r27, r28);
        pvs(r6, r27, r28, r11);
        int r29 = r27;
    L37:
        pvs(r11, r6);
        r20 = View.combineMeasuredStates(r20, r11.getMeasuredState());
        int r30 = r3.NB;
        int r31 = r10;
        int r112 = r4;
        vG r210 = r3;
        int r39 = r8;
        int r40 = r6;
        r110 = r7;
        int r310 = r29;
        if (pvs(r11, r9, r39, r30, Jd(r111, r15) + (pvs(r11, r15) + vG(r111, r15)), r111, r40, r21, r7.size()) == true) goto L40;
        r12 = r34;
        View r41 = r11;
        r6 = r40;
        r3 = r210;
        r23 = r112;
        r3.so++;
        int r42 = r21 + 1;
        r10 = r31;
        int r43 = r22;
    L57:
        boolean r44 = r3.vA;
        if (r111.Jd() == 0.0f) goto L60;
        boolean r45 = true;
    L61:
        r3.vA = r44 | r45;
        boolean r46 = r3.cR;
        if (r111.NB() == 0.0f) goto L64;
        boolean r47 = true;
    L65:
        r3.cR = r46 | r47;
        int[] r48 = this.pvs;
        if (r48 == null) goto L68;
        r48[r6] = r110.size();
    L68:
        r3.NB += (pvs(r41, r15) + vG(r111, r15)) + Jd(r111, r15);
        r3.Wyp += r111.Jd();
        r3.qh += r111.NB();
        this.Jd.pvs(r41, r6, r42, r3);
        int r49 = Math.max(r43, ((icD(r41, r15) + NB(r111, r15)) + sUS(r111, r15)) + this.Jd.pvs(r41));
        r3.yiw = Math.max(r3.yiw, r49);
        if (r15 == true) goto L71;
    L75:
        r24 = r25;
        if (pvs(r6, r24, r3) == false) goto L78;
        pvs(r110, r3, r6, r10);
        r10 = r10 + r3.yiw;
    L78:
        r18 = r37;
        if (r18 == (-1)) goto L89;
        if (r110.size() <= 0) goto L89;
        if (r110.get(r110.size() - 1).mnm < r18) goto L89;
        if (r6 < r18) goto L89;
        if (r19 == true) goto L89;
        r10 = -r3.pvs();
        r19 = true;
    L89:
        if (r10 <= r35) goto L93;
        if (r19 == false) goto L93;
        int r50 = r20;
    L96:
        r32.icD = r50;
        return;
    L93:
        r21 = r42;
        r22 = r49;
        goto L94
    L71:
        if (this.Jd.getFlexWrap() == 2) goto L73;
        int r51 = Math.max(r3.kj, r41.getBaseline() + r111.IP());
    L74:
        r3.kj = r51;
        goto L75
    L73:
        r51 = Math.max(r3.kj, (r41.getMeasuredHeight() - r41.getBaseline()) + r111.mnm());
        goto L74
    L64:
        r47 = false;
        goto L65
    L60:
        r45 = false;
        goto L61
    L40:
        if (r210.icD() <= 0) goto L45;
        if (r40 <= 0) goto L43;
        int r52 = r40 - 1;
    L44:
        pvs(r110, r210, r52, r31);
        r10 = r210.yiw + r31;
    L46:
        if (r15 == true) goto L48;
        r12 = r34;
        r41 = r11;
        r6 = r40;
        if (r111.pvs() != (-1)) goto L55;
        com.bytedance.adsdk.ugeno.component.flexbox.pvs r53 = this.Jd;
        r41.measure(r53.pvs(r12, (((r53.getPaddingLeft() + this.Jd.getPaddingRight()) + r111.Ju()) + r111.bNS()) + r10, r111.pvs()), r310);
    L54:
        pvs(r41, r6);
    L55:
        r3 = new vG();
        r3.so = 1;
        r23 = r112;
        r3.NB = r23;
        r3.bNS = r6;
        r42 = 0;
        r43 = Integer.MIN_VALUE;
        goto L57
    L48:
        if (r111.icD() != (-1)) goto L50;
        com.bytedance.adsdk.ugeno.component.flexbox.pvs r54 = this.Jd;
        r12 = r34;
        r6 = r40;
        r41 = r11;
        r41.measure(r310, r54.icD(r12, (((r54.getPaddingTop() + this.Jd.getPaddingBottom()) + r111.IP()) + r111.mnm()) + r10, r111.icD()));
        goto L54
    L50:
        r12 = r34;
        r41 = r11;
        r6 = r40;
        goto L55
    L43:
        r52 = 0;
        goto L44
    L45:
        r10 = r31;
        goto L46
    L36:
        int r55 = this.Jd.pvs(r13, (((r16 + r17) + NB(r111, false)) + sUS(r111, false)) + r10, icD(r111, false));
        int r56 = this.Jd.icD(r33, (vG(r111, false) + r4) + Jd(r111, false), r26);
        r11.measure(r55, r56);
        pvs(r6, r55, r56, r11);
        r29 = r56;
        goto L37
    L32:
        if (r9 != 1073741824) goto L34;
        r26 = Math.round(r8 * r111.kj());
        goto L34
    L95:
        r50 = r20;
        goto L96
    L9:
        r0 = false;
        goto L10
    L5:
        r7 = r38;
        goto L6
    }

    int[] pvs(SparseIntArray r3) {
        int r0 = this.Jd.getFlexItemCount();
        return pvs(r0, icD(r0), r3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    int[] pvs(View r5, int r6, ViewGroup.LayoutParams r7, SparseIntArray r8) {
        int r0 = this.Jd.getFlexItemCount();
        List<icD> r1 = icD(r0);
        icD r2 = new icD(null);
        if (r5 != null) goto L5;
    L7:
        r2.icD = 1;
    L9:
        if (r6 == (-1)) goto L17;
        if (r6 == r0) goto L17;
        if (r6 >= this.Jd.getFlexItemCount()) goto L17;
        r2.pvs = r6;
    L15:
        if (r6 >= r0) goto L18;
        r1.get(r6).pvs++;
        r6 = r6 + 1;
    L18:
        r1.add(r2);
        return pvs(r0 + 1, r1, r8);
    L17:
        r2.pvs = r0;
        goto L18
    L5:
        if ((r7 instanceof com.bytedance.adsdk.ugeno.component.flexbox.icD) == false) goto L7;
        r2.icD = ((com.bytedance.adsdk.ugeno.component.flexbox.icD) r7).vG();
        goto L9
    }
}
