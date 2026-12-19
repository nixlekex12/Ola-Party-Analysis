package com.bytedance.adsdk.ugeno.component.image;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.net.Uri;
import android.util.Log;
import android.widget.ImageView;
import com.bytedance.adsdk.ugeno.core.IAnimation;

/* JADX INFO: loaded from: classes.dex */
public class RoundImageView extends ImageView implements IAnimation {
    private static final ImageView.ScaleType[] Jd = null;
    static final /* synthetic */ boolean icD = false;
    public static final Shader.TileMode pvs = null;
    private boolean IP;
    private boolean Ju;
    private ColorFilter Mxy;
    private final float[] NB;
    private boolean Wyp;
    private int bNS;
    private Shader.TileMode cR;
    private boolean kj;
    private int mnm;
    private Drawable qh;
    private Drawable sUS;
    private float so;
    private com.bytedance.adsdk.ugeno.icD uc;
    private ImageView.ScaleType vA;
    private float vG;
    private ColorStateList yiw;
    private Shader.TileMode zM;

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.component.image.RoundImageView$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] pvs = null;

        static {
            int[] r0 = new int[ImageView.ScaleType.values().length];
            pvs = r0;
            r0[ImageView.ScaleType.CENTER.ordinal()] = 1;     // Catch: NoSuchFieldError -> L11
        L18:
            pvs[ImageView.ScaleType.CENTER_CROP.ordinal()] = 2;     // Catch: NoSuchFieldError -> L12
        L22:
            pvs[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 3;     // Catch: NoSuchFieldError -> L13
        L30:
            pvs[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;     // Catch: NoSuchFieldError -> L14
        L20:
            pvs[ImageView.ScaleType.FIT_START.ordinal()] = 5;     // Catch: NoSuchFieldError -> L15
        L24:
            pvs[ImageView.ScaleType.FIT_END.ordinal()] = 6;     // Catch: NoSuchFieldError -> L16
        L26:
            pvs[ImageView.ScaleType.FIT_XY.ordinal()] = 7;     // Catch: NoSuchFieldError -> L17
            return;
        }
    }

    static {
        icD = true;
        pvs = Shader.TileMode.CLAMP;
        Jd = new ImageView.ScaleType[]{ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};
    }

    public RoundImageView(Context r1) {
        super(r1);
        this.NB = new float[]{0.0f, 0.0f, 0.0f, 0.0f};
        this.yiw = ColorStateList.valueOf(-16777216);
        this.so = 0.0f;
        this.Mxy = null;
        this.Wyp = false;
        this.kj = false;
        this.Ju = false;
        this.IP = false;
        Shader.TileMode r2 = pvs;
        this.cR = r2;
        this.zM = r2;
    }

    private void Jd() {
        Drawable r0 = this.qh;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.Wyp == false) goto L11;
        Drawable r1 = r0.mutate();
        this.qh = r1;
        if (this.kj == false) goto L12;
        r1.setColorFilter(this.Mxy);
        return;
    L12:
        return;
    }

    private Drawable icD() {
        Resources r0 = getResources();
        Drawable r1 = null;
        if (r0 != null) goto L5;
        return null;
    L5:
        int r2 = this.mnm;
        if (r2 == 0) goto L12;
        r1 = r0.getDrawable(r2);     // Catch: Exception -> L9
    L9:
        e = move-exception;
        Log.w("RoundedImageView", "Unable to find resource: " + this.mnm, e);
        this.mnm = 0;
    L12:
        return pvs.pvs(r1);
    }

    private Drawable pvs() {
        Resources r0 = getResources();
        Drawable r1 = null;
        if (r0 != null) goto L5;
        return null;
    L5:
        int r2 = this.bNS;
        if (r2 == 0) goto L12;
        r1 = r0.getDrawable(r2);     // Catch: Exception -> L9
    L9:
        e = move-exception;
        Log.w("RoundedImageView", "Unable to find resource: " + this.bNS, e);
        this.bNS = 0;
    L12:
        return pvs.pvs(r1);
    }

    private void pvs(Drawable r5, ImageView.ScaleType r6) {
        if (r5 != null) goto L4;
        return;
    L4:
        int r1 = 0;
        if ((r5 instanceof pvs) == false) goto L12;
        pvs r7 = (pvs) r5;
        r7.pvs(r6).pvs(this.so).pvs(this.yiw).pvs(this.Ju).pvs(this.cR).icD(this.zM);
        float[] r8 = this.NB;
        if (r8 == null) goto L9;
        r7.pvs(r8[0], r8[1], r8[2], r8[3]);
    L9:
        Jd();
        return;
    L12:
        if ((r5 instanceof LayerDrawable) == false) goto L16;
        LayerDrawable r9 = (LayerDrawable) r5;
        int r0 = r9.getNumberOfLayers();
    L14:
        if (r1 >= r0) goto L18;
        pvs(r9.getDrawable(r1), r6);
        r1 = r1 + 1;
        goto L14
    L18:
        return;
    }

    private void pvs(boolean r2) {
        if (this.IP == false) goto L8;
        if (r2 == false) goto L6;
        this.sUS = pvs.pvs(this.sUS);
    L6:
        pvs(this.sUS, ImageView.ScaleType.FIT_XY);
        return;
    }

    private void vG() {
        pvs(this.qh, this.vA);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        invalidate();
    }

    public int getBorderColor() {
        return this.yiw.getDefaultColor();
    }

    public ColorStateList getBorderColors() {
        return this.yiw;
    }

    public float getBorderWidth() {
        return this.so;
    }

    public float getCornerRadius() {
        return getMaxCornerRadius();
    }

    public float getMaxCornerRadius() {
        float[] r0 = this.NB;
        int r1 = r0.length;
        float r2 = 0.0f;
        int r3 = 0;
    L3:
        if (r3 >= r1) goto L5;
        r2 = Math.max(r0[r3], r2);
        r3 = r3 + 1;
        goto L3
    L5:
        return r2;
    }

    @Override // com.bytedance.adsdk.ugeno.core.IAnimation
    public float getRipple() {
        return this.vG;
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return this.vA;
    }

    public Shader.TileMode getTileModeX() {
        return this.cR;
    }

    public Shader.TileMode getTileModeY() {
        return this.zM;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.bytedance.adsdk.ugeno.icD r0 = this.uc;
        if (r0 == null) goto L6;
        r0.sUS();
        return;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.bytedance.adsdk.ugeno.icD r0 = this.uc;
        if (r0 == null) goto L6;
        r0.yiw();
        return;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas r2) {
        super.onDraw(r2);
        com.bytedance.adsdk.ugeno.icD r0 = this.uc;
        if (r0 == null) goto L6;
        r0.pvs(r2, this);
        return;
    }

    @Override // android.view.View
    protected void onLayout(boolean r2, int r3, int r4, int r5, int r6) {
        com.bytedance.adsdk.ugeno.icD r0 = this.uc;
        if (r0 == null) goto L5;
        r0.pvs(r3, r4, r5, r6);
    L5:
        super.onLayout(r2, r3, r4, r5, r6);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int r2, int r3) {
        com.bytedance.adsdk.ugeno.icD r0 = this.uc;
        if (r0 == null) goto L6;
        int[] r4 = r0.pvs(r2, r3);
        super.onMeasure(r4[0], r4[1]);
        return;
    L6:
        super.onMeasure(r2, r3);
    }

    @Override // android.view.View
    protected void onSizeChanged(int r1, int r2, int r3, int r4) {
        super.onSizeChanged(r1, r2, r3, r4);
        com.bytedance.adsdk.ugeno.icD r5 = this.uc;
        if (r5 == null) goto L6;
        r5.icD(r1, r2, r3, r3);
        return;
    }

    public void pvs(float r7, float r8, float r9, float r10) {
        float[] r0 = this.NB;
        if (r0[0] == r7) goto L5;
    L11:
        r0[0] = r7;
        r0[1] = r8;
        r0[3] = r9;
        r0[2] = r10;
        vG();
        pvs(false);
        invalidate();
        return;
    L5:
        if (r0[1] != r8) goto L11;
        if (r0[2] != r10) goto L11;
        if (r0[3] != r9) goto L11;
    }

    public void pvs(com.bytedance.adsdk.ugeno.icD r1) {
        this.uc = r1;
    }

    @Override // android.view.View
    public void setBackground(Drawable r1) {
        setBackgroundDrawable(r1);
    }

    @Override // android.view.View
    public void setBackgroundColor(int r2) {
        ColorDrawable r0 = new ColorDrawable(r2);
        this.sUS = r0;
        setBackgroundDrawable(r0);
    }

    @Override // android.view.View
    @Deprecated
    public void setBackgroundDrawable(Drawable r1) {
        this.sUS = r1;
        pvs(true);
        super.setBackgroundDrawable(this.sUS);
    }

    @Override // android.view.View
    public void setBackgroundResource(int r2) {
        if (this.mnm == r2) goto L6;
        this.mnm = r2;
        Drawable r3 = icD();
        this.sUS = r3;
        setBackgroundDrawable(r3);
        return;
    }

    public void setBorderColor(int r1) {
        setBorderColor(ColorStateList.valueOf(r1));
    }

    public void setBorderColor(ColorStateList r2) {
        if (this.yiw.equals(r2) == false) goto L5;
        return;
    L5:
        if (r2 != null) goto L8;
        r2 = ColorStateList.valueOf(-16777216);
    L8:
        this.yiw = r2;
        vG();
        pvs(false);
        if (this.so <= 0.0f) goto L12;
        invalidate();
        return;
    }

    public void setBorderWidth(float r2) {
        if (this.so != r2) goto L5;
        return;
    L5:
        this.so = r2;
        vG();
        pvs(false);
        invalidate();
    }

    public void setBorderWidth(int r2) {
        setBorderWidth(getResources().getDimension(r2));
    }

    @Override // android.widget.ImageView
    public void setColorFilter(ColorFilter r2) {
        if (this.Mxy == r2) goto L6;
        this.Mxy = r2;
        this.kj = true;
        this.Wyp = true;
        Jd();
        invalidate();
        return;
    }

    public void setCornerRadius(float r1) {
        pvs(r1, r1, r1, r1);
    }

    public void setCornerRadiusDimen(int r2) {
        float r3 = getResources().getDimension(r2);
        pvs(r3, r3, r3, r3);
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap r2) {
        this.bNS = 0;
        this.qh = pvs.pvs(r2);
        vG();
        super.setImageDrawable(this.qh);
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable r2) {
        this.bNS = 0;
        this.qh = pvs.pvs(r2);
        vG();
        super.setImageDrawable(this.qh);
    }

    @Override // android.widget.ImageView
    public void setImageResource(int r2) {
        if (this.bNS == r2) goto L6;
        this.bNS = r2;
        this.qh = pvs();
        vG();
        super.setImageDrawable(this.qh);
        return;
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri r1) {
        super.setImageURI(r1);
        setImageDrawable(getDrawable());
    }

    public void setOval(boolean r1) {
        this.Ju = r1;
        vG();
        pvs(false);
        invalidate();
    }

    @Override // com.bytedance.adsdk.ugeno.core.IAnimation
    public void setRipple(float r1) {
        this.vG = r1;
        postInvalidate();
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType r3) {
        if (icD == true) goto L9;
        if (r3 != null) goto L9;
        throw new AssertionError();
    L9:
        if (this.vA == r3) goto L16;
        this.vA = r3;
        switch(AnonymousClass1.pvs[r3.ordinal()]) {
            case 1: goto L13;
            case 2: goto L13;
            case 3: goto L13;
            case 4: goto L13;
            case 5: goto L13;
            case 6: goto L13;
            case 7: goto L13;
            default: goto L14;
        };
    L13:
        r3 = ImageView.ScaleType.FIT_XY;
    L14:
        super.setScaleType(r3);
        vG();
        pvs(false);
        invalidate();
        return;
    }

    public void setTileModeX(Shader.TileMode r2) {
        if (this.cR != r2) goto L5;
        return;
    L5:
        this.cR = r2;
        vG();
        pvs(false);
        invalidate();
    }

    public void setTileModeY(Shader.TileMode r2) {
        if (this.zM != r2) goto L5;
        return;
    L5:
        this.zM = r2;
        vG();
        pvs(false);
        invalidate();
    }
}
