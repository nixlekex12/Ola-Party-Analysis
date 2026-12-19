package com.bytedance.adsdk.lottie;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import com.bytedance.adsdk.lottie.NB.OT;
import com.bytedance.component.sdk.annotation.FloatRange;
import com.bytedance.component.sdk.annotation.IntRange;
import com.bytedance.component.sdk.annotation.MainThread;
import com.bytedance.component.sdk.annotation.RestrictTo;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.commons.core.configs.CrashConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class so extends Drawable implements Animatable, Drawable.Callback {
    private final Matrix CvL;
    private Bitmap Gp;
    private Jd IP;
    private sUS Jd;
    private String Ju;
    private icD Mxy;
    private final com.bytedance.adsdk.lottie.sUS.vG NB;
    private boolean OT;
    private boolean OhP;
    private Rect Pj;
    private final ArrayList<pvs> Wyp;
    private boolean ZhG;
    private Canvas ae;
    private com.bytedance.adsdk.lottie.icD.pvs bNS;
    private boolean cR;
    private Rect cRf;
    private boolean dX;
    private Paint dx;
    private cR dyT;
    private Rect gA;
    private RectF gSd;
    vG icD;
    private RectF jlb;
    private com.bytedance.adsdk.lottie.icD.icD kj;
    private Map<String, Typeface> mnm;
    private boolean ny;
    private Matrix od;
    String pvs;
    private Matrix qD;
    private final ValueAnimator.AnimatorUpdateListener qh;
    private int rCZ;
    private RectF sP;
    private boolean sUS;
    private boolean so;
    private com.bytedance.adsdk.lottie.vG.vG.icD uc;
    private boolean vA;
    zM vG;
    private boolean yiw;
    private boolean zM;

    private static final enum icD extends Enum<icD> {
        private static final /* synthetic */ icD[] Jd = null;
        public static final icD icD = null;
        public static final icD pvs = null;
        public static final icD vG = null;

        static {
            icD r0 = new icD("NONE", 0);
            pvs = r0;
            icD r1 = new icD("PLAY", 1);
            icD = r1;
            icD r3 = new icD("RESUME", 2);
            vG = r3;
            Jd = new icD[]{r0, r1, r3};
        }

        private icD(String r1, int r2) {
            super(r1, r2);
        }

        public static icD valueOf(String r1) {
            return (icD) Enum.valueOf(icD.class, r1);
        }

        public static icD[] values() {
            return (icD[]) Jd.clone();
        }
    }

    private interface pvs {
        void pvs(sUS r1);
    }

    public so() {
        com.bytedance.adsdk.lottie.sUS.vG r0 = new com.bytedance.adsdk.lottie.sUS.vG();
        this.NB = r0;
        this.sUS = true;
        this.yiw = false;
        this.so = false;
        this.Mxy = icD.pvs;
        this.Wyp = new ArrayList();
        ValueAnimator.AnimatorUpdateListener r3 = new AnonymousClass1(this);
        this.qh = r3;
        this.cR = false;
        this.zM = true;
        this.rCZ = 255;
        this.dyT = cR.pvs;
        this.dX = false;
        this.CvL = new Matrix();
        this.OhP = false;
        r0.addUpdateListener(r3);
    }

    private void CvL() {
        sUS r0 = this.Jd;
        if (r0 != null) goto L5;
        return;
    L5:
        com.bytedance.adsdk.lottie.vG.vG.icD r1 = new com.bytedance.adsdk.lottie.vG.vG.icD(this, OT.pvs(r0), r0.Mxy(), r0);
        this.uc = r1;
        if (this.ny == false) goto L8;
        r1.pvs(true);
    L8:
        this.uc.icD(this.zM);
    }

    private boolean Gp() {
        if (this.sUS == false) goto L5;
        return true;
    L5:
        if (this.yiw == true) goto L11;
        return false;
    L11:
        return true;
    }

    private boolean Pj() {
        Drawable.Callback r0 = getCallback();
        if ((r0 instanceof View) == true) goto L5;
        return false;
    L5:
        ViewParent r1 = ((View) r0).getParent();
        if ((r1 instanceof ViewGroup) == true) goto L8;
    L11:
        return false;
    L8:
        if (((ViewGroup) r1).getClipChildren() == true) goto L11;
        return true;
    }

    private com.bytedance.adsdk.lottie.icD.icD ae() {
        com.bytedance.adsdk.lottie.icD.icD r0 = this.kj;
        if (r0 == null) goto L8;
        if (r0.pvs(jlb()) == true) goto L8;
        this.kj = null;
    L8:
        if (this.kj != null) goto L11;
        this.kj = new com.bytedance.adsdk.lottie.icD.icD(getCallback(), this.Ju, this.IP, this.Jd.kj());
    L11:
        return this.kj;
    }

    private void dX() {
        sUS r0 = this.Jd;
        if (r0 != null) goto L5;
        return;
    L5:
        this.dX = this.dyT.pvs(Build.VERSION.SDK_INT, r0.pvs(), r0.icD());
    }

    private void dx() {
        if (this.ae == null) goto L5;
        return;
    L5:
        this.ae = new Canvas();
        this.gSd = new RectF();
        this.qD = new Matrix();
        this.od = new Matrix();
        this.gA = new Rect();
        this.jlb = new RectF();
        this.dx = new com.bytedance.adsdk.lottie.pvs.pvs();
        this.Pj = new Rect();
        this.cRf = new Rect();
        this.sP = new RectF();
    }

    private com.bytedance.adsdk.lottie.icD.pvs gA() {
        if (getCallback() != null) goto L7;
        return null;
    L7:
        if (this.bNS != null) goto L12;
        com.bytedance.adsdk.lottie.icD.pvs r0 = new com.bytedance.adsdk.lottie.icD.pvs(getCallback(), this.icD);
        this.bNS = r0;
        String r1 = this.pvs;
        if (r1 == null) goto L12;
        r0.pvs(r1);
    L12:
        return this.bNS;
    }

    static /* synthetic */ com.bytedance.adsdk.lottie.sUS.vG icD(so r0) {
        return r0.NB;
    }

    private void icD(int r4, int r5) {
        Bitmap r0 = this.Gp;
        if (r0 != null) goto L5;
    L15:
        Bitmap r6 = Bitmap.createBitmap(r4, r5, Bitmap.Config.ARGB_8888);
        this.Gp = r6;
        this.ae.setBitmap(r6);
        this.OhP = true;
        return;
    L5:
        if (r0.getWidth() < r4) goto L15;
        if (this.Gp.getHeight() < r5) goto L15;
        if (this.Gp.getWidth() <= r4) goto L12;
    L13:
        Bitmap r7 = Bitmap.createBitmap(this.Gp, 0, 0, r4, r5);
        this.Gp = r7;
        this.ae.setBitmap(r7);
        this.OhP = true;
        return;
    L12:
        if (this.Gp.getHeight() > r5) goto L13;
    }

    private Context jlb() {
        Drawable.Callback r0 = getCallback();
        if (r0 != null) goto L6;
        return null;
    L6:
        if ((r0 instanceof View) == true) goto L8;
        return null;
    L8:
        return ((View) r0).getContext();
    }

    static /* synthetic */ com.bytedance.adsdk.lottie.vG.vG.icD pvs(so r0) {
        return r0.uc;
    }

    private void pvs(Canvas r6) {
        com.bytedance.adsdk.lottie.vG.vG.icD r0 = this.uc;
        sUS r1 = this.Jd;
        if (r0 == null) goto L11;
        if (r1 == null) goto L12;
        this.CvL.reset();
        Rect r2 = getBounds();
        if (r2.isEmpty() == true) goto L9;
        this.CvL.preScale(r2.width() / r1.Jd().width(), r2.height() / r1.Jd().height());
        this.CvL.preTranslate(r2.left, r2.top);
    L9:
        r0.pvs(r6, this.CvL, this.rCZ);
        return;
    L12:
        return;
    }

    private void pvs(Canvas r9, com.bytedance.adsdk.lottie.vG.vG.icD r10) {
        if (this.Jd == null) goto L22;
        if (r10 == null) goto L24;
        dx();
        r9.getMatrix(this.qD);
        r9.getClipBounds(this.gA);
        pvs(this.gA, this.jlb);
        this.qD.mapRect(this.jlb);
        pvs(this.jlb, this.gA);
        if (this.zM == false) goto L9;
        this.gSd.set(0.0f, 0.0f, getIntrinsicWidth(), getIntrinsicHeight());
    L10:
        this.qD.mapRect(this.gSd);
        Rect r0 = getBounds();
        float r2 = r0.width() / getIntrinsicWidth();
        float r1 = r0.height() / getIntrinsicHeight();
        pvs(this.gSd, r2, r1);
        if (Pj() == true) goto L13;
        RectF r3 = this.gSd;
        Rect r4 = this.gA;
        r3.intersect(r4.left, r4.top, r4.right, r4.bottom);
    L13:
        int r5 = (int) Math.ceil(this.gSd.width());
        int r6 = (int) Math.ceil(this.gSd.height());
        if (r5 == 0) goto L23;
        if (r6 == 0) goto L25;
        icD(r5, r6);
        if (this.OhP == false) goto L20;
        this.CvL.set(this.qD);
        this.CvL.preScale(r2, r1);
        Matrix r7 = this.CvL;
        RectF r8 = this.gSd;
        r7.postTranslate(-r8.left, -r8.top);
        this.Gp.eraseColor(0);
        r10.pvs(this.ae, this.CvL, this.rCZ);
        this.qD.invert(this.od);
        this.od.mapRect(this.sP, this.gSd);
        pvs(this.sP, this.cRf);
    L20:
        this.Pj.set(0, 0, r5, r6);
        r9.drawBitmap(this.Gp, this.Pj, this.cRf, this.dx);
        return;
    L25:
        return;
    L23:
        return;
    L9:
        r10.pvs(this.gSd, null, false);
        goto L10
    L24:
        return;
    }

    private void pvs(Rect r4, RectF r5) {
        r5.set(r4.left, r4.top, r4.right, r4.bottom);
    }

    private void pvs(RectF r4, float r5, float r6) {
        r4.set(r4.left * r5, r4.top * r6, r4.right * r5, r4.bottom * r6);
    }

    private void pvs(RectF r6, Rect r7) {
        r7.set((int) Math.floor(r6.left), (int) Math.floor(r6.top), (int) Math.ceil(r6.right), (int) Math.ceil(r6.bottom));
    }

    public float IP() {
        return this.NB.Wyp();
    }

    public void Jd(@FloatRange(from = 0.0d, to = CrashConfig.DEFAULT_CRASH_SAMPLING_PERCENT) final float r4) {
        if (this.Jd != null) goto L6;
        this.Wyp.add(new AnonymousClass5(this, r4));
        return;
    L6:
        NB.pvs("Drawable#setProgress");
        this.NB.pvs(this.Jd.pvs(r4));
        NB.icD("Drawable#setProgress");
    }

    public void Jd(int r2) {
        this.NB.setRepeatMode(r2);
    }

    public void Jd(final String r4) {
        sUS r0 = this.Jd;
        if (r0 != null) goto L6;
        this.Wyp.add(new AnonymousClass2(this, r4));
        return;
    L6:
        com.bytedance.adsdk.lottie.vG.sUS r1 = r0.vG(r4);
        if (r1 == null) goto L11;
        int r5 = (int) r1.pvs;
        pvs(r5, ((int) r1.icD) + r5);
        return;
    L11:
        throw new IllegalArgumentException("Cannot find marker with name " + r4 + ".");
    }

    public void Jd(boolean r2) {
        this.OT = r2;
        sUS r0 = this.Jd;
        if (r0 == null) goto L6;
        r0.icD(r2);
        return;
    }

    public boolean Jd() {
        return this.cR;
    }

    public float Ju() {
        return this.NB.mnm();
    }

    @MainThread
    public void Mxy() {
        if (this.uc != null) goto L6;
        this.Wyp.add(new AnonymousClass6(this));
        return;
    L6:
        dX();
        if (Gp() == true) goto L11;
        if (vA() == 0) goto L11;
    L16:
        if (Gp() == false) goto L18;
        return;
    L18:
        if (IP() >= 0.0f) goto L20;
        float r0 = kj();
    L21:
        vG((int) r0);
        this.NB.kj();
        if (isVisible() == true) goto L26;
        this.Mxy = icD.pvs;
        return;
    L26:
        return;
    L20:
        r0 = Ju();
    L11:
        if (isVisible() == false) goto L13;
        this.NB.qh();
        icD r1 = icD.pvs;
    L14:
        this.Mxy = r1;
        goto L16
    L13:
        r1 = icD.icD;
        goto L14
    }

    public void Mxy(boolean r2) {
        this.NB.vG(r2);
    }

    public Bitmap NB(String r2) {
        com.bytedance.adsdk.lottie.icD.icD r0 = ae();
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.pvs(r2);
    }

    public cR NB() {
        if (this.dX == false) goto L7;
        return cR.vG;
    L7:
        return cR.icD;
    }

    public void NB(int r2) {
        this.NB.setRepeatCount(r2);
    }

    public void NB(boolean r2) {
        if (this.ny != r2) goto L5;
        return;
    L5:
        this.ny = r2;
        com.bytedance.adsdk.lottie.vG.vG.icD r0 = this.uc;
        if (r0 == null) goto L9;
        r0.pvs(r2);
        return;
    }

    public sUS OT() {
        return this.Jd;
    }

    @MainThread
    public void Wyp() {
        this.Wyp.clear();
        this.NB.kj();
        if (isVisible() == true) goto L6;
        this.Mxy = icD.pvs;
        return;
    }

    public void ZhG() {
        this.Wyp.clear();
        this.NB.Ju();
        if (isVisible() == true) goto L6;
        this.Mxy = icD.pvs;
        return;
    }

    public int bNS() {
        return (int) this.NB.yiw();
    }

    public boolean cR() {
        com.bytedance.adsdk.lottie.sUS.vG r0 = this.NB;
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas r3) {
        NB.pvs("Drawable#draw");
        if (this.so == false) goto L10;
        if (this.dX == false) goto L7;
        pvs(r3, this.uc);     // Catch: Throwable -> L15
    L16:
        goto L13
    L7:
        pvs(r3);     // Catch: Throwable -> L15
    L13:
        this.OhP = false;
        NB.icD("Drawable#draw");
        return;
    L10:
        if (this.dX == false) goto L12;
        pvs(r3, this.uc);
        goto L13
    L12:
        pvs(r3);
        goto L13
    }

    @FloatRange(from = 0.0d, to = CrashConfig.DEFAULT_CRASH_SAMPLING_PERCENT)
    public float dyT() {
        return this.NB.sUS();
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.rCZ;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        sUS r0 = this.Jd;
        if (r0 != null) goto L7;
        return -1;
    L7:
        return r0.Jd().height();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        sUS r0 = this.Jd;
        if (r0 != null) goto L7;
        return -1;
    L7:
        return r0.Jd().width();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public void icD(@FloatRange(from = 0.0d, to = CrashConfig.DEFAULT_CRASH_SAMPLING_PERCENT) final float r4) {
        sUS r0 = this.Jd;
        if (r0 != null) goto L6;
        this.Wyp.add(new AnonymousClass11(this, r4));
        return;
    L6:
        this.NB.icD(com.bytedance.adsdk.lottie.sUS.NB.pvs(r0.sUS(), this.Jd.yiw(), r4));
    }

    public void icD(final int r3) {
        if (this.Jd != null) goto L6;
        this.Wyp.add(new AnonymousClass10(this, r3));
        return;
    L6:
        this.NB.icD(r3 + 0.99f);
    }

    public void icD(final String r4) {
        sUS r0 = this.Jd;
        if (r0 != null) goto L6;
        this.Wyp.add(new AnonymousClass12(this, r4));
        return;
    L6:
        com.bytedance.adsdk.lottie.vG.sUS r1 = r0.vG(r4);
        if (r1 == null) goto L11;
        pvs((int) r1.pvs);
        return;
    L11:
        throw new IllegalArgumentException("Cannot find marker with name " + r4 + ".");
    }

    public void icD(boolean r2) {
        if (r2 == this.zM) goto L9;
        this.zM = r2;
        com.bytedance.adsdk.lottie.vG.vG.icD r0 = this.uc;
        if (r0 == null) goto L7;
        r0.icD(r2);
    L7:
        invalidateSelf();
        return;
    }

    public boolean icD() {
        return this.zM;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable r1) {
        Drawable.Callback r2 = getCallback();
        if (r2 != null) goto L5;
        return;
    L5:
        r2.invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        if (this.OhP == false) goto L5;
        return;
    L5:
        this.OhP = true;
        Drawable.Callback r0 = getCallback();
        if (r0 == null) goto L9;
        r0.invalidateDrawable(this);
        return;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return cR();
    }

    public float kj() {
        return this.NB.bNS();
    }

    @SuppressLint({"WrongConstant"})
    public int mnm() {
        return this.NB.getRepeatMode();
    }

    public void ny() {
        this.Wyp.clear();
        this.NB.cancel();
        if (isVisible() == true) goto L6;
        this.Mxy = icD.pvs;
        return;
    }

    public Bitmap pvs(String r2, Bitmap r3) {
        com.bytedance.adsdk.lottie.icD.icD r0 = ae();
        if (r0 != null) goto L6;
        return null;
    L6:
        Bitmap r4 = r0.pvs(r2, r3);
        invalidateSelf();
        return r4;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public Typeface pvs(com.bytedance.adsdk.lottie.vG.vG r4) {
        Map<String, Typeface> r0 = this.mnm;
        if (r0 == null) goto L14;
        String r1 = r4.pvs();
        if (r0.containsKey(r1) == true) goto L7;
        r1 = r4.icD();
        if (r0.containsKey(r1) == true) goto L7;
        r1 = r4.pvs() + "-" + r4.vG();
        if (r0.containsKey(r1) == false) goto L14;
    L7:
        return r0.get(r1);
    L14:
        com.bytedance.adsdk.lottie.icD.pvs r2 = gA();
        if (r2 != null) goto L17;
        return null;
    L17:
        return r2.pvs(r4);
    }

    public void pvs(final float r3) {
        sUS r0 = this.Jd;
        if (r0 != null) goto L6;
        this.Wyp.add(new AnonymousClass9(this, r3));
        return;
    L6:
        pvs((int) com.bytedance.adsdk.lottie.sUS.NB.pvs(r0.sUS(), this.Jd.yiw(), r3));
    }

    public void pvs(final int r3) {
        if (this.Jd != null) goto L6;
        this.Wyp.add(new AnonymousClass8(this, r3));
        return;
    L6:
        this.NB.pvs(r3);
    }

    public void pvs(final int r3, final int r4) {
        if (this.Jd != null) goto L6;
        this.Wyp.add(new AnonymousClass3(this, r3, r4));
        return;
    L6:
        this.NB.pvs(r3, r4 + 0.99f);
    }

    public void pvs(Jd r2) {
        this.IP = r2;
        com.bytedance.adsdk.lottie.icD.icD r0 = this.kj;
        if (r0 == null) goto L6;
        r0.pvs(r2);
        return;
    }

    public void pvs(cR r1) {
        this.dyT = r1;
        dX();
    }

    public void pvs(vG r2) {
        this.icD = r2;
        com.bytedance.adsdk.lottie.icD.pvs r0 = this.bNS;
        if (r0 == null) goto L6;
        r0.pvs(r2);
        return;
    }

    public void pvs(zM r1) {
        this.vG = r1;
    }

    public void pvs(Boolean r1) {
        this.sUS = r1.booleanValue();
    }

    public void pvs(String r1) {
        this.Ju = r1;
    }

    public void pvs(Map<String, Typeface> r2) {
        if (r2 != this.mnm) goto L5;
        return;
    L5:
        this.mnm = r2;
        invalidateSelf();
    }

    public void pvs(boolean r2) {
        if (this.vA != r2) goto L5;
        return;
    L5:
        this.vA = r2;
        if (this.Jd == null) goto L9;
        CvL();
        return;
    }

    public boolean pvs() {
        return this.vA;
    }

    public boolean pvs(sUS r4) {
        if (this.Jd != r4) goto L6;
        return false;
    L6:
        this.OhP = true;
        so();
        this.Jd = r4;
        CvL();
        this.NB.pvs(r4);
        Jd(this.NB.getAnimatedFraction());
        Iterator r1 = new ArrayList(this.Wyp).iterator();
    L8:
        if (r1.hasNext() == false) goto L13;
        pvs r2 = (pvs) r1.next();
        if (r2 == null) goto L12;
        r2.pvs(r4);
    L12:
        r1.remove();
        goto L8
    L13:
        this.Wyp.clear();
        r4.icD(this.OT);
        dX();
        Drawable.Callback r5 = getCallback();
        if ((r5 instanceof ImageView) == false) goto L16;
        ImageView r6 = (ImageView) r5;
        r6.setImageDrawable(null);
        r6.setImageDrawable(this);
    L16:
        return true;
    }

    @MainThread
    public void qh() {
        if (this.uc != null) goto L6;
        this.Wyp.add(new AnonymousClass7(this));
        return;
    L6:
        dX();
        if (Gp() == true) goto L11;
        if (vA() == 0) goto L11;
    L16:
        if (Gp() == false) goto L18;
        return;
    L18:
        if (IP() >= 0.0f) goto L20;
        float r0 = kj();
    L21:
        vG((int) r0);
        this.NB.kj();
        if (isVisible() == true) goto L26;
        this.Mxy = icD.pvs;
        return;
    L26:
        return;
    L20:
        r0 = Ju();
    L11:
        if (isVisible() == false) goto L13;
        this.NB.IP();
        icD r1 = icD.pvs;
    L14:
        this.Mxy = r1;
        goto L16
    L13:
        r1 = icD.vG;
        goto L14
    }

    public boolean rCZ() {
        if (this.mnm == null) goto L5;
        return false;
    L5:
        if (this.vG == null) goto L7;
        return false;
    L7:
        if (this.Jd.Wyp().size() <= 0) goto L13;
        return true;
    L13:
        return false;
    }

    public Mxy sUS(String r2) {
        sUS r0 = this.Jd;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.kj().get(r2);
    }

    public vA sUS() {
        sUS r0 = this.Jd;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.vG();
    }

    public void sUS(boolean r1) {
        this.ZhG = r1;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable r1, Runnable r2, long r3) {
        Drawable.Callback r4 = getCallback();
        if (r4 != null) goto L5;
        return;
    L5:
        r4.scheduleDrawable(this, r2, r3);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(@IntRange(from = RemoteMessageConst.DEFAULT_SEND_TIME, to = 255) int r1) {
        this.rCZ = r1;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter r1) {
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean r2, boolean r3) {
        boolean r0 = !isVisible();
        boolean r4 = super.setVisible(r2, r3);
        if (r2 == false) goto L11;
        icD r5 = this.Mxy;
        if (r5 != icD.icD) goto L8;
        Mxy();
    L16:
        return r4;
    L8:
        if (r5 != icD.vG) goto L16;
        qh();
        goto L16
    L11:
        if (this.NB.isRunning() == false) goto L14;
        ZhG();
        icD r6 = icD.vG;
    L13:
        this.Mxy = r6;
        goto L16
    L14:
        if (r0 == true) goto L16;
        r6 = icD.pvs;
        goto L13
    }

    public void so() {
        if (this.NB.isRunning() == false) goto L7;
        this.NB.cancel();
        if (isVisible() == true) goto L7;
        this.Mxy = icD.pvs;
    L7:
        this.Jd = null;
        this.uc = null;
        this.kj = null;
        this.NB.so();
        invalidateSelf();
    }

    public void so(boolean r1) {
        this.yiw = r1;
    }

    @Override // android.graphics.drawable.Animatable
    @MainThread
    public void start() {
        Drawable.Callback r0 = getCallback();
        if ((r0 instanceof View) == true) goto L5;
    L7:
        Mxy();
        return;
    L5:
        if (((View) r0).isInEditMode() == false) goto L7;
    }

    @Override // android.graphics.drawable.Animatable
    @MainThread
    public void stop() {
        Wyp();
    }

    public zM uc() {
        return this.vG;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable r1, Runnable r2) {
        Drawable.Callback r3 = getCallback();
        if (r3 != null) goto L5;
        return;
    L5:
        r3.unscheduleDrawable(this, r2);
    }

    public int vA() {
        return this.NB.getRepeatCount();
    }

    public String vG() {
        return this.Ju;
    }

    public void vG(float r2) {
        this.NB.vG(r2);
    }

    public void vG(final int r3) {
        if (this.Jd != null) goto L6;
        this.Wyp.add(new AnonymousClass4(this, r3));
        return;
    L6:
        this.NB.pvs(r3);
    }

    public void vG(final String r4) {
        sUS r0 = this.Jd;
        if (r0 != null) goto L6;
        this.Wyp.add(new AnonymousClass13(this, r4));
        return;
    L6:
        com.bytedance.adsdk.lottie.vG.sUS r1 = r0.vG(r4);
        if (r1 == null) goto L11;
        icD((int) (r1.pvs + r1.icD));
        return;
    L11:
        throw new IllegalArgumentException("Cannot find marker with name " + r4 + ".");
    }

    public void vG(boolean r1) {
        this.cR = r1;
    }

    public void yiw(String r2) {
        this.pvs = r2;
        com.bytedance.adsdk.lottie.icD.pvs r0 = gA();
        if (r0 == null) goto L6;
        r0.pvs(r2);
        return;
    }

    public void yiw(boolean r1) {
        this.so = r1;
    }

    public boolean yiw() {
        return this.ZhG;
    }

    boolean zM() {
        if (isVisible() == true) goto L5;
        icD r0 = this.Mxy;
        if (r0 != icD.icD) goto L9;
        return true;
    L9:
        if (r0 == icD.vG) goto L15;
        return false;
    L15:
        return true;
    L5:
        return this.NB.isRunning();
    }
}
