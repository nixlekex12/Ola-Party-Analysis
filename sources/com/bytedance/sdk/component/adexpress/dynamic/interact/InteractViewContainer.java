package com.bytedance.sdk.component.adexpress.dynamic.interact;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget;
import com.bytedance.sdk.component.adexpress.widget.CircleLongPressView;
import com.bytedance.sdk.component.adexpress.widget.ClickSlideUpShakeView;
import com.bytedance.sdk.component.adexpress.widget.DynamicBrushMaskView;
import com.bytedance.sdk.component.adexpress.widget.RippleView;
import com.bytedance.sdk.component.adexpress.widget.ShakeAnimationView;
import com.bytedance.sdk.component.adexpress.widget.WriggleGuideAnimationView;

/* JADX INFO: loaded from: classes.dex */
public class InteractViewContainer extends FrameLayout implements Mxy {
    private View Jd;
    private DynamicBrushMaskView Ju;
    private int Mxy;
    private so NB;
    private boolean Wyp;
    private DynamicBaseWidget icD;
    private com.bytedance.sdk.component.adexpress.icD.Ju kj;
    private Context pvs;
    private com.bytedance.sdk.component.adexpress.dynamic.vG.Wyp qh;
    private String sUS;
    private View.OnTouchListener so;
    private com.bytedance.sdk.component.adexpress.dynamic.vG.yiw vG;
    private RippleView yiw;

    public InteractViewContainer(Context r1, DynamicBaseWidget r2, com.bytedance.sdk.component.adexpress.dynamic.vG.yiw r3) {
        super(r1);
        this.pvs = r1;
        this.icD = r2;
        this.vG = r3;
        yiw();
    }

    public InteractViewContainer(Context r1, DynamicBaseWidget r2, com.bytedance.sdk.component.adexpress.dynamic.vG.yiw r3, com.bytedance.sdk.component.adexpress.dynamic.vG.Wyp r4, com.bytedance.sdk.component.adexpress.icD.Ju r5) {
        super(r1);
        this.pvs = r1;
        this.icD = r2;
        this.vG = r3;
        this.qh = r4;
        this.kj = r5;
        yiw();
    }

    private void Mxy() {
        if (this.so == null) goto L8;
        setOnClickListener((View.OnClickListener) this.icD.getDynamicClickListener());
        performClick();
        if (this.vG.Wby() == true) goto L9;
        setVisibility(8);
        return;
    L9:
        return;
    }

    static /* synthetic */ void icD(InteractViewContainer r0) {
        r0.Mxy();
    }

    static /* synthetic */ RippleView pvs(InteractViewContainer r0) {
        return r0.yiw;
    }

