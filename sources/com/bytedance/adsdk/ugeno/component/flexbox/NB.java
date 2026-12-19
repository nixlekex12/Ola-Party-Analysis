package com.bytedance.adsdk.ugeno.component.flexbox;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public class NB extends com.bytedance.adsdk.ugeno.component.pvs<FlexboxLayout> {
    private int BSi;
    private int CjQ;
    private int ZsW;
    private int cnN;
    private int ea;

    public static class pvs extends com.bytedance.adsdk.ugeno.component.pvs.C0197pvs {
        public int IP;
        public float Ju;
        public int Mxy;
        public float Wyp;
        public int bNS;
        public int kj;
        public int mnm;
        public float qh;
        public int vA;

        public pvs() {
            this.Mxy = 1;
            this.kj = -1;
            this.Ju = -1.0f;
            this.IP = -1;
            this.bNS = -1;
            this.mnm = 16777215;
            this.vA = 16777215;
        }

        private float Jd(String r1) {
            return Float.parseFloat(r1);
        L4:
            return -1.0f;
        }

        private int NB(String r8) {
            r8.hashCode();
            switch(r8.hashCode()) {
                case -1881872635: goto L22;
                case -1720785339: goto L18;
                case -1364013995: goto L14;
                case 1384876188: goto L10;
                case 1744442261: goto L6;
                default: goto L4;
            };
        L4:
            byte r9 = -1;
        L25:
            switch(r9) {
                case 0: goto L32;
                case 1: goto L30;
                case 2: goto L29;
                case 3: goto L28;
                case 4: goto L27;
                default: goto L26;
            };
        L26:
            return -1;
        L27:
            return 1;
        L28:
            return 0;
        L29:
            return 2;
        L30:
            return 3;
        L32:
            return 4;
        L6:
            if (r8.equals("flex_end") == false) goto L4;
            r9 = 4;
            goto L25
        L10:
            if (r8.equals("flex_start") == false) goto L4;
            r9 = 3;
            goto L25
        L14:
            if (r8.equals("center") == false) goto L4;
            r9 = 2;
            goto L25
        L18:
            if (r8.equals("baseline") == false) goto L4;
            r9 = 1;
            goto L25
        L22:
            if (r8.equals("stretch") == false) goto L4;
            r9 = 0;
            goto L25
        }

        private float icD(String r1) {
            return Float.parseFloat(r1);
        L4:
            return 0.0f;
        }

        private int pvs(String r1) {
            return Integer.parseInt(r1);
        L4:
            return 1;
        }

        private float vG(String r1) {
            return Float.parseFloat(r1);
        L4:
            return 0.0f;
        }

        public FlexboxLayout.pvs icD() {
            FlexboxLayout.pvs r0 = new FlexboxLayout.pvs((int) this.pvs, (int) this.icD);
            ((ViewGroup.MarginLayoutParams) r0).leftMargin = (int) this.Jd;
            ((ViewGroup.MarginLayoutParams) r0).rightMargin = (int) this.NB;
            ((ViewGroup.MarginLayoutParams) r0).topMargin = (int) this.sUS;
            ((ViewGroup.MarginLayoutParams) r0).bottomMargin = (int) this.yiw;
            r0.vG(this.Mxy);
            r0.Jd(this.kj);
            r0.pvs(this.Wyp);
            r0.icD(this.qh);
            r0.vG(this.Ju);
            return r0;
        }

        @Override // com.bytedance.adsdk.ugeno.component.pvs.C0197pvs
        public /* synthetic */ ViewGroup.LayoutParams pvs() {
            return icD();
        }

        @Override // com.bytedance.adsdk.ugeno.component.pvs.C0197pvs
        public void pvs(Context r2, String r3, String r4) {
            if (TextUtils.isEmpty(r3) == false) goto L5;
            return;
        L5:
            super.pvs(r2, r3, r4);
            r3.hashCode();
            byte r5 = -1;
            switch(r3.hashCode()) {
                case -1962496832: goto L25;
                case 106006350: goto L21;
                case 1031115618: goto L17;
                case 1743739820: goto L13;
                case 1767100401: goto L9;
                default: goto L28;
            };
        L28:
            switch(r5) {
                case 0: goto L38;
                case 1: goto L36;
                case 2: goto L34;
                case 3: goto L32;
                case 4: goto L30;
                default: goto L40;
            };
        L30:
            this.kj = NB(r4);
            return;
        L32:
            this.Wyp = icD(r4);
            return;
        L34:
            this.qh = vG(r4);
            return;
        L36:
            this.Mxy = pvs(r4);
            return;
        L38:
            this.Ju = Jd(r4);
            return;
        L40:
            return;
        L9:
            if (r3.equals("alignSelf") == false) goto L28;
            r5 = 4;
            goto L28
        L13:
            if (r3.equals("flexGrow") == false) goto L28;
            r5 = 3;
            goto L28
        L17:
            if (r3.equals("flexShrink") == false) goto L28;
            r5 = 2;
            goto L28
        L21:
            if (r3.equals("order") == false) goto L28;
            r5 = 1;
            goto L28
        L25:
            if (r3.equals("flexBasisPercent") == false) goto L28;
            r5 = 0;
            goto L28
        }

        public String toString() {
            return "LayoutParams{mWidth=" + this.pvs + ", mHeight=" + this.icD + ", mMargin=" + this.vG + ", mMarginLeft=" + this.Jd + ", mMarginRight=" + this.NB + ", mMarginTop=" + this.sUS + ", mMarginBottom=" + this.yiw + ", mParams=" + this.so + ", mOrder=" + this.Mxy + ", mFlexGrow=" + this.Wyp + ", mFlexShrink=" + this.qh + ", mAlignSelf=" + this.kj + ", mFlexBasisPercent=" + this.Ju + ", mMinWidth=" + this.IP + ", mMinHeight=" + this.bNS + ", mMaxWidth=" + this.mnm + ", mMaxHeight=" + this.vA + "} " + super.toString();
        }
    }

    public NB(Context r1) {
        super(r1);
    }

    private int Mxy(String r8) {
        switch(r8.hashCode()) {
            case -1881872635: goto L21;
            case -1364013995: goto L18;
            case -932331738: goto L15;
            case 1384876188: goto L12;
            case 1682480591: goto L9;
            case 1744442261: goto L6;
            default: goto L23;
        };
    L23:
        byte r9 = -1;
    L24:
        if (r9 == 0) goto L34;
        if (r9 == 1) goto L33;
        if (r9 == 2) goto L32;
        if (r9 == 3) goto L31;
        if (r9 == 4) goto L30;
        return 5;
    L30:
        return 3;
    L31:
        return 4;
    L32:
        return 2;
    L33:
        return 1;
    L34:
        return 0;
    L6:
        if (r8.equals("flex_end") == false) goto L23;
        r9 = 1;
        goto L24
    L9:
        if (r8.equals("space_between") == false) goto L23;
        r9 = 4;
        goto L24
    L12:
        if (r8.equals("flex_start") == false) goto L23;
        r9 = 0;
        goto L24
    L15:
        if (r8.equals("space_around") == false) goto L23;
        r9 = 3;
        goto L24
    L18:
        if (r8.equals("center") == false) goto L23;
        r9 = 2;
        goto L24
    L21:
        if (r8.equals("stretch") == false) goto L23;
        r9 = 5;
        goto L24
    }

    private int NB(String r6) {
        r6.hashCode();
        byte r4 = -1;
        switch(r6.hashCode()) {
            case -1781065991: goto L14;
            case -1354837162: goto L10;
            case -207799939: goto L6;
            default: goto L17;
        };
    L17:
        switch(r4) {
            case 0: goto L21;
            case 1: goto L20;
            case 2: goto L19;
            default: goto L18;
        };
    L18:
        return 0;
    L19:
        return 1;
    L20:
        return 2;
    L21:
        return 3;
    L6:
        if (r6.equals("row_reverse") == false) goto L17;
        r4 = 2;
        goto L17
    L10:
        if (r6.equals("column") == false) goto L17;
        r4 = 1;
        goto L17
    L14:
        if (r6.equals("column_reverse") == false) goto L17;
        r4 = 0;
        goto L17
    }

    private int sUS(String r2) {
        r2.hashCode();
        if (r2.equals("wrap") == true) goto L6;
        return 0;
    L6:
        return 1;
    }

    private int so(String r7) {
        switch(r7.hashCode()) {
            case -1881872635: goto L18;
            case -1720785339: goto L15;
            case -1364013995: goto L12;
            case 1384876188: goto L9;
            case 1744442261: goto L6;
            default: goto L20;
        };
    L20:
        byte r8 = -1;
    L21:
        if (r8 == 0) goto L29;
        if (r8 == 1) goto L28;
        if (r8 == 2) goto L27;
        if (r8 == 3) goto L26;
        return 4;
    L26:
        return 3;
    L27:
        return 2;
    L28:
        return 1;
    L29:
        return 0;
    L6:
        if (r7.equals("flex_end") == false) goto L20;
        r8 = 1;
        goto L21
    L9:
        if (r7.equals("flex_start") == false) goto L20;
        r8 = 0;
        goto L21
    L12:
        if (r7.equals("center") == false) goto L20;
        r8 = 2;
        goto L21
    L15:
        if (r7.equals("baseline") == false) goto L20;
        r8 = 3;
        goto L21
    L18:
        if (r7.equals("stretch") == false) goto L20;
        r8 = 4;
        goto L21
    }

    private int yiw(String r7) {
        r7.hashCode();
        byte r5 = -1;
        switch(r7.hashCode()) {
            case -1364013995: goto L18;
            case -932331738: goto L14;
            case 1682480591: goto L10;
            case 1744442261: goto L6;
            default: goto L21;
        };
    L21:
        switch(r5) {
            case 0: goto L27;
            case 1: goto L25;
            case 2: goto L24;
            case 3: goto L23;
            default: goto L22;
        };
    L22:
        return 0;
    L23:
        return 1;
    L24:
        return 3;
    L25:
        return 4;
    L27:
        return 2;
    L6:
        if (r7.equals("flex_end") == false) goto L21;
        r5 = 3;
        goto L21
    L10:
        if (r7.equals("space_between") == false) goto L21;
        r5 = 2;
        goto L21
    L14:
        if (r7.equals("space_around") == false) goto L21;
        r5 = 1;
        goto L21
    L18:
        if (r7.equals("center") == false) goto L21;
        r5 = 0;
        goto L21
    }

    public FlexboxLayout cR() {
        FlexboxLayout r0 = new FlexboxLayout(this.icD);
        r0.pvs(this);
        return r0;
    }

    @Override // com.bytedance.adsdk.ugeno.component.pvs, com.bytedance.adsdk.ugeno.component.icD
    public void icD() {
        super.icD();
        ((FlexboxLayout) this.NB).setFlexDirection(this.ea);
        ((FlexboxLayout) this.NB).setFlexWrap(this.ZsW);
        ((FlexboxLayout) this.NB).setJustifyContent(this.CjQ);
        ((FlexboxLayout) this.NB).setAlignItems(this.BSi);
        ((FlexboxLayout) this.NB).setAlignContent(this.cnN);
    }

    @Override // com.bytedance.adsdk.ugeno.component.icD
    public void pvs(String r3, String r4) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return;
    L5:
        super.pvs(r3, r4);
        r3.hashCode();
        byte r0 = -1;
        switch(r3.hashCode()) {
            case -1063257157: goto L25;
            case -975171706: goto L21;
            case -752601676: goto L17;
            case 1744216035: goto L13;
            case 1860657097: goto L9;
            default: goto L28;
        };
    L28:
        switch(r0) {
            case 0: goto L38;
            case 1: goto L36;
            case 2: goto L34;
            case 3: goto L32;
            case 4: goto L30;
            default: goto L40;
        };
    L30:
        this.CjQ = yiw(r4);
        return;
    L32:
        this.ZsW = sUS(r4);
        return;
    L34:
        this.cnN = Mxy(r4);
        return;
    L36:
        this.ea = NB(r4);
        return;
    L38:
        this.BSi = so(r4);
        return;
    L40:
        return;
    L9:
        if (r3.equals("justifyContent") == false) goto L28;
        r0 = 4;
        goto L28
    L13:
        if (r3.equals("flexWrap") == false) goto L28;
        r0 = 3;
        goto L28
    L17:
        if (r3.equals("alignContent") == false) goto L28;
        r0 = 2;
        goto L28
    L21:
        if (r3.equals("flexDirection") == false) goto L28;
        r0 = 1;
        goto L28
    L25:
        if (r3.equals("alignItems") == false) goto L28;
        r0 = 0;
        goto L28
    }

    @Override // com.bytedance.adsdk.ugeno.component.pvs
    public com.bytedance.adsdk.ugeno.component.pvs.C0197pvs so() {
        return new pvs();
    }

    @Override // com.bytedance.adsdk.ugeno.component.icD
    public /* synthetic */ View vG() {
        return cR();
    }
}
