package com.bytedance.adsdk.ugeno.component.image;

import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.Log;
import android.widget.ImageView;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public class pvs extends Drawable {
    private boolean IP;
    private final Bitmap Jd;
    private Shader.TileMode Ju;
    private final Paint Mxy;
    private final Paint NB;
    private final Matrix Wyp;
    private float bNS;
    private float cR;
    private final RectF icD;
    private Shader.TileMode kj;
    private final boolean[] mnm;
    private final RectF pvs;
    private final RectF qh;
    private final int sUS;
    private final RectF so;
    private ImageView.ScaleType uc;
    private boolean vA;
    private final RectF vG;
    private final int yiw;
    private ColorStateList zM;

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.component.image.pvs$1, reason: invalid class name */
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
            pvs[ImageView.ScaleType.FIT_END.ordinal()] = 5;     // Catch: NoSuchFieldError -> L15
        L24:
            pvs[ImageView.ScaleType.FIT_START.ordinal()] = 6;     // Catch: NoSuchFieldError -> L16
        L26:
            pvs[ImageView.ScaleType.FIT_XY.ordinal()] = 7;     // Catch: NoSuchFieldError -> L17
            return;
        }
    }

    public pvs(Bitmap r6) {
        this.pvs = new RectF();
        this.icD = new RectF();
        RectF r0 = new RectF();
        this.vG = r0;
        this.so = new RectF();
        this.Wyp = new Matrix();
        this.qh = new RectF();
        Shader.TileMode r1 = Shader.TileMode.CLAMP;
        this.kj = r1;
        this.Ju = r1;
        this.IP = true;
        this.bNS = 0.0f;
        this.mnm = new boolean[]{true, true, true, true};
        this.vA = false;
        this.cR = 0.0f;
        this.zM = ColorStateList.valueOf(-16777216);
        this.uc = ImageView.ScaleType.FIT_CENTER;
        this.Jd = r6;
        int r4 = r6.getWidth();
        this.sUS = r4;
        int r7 = r6.getHeight();
        this.yiw = r7;
        r0.set(0.0f, 0.0f, r4, r7);
        Paint r8 = new Paint();
        this.NB = r8;
        r8.setStyle(Paint.Style.FILL);
        r8.setAntiAlias(true);
        Paint r9 = new Paint();
        this.Mxy = r9;
        r9.setStyle(Paint.Style.STROKE);
        r9.setAntiAlias(true);
        r9.setColor(this.zM.getColorForState(getState(), -16777216));
        r9.setStrokeWidth(this.cR);
    }

    public static Bitmap icD(Drawable r5) {
        if ((r5 instanceof BitmapDrawable) == true) goto L5;
        int r0 = Math.max(r5.getIntrinsicWidth(), 2);
        int r1 = Math.max(r5.getIntrinsicHeight(), 2);
        Bitmap r2 = Bitmap.createBitmap(r0, r1, Bitmap.Config.ARGB_8888);     // Catch: Throwable -> L9
        Canvas r3 = new Canvas(r2);     // Catch: Throwable -> L9
        r5.setBounds(0, 0, r3.getWidth(), r3.getHeight());     // Catch: Throwable -> L9
        r5.draw(r3);     // Catch: Throwable -> L9
        return r2;
    L9:
        Log.w("RoundedDrawable", "Failed to create bitmap from drawable!");
        return null;
    L5:
        return ((BitmapDrawable) r5).getBitmap();
    }

    private void icD(Canvas r19) {
        if (icD(this.mnm) == false) goto L6;
        return;
    L6:
        if (this.bNS != 0.0f) goto L8;
        return;
    L8:
        RectF r1 = this.icD;
        float r8 = r1.left;
        float r9 = r1.top;
        float r2 = r1.width() + r8;
        float r16 = r9 + this.icD.height();
        float r15 = this.bNS;
        float r17 = this.cR / 2.0f;
        if (this.mnm[0] == true) goto L12;
        r19.drawLine(r8 - r17, r9, r8 + r15, r9, this.Mxy);
        r19.drawLine(r8, r9 - r17, r8, r9 + r15, this.Mxy);
    L12:
        if (this.mnm[1] == true) goto L15;
        r19.drawLine((r2 - r15) - r17, r9, r2, r9, this.Mxy);
        r19.drawLine(r2, r9 - r17, r2, r9 + r15, this.Mxy);
    L15:
        if (this.mnm[2] == true) goto L17;
        float r10 = r15;
        r19.drawLine((r2 - r15) - r17, r16, r2 + r17, r16, this.Mxy);
        r19.drawLine(r2, r16 - r10, r2, r16, this.Mxy);
    L19:
        if (this.mnm[3] == true) goto L22;
        r19.drawLine(r8 - r17, r16, r8 + r10, r16, this.Mxy);
        r19.drawLine(r8, r16 - r10, r8, r16, this.Mxy);
        return;
    L22:
        return;
    L17:
        r10 = r15;
        goto L19
    }

    private static boolean icD(boolean[] r4) {
        int r0 = r4.length;
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L8;
        if (r4[r2] == true) goto L6;
        r2 = r2 + 1;
        goto L3
    L6:
        return false;
    L8:
        return true;
    }

    public static Drawable pvs(Drawable r4) {
        if (r4 != null) goto L4;
        return r4;
    L4:
        if ((r4 instanceof pvs) == false) goto L7;
        return r4;
    L7:
        if ((r4 instanceof LayerDrawable) == false) goto L15;
        Drawable.ConstantState r0 = r4.mutate().getConstantState();
        if (r0 == null) goto L11;
        r4 = r0.newDrawable();
    L11:
        LayerDrawable r5 = (LayerDrawable) r4;
        int r1 = r5.getNumberOfLayers();
        int r2 = 0;
    L12:
        if (r2 >= r1) goto L14;
        Drawable r3 = r5.getDrawable(r2);
        r5.setDrawableByLayerId(r5.getId(r2), pvs(r3));
        r2 = r2 + 1;
        goto L12
    L14:
        return r5;
    L15:
        Bitmap r6 = icD(r4);
        if (r6 != null) goto L18;
        return r4;
    L18:
        return new pvs(r6);
    }

    public static pvs pvs(Bitmap r1) {
        if (r1 != null) goto L4;
        return null;
    L4:
        return new pvs(r1);
    }

    private void pvs() {
        int r0 = AnonymousClass1.pvs[this.uc.ordinal()];
        if (r0 != 1) goto L5;
        this.so.set(this.pvs);
        RectF r1 = this.so;
        float r4 = this.cR;
        r1.inset(r4 / 2.0f, r4 / 2.0f);
        this.Wyp.reset();
        this.Wyp.setTranslate((int) (((this.so.width() - this.sUS) * 0.5f) + 0.5f), (int) (((this.so.height() - this.yiw) * 0.5f) + 0.5f));
    L34:
        this.icD.set(this.so);
        this.IP = true;
        return;
    L5:
        if (r0 != 2) goto L7;
        this.so.set(this.pvs);
        RectF r2 = this.so;
        float r5 = this.cR;
        r2.inset(r5 / 2.0f, r5 / 2.0f);
        this.Wyp.reset();
        float r6 = 0.0f;
        if ((this.sUS * this.so.height()) <= (this.so.width() * this.yiw)) goto L31;
        float r3 = this.so.height() / this.yiw;
        r6 = (this.so.width() - (this.sUS * r3)) * 0.5f;
        float r7 = 0.0f;
    L32:
        this.Wyp.setScale(r3, r3);
        Matrix r8 = this.Wyp;
        float r9 = this.cR;
        r8.postTranslate(((int) (r6 + 0.5f)) + (r9 / 2.0f), ((int) (r7 + 0.5f)) + (r9 / 2.0f));
        goto L34
    L31:
        r3 = this.so.width() / this.sUS;
        r7 = (this.so.height() - (this.yiw * r3)) * 0.5f;
        goto L32
    L7:
        if (r0 != 3) goto L9;
        this.Wyp.reset();
        if (this.sUS <= this.pvs.width()) goto L24;
    L26:
        float r10 = Math.min(this.pvs.width() / this.sUS, this.pvs.height() / this.yiw);
    L27:
        float r11 = (int) (((this.pvs.width() - (this.sUS * r10)) * 0.5f) + 0.5f);
        float r12 = (int) (((this.pvs.height() - (this.yiw * r10)) * 0.5f) + 0.5f);
        this.Wyp.setScale(r10, r10);
        this.Wyp.postTranslate(r11, r12);
        this.so.set(this.vG);
    L16:
        this.Wyp.mapRect(this.so);
        RectF r13 = this.so;
        float r14 = this.cR;
        r13.inset(r14 / 2.0f, r14 / 2.0f);
    L17:
        this.Wyp.setRectToRect(this.vG, this.so, Matrix.ScaleToFit.FILL);
        goto L34
    L24:
        if (this.yiw > this.pvs.height()) goto L26;
        r10 = 1.0f;
        goto L27
    L9:
        if (r0 != 5) goto L11;
        this.so.set(this.vG);
        Matrix r15 = this.Wyp;
        RectF r16 = this.vG;
        RectF r17 = this.pvs;
        Matrix.ScaleToFit r18 = Matrix.ScaleToFit.END;
    L15:
        r15.setRectToRect(r16, r17, r18);
        goto L16
    L11:
        if (r0 != 6) goto L13;
        this.so.set(this.vG);
        r15 = this.Wyp;
        r16 = this.vG;
        r17 = this.pvs;
        r18 = Matrix.ScaleToFit.START;
        goto L15
    L13:
        if (r0 == 7) goto L18;
        this.so.set(this.vG);
        r15 = this.Wyp;
        r16 = this.vG;
        r17 = this.pvs;
        r18 = Matrix.ScaleToFit.CENTER;
        goto L15
    L18:
        this.so.set(this.pvs);
        RectF r19 = this.so;
        float r20 = this.cR;
        r19.inset(r20 / 2.0f, r20 / 2.0f);
        this.Wyp.reset();
        goto L17
    }

    private void pvs(Canvas r9) {
        if (icD(this.mnm) == false) goto L6;
        return;
    L6:
        if (this.bNS != 0.0f) goto L8;
        return;
    L8:
        RectF r0 = this.icD;
        float r1 = r0.left;
        float r2 = r0.top;
        float r3 = r0.width() + r1;
        float r4 = this.icD.height() + r2;
        float r5 = this.bNS;
        if (this.mnm[0] == true) goto L12;
        this.qh.set(r1, r2, r1 + r5, r2 + r5);
        r9.drawRect(this.qh, this.NB);
    L12:
        if (this.mnm[1] == true) goto L15;
        this.qh.set(r3 - r5, r2, r3, r5);
        r9.drawRect(this.qh, this.NB);
    L15:
        if (this.mnm[2] == true) goto L18;
        this.qh.set(r3 - r5, r4 - r5, r3, r4);
        r9.drawRect(this.qh, this.NB);
    L18:
        if (this.mnm[3] == true) goto L21;
        this.qh.set(r1, r4 - r5, r5 + r1, r4);
        r9.drawRect(this.qh, this.NB);
        return;
    }

    private static boolean pvs(boolean[] r4) {
        int r0 = r4.length;
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L9;
        if (r4[r2] == true) goto L6;
        r2 = r2 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas r5) {
        if (this.IP == false) goto L11;
        BitmapShader r0 = new BitmapShader(this.Jd, this.kj, this.Ju);
        Shader.TileMode r1 = this.kj;
        Shader.TileMode r2 = Shader.TileMode.CLAMP;
        if (r1 == r2) goto L7;
    L9:
        this.NB.setShader(r0);
        this.IP = false;
        goto L11
    L7:
        if (this.Ju != r2) goto L9;
        r0.setLocalMatrix(this.Wyp);
    L11:
        if (this.vA == false) goto L19;
        if (this.cR <= 0.0f) goto L16;
        r5.drawOval(this.icD, this.NB);
        r5.drawOval(this.so, this.Mxy);
        return;
    L16:
        r5.drawOval(this.icD, this.NB);
        return;
    L19:
        if (pvs(this.mnm) == false) goto L26;
        float r3 = this.bNS;
        if (this.cR <= 0.0f) goto L24;
        r5.drawRoundRect(this.icD, r3, r3, this.NB);
        r5.drawRoundRect(this.so, r3, r3, this.Mxy);
        pvs(r5);
        icD(r5);
        return;
    L24:
        r5.drawRoundRect(this.icD, r3, r3, this.NB);
        pvs(r5);
        return;
    L26:
        r5.drawRect(this.icD, this.NB);
        if (this.cR <= 0.0f) goto L30;
        r5.drawRect(this.so, this.Mxy);
        return;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.NB.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.NB.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.yiw;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.sUS;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public pvs icD(Shader.TileMode r2) {
        if (this.Ju == r2) goto L5;
        this.Ju = r2;
        this.IP = true;
        invalidateSelf();
    L5:
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return this.zM.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect r2) {
        super.onBoundsChange(r2);
        this.pvs.set(r2);
        pvs();
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] r3) {
        int r0 = this.zM.getColorForState(r3, 0);
        if (this.Mxy.getColor() == r0) goto L7;
        this.Mxy.setColor(r0);
        return true;
    L7:
        return super.onStateChange(r3);
    }

    public pvs pvs(float r2) {
        this.cR = r2;
        this.Mxy.setStrokeWidth(r2);
        return this;
    }

    public pvs pvs(float r5, float r6, float r7, float r8) {
        HashSet r0 = new HashSet(4);
        r0.add(Float.valueOf(r5));
        r0.add(Float.valueOf(r6));
        r0.add(Float.valueOf(r7));
        r0.add(Float.valueOf(r8));
        r0.remove(Float.valueOf(0.0f));
        boolean r3 = true;
        if (r0.size() > 1) goto L35;
        if (r0.isEmpty() == true) goto L15;
        float r1 = ((Float) r0.iterator().next()).floatValue();
        if (Float.isInfinite(r1) == true) goto L14;
        if (Float.isNaN(r1) == true) goto L14;
        if (r1 < 0.0f) goto L14;
        this.bNS = r1;
    L16:
        boolean[] r2 = this.mnm;
        if (r5 <= 0.0f) goto L19;
        boolean r9 = true;
    L20:
        r2[0] = r9;
        if (r6 <= 0.0f) goto L23;
        boolean r10 = true;
    L24:
        r2[1] = r10;
        if (r7 <= 0.0f) goto L27;
        boolean r11 = true;
    L28:
        r2[2] = r11;
        if (r8 > 0.0f) goto L32;
        r3 = false;
    L32:
        r2[3] = r3;
        return this;
    L27:
        r11 = false;
        goto L28
    L23:
        r10 = false;
        goto L24
    L19:
        r9 = false;
    L14:
        throw new IllegalArgumentException("Invalid radius value: ".concat(String.valueOf(r1)));
    L15:
        this.bNS = 0.0f;
        goto L16
    L35:
        throw new IllegalArgumentException("Multiple nonzero corner radii not yet supported.");
    }

    public pvs pvs(ColorStateList r4) {
        if (r4 != null) goto L5;
        r4 = ColorStateList.valueOf(0);
    L5:
        this.zM = r4;
        this.Mxy.setColor(r4.getColorForState(getState(), -16777216));
        return this;
    }

    public pvs pvs(Shader.TileMode r2) {
        if (this.kj == r2) goto L5;
        this.kj = r2;
        this.IP = true;
        invalidateSelf();
    L5:
        return this;
    }

    public pvs pvs(ImageView.ScaleType r2) {
        if (r2 != null) goto L5;
        r2 = ImageView.ScaleType.FIT_CENTER;
    L5:
        if (this.uc == r2) goto L7;
        this.uc = r2;
        pvs();
    L7:
        return this;
    }

    public pvs pvs(boolean r1) {
        this.vA = r1;
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int r2) {
        this.NB.setAlpha(r2);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter r2) {
        this.NB.setColorFilter(r2);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean r2) {
        this.NB.setDither(r2);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean r2) {
        this.NB.setFilterBitmap(r2);
        invalidateSelf();
    }
}