    private void pvs(ViewGroup r7) {
        if (this.Jd != null) goto L5;
        return;
    L5:
        String r0 = this.sUS;
        r0.hashCode();
        byte r1 = -1;
        switch(r0.hashCode()) {
            case 48: goto L93;
            case 49: goto L89;
            case 50: goto L85;
            case 53: goto L81;
            case 54: goto L77;
            case 55: goto L73;
            case 56: goto L69;
            case 57: goto L65;
            case 1567: goto L61;
            case 1568: goto L57;
            case 1569: goto L53;
            case 1570: goto L49;
            case 1571: goto L45;
            case 1573: goto L41;
            case 1574: goto L37;
            case 1575: goto L33;
            case 1598: goto L29;
            case 1600: goto L25;
            case 1601: goto L21;
            case 1602: goto L17;
            case 1603: goto L13;
            case 1607: goto L9;
            default: goto L97;
        };
    L9:
        if (r0.equals("29") == false) goto L97;
        r1 = 21;
        goto L97
    L13:
        if (r0.equals("25") == false) goto L97;
        r1 = 20;
        goto L97
    L17:
        if (r0.equals("24") == false) goto L97;
        r1 = 19;
        goto L97
    L21:
        if (r0.equals("23") == false) goto L97;
        r1 = 18;
        goto L97
    L25:
        if (r0.equals("22") == false) goto L97;
        r1 = 17;
        goto L97
    L29:
        if (r0.equals("20") == false) goto L97;
        r1 = 16;
        goto L97
    L33:
        if (r0.equals("18") == false) goto L97;
        r1 = 15;
        goto L97
    L37:
        if (r0.equals("17") == false) goto L97;
        r1 = 14;
        goto L97
    L41:
        if (r0.equals("16") == false) goto L97;
        r1 = 13;
        goto L97
    L45:
        if (r0.equals("14") == false) goto L97;
        r1 = 12;
        goto L97
    L49:
        if (r0.equals("13") == false) goto L97;
        r1 = 11;
        goto L97
    L53:
        if (r0.equals("12") == false) goto L97;
        r1 = 10;
        goto L97
    L57:
        if (r0.equals("11") == false) goto L97;
        r1 = 9;
        goto L97
    L61:
        if (r0.equals("10") == false) goto L97;
        r1 = 8;
        goto L97
    L65:
        if (r0.equals("9") == false) goto L97;
        r1 = 7;
        goto L97
    L69:
        if (r0.equals("8") == false) goto L97;
        r1 = 6;
        goto L97
    L73:
        if (r0.equals("7") == false) goto L97;
        r1 = 5;
        goto L97
    L77:
        if (r0.equals("6") == false) goto L97;
        r1 = 4;
        goto L97
    L81:
        if (r0.equals("5") == false) goto L97;
        r1 = 3;
        goto L97
    L85:
        if (r0.equals("2") == false) goto L97;
        r1 = 2;
        goto L97
    L89:
        if (r0.equals("1") == false) goto L97;
        r1 = 1;
        goto L97
    L93:
        if (r0.equals("0") == false) goto L97;
        r1 = 0;
    L97:
        switch(r1) {
            case 0: goto L164;
            case 1: goto L159;
            case 2: goto L157;
            case 3: goto L151;
            case 4: goto L159;
            case 5: goto L157;
            case 6: goto L146;
            case 7: goto L145;
            case 8: goto L143;
            case 9: goto L146;
            case 10: goto L141;
            case 11: goto L136;
            case 12: goto L134;
            case 13: goto L127;
            case 14: goto L145;
            case 15: goto L119;
            case 16: goto L117;
            case 17: goto L114;
            case 18: goto L111;
            case 19: goto L136;
            case 20: goto L108;
            case 21: goto L99;
            default: goto L165;
        };
    L99:
        View r8 = this.Jd;
        if (r8 != null) goto L102;
    L106:
        View.OnTouchListener r9 = new com.bytedance.sdk.component.adexpress.dynamic.interact.pvs.NB(this, this.Mxy);
    L144:
        this.so = r9;
        goto L165
    L102:
        if ((r8 instanceof ClickSlideUpShakeView) == false) goto L106;
        if (((ClickSlideUpShakeView) r8).getShakeView() == null) goto L106;
        ((ClickSlideUpShakeView) this.Jd).getShakeView().setTag(2);
        goto L106
    L117:
        View.OnTouchListener r2 = new com.bytedance.sdk.component.adexpress.dynamic.interact.pvs.pvs(this, this.Mxy, r7);
    L118:
        this.so = r2;
        goto L165
    L119:
        View r10 = this.Jd;
        if (r10 == null) goto L145;
        if ((r10 instanceof WriggleGuideAnimationView) == false) goto L145;
        if (((WriggleGuideAnimationView) r10).getWriggleLayout() == null) goto L145;
        LinearLayout r11 = ((WriggleGuideAnimationView) this.Jd).getWriggleLayout();
    L126:
        r11.setTag(2);
        goto L145
    L127:
        View r12 = this.Jd;
        if (r12 == null) goto L145;
        if ((r12 instanceof ShakeAnimationView) == false) goto L145;
        if (((ShakeAnimationView) r12).getShakeLayout() == null) goto L145;
        r11 = ((ShakeAnimationView) this.Jd).getShakeLayout();
        goto L126
    L134:
        r9 = new com.bytedance.sdk.component.adexpress.dynamic.interact.pvs.icD(this, this);
        goto L144
    L141:
        com.bytedance.sdk.component.adexpress.dynamic.interact.pvs.vG r13 = new com.bytedance.sdk.component.adexpress.dynamic.interact.pvs.vG(this);
    L142:
        this.so = r13;
        goto L145
    L143:
        r9 = new com.bytedance.sdk.component.adexpress.dynamic.interact.pvs.Jd(this, this.Mxy, this.Wyp);
    L145:
        this.Jd.setTag(2);
        goto L165
    L146:
        this.icD.setClipChildren(false);
        this.icD.setClipChildren(false);
        ViewGroup r14 = (ViewGroup) this.icD.getParent();
        if (r14 == null) goto L149;
        r14.setClipChildren(false);
        r14.setClipToPadding(false);
    L149:
        r9 = new com.bytedance.sdk.component.adexpress.dynamic.interact.pvs.sUS(this);
        goto L144
    L157:
        setBackgroundColor(Color.parseColor("#80000000"));
        r9 = new com.bytedance.sdk.component.adexpress.dynamic.interact.pvs.icD(this, this);
        goto L144
    L164:
        this.so = new com.bytedance.sdk.component.adexpress.dynamic.interact.pvs.NB(this, this.Mxy);
        setBackgroundColor(Color.parseColor("#80000000"));
    L165:
        View.OnTouchListener r15 = this.so;
        if (r15 == null) goto L169;
        setOnTouchListener(r15);
    L169:
        if (so() == false) goto L172;
        this.Jd.setTag(2);
        setOnClickListener((View.OnClickListener) this.icD.getDynamicClickListener());
        return;
    L172:
        return;
    L108:
        if (com.bytedance.sdk.component.adexpress.Jd.icD() == false) goto L165;
        r9 = new com.bytedance.sdk.component.adexpress.dynamic.interact.pvs.so(this, this.Wyp);
        goto L144
    L111:
        if (com.bytedance.sdk.component.adexpress.Jd.icD() == false) goto L165;
        r9 = new com.bytedance.sdk.component.adexpress.dynamic.interact.pvs.sUS(this);
        goto L144
    L114:
        if (com.bytedance.sdk.component.adexpress.Jd.icD() == false) goto L116;
        r9 = new com.bytedance.sdk.component.adexpress.dynamic.interact.pvs.so(this, this.Wyp);
        goto L144
    L116:
        r2 = new com.bytedance.sdk.component.adexpress.dynamic.interact.pvs.yiw(this, this.Mxy, r7);
        goto L118
    L136:
        if (this.sUS.equals("24") == true) goto L138;
    L140:
        r9 = new com.bytedance.sdk.component.adexpress.dynamic.interact.pvs.NB(this, this.Mxy);
        goto L144
    L138:
        if (com.bytedance.sdk.component.adexpress.Jd.icD() == false) goto L140;
        this.icD.setClipChildren(false);
        r9 = new com.bytedance.sdk.component.adexpress.dynamic.interact.pvs.sUS(this);
        goto L144
    L151:
        if (this.vG.qd() == true) goto L153;
    L155:
        int r16 = Color.parseColor("#80000000");
    L156:
        setBackgroundColor(r16);
        r13 = new com.bytedance.sdk.component.adexpress.dynamic.interact.pvs.vG(this);
        goto L142
    L153:
        if (TextUtils.isEmpty(this.vG.rW()) == true) goto L155;
        r16 = com.bytedance.sdk.component.adexpress.dynamic.vG.yiw.pvs(this.vG.rW());
        goto L156
    L159:
        if (this.vG.qd() == true) goto L161;
    L162:
        setBackgroundColor(Color.parseColor("#80000000"));
    L163:
        r9 = new com.bytedance.sdk.component.adexpress.dynamic.interact.pvs.sUS(this);
        goto L144
    L161:
        if (TextUtils.isEmpty(this.vG.rW()) == false) goto L163;
        goto L162
    }

