package com.yy.weight.image;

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
import androidx.annotation.NonNull;
import com.yy.base.memoryrecycle.b;
import java.util.HashSet;

/* JADX INFO: loaded from: classes10.dex */
public class a extends Drawable {
    private final RectF a;
    private final RectF b;
    private final RectF c;
    private final Bitmap d;
    private final Paint e;
    private final int f;
    private final int g;
    private final RectF h;
    private final Paint i;
    private final Matrix j;
    private final RectF k;
    private Shader.TileMode l;
    private Shader.TileMode m;
    private boolean n;
    private float o;
    private final boolean[] p;
    private boolean q;
    private float r;
    private ColorStateList s;
    private ImageView.ScaleType t;

    /* JADX INFO: renamed from: com.yy.weight.image.a$a, reason: collision with other inner class name */
    static /* synthetic */ class C2725a {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[ImageView.ScaleType.values().length];
            a = r0;
            r0[ImageView.ScaleType.CENTER.ordinal()] = 1;     // Catch: NoSuchFieldError -> L11
        L18:
            a[ImageView.ScaleType.CENTER_CROP.ordinal()] = 2;     // Catch: NoSuchFieldError -> L12
        L22:
            a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 3;     // Catch: NoSuchFieldError -> L13
        L30:
            a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;     // Catch: NoSuchFieldError -> L14
        L20:
            a[ImageView.ScaleType.FIT_END.ordinal()] = 5;     // Catch: NoSuchFieldError -> L15
        L24:
            a[ImageView.ScaleType.FIT_START.ordinal()] = 6;     // Catch: NoSuchFieldError -> L16
        L26:
            a[ImageView.ScaleType.FIT_XY.ordinal()] = 7;     // Catch: NoSuchFieldError -> L17
            return;
        }
    }

    public a(Bitmap r6) {
        this.a = new RectF();
        this.b = new RectF();
        RectF r0 = new RectF();
        this.c = r0;
        this.h = new RectF();
        this.j = new Matrix();
        this.k = new RectF();
        Shader.TileMode r1 = Shader.TileMode.CLAMP;
        this.l = r1;
        this.m = r1;
        this.n = true;
        this.o = 0.0f;
        this.p = new boolean[]{true, true, true, true};
        this.q = false;
        this.r = 0.0f;
        this.s = ColorStateList.valueOf(-16777216);
        this.t = ImageView.ScaleType.FIT_CENTER;
        this.d = r6;
        int r4 = r6.getWidth();
        this.f = r4;
        int r7 = r6.getHeight();
        this.g = r7;
        r0.set(0.0f, 0.0f, r4, r7);
        Paint r8 = new Paint();
        this.e = r8;
        r8.setStyle(Paint.Style.FILL);
        r8.setAntiAlias(true);
        Paint r9 = new Paint();
        this.i = r9;
        r9.setStyle(Paint.Style.STROKE);
        r9.setAntiAlias(true);
        r9.setColor(this.s.getColorForState(getState(), -16777216));
        r9.setStrokeWidth(this.r);
    }

    private static boolean a(boolean[] r4) {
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

    private static boolean b(boolean[] r4) {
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

    public static Bitmap c(Drawable r5) {
        if ((r5 instanceof BitmapDrawable) == true) goto L5;
        int r0 = Math.max(r5.getIntrinsicWidth(), 2);
        int r1 = Math.max(r5.getIntrinsicHeight(), 2);
        Bitmap r2 = b.a(r0, r1, Bitmap.Config.ARGB_8888);     // Catch: Exception -> L9
        Canvas r3 = new Canvas(r2);     // Catch: Exception -> L9
        r5.setBounds(0, 0, r3.getWidth(), r3.getHeight());     // Catch: Exception -> L9
        r5.draw(r3);     // Catch: Exception -> L9
        return r2;
    L9:
        e = move-exception;
        e.printStackTrace();
        Log.w("RoundedDrawable", "Failed to create bitmap from drawable!");
        return null;
    L5:
        return ((BitmapDrawable) r5).getBitmap();
    }

    public static a d(Bitmap r1) {
        if (r1 != null) goto L4;
        return null;
    L4:
        return new a(r1);
    }

    public static Drawable e(Drawable r4) {
        if (r4 != null) goto L4;
        return r4;
    L4:
        if ((r4 instanceof a) == false) goto L7;
        return r4;
    L7:
        if ((r4 instanceof LayerDrawable) == false) goto L12;
        LayerDrawable r5 = (LayerDrawable) r4;
        int r0 = r5.getNumberOfLayers();
        int r1 = 0;
    L9:
        if (r1 >= r0) goto L11;
        Drawable r2 = r5.getDrawable(r1);
        r5.setDrawableByLayerId(r5.getId(r1), e(r2));
        r1 = r1 + 1;
        goto L9
    L11:
        return r5;
    L12:
        Bitmap r3 = c(r4);
        if (r3 != null) goto L15;
        return r4;
    L15:
        return new a(r3);
    }

    private void f(Canvas r9) {
        if (a(this.p) == false) goto L6;
        return;
    L6:
        if (this.o != 0.0f) goto L8;
        return;
    L8:
        RectF r0 = this.b;
        float r1 = r0.left;
        float r2 = r0.top;
        float r3 = r0.width() + r1;
        float r4 = this.b.height() + r2;
        float r5 = this.o;
        if (this.p[0] == true) goto L12;
        this.k.set(r1, r2, r1 + r5, r2 + r5);
        r9.drawRect(this.k, this.e);
    L12:
        if (this.p[1] == true) goto L15;
        this.k.set(r3 - r5, r2, r3, r5);
        r9.drawRect(this.k, this.e);
    L15:
        if (this.p[2] == true) goto L18;
        this.k.set(r3 - r5, r4 - r5, r3, r4);
        r9.drawRect(this.k, this.e);
    L18:
        if (this.p[3] == true) goto L21;
        this.k.set(r1, r4 - r5, r5 + r1, r4);
        r9.drawRect(this.k, this.e);
        return;
    }

    private void g(Canvas r19) {
        if (a(this.p) == false) goto L6;
        return;
    L6:
        if (this.o != 0.0f) goto L8;
        return;
    L8:
        RectF r1 = this.b;
        float r8 = r1.left;
        float r9 = r1.top;
        float r2 = r1.width() + r8;
        float r16 = r9 + this.b.height();
        float r15 = this.o;
        float r17 = this.r / 2.0f;
        if (this.p[0] == true) goto L12;
        r19.drawLine(r8 - r17, r9, r8 + r15, r9, this.i);
        r19.drawLine(r8, r9 - r17, r8, r9 + r15, this.i);
    L12:
        if (this.p[1] == true) goto L15;
        r19.drawLine((r2 - r15) - r17, r9, r2, r9, this.i);
        r19.drawLine(r2, r9 - r17, r2, r9 + r15, this.i);
    L15:
        if (this.p[2] == true) goto L17;
        float r10 = r15;
        r19.drawLine((r2 - r15) - r17, r16, r2 + r17, r16, this.i);
        r19.drawLine(r2, r16 - r10, r2, r16, this.i);
    L19:
        if (this.p[3] == true) goto L22;
        r19.drawLine(r8 - r17, r16, r8 + r10, r16, this.i);
        r19.drawLine(r8, r16 - r10, r8, r16, this.i);
        return;
    L22:
        return;
    L17:
        r10 = r15;
        goto L19
    }

    private void p() {
        int r0 = C2725a.a[this.t.ordinal()];
        if (r0 != 1) goto L5;
        this.h.set(this.a);
        RectF r1 = this.h;
        float r2 = this.r;
        r1.inset(r2 / 2.0f, r2 / 2.0f);
        this.j.reset();
        this.j.setTranslate((int) (((this.h.width() - this.f) * 0.5f) + 0.5f), (int) (((this.h.height() - this.g) * 0.5f) + 0.5f));
    L34:
        this.b.set(this.h);
        return;
    L5:
        if (r0 != 2) goto L7;
        this.h.set(this.a);
        RectF r3 = this.h;
        float r4 = this.r;
        r3.inset(r4 / 2.0f, r4 / 2.0f);
        this.j.reset();
        float r5 = 0.0f;
        if ((this.f * this.h.height()) <= (this.h.width() * this.g)) goto L31;
        float r6 = this.h.height() / this.g;
        r5 = (this.h.width() - (this.f * r6)) * 0.5f;
        float r7 = 0.0f;
    L32:
        this.j.setScale(r6, r6);
        Matrix r8 = this.j;
        float r9 = this.r;
        r8.postTranslate(((int) (r5 + 0.5f)) + (r9 / 2.0f), ((int) (r7 + 0.5f)) + (r9 / 2.0f));
        goto L34
    L31:
        r6 = this.h.width() / this.f;
        r7 = (this.h.height() - (this.g * r6)) * 0.5f;
        goto L32
    L7:
        if (r0 != 3) goto L9;
        this.j.reset();
        if (this.f <= this.a.width()) goto L24;
    L26:
        float r10 = Math.min(this.a.width() / this.f, this.a.height() / this.g);
    L27:
        float r11 = (int) (((this.a.width() - (this.f * r10)) * 0.5f) + 0.5f);
        float r12 = (int) (((this.a.height() - (this.g * r10)) * 0.5f) + 0.5f);
        this.j.setScale(r10, r10);
        this.j.postTranslate(r11, r12);
        this.h.set(this.c);
    L16:
        this.j.mapRect(this.h);
        RectF r13 = this.h;
        float r14 = this.r;
        r13.inset(r14 / 2.0f, r14 / 2.0f);
    L17:
        this.j.setRectToRect(this.c, this.h, Matrix.ScaleToFit.FILL);
        goto L34
    L24:
        if (this.g > this.a.height()) goto L26;
        r10 = 1.0f;
        goto L27
    L9:
        if (r0 != 5) goto L11;
        this.h.set(this.c);
        Matrix r15 = this.j;
        RectF r16 = this.c;
        RectF r17 = this.a;
        Matrix.ScaleToFit r18 = Matrix.ScaleToFit.END;
    L15:
        r15.setRectToRect(r16, r17, r18);
        goto L16
    L11:
        if (r0 != 6) goto L13;
        this.h.set(this.c);
        r15 = this.j;
        r16 = this.c;
        r17 = this.a;
        r18 = Matrix.ScaleToFit.START;
        goto L15
    L13:
        if (r0 == 7) goto L18;
        this.h.set(this.c);
        r15 = this.j;
        r16 = this.c;
        r17 = this.a;
        r18 = Matrix.ScaleToFit.CENTER;
        goto L15
    L18:
        this.h.set(this.a);
        RectF r19 = this.h;
        float r20 = this.r;
        r19.inset(r20 / 2.0f, r20 / 2.0f);
        this.j.reset();
        goto L17
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas r5) {
        if (this.n == false) goto L11;
        BitmapShader r0 = new BitmapShader(this.d, this.l, this.m);
        Shader.TileMode r1 = this.l;
        Shader.TileMode r2 = Shader.TileMode.CLAMP;
        if (r1 == r2) goto L7;
    L9:
        this.e.setShader(r0);
        this.n = false;
        goto L11
    L7:
        if (this.m != r2) goto L9;
        r0.setLocalMatrix(this.j);
    L11:
        if (this.q == false) goto L18;
        if (this.r <= 0.0f) goto L15;
        r5.drawOval(this.b, this.e);
        RectF r3 = this.h;
        Paint r4 = this.i;
    L16:
        r5.drawOval(r3, r4);
        return;
    L15:
        r3 = this.b;
        r4 = this.e;
        goto L16
    L18:
        if (b(this.p) == false) goto L23;
        float r6 = this.o;
        if (this.r <= 0.0f) goto L22;
        r5.drawRoundRect(this.b, r6, r6, this.e);
        r5.drawRoundRect(this.h, r6, r6, this.i);
        f(r5);
        g(r5);
        return;
    L22:
        r5.drawRoundRect(this.b, r6, r6, this.e);
        f(r5);
        return;
    L23:
        r5.drawRect(this.b, this.e);
        if (this.r <= 0.0f) goto L30;
        r5.drawRect(this.h, this.i);
        return;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.e.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.e.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.g;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public a h(ColorStateList r4) {
        if (r4 != null) goto L5;
        r4 = ColorStateList.valueOf(0);
    L5:
        this.s = r4;
        this.i.setColor(r4.getColorForState(getState(), -16777216));
        return this;
    }

    public a i(float r2) {
        this.r = r2;
        this.i.setStrokeWidth(r2);
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return this.s.isStateful();
    }

    public a j(float r1) {
        k(r1, r1, r1, r1);
        return this;
    }

    public a k(float r5, float r6, float r7, float r8) {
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
        this.o = r1;
    L16:
        boolean[] r2 = this.p;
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
        throw new IllegalArgumentException("Invalid radius value: " + r1);
    L15:
        this.o = 0.0f;
        goto L16
    L35:
        throw new IllegalArgumentException("Multiple nonzero corner radii not yet supported.");
    }

    public a l(boolean r1) {
        this.q = r1;
        return this;
    }

    public a m(ImageView.ScaleType r2) {
        if (r2 != null) goto L5;
        r2 = ImageView.ScaleType.FIT_CENTER;
    L5:
        if (this.t == r2) goto L7;
        this.t = r2;
        p();
    L7:
        return this;
    }

    public a n(Shader.TileMode r2) {
        if (this.l == r2) goto L5;
        this.l = r2;
        this.n = true;
        invalidateSelf();
    L5:
        return this;
    }

    public a o(Shader.TileMode r2) {
        if (this.m == r2) goto L5;
        this.m = r2;
        this.n = true;
        invalidateSelf();
    L5:
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(@NonNull Rect r2) {
        super.onBoundsChange(r2);
        this.a.set(r2);
        p();
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] r3) {
        int r0 = this.s.getColorForState(r3, 0);
        if (this.i.getColor() == r0) goto L7;
        this.i.setColor(r0);
        return true;
    L7:
        return super.onStateChange(r3);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int r2) {
        this.e.setAlpha(r2);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter r2) {
        this.e.setColorFilter(r2);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean r2) {
        this.e.setDither(r2);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean r2) {
        this.e.setFilterBitmap(r2);
        invalidateSelf();
    }
}
