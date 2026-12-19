package com.bytedance.adsdk.ugeno.component.flexbox;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.adsdk.ugeno.icD.yiw;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class FlexboxLayout extends ViewGroup implements com.bytedance.adsdk.ugeno.component.flexbox.pvs {
    private SparseIntArray IP;
    private int Jd;
    private int[] Ju;
    private int Mxy;
    private int NB;
    private int Wyp;
    private Jd bNS;
    private Jd.pvs cR;
    private int icD;
    private int kj;
    private List<vG> mnm;
    private int pvs;
    private int qh;
    private int sUS;
    private Drawable so;
    private com.bytedance.adsdk.ugeno.icD vA;
    private int vG;
    private Drawable yiw;

    public static class pvs extends ViewGroup.MarginLayoutParams implements icD {
        public static final Parcelable.Creator<pvs> CREATOR = null;
        private int Jd;
        private int Mxy;
        private float NB;
        private boolean Wyp;
        private float icD;
        private int pvs;
        private int sUS;
        private int so;
        private float vG;
        private int yiw;

        static {
            CREATOR = new AnonymousClass1();
        }

        public pvs(int r2, int r3) {
            super(new ViewGroup.LayoutParams(r2, r3));
            this.pvs = 1;
            this.icD = 0.0f;
            this.vG = 0.0f;
            this.Jd = -1;
            this.NB = -1.0f;
            this.sUS = -1;
            this.yiw = -1;
            this.so = 16777215;
            this.Mxy = 16777215;
        }

        protected pvs(Parcel r5) {
            boolean r0 = false;
            super(0, 0);
            this.pvs = 1;
            this.Jd = -1;
            this.NB = -1.0f;
            this.sUS = -1;
            this.yiw = -1;
            this.so = 16777215;
            this.Mxy = 16777215;
            this.pvs = r5.readInt();
            this.icD = r5.readFloat();
            this.vG = r5.readFloat();
            this.Jd = r5.readInt();
            this.NB = r5.readFloat();
            this.sUS = r5.readInt();
            this.yiw = r5.readInt();
            this.so = r5.readInt();
            this.Mxy = r5.readInt();
            if (r5.readByte() == 0) goto L5;
            r0 = true;
        L5:
            this.Wyp = r0;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = r5.readInt();
            ((ViewGroup.MarginLayoutParams) this).leftMargin = r5.readInt();
            ((ViewGroup.MarginLayoutParams) this).rightMargin = r5.readInt();
            ((ViewGroup.MarginLayoutParams) this).topMargin = r5.readInt();
            ((ViewGroup.MarginLayoutParams) this).height = r5.readInt();
            ((ViewGroup.MarginLayoutParams) this).width = r5.readInt();
        }

        public pvs(ViewGroup.LayoutParams r2) {
            super(r2);
            this.pvs = 1;
            this.Jd = -1;
            this.NB = -1.0f;
            this.sUS = -1;
            this.yiw = -1;
            this.so = 16777215;
            this.Mxy = 16777215;
        }

        public pvs(ViewGroup.MarginLayoutParams r2) {
            super(r2);
            this.pvs = 1;
            this.Jd = -1;
            this.NB = -1.0f;
            this.sUS = -1;
            this.yiw = -1;
            this.so = 16777215;
            this.Mxy = 16777215;
        }

        public pvs(pvs r3) {
            super(r3);
            this.pvs = 1;
            this.Jd = -1;
            this.NB = -1.0f;
            this.sUS = -1;
            this.yiw = -1;
            this.so = 16777215;
            this.Mxy = 16777215;
            this.pvs = r3.pvs;
            this.icD = r3.icD;
            this.vG = r3.vG;
            this.Jd = r3.Jd;
            this.NB = r3.NB;
            this.sUS = r3.sUS;
            this.yiw = r3.yiw;
            this.so = r3.so;
            this.Mxy = r3.Mxy;
            this.Wyp = r3.Wyp;
        }

        @Override // com.bytedance.adsdk.ugeno.component.flexbox.icD
        public int IP() {
            return ((ViewGroup.MarginLayoutParams) this).topMargin;
        }

        @Override // com.bytedance.adsdk.ugeno.component.flexbox.icD
        public float Jd() {
            return this.icD;
        }

        public void Jd(int r1) {
            this.Jd = r1;
        }

        @Override // com.bytedance.adsdk.ugeno.component.flexbox.icD
        public int Ju() {
            return ((ViewGroup.MarginLayoutParams) this).leftMargin;
        }

        @Override // com.bytedance.adsdk.ugeno.component.flexbox.icD
        public int Mxy() {
            return this.so;
        }

        @Override // com.bytedance.adsdk.ugeno.component.flexbox.icD
        public float NB() {
            return this.vG;
        }

        @Override // com.bytedance.adsdk.ugeno.component.flexbox.icD
        public int Wyp() {
            return this.Mxy;
        }

        @Override // com.bytedance.adsdk.ugeno.component.flexbox.icD
        public int bNS() {
            return ((ViewGroup.MarginLayoutParams) this).rightMargin;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.bytedance.adsdk.ugeno.component.flexbox.icD
        public int icD() {
            return ((ViewGroup.MarginLayoutParams) this).height;
        }

        public void icD(float r1) {
            this.vG = r1;
        }

        @Override // com.bytedance.adsdk.ugeno.component.flexbox.icD
        public void icD(int r1) {
            this.yiw = r1;
        }

        @Override // com.bytedance.adsdk.ugeno.component.flexbox.icD
        public float kj() {
            return this.NB;
        }

        @Override // com.bytedance.adsdk.ugeno.component.flexbox.icD
        public int mnm() {
            return ((ViewGroup.MarginLayoutParams) this).bottomMargin;
        }

        @Override // com.bytedance.adsdk.ugeno.component.flexbox.icD
        public int pvs() {
            return ((ViewGroup.MarginLayoutParams) this).width;
        }

        public void pvs(float r1) {
            this.icD = r1;
        }

        @Override // com.bytedance.adsdk.ugeno.component.flexbox.icD
        public void pvs(int r1) {
            this.sUS = r1;
        }

        @Override // com.bytedance.adsdk.ugeno.component.flexbox.icD
        public boolean qh() {
            return this.Wyp;
        }

        @Override // com.bytedance.adsdk.ugeno.component.flexbox.icD
        public int sUS() {
            return this.Jd;
        }

        @Override // com.bytedance.adsdk.ugeno.component.flexbox.icD
        public int so() {
            return this.yiw;
        }

        @Override // com.bytedance.adsdk.ugeno.component.flexbox.icD
        public int vG() {
            return this.pvs;
        }

        public void vG(float r1) {
            this.NB = r1;
        }

        public void vG(int r1) {
            this.pvs = r1;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel r1, int r2) {
            r1.writeInt(this.pvs);
            r1.writeFloat(this.icD);
            r1.writeFloat(this.vG);
            r1.writeInt(this.Jd);
            r1.writeFloat(this.NB);
            r1.writeInt(this.sUS);
            r1.writeInt(this.yiw);
            r1.writeInt(this.so);
            r1.writeInt(this.Mxy);
            r1.writeByte(this.Wyp ? 1 : 0);
            r1.writeInt(((ViewGroup.MarginLayoutParams) this).bottomMargin);
            r1.writeInt(((ViewGroup.MarginLayoutParams) this).leftMargin);
            r1.writeInt(((ViewGroup.MarginLayoutParams) this).rightMargin);
            r1.writeInt(((ViewGroup.MarginLayoutParams) this).topMargin);
            r1.writeInt(((ViewGroup.MarginLayoutParams) this).height);
            r1.writeInt(((ViewGroup.MarginLayoutParams) this).width);
        }

        @Override // com.bytedance.adsdk.ugeno.component.flexbox.icD
        public int yiw() {
            return this.sUS;
        }
    }

    public FlexboxLayout(Context r2) {
        super(r2, null);
        this.sUS = -1;
        this.bNS = new Jd(this);
        this.mnm = new ArrayList();
        this.cR = new Jd.pvs();
    }

    private boolean Jd(int r3) {
        if (r3 >= 0) goto L5;
    L28:
        return false;
    L5:
        if (r3 >= this.mnm.size()) goto L28;
        if (NB(r3) == false) goto L20;
        if (pvs() == false) goto L16;
        if ((this.Mxy & 1) == 0) goto L14;
        return true;
    L14:
        return false;
    L16:
        if ((this.Wyp & 1) == 0) goto L18;
        return true;
    L18:
        return false;
    L20:
        if (pvs() == false) goto L26;
        if ((this.Mxy & 2) == 0) goto L24;
        return true;
    L24:
        return false;
    L26:
        if ((this.Wyp & 2) == 0) goto L28;
        return true;
    }

    private boolean Jd(int r2, int r3) {
        if (NB(r2, r3) == false) goto L15;
        if (pvs() == false) goto L11;
        if ((this.Wyp & 1) == 0) goto L9;
        return true;
    L9:
        return false;
    L11:
        if ((this.Mxy & 1) == 0) goto L13;
        return true;
    L13:
        return false;
    L15:
        if (pvs() == false) goto L21;
        if ((this.Wyp & 2) == 0) goto L19;
        return true;
    L19:
        return false;
    L21:
        if ((this.Mxy & 2) == 0) goto L23;
        return true;
    L23:
        return false;
    }

    private boolean NB(int r4) {
        int r1 = 0;
    L3:
        if (r1 >= r4) goto L8;
        if (this.mnm.get(r1).icD() > 0) goto L6;
        r1 = r1 + 1;
        goto L3
    L6:
        return false;
    L8:
        return true;
    }

    private boolean NB(int r5, int r6) {
        int r1 = 1;
    L3:
        if (r1 > r6) goto L11;
        View r2 = vG(r5 - r1);
        if (r2 == null) goto L10;
        if (r2.getVisibility() == 8) goto L10;
        return false;
    L10:
        r1 = r1 + 1;
        goto L3
    L11:
        return true;
    }

    private void icD() {
        if (this.yiw == null) goto L5;
    L9:
        boolean r0 = false;
    L7:
        setWillNotDraw(r0);
        return;
    L5:
        if (this.so != null) goto L9;
        r0 = true;
        goto L7
    }

    private void icD(int r9, int r10) {
        this.mnm.clear();
        this.cR.pvs();
        this.bNS.pvs(this.cR, r9, r10);
        this.mnm = this.cR.pvs;
        this.bNS.pvs(r9, r10);
        if (this.Jd != 3) goto L21;
        Iterator<vG> r0 = this.mnm.iterator();
    L6:
        if (r0.hasNext() == false) goto L21;
        vG r1 = r0.next();
        int r2 = Integer.MIN_VALUE;
        int r3 = 0;
    L9:
        if (r3 >= r1.so) goto L20;
        View r4 = vG(r1.bNS + r3);
        if (r4 == null) goto L19;
        if (r4.getVisibility() == 8) goto L19;
        pvs r5 = (pvs) r4.getLayoutParams();
        if (this.icD == 2) goto L17;
        int r6 = Math.max(r1.kj - r4.getBaseline(), ((ViewGroup.MarginLayoutParams) r5).topMargin);
        int r7 = (r4.getMeasuredHeight() + r6) + ((ViewGroup.MarginLayoutParams) r5).bottomMargin;
    L18:
        r2 = Math.max(r2, r7);
        goto L19
    L17:
        int r8 = Math.max((r1.kj - r4.getMeasuredHeight()) + r4.getBaseline(), ((ViewGroup.MarginLayoutParams) r5).bottomMargin);
        r7 = (r4.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) r5).topMargin) + r8;
    L19:
        r3 = r3 + 1;
        goto L9
    L20:
        r1.yiw = r2;
    L21:
        this.bNS.icD(r9, r10, getPaddingTop() + getPaddingBottom());
        this.bNS.pvs();
        pvs(this.pvs, r9, r10, this.cR.icD);
    }

    private void icD(Canvas r3, int r4, int r5, int r6) {
        Drawable r0 = this.yiw;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setBounds(r4, r5, r6 + r4, this.qh + r5);
        this.yiw.draw(r3);
    }

    private void icD(Canvas r13, boolean r14, boolean r15) {
        int r0 = getPaddingTop();
        int r2 = Math.max(0, (getHeight() - getPaddingBottom()) - r0);
        int r3 = this.mnm.size();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L41;
        vG r5 = this.mnm.get(r4);
        int r6 = 0;
    L6:
        if (r6 >= r5.so) goto L27;
        int r7 = r5.bNS + r6;
        View r8 = vG(r7);
        if (r8 == null) goto L25;
        if (r8.getVisibility() == 8) goto L25;
        pvs r9 = (pvs) r8.getLayoutParams();
        if (Jd(r7, r6) == false) goto L18;
        if (r15 == false) goto L15;
        int r10 = r8.getBottom() + ((ViewGroup.MarginLayoutParams) r9).bottomMargin;
    L16:
        icD(r13, r5.pvs, r10, r5.yiw);
        goto L18
    L15:
        r10 = (r8.getTop() - ((ViewGroup.MarginLayoutParams) r9).topMargin) - this.qh;
    L18:
        if (r6 != (r5.so - 1)) goto L25;
        if ((this.Mxy & 4) <= 0) goto L25;
        if (r15 == false) goto L23;
        int r11 = (r8.getTop() - ((ViewGroup.MarginLayoutParams) r9).topMargin) - this.qh;
    L24:
        icD(r13, r5.pvs, r11, r5.yiw);
        goto L25
    L23:
        r11 = r8.getBottom() + ((ViewGroup.MarginLayoutParams) r9).bottomMargin;
    L25:
        r6 = r6 + 1;
        goto L6
    L27:
        if (Jd(r4) == false) goto L33;
        if (r14 == false) goto L30;
        int r12 = r5.vG;
    L31:
        pvs(r13, r12, r0, r2);
        goto L33
    L30:
        r12 = r5.pvs - this.kj;
    L33:
        if (sUS(r4) == false) goto L40;
        if ((this.Wyp & 4) <= 0) goto L40;
        if (r14 == false) goto L38;
        int r16 = r5.pvs - this.kj;
    L39:
        pvs(r13, r16, r0, r2);
        goto L40
    L38:
        r16 = r5.vG;
    L40:
        r4 = r4 + 1;
        goto L3
    }

    private void pvs(int r3, int r4) {
        if (this.IP != null) goto L6;
        this.IP = new SparseIntArray(getChildCount());
    L6:
        if (this.bNS.icD(this.IP) == false) goto L8;
        this.Ju = this.bNS.pvs(this.IP);
    L8:
        int r0 = this.pvs;
        if (r0 != 0) goto L11;
    L21:
        icD(r3, r4);
        return;
    L11:
        if (r0 == 1) goto L21;
        if (r0 != 2) goto L15;
    L19:
        vG(r3, r4);
        return;
    L15:
        if (r0 == 3) goto L19;
        throw new IllegalStateException("Invalid value for the flex direction is set: " + this.pvs);
    }

    private void pvs(int r9, int r10, int r11, int r12) {
        int r0 = View.MeasureSpec.getMode(r10);
        int r1 = View.MeasureSpec.getSize(r10);
        int r2 = View.MeasureSpec.getMode(r11);
        int r3 = View.MeasureSpec.getSize(r11);
        if (r9 != 0) goto L5;
    L14:
        int r13 = (getSumOfCrossSize() + getPaddingTop()) + getPaddingBottom();
        int r4 = getLargestMainSize();
    L16:
        if (r0 == Integer.MIN_VALUE) goto L25;
        if (r0 == 0) goto L24;
        if (r0 != 1073741824) goto L23;
        if (r1 >= r4) goto L21;
    L20:
        r12 = View.combineMeasuredStates(r12, 16777216);
    L21:
        int r14 = View.resolveSizeAndState(r1, r10, r12);
    L29:
        if (r2 == Integer.MIN_VALUE) goto L38;
        if (r2 == 0) goto L37;
        if (r2 != 1073741824) goto L36;
        if (r3 >= r13) goto L34;
    L33:
        r12 = View.combineMeasuredStates(r12, 256);
    L34:
        int r15 = View.resolveSizeAndState(r3, r11, r12);
    L41:
        setMeasuredDimension(r14, r15);
        return;
    L36:
        throw new IllegalStateException("Unknown height mode is set: ".concat(String.valueOf(r2)));
    L37:
        r15 = View.resolveSizeAndState(r13, r11, r12);
        goto L41
    L38:
        if (r3 < r13) goto L33;
        r3 = r13;
        goto L34
    L23:
        throw new IllegalStateException("Unknown width mode is set: ".concat(String.valueOf(r0)));
    L24:
        r14 = View.resolveSizeAndState(r4, r10, r12);
        goto L29
    L25:
        if (r1 < r4) goto L20;
        r1 = r4;
        goto L21
    L5:
        if (r9 == 1) goto L14;
        if (r9 != 2) goto L9;
    L13:
        r13 = getLargestMainSize();
        r4 = (getSumOfCrossSize() + getPaddingLeft()) + getPaddingRight();
        goto L16
    L9:
        if (r9 == 3) goto L13;
        throw new IllegalArgumentException("Invalid flex direction: ".concat(String.valueOf(r9)));
    }

    private void pvs(Canvas r3, int r4, int r5, int r6) {
        Drawable r0 = this.so;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setBounds(r4, r5, this.kj + r4, r6 + r5);
        this.so.draw(r3);
    }

    private void pvs(Canvas r13, boolean r14, boolean r15) {
        int r0 = getPaddingLeft();
        int r2 = Math.max(0, (getWidth() - getPaddingRight()) - r0);
        int r3 = this.mnm.size();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L41;
        vG r5 = this.mnm.get(r4);
        int r6 = 0;
    L6:
        if (r6 >= r5.so) goto L27;
        int r7 = r5.bNS + r6;
        View r8 = vG(r7);
        if (r8 == null) goto L25;
        if (r8.getVisibility() == 8) goto L25;
        pvs r9 = (pvs) r8.getLayoutParams();
        if (Jd(r7, r6) == false) goto L18;
        if (r14 == false) goto L15;
        int r10 = r8.getRight() + ((ViewGroup.MarginLayoutParams) r9).rightMargin;
    L16:
        pvs(r13, r10, r5.icD, r5.yiw);
        goto L18
    L15:
        r10 = (r8.getLeft() - ((ViewGroup.MarginLayoutParams) r9).leftMargin) - this.kj;
    L18:
        if (r6 != (r5.so - 1)) goto L25;
        if ((this.Wyp & 4) <= 0) goto L25;
        if (r14 == false) goto L23;
        int r11 = (r8.getLeft() - ((ViewGroup.MarginLayoutParams) r9).leftMargin) - this.kj;
    L24:
        pvs(r13, r11, r5.icD, r5.yiw);
        goto L25
    L23:
        r11 = r8.getRight() + ((ViewGroup.MarginLayoutParams) r9).rightMargin;
    L25:
        r6 = r6 + 1;
        goto L6
    L27:
        if (Jd(r4) == false) goto L33;
        if (r15 == false) goto L30;
        int r12 = r5.Jd;
    L31:
        icD(r13, r0, r12, r2);
        goto L33
    L30:
        r12 = r5.icD - this.qh;
    L33:
        if (sUS(r4) == false) goto L40;
        if ((this.Mxy & 4) <= 0) goto L40;
        if (r15 == false) goto L38;
        int r16 = r5.icD - this.qh;
    L39:
        icD(r13, r0, r16, r2);
        goto L40
    L38:
        r16 = r5.Jd;
    L40:
        r4 = r4 + 1;
        goto L3
    }

    private void pvs(boolean r29, int r30, int r31, int r32, int r33) {
        int r1 = getPaddingLeft();
        int r2 = getPaddingRight();
        int r4 = r32 - r30;
        int r3 = (r33 - r31) - getPaddingBottom();
        int r5 = getPaddingTop();
        int r6 = this.mnm.size();
        int r8 = 0;
    L3:
        if (r8 >= r6) goto L75;
        vG r9 = this.mnm.get(r8);
        if (Jd(r8) == false) goto L7;
        int r10 = this.qh;
        r3 = r3 - r10;
        r5 = r5 + r10;
    L7:
        int r11 = this.vG;
        int r13 = 1;
        if (r11 == 0) goto L36;
        if (r11 != 1) goto L11;
        int r7 = r9.NB;
        float r12 = r7 - r1;
        float r14 = (r4 - r7) + r2;
    L37:
        float r15 = 0.0f;
    L38:
        float r17 = Math.max(r15, 0.0f);
        int r16 = 0;
    L40:
        if (r16 >= r9.so) goto L74;
        int r18 = r9.bNS + r16;
        View r19 = vG(r18);
        if (r19 != null) goto L44;
    L72:
        r1 = r1;
        r16 = r16;
    L73:
        r16 = r16 + 1;
        r1 = r1;
        r13 = 1;
        goto L40
    L44:
        if (r19.getVisibility() == 8) goto L72;
        pvs r110 = (pvs) r19.getLayoutParams();
        float r20 = r14 + ((ViewGroup.MarginLayoutParams) r110).leftMargin;
        float r111 = r12 - ((ViewGroup.MarginLayoutParams) r110).rightMargin;
        if (Jd(r18, r16) == false) goto L48;
        int r112 = this.kj;
        float r113 = r112;
        r20 = r20 + r113;
        int r21 = r112;
        float r114 = r111 - r113;
    L50:
        if (r16 != (r9.so - r13)) goto L55;
        if ((this.Wyp & 4) <= 0) goto L55;
        int r22 = this.kj;
    L57:
        if (this.icD != 2) goto L62;
        if (r29 == false) goto L60;
        Jd r115 = this.bNS;
        int r23 = Math.round(r114) - r19.getMeasuredWidth();
        int r116 = r23;
        int r117 = r3 - r19.getMeasuredHeight();
        int r118 = Math.round(r114);
    L61:
        int r119 = r3;
    L67:
        r115.pvs(r19, r9, r116, r117, r118, r119);
        r14 = r20 + ((r19.getMeasuredWidth() + r17) + ((ViewGroup.MarginLayoutParams) r110).rightMargin);
        float r120 = r114 - ((r19.getMeasuredWidth() + r17) + ((ViewGroup.MarginLayoutParams) r110).leftMargin);
        if (r29 == false) goto L70;
        int r121 = r22;
        int r122 = r21;
    L71:
        r9.pvs(r19, r121, 0, r122, 0);
        r12 = r120;
        goto L73
    L70:
        r121 = r21;
        r122 = r22;
        goto L71
    L60:
        r115 = this.bNS;
        r116 = Math.round(r20);
        r117 = r3 - r19.getMeasuredHeight();
        r118 = Math.round(r20) + r19.getMeasuredWidth();
        goto L61
    L62:
        r1 = r1;
        r16 = r16;
        r110 = r110;
        r115 = this.bNS;
        if (r29 == false) goto L65;
        r116 = Math.round(r114) - r19.getMeasuredWidth();
        r118 = Math.round(r114);
    L66:
        r119 = r5 + r19.getMeasuredHeight();
        r19 = r19;
        r9 = r9;
        r117 = r5;
        goto L67
    L65:
        r116 = Math.round(r20);
        r118 = Math.round(r20) + r19.getMeasuredWidth();
    L55:
        r22 = 0;
        goto L57
    L48:
        r114 = r111;
        r21 = 0;
        goto L50
    L74:
        int r24 = r1;
        int r25 = r9.yiw;
        r5 = r5 + r25;
        r3 = r3 - r25;
        r8 = r8 + 1;
        r1 = r24;
        goto L3
    L11:
        if (r11 != 2) goto L13;
        int r123 = r9.NB;
        r14 = r1 + ((r4 - r123) / 2.0f);
        r12 = (r4 - r2) - ((r4 - r123) / 2.0f);
        goto L37
    L13:
        if (r11 == 3) goto L29;
        if (r11 != 4) goto L16;
        int r26 = r9.icD();
        if (r26 == 0) goto L27;
        r15 = (r4 - r9.NB) / r26;
    L28:
        float r124 = r15 / 2.0f;
        r14 = r1 + r124;
        r12 = (r4 - r2) - r124;
        goto L38
    L27:
        r15 = 0.0f;
        goto L28
    L16:
        if (r11 != 5) goto L23;
        int r27 = r9.icD();
        if (r27 == 0) goto L20;
        r15 = (r4 - r9.NB) / (r27 + 1);
    L21:
        r14 = r1 + r15;
        r12 = (r4 - r2) - r15;
        goto L38
    L20:
        r15 = 0.0f;
        goto L21
    L23:
        throw new IllegalStateException("Invalid justifyContent is set: " + this.vG);
    L29:
        r14 = r1;
        int r125 = r9.icD();
        if (r125 == 1) goto L32;
        float r126 = r125 - 1;
    L33:
        r15 = (r4 - r9.NB) / r126;
        r12 = r4 - r2;
        goto L38
    L32:
        r126 = 1.0f;
        goto L33
    L36:
        r14 = r1;
        r12 = r4 - r2;
        goto L37
    }

    private void pvs(boolean r30, boolean r31, int r32, int r33, int r34, int r35) {
        int r1 = getPaddingTop();
        int r2 = getPaddingBottom();
        int r3 = getPaddingRight();
        int r4 = getPaddingLeft();
        int r6 = r35 - r33;
        int r5 = (r34 - r32) - r3;
        int r7 = this.mnm.size();
        int r8 = 0;
    L3:
        if (r8 >= r7) goto L74;
        vG r9 = this.mnm.get(r8);
        if (Jd(r8) == false) goto L7;
        int r10 = this.kj;
        r4 = r4 + r10;
        r5 = r5 - r10;
    L7:
        int r11 = this.vG;
        if (r11 == 0) goto L36;
        if (r11 != 1) goto L11;
        int r12 = r9.NB;
        float r13 = (r6 - r12) + r2;
        int r14 = r12 - r1;
    L37:
        float r15 = r14;
    L38:
        float r16 = 0.0f;
    L39:
        float r17 = Math.max(r16, 0.0f);
        int r18 = 0;
    L41:
        if (r18 >= r9.so) goto L73;
        int r19 = r9.bNS + r18;
        View r110 = vG(r19);
        if (r110 != null) goto L45;
    L71:
        r18 = r18;
    L72:
        r18 = r18 + 1;
        goto L41
    L45:
        if (r110.getVisibility() == 8) goto L71;
        pvs r111 = (pvs) r110.getLayoutParams();
        float r112 = r13 + ((ViewGroup.MarginLayoutParams) r111).topMargin;
        float r113 = r15 - ((ViewGroup.MarginLayoutParams) r111).bottomMargin;
        if (Jd(r19, r18) == false) goto L49;
        int r114 = this.qh;
        float r115 = r114;
        float r116 = r112 + r115;
        int r21 = r114;
        float r20 = r113 - r115;
    L51:
        if (r18 != (r9.so - 1)) goto L56;
        if ((this.Mxy & 4) <= 0) goto L56;
        int r22 = this.qh;
    L57:
        if (r30 == false) goto L61;
        if (r31 == false) goto L60;
        Jd r117 = this.bNS;
        boolean r118 = true;
        int r119 = r5 - r110.getMeasuredWidth();
        int r120 = r119;
        int r121 = Math.round(r20) - r110.getMeasuredHeight();
        int r122 = r5;
        int r123 = Math.round(r20);
    L66:
        r117.pvs(r110, r9, r118, r120, r121, r122, r123);
        float r124 = r116 + ((r110.getMeasuredHeight() + r17) + ((ViewGroup.MarginLayoutParams) r111).bottomMargin);
        float r23 = r20 - ((r110.getMeasuredHeight() + r17) + ((ViewGroup.MarginLayoutParams) r111).topMargin);
        if (r31 == false) goto L69;
        int r125 = r22;
        int r126 = r21;
    L70:
        r9.pvs(r110, 0, r125, 0, r126);
        r13 = r124;
        r15 = r23;
        goto L72
    L69:
        r125 = r21;
        r126 = r22;
        goto L70
    L60:
        r117 = this.bNS;
        r118 = true;
        r120 = r5 - r110.getMeasuredWidth();
        r121 = Math.round(r116);
        r123 = Math.round(r116) + r110.getMeasuredHeight();
        r122 = r5;
        goto L66
    L61:
        r117 = this.bNS;
        r118 = false;
        if (r31 == false) goto L64;
        r121 = Math.round(r20) - r110.getMeasuredHeight();
        r122 = r4 + r110.getMeasuredWidth();
        r123 = Math.round(r20);
    L65:
        r120 = r4;
        goto L66
    L64:
        r121 = Math.round(r116);
        r122 = r4 + r110.getMeasuredWidth();
        r123 = Math.round(r116) + r110.getMeasuredHeight();
    L56:
        r22 = 0;
        goto L57
    L49:
        r116 = r112;
        r20 = r113;
        r21 = 0;
        goto L51
    L73:
        int r24 = r9.yiw;
        r4 = r4 + r24;
        r5 = r5 - r24;
        r8 = r8 + 1;
        goto L3
    L11:
        if (r11 != 2) goto L13;
        int r127 = r9.NB;
        r15 = (r6 - r2) - ((r6 - r127) / 2.0f);
        r13 = r1 + ((r6 - r127) / 2.0f);
        goto L38
    L13:
        if (r11 == 3) goto L29;
        if (r11 != 4) goto L16;
        int r128 = r9.icD();
        if (r128 == 0) goto L27;
        r16 = (r6 - r9.NB) / r128;
    L28:
        float r129 = r16 / 2.0f;
        r13 = r1 + r129;
        r15 = (r6 - r2) - r129;
        goto L39
    L27:
        r16 = 0.0f;
        goto L28
    L16:
        if (r11 != 5) goto L23;
        int r130 = r9.icD();
        if (r130 == 0) goto L20;
        r16 = (r6 - r9.NB) / (r130 + 1);
    L21:
        r13 = r1 + r16;
        r15 = (r6 - r2) - r16;
        goto L39
    L20:
        r16 = 0.0f;
        goto L21
    L23:
        throw new IllegalStateException("Invalid justifyContent is set: " + this.vG);
    L29:
        r13 = r1;
        int r25 = r9.icD();
        if (r25 == 1) goto L32;
        float r26 = r25 - 1;
    L33:
        r16 = (r6 - r9.NB) / r26;
        r15 = r6 - r2;
        goto L39
    L32:
        r26 = 1.0f;
        goto L33
    L36:
        r13 = r1;
        r14 = r6 - r2;
        goto L37
    }

    private boolean sUS(int r4) {
        if (r4 >= 0) goto L5;
    L23:
        return false;
    L5:
        if (r4 >= this.mnm.size()) goto L23;
        int r5 = r4 + 1;
    L9:
        if (r5 >= this.mnm.size()) goto L15;
        if (this.mnm.get(r5).icD() > 0) goto L12;
        r5 = r5 + 1;
        goto L9
    L12:
        return false;
    L15:
        if (pvs() == false) goto L21;
        if ((this.Mxy & 4) == 0) goto L19;
        return true;
    L19:
        return false;
    L21:
        if ((this.Wyp & 4) == 0) goto L23;
        return true;
    }

    private void vG(int r4, int r5) {
        this.mnm.clear();
        this.cR.pvs();
        this.bNS.icD(this.cR, r4, r5);
        this.mnm = this.cR.pvs;
        this.bNS.pvs(r4, r5);
        this.bNS.icD(r4, r5, getPaddingLeft() + getPaddingRight());
        this.bNS.pvs();
        pvs(this.pvs, r4, r5, this.cR.icD);
    }

    @Override // android.view.ViewGroup
    public void addView(View r3, int r4, ViewGroup.LayoutParams r5) {
        if (this.IP != null) goto L5;
        this.IP = new SparseIntArray(getChildCount());
    L5:
        this.Ju = this.bNS.pvs(r3, r4, r5, this.IP);
        super.addView(r3, r4, r5);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams r1) {
        return r1 instanceof pvs;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams r2) {
        if ((r2 instanceof pvs) == false) goto L7;
        return new pvs((pvs) r2);
    L7:
        if ((r2 instanceof ViewGroup.MarginLayoutParams) == false) goto L11;
        return new pvs((ViewGroup.MarginLayoutParams) r2);
    L11:
        return new pvs(r2);
    }

    @Override // com.bytedance.adsdk.ugeno.component.flexbox.pvs
    public int getAlignContent() {
        return this.NB;
    }

    @Override // com.bytedance.adsdk.ugeno.component.flexbox.pvs
    public int getAlignItems() {
        return this.Jd;
    }

    public Drawable getDividerDrawableHorizontal() {
        return this.yiw;
    }

    public Drawable getDividerDrawableVertical() {
        return this.so;
    }

    @Override // com.bytedance.adsdk.ugeno.component.flexbox.pvs
    public int getFlexDirection() {
        return this.pvs;
    }

    @Override // com.bytedance.adsdk.ugeno.component.flexbox.pvs
    public int getFlexItemCount() {
        return getChildCount();
    }

    public List<vG> getFlexLines() {
        ArrayList r0 = new ArrayList(this.mnm.size());
        Iterator<vG> r1 = this.mnm.iterator();
    L4:
        if (r1.hasNext() == false) goto L8;
        vG r2 = r1.next();
        if (r2.icD() == 0) goto L4;
        r0.add(r2);
        goto L4
    L8:
        return r0;
    }

    @Override // com.bytedance.adsdk.ugeno.component.flexbox.pvs
    public List<vG> getFlexLinesInternal() {
        return this.mnm;
    }

    @Override // com.bytedance.adsdk.ugeno.component.flexbox.pvs
    public int getFlexWrap() {
        return this.icD;
    }

    public int getJustifyContent() {
        return this.vG;
    }

    @Override // com.bytedance.adsdk.ugeno.component.flexbox.pvs
    public int getLargestMainSize() {
        Iterator<vG> r0 = this.mnm.iterator();
        int r1 = Integer.MIN_VALUE;
    L4:
        if (r0.hasNext() == false) goto L6;
        r1 = Math.max(r1, r0.next().NB);
        goto L4
    L6:
        return r1;
    }

    @Override // com.bytedance.adsdk.ugeno.component.flexbox.pvs
    public int getMaxLine() {
        return this.sUS;
    }

    public int getShowDividerHorizontal() {
        return this.Mxy;
    }

    public int getShowDividerVertical() {
        return this.Wyp;
    }

    @Override // com.bytedance.adsdk.ugeno.component.flexbox.pvs
    public int getSumOfCrossSize() {
        int r0 = this.mnm.size();
        int r1 = 0;
        int r2 = 0;
    L3:
        if (r1 >= r0) goto L19;
        vG r3 = this.mnm.get(r1);
        if (Jd(r1) == false) goto L12;
        if (pvs() == false) goto L9;
        int r4 = this.qh;
    L10:
        r2 = r2 + r4;
        goto L12
    L9:
        r4 = this.kj;
    L12:
        if (sUS(r1) == false) goto L18;
        if (pvs() == false) goto L16;
        int r5 = this.qh;
    L17:
        r2 = r2 + r5;
        goto L18
    L16:
        r5 = this.kj;
    L18:
        r2 = r2 + r3.yiw;
        r1 = r1 + 1;
        goto L3
    L19:
        return r2;
    }

    @Override // com.bytedance.adsdk.ugeno.component.flexbox.pvs
    public int icD(int r1, int r2, int r3) {
        return ViewGroup.getChildMeasureSpec(r1, r2, r3);
    }

    @Override // com.bytedance.adsdk.ugeno.component.flexbox.pvs
    public View icD(int r1) {
        return vG(r1);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.bytedance.adsdk.ugeno.icD r0 = this.vA;
        if (r0 == null) goto L6;
        r0.sUS();
        return;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.bytedance.adsdk.ugeno.icD r0 = this.vA;
        if (r0 == null) goto L6;
        r0.yiw();
        return;
    }

    @Override // android.view.View
    protected void onDraw(Canvas r7) {
        if (this.so != null) goto L8;
        if (this.yiw != null) goto L8;
        return;
    L8:
        if (this.Mxy == 0) goto L10;
    L12:
        int r0 = yiw.pvs(this);
        int r1 = this.pvs;
        boolean r3 = false;
        boolean r4 = true;
        if (r1 == 0) goto L42;
        if (r1 == 1) goto L34;
        if (r1 != 2) goto L17;
        if (r0 == 1) goto L30;
        r4 = false;
    L30:
        if (this.icD != 2) goto L32;
        r4 = !r4;
    L32:
        icD(r7, r4, false);
        return;
    L17:
        if (r1 != 3) goto L50;
        if (r0 != 1) goto L22;
        r3 = true;
    L22:
        if (this.icD != 2) goto L24;
        r3 = !r3;
    L24:
        icD(r7, r3, true);
        return;
    L50:
        return;
    L34:
        if (r0 == 1) goto L36;
        boolean r2 = true;
    L38:
        if (this.icD != 2) goto L40;
        r3 = true;
    L40:
        pvs(r7, r2, r3);
        return;
    L36:
        r2 = false;
        goto L38
    L42:
        if (r0 != 1) goto L44;
        boolean r5 = true;
    L46:
        if (this.icD != 2) goto L48;
        r3 = true;
    L48:
        pvs(r7, r5, r3);
        return;
    L44:
        r5 = false;
        goto L46
    L10:
        if (this.Wyp != 0) goto L12;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r8, int r9, int r10, int r11, int r12) {
        com.bytedance.adsdk.ugeno.icD r0 = this.vA;
        if (r0 == null) goto L5;
        r0.NB();
    L5:
        int r1 = yiw.pvs(this);
        int r2 = this.pvs;
        boolean r3 = false;
        if (r2 == 0) goto L31;
        if (r2 != 1) goto L9;
        if (r1 != 1) goto L32;
    L33:
        boolean r4 = false;
    L34:
        pvs(r4, r9, r10, r11, r12);
    L35:
        com.bytedance.adsdk.ugeno.icD r5 = this.vA;
        if (r5 == null) goto L39;
        r5.pvs(r9, r10, r11, r12);
        return;
    L39:
        return;
    L32:
        r4 = true;
        goto L34
    L9:
        if (r2 != 2) goto L11;
        if (r1 != 1) goto L24;
        r3 = true;
    L24:
        if (this.icD != 2) goto L26;
        boolean r6 = !r3;
    L27:
        boolean r7 = false;
    L28:
        pvs(r6, r7, r9, r10, r11, r12);
        goto L35
    L26:
        r6 = r3;
        goto L27
    L11:
        if (r2 != 3) goto L20;
        if (r1 != 1) goto L15;
        r3 = true;
    L15:
        if (this.icD != 2) goto L17;
        r6 = !r3;
    L18:
        r7 = true;
        goto L28
    L17:
        r6 = r3;
        goto L18
    L20:
        throw new IllegalStateException("Invalid flex direction is set: " + this.pvs);
    L31:
        if (r1 != 1) goto L33;
        goto L32
    }

    @Override // android.view.View
    protected void onMeasure(int r2, int r3) {
        com.bytedance.adsdk.ugeno.icD r0 = this.vA;
        if (r0 == null) goto L5;
        int[] r4 = r0.pvs(r2, r3);
        pvs(r4[0], r4[1]);
    L6:
        com.bytedance.adsdk.ugeno.icD r5 = this.vA;
        if (r5 == null) goto L10;
        r5.Jd();
        return;
    L10:
        return;
    L5:
        pvs(r2, r3);
        goto L6
    }

    @Override // com.bytedance.adsdk.ugeno.component.flexbox.pvs
    public int pvs(int r1, int r2, int r3) {
        return ViewGroup.getChildMeasureSpec(r1, r2, r3);
    }

    @Override // com.bytedance.adsdk.ugeno.component.flexbox.pvs
    public int pvs(View r1) {
        return 0;
    }

    @Override // com.bytedance.adsdk.ugeno.component.flexbox.pvs
    public int pvs(View r2, int r3, int r4) {
        int r0 = 0;
        if (pvs() == false) goto L11;
        if (Jd(r3, r4) == false) goto L8;
        r0 = 0 + this.kj;
    L8:
        if ((this.Wyp & 4) <= 0) goto L18;
        int r5 = this.kj;
    L17:
        return r0 + r5;
    L18:
        return r0;
    L11:
        if (Jd(r3, r4) == false) goto L14;
        r0 = 0 + this.qh;
    L14:
        if ((this.Mxy & 4) <= 0) goto L19;
        r5 = this.qh;
        goto L17
    L19:
        return r0;
    }

    @Override // com.bytedance.adsdk.ugeno.component.flexbox.pvs
    public View pvs(int r1) {
        return getChildAt(r1);
    }

    @Override // com.bytedance.adsdk.ugeno.component.flexbox.pvs
    public void pvs(View r1, int r2, int r3, vG r4) {
        if (Jd(r2, r3) == true) goto L5;
        return;
    L5:
        if (pvs() == false) goto L8;
        int r5 = r4.NB;
        int r6 = this.kj;
        r4.NB = r5 + r6;
        r4.sUS += r6;
        return;
    L8:
        int r7 = r4.NB;
        int r8 = this.qh;
        r4.NB = r7 + r8;
        r4.sUS += r8;
    }

    @Override // com.bytedance.adsdk.ugeno.component.flexbox.pvs
    public void pvs(vG r3) {
        if (pvs() == false) goto L9;
        if ((this.Wyp & 4) <= 0) goto L12;
        int r0 = r3.NB;
        int r1 = this.kj;
        r3.NB = r0 + r1;
        r3.sUS += r1;
        return;
    L12:
        return;
    L9:
        if ((this.Mxy & 4) <= 0) goto L13;
        int r2 = r3.NB;
        int r4 = this.qh;
        r3.NB = r2 + r4;
        r3.sUS += r4;
        return;
    }

    public void pvs(com.bytedance.adsdk.ugeno.component.icD r1) {
        this.vA = r1;
    }

    @Override // com.bytedance.adsdk.ugeno.component.flexbox.pvs
    public boolean pvs() {
        int r0 = this.pvs;
        if (r0 == 0) goto L8;
        if (r0 == 1) goto L8;
        return false;
    L8:
        return true;
    }

    public void setAlignContent(int r2) {
        if (this.NB == r2) goto L6;
        this.NB = r2;
        requestLayout();
        return;
    }

    public void setAlignItems(int r2) {
        if (this.Jd == r2) goto L6;
        this.Jd = r2;
        requestLayout();
        return;
    }

    public void setDividerDrawable(Drawable r1) {
        setDividerDrawableHorizontal(r1);
        setDividerDrawableVertical(r1);
    }

    public void setDividerDrawableHorizontal(Drawable r2) {
        if (r2 != this.yiw) goto L5;
        return;
    L5:
        this.yiw = r2;
        if (r2 == null) goto L8;
        int r3 = r2.getIntrinsicHeight();
    L9:
        this.qh = r3;
        icD();
        requestLayout();
        return;
    L8:
        r3 = 0;
        goto L9
    }

    public void setDividerDrawableVertical(Drawable r2) {
        if (r2 != this.so) goto L5;
        return;
    L5:
        this.so = r2;
        if (r2 == null) goto L8;
        int r3 = r2.getIntrinsicWidth();
    L9:
        this.kj = r3;
        icD();
        requestLayout();
        return;
    L8:
        r3 = 0;
        goto L9
    }

    public void setFlexDirection(int r2) {
        if (this.pvs == r2) goto L6;
        this.pvs = r2;
        requestLayout();
        return;
    }

    @Override // com.bytedance.adsdk.ugeno.component.flexbox.pvs
    public void setFlexLines(List<vG> r1) {
        this.mnm = r1;
    }

    public void setFlexWrap(int r2) {
        if (this.icD == r2) goto L6;
        this.icD = r2;
        requestLayout();
        return;
    }

    public void setJustifyContent(int r2) {
        if (this.vG == r2) goto L6;
        this.vG = r2;
        requestLayout();
        return;
    }

    public void setMaxLine(int r2) {
        if (this.sUS == r2) goto L6;
        this.sUS = r2;
        requestLayout();
        return;
    }

    public void setShowDivider(int r1) {
        setShowDividerVertical(r1);
        setShowDividerHorizontal(r1);
    }

    public void setShowDividerHorizontal(int r2) {
        if (r2 == this.Mxy) goto L6;
        this.Mxy = r2;
        requestLayout();
        return;
    }

    public void setShowDividerVertical(int r2) {
        if (r2 == this.Wyp) goto L6;
        this.Wyp = r2;
        requestLayout();
        return;
    }

    public View vG(int r3) {
        if (r3 < 0) goto L8;
        int[] r0 = this.Ju;
        if (r3 < r0.length) goto L7;
        return null;
    L7:
        return getChildAt(r0[r3]);
    L8:
        return null;
    }
}