    private boolean pvs(String r2) {
        if (TextUtils.equals(r2, "24") == false) goto L5;
        return true;
    L5:
        if (TextUtils.equals(r2, "23") == false) goto L7;
        return true;
    L7:
        if (TextUtils.equals(r2, "25") == false) goto L9;
        return true;
    L9:
        if (TextUtils.equals(r2, "22") == false) goto L11;
        return true;
    L11:
        if (TextUtils.equals(r2, "1") == true) goto L20;
        return false;
    L20:
        return true;
    }

    private boolean so() {
        if (this.vG.thO() == false) goto L6;
        return false;
    L6:
        if (TextUtils.equals("9", this.sUS) == false) goto L9;
        return false;
    L9:
        if (TextUtils.equals("16", this.sUS) == false) goto L12;
        return false;
    L12:
        if (TextUtils.equals("17", this.sUS) == false) goto L15;
        return false;
    L15:
        if (TextUtils.equals("18", this.sUS) == false) goto L18;
        return false;
    L18:
        if (TextUtils.equals("20", this.sUS) == false) goto L21;
        return false;
    L21:
        if (TextUtils.equals("29", this.sUS) == false) goto L24;
        return false;
    L24:
        if (TextUtils.equals("10", this.sUS) == false) goto L26;
        return false;
    L26:
        return true;
    }

