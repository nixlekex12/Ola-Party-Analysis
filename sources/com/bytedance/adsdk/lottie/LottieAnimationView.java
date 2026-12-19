package com.bytedance.adsdk.lottie;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.bytedance.component.sdk.annotation.FloatRange;
import com.bytedance.component.sdk.annotation.MainThread;
import com.bytedance.component.sdk.annotation.RawRes;
import com.inmobi.commons.core.configs.CrashConfig;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class LottieAnimationView extends ImageView {
    private static final Wyp<Throwable> icD = null;
    private static final String pvs = null;
    private final Set<icD> IP;
    private final Wyp<Throwable> Jd;
    private boolean Ju;

    @RawRes
    private int Mxy;
    private Wyp<Throwable> NB;
    private com.bytedance.adsdk.ugeno.icD Wyp;
    private final Set<Object> bNS;
    private boolean kj;
    private kj<sUS> mnm;
    private boolean qh;
    private int sUS;
    private String so;
    private sUS vA;
    private final Wyp<sUS> vG;
    private final so yiw;

    private static final enum icD extends Enum<icD> {
        public static final icD Jd = null;
        public static final icD NB = null;
        public static final icD icD = null;
        public static final icD pvs = null;
        public static final icD sUS = null;
        public static final icD vG = null;
        private static final /* synthetic */ icD[] yiw = null;

        static {
            icD r0 = new icD("SET_ANIMATION", 0);
            pvs = r0;
            icD r1 = new icD("SET_PROGRESS", 1);
            icD = r1;
            icD r3 = new icD("SET_REPEAT_MODE", 2);
            vG = r3;
            icD r5 = new icD("SET_REPEAT_COUNT", 3);
            Jd = r5;
            icD r7 = new icD("SET_IMAGE_ASSETS", 4);
            NB = r7;
            icD r9 = new icD("PLAY_OPTION", 5);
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

    private static class pvs extends View.BaseSavedState {
        public static final Parcelable.Creator<pvs> CREATOR = null;
        boolean Jd;
        String NB;
        int icD;
        String pvs;
        int sUS;
        float vG;
        int yiw;

        static {
            CREATOR = new AnonymousClass1();
        }

        private pvs(Parcel r3) {
            super(r3);
            this.pvs = r3.readString();
            this.vG = r3.readFloat();
            boolean r1 = true;
            if (r3.readInt() == 1) goto L6;
            r1 = false;
        L6:
            this.Jd = r1;
            this.NB = r3.readString();
            this.sUS = r3.readInt();
            this.yiw = r3.readInt();
        }

        /* synthetic */ pvs(Parcel r1, AnonymousClass1 r2) {
            this(r1);
        }

        pvs(Parcelable r1) {
            super(r1);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel r1, int r2) {
            super.writeToParcel(r1, r2);
            r1.writeString(this.pvs);
            r1.writeFloat(this.vG);
            r1.writeInt(this.Jd ? 1 : 0);
            r1.writeString(this.NB);
            r1.writeInt(this.sUS);
            r1.writeInt(this.yiw);
        }
    }

    static {
        pvs = LottieAnimationView.class.getSimpleName();
        icD = new AnonymousClass1();
    }

    public LottieAnimationView(Context r2) {
        super(r2);
        this.vG = new AnonymousClass2(this);
        this.Jd = new AnonymousClass3(this);
        this.sUS = 0;
        this.yiw = new so();
        this.qh = false;
        this.kj = false;
        this.Ju = true;
        this.IP = new HashSet();
        this.bNS = new HashSet();
        sUS();
    }

    private void Mxy() {
        boolean r0 = icD();
        setImageDrawable(null);
        setImageDrawable(this.yiw);
        if (r0 == false) goto L6;
        this.yiw.qh();
        return;
    }

    static /* synthetic */ Wyp NB() {
        return icD;
    }

    static /* synthetic */ Wyp icD(LottieAnimationView r0) {
        return r0.NB;
    }

    static /* synthetic */ int pvs(LottieAnimationView r0) {
        return r0.sUS;
    }

    private kj<sUS> pvs(@RawRes final int r3) {
        if (isInEditMode() == false) goto L7;
        return new kj(new AnonymousClass4(this, r3), true);
    L7:
        if (this.Ju == false) goto L11;
        return yiw.pvs(getContext(), r3);
    L11:
        return yiw.pvs(getContext(), r3, null);
    }

    private kj<sUS> pvs(final String r3) {
        if (isInEditMode() == false) goto L7;
        return new kj(new AnonymousClass5(this, r3), true);
    L7:
        if (this.Ju == false) goto L11;
        return yiw.icD(getContext(), r3);
    L11:
        return yiw.icD(getContext(), r3, null);
    }

    private void pvs(@FloatRange(from = 0.0d, to = CrashConfig.DEFAULT_CRASH_SAMPLING_PERCENT) float r2, boolean r3) {
        if (r3 == false) goto L4;
        this.IP.add(icD.icD);
    L4:
        this.yiw.Jd(r2);
    }

    private void sUS() {
        boolean r0 = false;
        setSaveEnabled(false);
        this.Ju = true;
        setFallbackResource(0);
        setImageAssetsFolder("");
        pvs(0.0f, false);
        pvs(false);
        setIgnoreDisabledSystemAnimations(false);
        so r3 = this.yiw;
        if (com.bytedance.adsdk.lottie.sUS.sUS.pvs(getContext()) == 0.0f) goto L5;
        r0 = true;
    L5:
        r3.pvs(Boolean.valueOf(r0));
    }

    private void setCompositionTask(kj<sUS> r3) {
        this.IP.add(icD.pvs);
        so();
        yiw();
        this.mnm = r3.pvs(this.vG).vG(this.Jd);
    }

    private void so() {
        this.vA = null;
        this.yiw.so();
    }

    static /* synthetic */ boolean vG(LottieAnimationView r0) {
        return r0.Ju;
    }

    private void yiw() {
        kj<sUS> r0 = this.mnm;
        if (r0 == null) goto L6;
        r0.icD(this.vG);
        this.mnm.Jd(this.Jd);
        return;
    }

    @MainThread
    public void Jd() {
        this.kj = false;
        this.yiw.ZhG();
    }

    public boolean getClipToCompositionBounds() {
        return this.yiw.icD();
    }

    public sUS getComposition() {
        return this.vA;
    }

    public long getDuration() {
        sUS r0 = this.vA;
        if (r0 != null) goto L5;
        return 0;
    L5:
        return (long) r0.NB();
    }

    public int getFrame() {
        return this.yiw.bNS();
    }

    public String getImageAssetsFolder() {
        return this.yiw.vG();
    }

    public boolean getMaintainOriginalImageBounds() {
        return this.yiw.Jd();
    }

    public float getMaxFrame() {
        return this.yiw.Ju();
    }

    public float getMinFrame() {
        return this.yiw.kj();
    }

    public vA getPerformanceTracker() {
        return this.yiw.sUS();
    }

    @FloatRange(from = 0.0d, to = CrashConfig.DEFAULT_CRASH_SAMPLING_PERCENT)
    public float getProgress() {
        return this.yiw.dyT();
    }

    public cR getRenderMode() {
        return this.yiw.NB();
    }

    public int getRepeatCount() {
        return this.yiw.vA();
    }

    public int getRepeatMode() {
        return this.yiw.mnm();
    }

    public float getSpeed() {
        return this.yiw.IP();
    }

    @Deprecated
    public void icD(boolean r2) {
        so r0 = this.yiw;
        if (r2 == false) goto L5;
        int r3 = -1;
    L6:
        r0.NB(r3);
        return;
    L5:
        r3 = 0;
        goto L6
    }

    public boolean icD() {
        return this.yiw.cR();
    }

    @Override // android.view.View
    public void invalidate() {
        super.invalidate();
        Drawable r0 = getDrawable();
        if ((r0 instanceof so) == true) goto L5;
        return;
    L5:
        if (((so) r0).NB() != cR.vG) goto L9;
        this.yiw.invalidateSelf();
        return;
    }

    @Override // android.widget.ImageView, android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable r3) {
        Drawable r0 = getDrawable();
        so r1 = this.yiw;
        if (r0 != r1) goto L6;
        super.invalidateDrawable(r1);
        return;
    L6:
        super.invalidateDrawable(r3);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isInEditMode() == false) goto L5;
    L7:
        com.bytedance.adsdk.ugeno.icD r0 = this.Wyp;
        if (r0 == null) goto L11;
        r0.sUS();
        return;
    L11:
        return;
    L5:
        if (this.kj == false) goto L7;
        this.yiw.Mxy();
        goto L7
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.bytedance.adsdk.ugeno.icD r0 = this.Wyp;
        if (r0 == null) goto L6;
        r0.sUS();
        return;
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable r3) {
        if ((r3 instanceof pvs) == true) goto L6;
        super.onRestoreInstanceState(r3);
        return;
    L6:
        pvs r4 = (pvs) r3;
        super.onRestoreInstanceState(r4.getSuperState());
        this.so = r4.pvs;
        Set<icD> r0 = this.IP;
        icD r1 = icD.pvs;
        if (r0.contains(r1) == false) goto L9;
    L11:
        this.Mxy = r4.icD;
        if (this.IP.contains(r1) == true) goto L17;
        int r2 = this.Mxy;
        if (r2 == 0) goto L17;
        setAnimation(r2);
    L17:
        if (this.IP.contains(icD.icD) == true) goto L20;
        pvs(r4.vG, false);
    L20:
        if (this.IP.contains(icD.sUS) == true) goto L25;
        if (r4.Jd == false) goto L25;
        pvs();
    L25:
        if (this.IP.contains(icD.NB) == true) goto L28;
        setImageAssetsFolder(r4.NB);
    L28:
        if (this.IP.contains(icD.vG) == true) goto L31;
        setRepeatMode(r4.sUS);
    L31:
        if (this.IP.contains(icD.Jd) == true) goto L34;
        setRepeatCount(r4.yiw);
        return;
    L34:
        return;
    L9:
        if (TextUtils.isEmpty(this.so) == true) goto L11;
        setAnimation(this.so);
        goto L11
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        pvs r1 = new pvs(super.onSaveInstanceState());
        r1.pvs = this.so;
        r1.icD = this.Mxy;
        r1.vG = this.yiw.dyT();
        r1.Jd = this.yiw.zM();
        r1.NB = this.yiw.vG();
        r1.sUS = this.yiw.mnm();
        r1.yiw = this.yiw.vA();
        return r1;
    }

    public Bitmap pvs(String r2, Bitmap r3) {
        return this.yiw.pvs(r2, r3);
    }

    @MainThread
    public void pvs() {
        this.IP.add(icD.sUS);
        this.yiw.Mxy();
    }

    public void pvs(com.bytedance.adsdk.ugeno.icD r1) {
        this.Wyp = r1;
    }

    public void pvs(InputStream r1, String r2) {
        setCompositionTask(yiw.pvs(r1, r2));
    }

    public void pvs(String r2, String r3) {
        pvs(new ByteArrayInputStream(r2.getBytes()), r3);
    }

    public void pvs(boolean r2) {
        this.yiw.pvs(r2);
    }

    public void setAnimation(@RawRes int r2) {
        this.Mxy = r2;
        this.so = null;
        setCompositionTask(pvs(r2));
    }

    public void setAnimation(String r2) {
        this.so = r2;
        this.Mxy = 0;
        setCompositionTask(pvs(r2));
    }

    @Deprecated
    public void setAnimationFromJson(String r2) {
        pvs(r2, null);
    }

    public void setAnimationFromUrl(String r3) {
        if (this.Ju == false) goto L5;
        kj<sUS> r4 = yiw.pvs(getContext(), r3);
    L6:
        setCompositionTask(r4);
        return;
    L5:
        r4 = yiw.pvs(getContext(), r3, null);
        goto L6
    }

    public void setApplyingOpacityToLayersEnabled(boolean r2) {
        this.yiw.sUS(r2);
    }

    public void setCacheComposition(boolean r1) {
        this.Ju = r1;
    }

    public void setClipToCompositionBounds(boolean r2) {
        this.yiw.icD(r2);
    }

    public void setComposition(sUS r3) {
        boolean r0 = NB.pvs;
        this.yiw.setCallback(this);
        this.vA = r3;
        this.qh = true;
        boolean r4 = this.yiw.pvs(r3);
        this.qh = false;
        if (getDrawable() != this.yiw) goto L6;
        if (r4 == true) goto L6;
        return;
    L6:
        if (r4 == true) goto L8;
        Mxy();
    L8:
        onVisibilityChanged(this, getVisibility());
        requestLayout();
        Iterator<Object> r5 = this.bNS.iterator();
    L10:
        if (r5.hasNext() == false) goto L12;
        r5.next();
        goto L10
    }

    public void setDefaultFontFileExtension(String r2) {
        this.yiw.yiw(r2);
    }

    public void setFailureListener(Wyp<Throwable> r1) {
        this.NB = r1;
    }

    public void setFallbackResource(int r1) {
        this.sUS = r1;
    }

    public void setFontAssetDelegate(vG r2) {
        this.yiw.pvs(r2);
    }

    public void setFontMap(Map<String, Typeface> r2) {
        this.yiw.pvs(r2);
    }

    public void setFrame(int r2) {
        this.yiw.vG(r2);
    }

    public void setIgnoreDisabledSystemAnimations(boolean r2) {
        this.yiw.so(r2);
    }

    public void setImageAssetDelegate(Jd r2) {
        this.yiw.pvs(r2);
    }

    public void setImageAssetsFolder(String r2) {
        this.yiw.pvs(r2);
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap r1) {
        yiw();
        super.setImageBitmap(r1);
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable r1) {
        yiw();
        super.setImageDrawable(r1);
    }

    @Override // android.widget.ImageView
    public void setImageResource(int r1) {
        yiw();
        super.setImageResource(r1);
    }

    public void setMaintainOriginalImageBounds(boolean r2) {
        this.yiw.vG(r2);
    }

    public void setMaxFrame(int r2) {
        this.yiw.icD(r2);
    }

    public void setMaxFrame(String r2) {
        this.yiw.vG(r2);
    }

    public void setMaxProgress(@FloatRange(from = 0.0d, to = CrashConfig.DEFAULT_CRASH_SAMPLING_PERCENT) float r2) {
        this.yiw.icD(r2);
    }

    public void setMinAndMaxFrame(String r2) {
        this.yiw.Jd(r2);
    }

    public void setMinFrame(int r2) {
        this.yiw.pvs(r2);
    }

    public void setMinFrame(String r2) {
        this.yiw.icD(r2);
    }

    public void setMinProgress(float r2) {
        this.yiw.pvs(r2);
    }

    public void setOutlineMasksAndMattes(boolean r2) {
        this.yiw.NB(r2);
    }

    public void setPerformanceTrackingEnabled(boolean r2) {
        this.yiw.Jd(r2);
    }

    public void setProgress(@FloatRange(from = 0.0d, to = CrashConfig.DEFAULT_CRASH_SAMPLING_PERCENT) float r2) {
        pvs(r2, true);
    }

    public void setRenderMode(cR r2) {
        this.yiw.pvs(r2);
    }

    public void setRepeatCount(int r3) {
        this.IP.add(icD.Jd);
        this.yiw.NB(r3);
    }

    public void setRepeatMode(int r3) {
        this.IP.add(icD.vG);
        this.yiw.Jd(r3);
    }

    public void setSafeMode(boolean r2) {
        this.yiw.yiw(r2);
    }

    public void setSpeed(float r2) {
        this.yiw.vG(r2);
    }

    public void setTextDelegate(zM r2) {
        this.yiw.pvs(r2);
    }

    public void setUseCompositionFrameRate(boolean r2) {
        this.yiw.Mxy(r2);
    }

    @Override // android.view.View
    public void unscheduleDrawable(Drawable r3) {
        if (this.qh == true) goto L10;
        so r0 = this.yiw;
        if (r3 != r0) goto L10;
        if (r0.cR() == false) goto L10;
        Jd();
    L16:
        super.unscheduleDrawable(r3);
        return;
    L10:
        if (this.qh == true) goto L16;
        if ((r3 instanceof so) == false) goto L16;
        so r1 = (so) r3;
        if (r1.cR() == false) goto L16;
        r1.ZhG();
        goto L16
    }

    @MainThread
    public void vG() {
        this.IP.add(icD.sUS);
        this.yiw.ny();
    }
}
