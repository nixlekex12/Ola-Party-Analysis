package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.component.sdk.annotation.ColorInt;
import com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation;
import com.bytedance.sdk.component.adexpress.dynamic.vG.sUS;
import com.bytedance.sdk.component.adexpress.dynamic.vG.so;
import com.bytedance.sdk.component.adexpress.dynamic.vG.yiw;
import com.bytedance.sdk.component.adexpress.icD.Ju;
import com.bytedance.sdk.component.utils.rCZ;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class DynamicBaseWidget extends FrameLayout implements IAnimation, Jd, NB {
    private static final View.OnTouchListener OT = null;
    private static final View.OnClickListener ny = null;
    protected DynamicRootView IP;
    protected float Jd;
    protected so Ju;
    protected int Mxy;
    protected float NB;
    protected int Wyp;
    protected View bNS;
    com.bytedance.sdk.component.adexpress.dynamic.animation.view.pvs cR;
    private float icD;
    protected yiw kj;
    protected boolean mnm;
    private float pvs;
    protected Context qh;
    private rCZ rCZ;
    protected float sUS;
    protected int so;
    private float uc;
    protected com.bytedance.sdk.component.adexpress.dynamic.animation.pvs.icD vA;
    protected float vG;
    protected int yiw;
    private float zM;

    static {
        OT = new AnonymousClass1();
        ny = new AnonymousClass2();
    }

    public DynamicBaseWidget(Context r3, DynamicRootView r4, so r5) {
        super(r3);
        this.qh = r3;
        this.IP = r4;
        this.Ju = r5;
        this.vG = r5.sUS();
        this.Jd = r5.yiw();
        this.NB = r5.so();
        this.sUS = r5.Mxy();
        this.Mxy = (int) com.bytedance.sdk.component.adexpress.Jd.yiw.pvs(this.qh, this.vG);
        this.Wyp = (int) com.bytedance.sdk.component.adexpress.Jd.yiw.pvs(this.qh, this.Jd);
        this.yiw = (int) com.bytedance.sdk.component.adexpress.Jd.yiw.pvs(this.qh, this.NB);
        this.so = (int) com.bytedance.sdk.component.adexpress.Jd.yiw.pvs(this.qh, this.sUS);
        yiw r6 = new yiw(r5.Wyp());
        this.kj = r6;
        if (r6.cR() <= 0) goto L11;
        this.yiw += this.kj.cR() * 2;
        this.so += this.kj.cR() * 2;
        this.Mxy -= this.kj.cR();
        this.Wyp -= this.kj.cR();
        List<so> r7 = r5.qh();
        if (r7 == null) goto L11;
        Iterator<so> r8 = r7.iterator();
    L8:
        if (r8.hasNext() == false) goto L11;
        so r9 = r8.next();
        r9.vG(r9.sUS() + com.bytedance.sdk.component.adexpress.Jd.yiw.icD(this.qh, this.kj.cR()));
        r9.Jd(r9.yiw() + com.bytedance.sdk.component.adexpress.Jd.yiw.icD(this.qh, this.kj.cR()));
        r9.pvs(com.bytedance.sdk.component.adexpress.Jd.yiw.icD(this.qh, this.kj.cR()));
        r9.icD(com.bytedance.sdk.component.adexpress.Jd.yiw.icD(this.qh, this.kj.cR()));
    L11:
        if (this.kj.IP() <= 0.0d) goto L13;
        boolean r10 = true;
    L14:
        this.mnm = r10;
        this.cR = new com.bytedance.sdk.component.adexpress.dynamic.animation.view.pvs();
        return;
    L13:
        r10 = false;
        goto L14
    }

    private List<String> icD(String r9) {
        ArrayList r0 = new ArrayList();
        int r2 = 0;
        int r3 = 0;
        boolean r4 = false;
        int r5 = 0;
    L4:
        if (r2 >= r9.length()) goto L15;
        if (r9.charAt(r2) != '(') goto L9;
        r3 = r3 + 1;
        r4 = true;
    L14:
        r2 = r2 + 1;
        goto L4
    L9:
        if (r9.charAt(r2) != ')') goto L14;
        r3 = r3 - 1;
        if (r3 != 0) goto L14;
        if (r4 == false) goto L14;
        int r6 = r2 + 1;
        r0.add(r9.substring(r5, r6));
        r5 = r6;
        r4 = false;
        goto L14
    L15:
        return r0;
    }

    private void pvs() {
        if (isShown() == true) goto L5;
        return;
    L5:
        int r0 = com.bytedance.sdk.component.adexpress.dynamic.icD.pvs.pvs(this.kj);
        if (r0 != 2) goto L15;
        if (this.rCZ != null) goto L10;
        this.rCZ = new rCZ(getContext().getApplicationContext(), 1);
    L10:
        new AnonymousClass3(this);
        Ju r1 = this.IP.getRenderRequest();
        if (r1 == null) goto L23;
        r1.bNS();
        r1.rCZ();
        r1.zM();
        return;
    L23:
        return;
    L15:
        if (r0 == 3) goto L17;
        return;
    L17:
        if (this.rCZ != null) goto L19;
        this.rCZ = new rCZ(getContext().getApplicationContext(), 2);
    L19:
        new AnonymousClass4(this);
        Ju r2 = this.IP.getRenderRequest();
        if (r2 == null) goto L25;
        r2.vA();
        r2.OT();
        r2.cR();
        r2.uc();
        return;
    }

    private Drawable[] pvs(List<String> r11) {
        Drawable[] r0 = new Drawable[r11.size()];
        int r2 = 0;
    L4:
        if (r2 >= r11.size()) goto L12;
        String r3 = r11.get(r2);
        if (r3.contains("linear-gradient") == false) goto L11;
        String[] r4 = r3.substring(r3.indexOf("(") + 1, r3.length() - 1).split(", ");
        int r5 = r4.length - 1;
        int[] r6 = new int[r5];
        int r7 = 0;
    L8:
        if (r7 >= r5) goto L10;
        int r8 = r7 + 1;
        r6[r7] = yiw.pvs(r4[r8].substring(0, 7));
        r7 = r8;
        goto L8
    L10:
        GradientDrawable r9 = pvs(pvs(r4[0]), r6);
        r9.setShape(0);
        r9.setCornerRadius(com.bytedance.sdk.component.adexpress.Jd.yiw.pvs(this.qh, this.kj.bNS()));
        r0[(r11.size() - 1) - r2] = r9;
    L11:
        r2 = r2 + 1;
        goto L4
    L12:
        return r0;
    }

    protected boolean Jd() {
        View r0 = this.bNS;
        View r1 = r0;
        if (r0 != null) goto L6;
        r1 = this;
    L6:
        if (NB() == false) goto L8;
        View.OnTouchListener r2 = (View.OnTouchListener) getDynamicClickListener();
        View.OnClickListener r3 = (View.OnClickListener) getDynamicClickListener();
    L9:
        if (r2 == null) goto L18;
        if (r3 == null) goto L18;
        r1.setOnTouchListener(r2);
        r1.setOnClickListener(r3);
        int r4 = com.bytedance.sdk.component.adexpress.dynamic.icD.pvs.pvs(this.kj);
        if (r4 != 2) goto L14;
    L17:
        r1.setOnClickListener(ny);
        goto L18
    L14:
        if (r4 == 3) goto L17;
        r1.setOnClickListener(r3);
    L18:
        pvs(r1);
        icD(r1);
        return true;
    L8:
        r2 = OT;
        r3 = ny;
        goto L9
    }

    public boolean NB() {
        yiw r0 = this.kj;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.CvL() == 0) goto L11;
        return true;
    L11:
        return false;
    }

    protected Drawable getBackgroundDrawable() {
        return pvs(false, "");
    }

    public boolean getBeginInvisibleAndShow() {
        return this.mnm;
    }

    public int getClickArea() {
        return this.kj.CvL();
    }

    protected GradientDrawable getDrawable() {
        return new GradientDrawable();
    }

    public com.bytedance.sdk.component.adexpress.dynamic.NB.pvs getDynamicClickListener() {
        return this.IP.getDynamicClickListener();
    }

    public int getDynamicHeight() {
        return this.so;
    }

    public sUS getDynamicLayoutBrickValue() {
        so r0 = this.Ju;
        if (r0 != null) goto L5;
        return null;
    L5:
        com.bytedance.sdk.component.adexpress.dynamic.vG.NB r1 = r0.Wyp();
        if (r1 != null) goto L9;
        return null;
    L9:
        return r1.NB();
    }

    public int getDynamicWidth() {
        return this.yiw;
    }

    public String getImageObjectFit() {
        return this.kj.OyE();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public float getMarqueeValue() {
        return this.zM;
    }

    protected Drawable getMutilBackgroundDrawable() {
        return new LayerDrawable(pvs(icD(this.kj.sP().replaceAll("/\\*.*\\*/", ""))));
    L4:
        return null;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public float getRippleValue() {
        return this.pvs;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public float getShineValue() {
        return this.icD;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public float getStretchValue() {
        return this.uc;
    }

    public void icD() {
        com.bytedance.sdk.component.adexpress.dynamic.animation.pvs.icD r0 = this.vA;
        if (r0 == null) goto L6;
        r0.icD();
        return;
    }

    protected void icD(View r3) {
        so r0 = this.Ju;
        if (r0 != null) goto L5;
        return;
    L5:
        sUS r1 = r0.Wyp().NB();
        if (r1 == null) goto L9;
        r3.setTag(2097610716, Boolean.valueOf(r1.LEC()));
        return;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        yiw();
        pvs();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        icD();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onDraw(Canvas r2) {
        super.onDraw(r2);
        this.cR.pvs(r2, this, this);
    }

    @Override // android.view.View
    protected void onSizeChanged(int r1, int r2, int r3, int r4) {
        super.onSizeChanged(r1, r2, r3, r4);
        com.bytedance.sdk.component.adexpress.dynamic.animation.view.pvs r5 = this.cR;
        View r6 = this.bNS;
        if (r6 != null) goto L5;
        r6 = this;
    L5:
        r5.pvs(r6, r1, r2);
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean r1) {
    }

    protected Drawable pvs(boolean r16, String r17) {
        if (TextUtils.isEmpty(this.kj.sP()) == false) goto L50;
    L20:
        GradientDrawable r1 = getDrawable();
        r1.setShape(0);
        float r2 = com.bytedance.sdk.component.adexpress.Jd.yiw.pvs(this.qh, this.kj.bNS());
        r1.setCornerRadius(r2);
        if (r2 >= 1.0f) goto L35;
        float r3 = com.bytedance.sdk.component.adexpress.Jd.yiw.pvs(this.qh, this.kj.gA());
        float r10 = com.bytedance.sdk.component.adexpress.Jd.yiw.pvs(this.qh, this.kj.jlb());
        float r11 = com.bytedance.sdk.component.adexpress.Jd.yiw.pvs(this.qh, this.kj.dx());
        float r12 = com.bytedance.sdk.component.adexpress.Jd.yiw.pvs(this.qh, this.kj.Pj());
        float[] r13 = new float[8];
        if (r3 <= 0.0f) goto L26;
        r13[0] = r3;
        r13[1] = r3;
    L26:
        if (r10 <= 0.0f) goto L29;
        r13[2] = r10;
        r13[3] = r10;
    L29:
        if (r11 <= 0.0f) goto L32;
        r13[4] = r11;
        r13[5] = r11;
    L32:
        if (r12 <= 0.0f) goto L34;
        r13[6] = r12;
        r13[7] = r12;
    L34:
        r1.setCornerRadii(r13);
    L35:
        if (r16 == false) goto L37;
        int r4 = Color.parseColor(r17);
    L38:
        r1.setColor(r4);
        if (this.kj.vA() <= 0.0f) goto L42;
        r1.setStroke((int) com.bytedance.sdk.component.adexpress.Jd.yiw.pvs(this.qh, this.kj.vA()), this.kj.mnm());
        return r1;
    L42:
        if (this.kj.cR() <= 0) goto L53;
        r1.setStroke(this.kj.cR(), this.kj.mnm());
        r1.setAlpha(50);
        if (TextUtils.equals(this.Ju.Wyp().icD(), "video-vd") == false) goto L54;
        setLayerType(1, null);
        return new vG((int) r2, this.kj.cR());
    L54:
        return r1;
    L53:
        return r1;
    L37:
        r4 = this.kj.Gp();
        goto L38
    L50:
        String r5 = this.kj.sP();     // Catch: Exception -> L17
        String r6 = r5.substring(r5.indexOf("(") + 1, r5.length() - 1);     // Catch: Exception -> L17
        if (r6.contains("rgba") == true) goto L7;
    L9:
        String[] r9 = r6.split(", ");     // Catch: Exception -> L17
        int[] r7 = {yiw.pvs(r9[1].substring(0, 7)), yiw.pvs(r9[2].substring(0, 7))};     // Catch: Exception -> L17
    L48:
        double r8 = Double.parseDouble(r6.substring(r6.indexOf("linear-gradient(") + 1, r6.indexOf("deg")));     // Catch: Exception -> L47
        if (r8 <= 225.0d) goto L15;
        if (r8 >= 315.0d) goto L15;
        int r14 = r7[1];     // Catch: Exception -> L47
        r7[1] = r7[0];     // Catch: Exception -> L47
        r7[0] = r14;     // Catch: Exception -> L47
    L15:
        GradientDrawable r15 = pvs(pvs(r9[0]), r7);     // Catch: Exception -> L17
        r15.setShape(0);     // Catch: Exception -> L17
        r15.setCornerRadius(com.bytedance.sdk.component.adexpress.Jd.yiw.pvs(this.qh, this.kj.bNS()));     // Catch: Exception -> L17
        return r15;
    L7:
        if (r6.contains("%") == false) goto L9;
        r9 = new String[]{r6.substring(0, r6.indexOf(",")).trim(), r6.substring(r6.indexOf(",") + 1, r6.indexOf("%") + 1).trim(), r6.substring(r6.indexOf("%") + 2).trim()};     // Catch: Exception -> L17
        r7 = new int[]{yiw.pvs(r9[1]), yiw.pvs(r9[2])};     // Catch: Exception -> L17
    L17:
        Drawable r18 = getMutilBackgroundDrawable();
        if (r18 == null) goto L20;
        return r18;
    }

    protected GradientDrawable.Orientation pvs(String r3) {
        int r4 = (int) Float.parseFloat(r3.substring(0, r3.length() - 3));     // Catch: Exception -> L17
        if (r4 > 90) goto L8;
        return GradientDrawable.Orientation.LEFT_RIGHT;
    L8:
        if (r4 > 180) goto L12;
        return GradientDrawable.Orientation.TOP_BOTTOM;
    L12:
        if (r4 > 270) goto L16;
        return GradientDrawable.Orientation.RIGHT_LEFT;
    L16:
        return GradientDrawable.Orientation.BOTTOM_TOP;
    L18:
        return GradientDrawable.Orientation.LEFT_RIGHT;
    }

    protected GradientDrawable pvs(GradientDrawable.Orientation r3, @ColorInt int[] r4) {
        if (r4 == null) goto L13;
        if (r4.length == 0) goto L13;
        if (r4.length != 1) goto L11;
        GradientDrawable r5 = new GradientDrawable();
        r5.setColor(r4[0]);
        return r5;
    L11:
        return new GradientDrawable(r3, r4);
    L13:
        return new GradientDrawable();
    }

    protected icD pvs(Bitmap r3) {
        return new pvs(r3, null);
    }

    public void pvs(int r5) {
        yiw r0 = this.kj;
        if (r0 != null) goto L6;
        return;
    L6:
        if (r0.pvs(r5) == true) goto L8;
        return;
    L8:
        Mxy();
        int r1 = getChildCount();
        int r2 = 0;
    L9:
        if (r2 >= r1) goto L16;
        View r3 = getChildAt(r2);
        if (r3 == null) goto L15;
        if ((getChildAt(r2) instanceof DynamicBaseWidget) == false) goto L15;
        ((DynamicBaseWidget) r3).pvs(r5);
    L15:
        r2 = r2 + 1;
        goto L9
    }

    protected void pvs(View r6) {
        JSONObject r0 = new JSONObject();     // Catch: JSONException -> L10
        r0.put("width", this.Ju.so());     // Catch: JSONException -> L10
        r0.put("height", this.Ju.Mxy());     // Catch: JSONException -> L10
        if (com.bytedance.sdk.component.adexpress.Jd.icD() == false) goto L6;
        r6.setTag(com.bytedance.sdk.component.adexpress.dynamic.pvs.uc, this.kj.gSd());     // Catch: JSONException -> L10
        r6.setTag(com.bytedance.sdk.component.adexpress.dynamic.pvs.rCZ, this.Ju.Wyp().icD());     // Catch: JSONException -> L10
        r6.setTag(com.bytedance.sdk.component.adexpress.dynamic.pvs.OT, this.Ju.vG());     // Catch: JSONException -> L10
        r6.setTag(com.bytedance.sdk.component.adexpress.dynamic.pvs.ny, r0.toString());     // Catch: JSONException -> L10
        return;
    L6:
        r6.setTag(2097610717, this.kj.gSd());     // Catch: JSONException -> L10
        r6.setTag(2097610715, this.Ju.Wyp().icD());     // Catch: JSONException -> L10
        r6.setTag(2097610714, this.Ju.vG());     // Catch: JSONException -> L10
        r6.setTag(2097610713, r0.toString());     // Catch: JSONException -> L10
        int r1 = com.bytedance.sdk.component.adexpress.dynamic.icD.pvs.pvs(this.kj);     // Catch: JSONException -> L10
        if (r1 != 1) goto L12;
        r6.setTag(2097610707, new Pair(this.kj.dyT(), Long.valueOf(this.kj.dX())));     // Catch: JSONException -> L10
        r6.setTag(2097610708, Integer.valueOf(r1));     // Catch: JSONException -> L10
        return;
    L12:
        return;
    }

    public void sUS() {
        FrameLayout.LayoutParams r0 = new FrameLayout.LayoutParams(this.yiw, this.so);
        r0.topMargin = this.Wyp;
        int r1 = this.Mxy;
        r0.leftMargin = r1;
        r0.setMarginStart(r1);
        r0.setMarginEnd(r0.rightMargin);
        setLayoutParams(r0);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public void setMarqueeValue(float r1) {
        this.zM = r1;
        postInvalidate();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public void setRippleValue(float r1) {
        this.pvs = r1;
        postInvalidate();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public void setShineValue(float r1) {
        this.icD = r1;
        postInvalidate();
    }

    public void setShouldInvisible(boolean r1) {
        this.mnm = r1;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public void setStretchValue(float r2) {
        this.uc = r2;
        this.cR.pvs(this, r2);
    }

    protected boolean so() {
        so r0 = this.Ju;
        if (r0 != null) goto L5;
        return true;
    L5:
        if (r0.Wyp() != null) goto L7;
        return true;
    L7:
        if (this.Ju.Wyp().NB() != null) goto L9;
        return true;
    L9:
        if (this.Ju.Wyp().NB().ABo() == null) goto L17;
        return false;
    L17:
        return true;
    }

    public boolean vG() {
        Mxy();
        sUS();
        Jd();
        return true;
    }

    public void yiw() {
        if (so() == false) goto L5;
        return;
    L5:
        View r0 = this.bNS;
        if (r0 != null) goto L8;
        r0 = this;
    L8:
        com.bytedance.sdk.component.adexpress.dynamic.animation.pvs.icD r1 = new com.bytedance.sdk.component.adexpress.dynamic.animation.pvs.icD(r0, this.Ju.Wyp().NB().ABo());
        this.vA = r1;
        r1.pvs();
    }
}