    private void yiw() {
        setBackgroundColor(0);
        setClipChildren(false);
        setClipToPadding(false);
        this.sUS = this.vG.jhZ();
        this.Mxy = this.vG.sq();
        this.Wyp = this.vG.thO();
        so r1 = Wyp.pvs(this.pvs, this.icD, this.vG, this.qh, this.kj);
        this.NB = r1;
        if (r1 == null) goto L34;
        this.Jd = r1.vG();
        if (this.vG.SE() == false) goto L8;
        setBackgroundColor(Color.parseColor("#50000000"));
    L8:
        if (TextUtils.equals(this.sUS, "6") == false) goto L17;
        if (this.vG.qd() == true) goto L12;
    L14:
        RippleView r2 = new RippleView(this.pvs, Color.parseColor("#99000000"));
    L15:
        this.yiw = r2;
        FrameLayout r3 = new FrameLayout(this.pvs);
        r3.addView(this.yiw, new FrameLayout.LayoutParams(-1, -1));
        r3.setClipChildren(true);
        addView(r3, new FrameLayout.LayoutParams(-1, -1));
        post(new AnonymousClass1(this));
        goto L17
    L12:
        if (TextUtils.isEmpty(this.vG.rW()) == true) goto L14;
        r2 = new RippleView(this.pvs, com.bytedance.sdk.component.adexpress.dynamic.vG.yiw.pvs(this.vG.rW()));
    L17:
        if (TextUtils.equals(this.sUS, "20") == false) goto L20;
        this.Ju = (DynamicBrushMaskView) this.NB.vG();
    L20:
        if (pvs(this.sUS) == true) goto L22;
    L29:
        addView(this.NB.vG());
        pvs(this.NB.vG());
        setVisibility(0);
        return;
    L22:
        if (com.bytedance.sdk.component.adexpress.Jd.icD() == false) goto L29;
        int r4 = Color.parseColor("#99000000");
        if (this.vG.qd() == true) goto L26;
    L28:
        View r5 = new View(this.pvs);
        r5.setBackgroundColor(r4);
        addView(r5, new FrameLayout.LayoutParams(-1, -1));
        goto L29
    L26:
        if (TextUtils.isEmpty(this.vG.rW()) == true) goto L28;
        r4 = com.bytedance.sdk.component.adexpress.dynamic.vG.yiw.pvs(this.vG.rW());     // Catch: Exception -> L31
        goto L28
    }

    public void Jd() {
        so r0 = this.NB;
        if (r0 == null) goto L6;
        r0.icD();
        return;
    }

    public void NB() {
        if (this.Jd != null) goto L6;
        return;
    L6:
        if (TextUtils.equals(this.sUS, "2") == false) goto L11;
        View r0 = this.Jd;
        if ((r0 instanceof CircleLongPressView) == false) goto L12;
        ((CircleLongPressView) r0).vG();
        return;
    L12:
        return;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.Mxy
    public void icD() {
        if (so() == false) goto L8;
        setOnClickListener((View.OnClickListener) this.icD.getDynamicClickListener());
        performClick();
        if (this.vG.Wby() == true) goto L9;
        setVisibility(8);
        return;
    L9:
        return;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        so r0 = this.NB;     // Catch: Exception -> L7
        if (r0 == null) goto L12;
        r0.icD();     // Catch: Exception -> L7
        return;
    L12:
        return;
    L7:
        e = move-exception;
        com.bytedance.sdk.component.utils.Ju.icD(e.getMessage());
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent r2) {
        if ((this.so instanceof com.bytedance.sdk.component.adexpress.dynamic.interact.pvs.vG) == false) goto L7;
        return true;
    L7:
        return super.onInterceptTouchEvent(r2);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.Mxy
    public void pvs() {
        if (TextUtils.equals(this.sUS, "6") == false) goto L10;
        RippleView r0 = this.yiw;
        if (r0 == null) goto L16;
        r0.vG();
        Runnable r1 = new AnonymousClass2(this);
        long r2 = 300;
    L7:
        postDelayed(r1, r2);
        return;
    L16:
        return;
    L10:
        if (TextUtils.equals(this.sUS, "20") == false) goto L14;
        DynamicBrushMaskView r3 = this.Ju;
        if (r3 == null) goto L17;
        r3.pvs();
        r1 = new AnonymousClass3(this);
        r2 = 400;
        goto L7
    L17:
        return;
    L14:
        Mxy();
    }

    public void sUS() {
        if (this.Jd != null) goto L6;
        return;
    L6:
        if (TextUtils.equals(this.sUS, "2") == false) goto L11;
        View r0 = this.Jd;
        if ((r0 instanceof CircleLongPressView) == false) goto L12;
        ((CircleLongPressView) r0).Jd();
        return;
    L12:
        return;
    }

    public void vG() {
        so r0 = this.NB;
        if (r0 == null) goto L6;
        r0.pvs();
        return;
    }
}
