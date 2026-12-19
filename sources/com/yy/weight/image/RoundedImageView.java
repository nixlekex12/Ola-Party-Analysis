package com.yy.weight.image;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.ColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.util.Log;
import android.widget.ImageView;
import androidx.annotation.ColorInt;
import androidx.annotation.DimenRes;
import androidx.annotation.DrawableRes;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.e;

/* JADX INFO: loaded from: classes10.dex */
@Deprecated
public class RoundedImageView extends RecycleImageView {
    private static final ImageView.ScaleType[] A = null;
    public static final Shader.TileMode z = null;
    private final float[] m;
    private ColorStateList n;
    private float o;
    private ColorFilter p;
    private boolean q;
    private boolean r;
    private boolean s;
    private boolean t;
    private int u;
    private int v;
    private ImageView.ScaleType w;
    private Shader.TileMode x;
    private Shader.TileMode y;

    static /* synthetic */ class a {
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
            a[ImageView.ScaleType.FIT_START.ordinal()] = 5;     // Catch: NoSuchFieldError -> L15
        L24:
            a[ImageView.ScaleType.FIT_END.ordinal()] = 6;     // Catch: NoSuchFieldError -> L16
        L26:
            a[ImageView.ScaleType.FIT_XY.ordinal()] = 7;     // Catch: NoSuchFieldError -> L17
            return;
        }
    }

    static {
        z = Shader.TileMode.CLAMP;
        A = new ImageView.ScaleType[]{ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};
    }

    public RoundedImageView(Context r1) {
        super(r1);
        this.m = new float[]{0.0f, 0.0f, 0.0f, 0.0f};
        this.n = ColorStateList.valueOf(-16777216);
        this.o = 0.0f;
        this.p = null;
        this.q = false;
        this.r = false;
        this.s = false;
        this.t = false;
        Shader.TileMode r2 = z;
        this.x = r2;
        this.y = r2;
    }

    public RoundedImageView(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public RoundedImageView(Context r12, AttributeSet r13, int r14) {
        super(r12, r13, r14);
        float[] r1 = {0.0f, 0.0f, 0.0f, 0.0f};
        this.m = r1;
        this.n = ColorStateList.valueOf(-16777216);
        this.o = 0.0f;
        this.p = null;
        this.q = false;
        this.r = false;
        this.s = false;
        this.t = false;
        Shader.TileMode r5 = z;
        this.x = r5;
        this.y = r5;
        TypedArray r15 = r12.obtainStyledAttributes(r13, new int[]{R.attr.scaleType, com.live.party.R.attr.fw_border, com.live.party.R.attr.fw_riv_border_color, com.live.party.R.attr.fw_riv_border_width, com.live.party.R.attr.fw_riv_corner_radius, com.live.party.R.attr.fw_riv_corner_radius_bottom_left, com.live.party.R.attr.fw_riv_corner_radius_bottom_right, com.live.party.R.attr.fw_riv_corner_radius_top_left, com.live.party.R.attr.fw_riv_corner_radius_top_right, com.live.party.R.attr.fw_riv_mutate_background, com.live.party.R.attr.fw_riv_oval, com.live.party.R.attr.fw_riv_tile_mode, com.live.party.R.attr.fw_riv_tile_mode_x, com.live.party.R.attr.fw_riv_tile_mode_y, com.live.party.R.attr.fw_shadow}, r14, 0);
        int r16 = r15.getInt(0, -1);
        if (r16 < 0) goto L5;
        ImageView.ScaleType r17 = A[r16];
    L6:
        setScaleType(r17);
        float r18 = r15.getDimensionPixelSize(4, -1);
        r1[0] = r15.getDimensionPixelSize(7, -1);
        r1[1] = r15.getDimensionPixelSize(8, -1);
        r1[2] = r15.getDimensionPixelSize(6, -1);
        r1[3] = r15.getDimensionPixelSize(5, -1);
        int r0 = r1.length;
        int r2 = 0;
        boolean r8 = false;
    L7:
        if (r2 >= r0) goto L13;
        float[] r9 = this.m;
        if (r9[r2] >= 0.0f) goto L11;
        r9[r2] = 0.0f;
    L12:
        r2 = r2 + 1;
        goto L7
    L11:
        r8 = true;
        goto L12
    L13:
        if (r8 == false) goto L15;
    L20:
        float r19 = r15.getDimensionPixelSize(3, -1);
        this.o = r19;
        if (r19 >= 0.0f) goto L23;
        this.o = 0.0f;
    L23:
        ColorStateList r110 = r15.getColorStateList(2);
        this.n = r110;
        if (r110 != null) goto L26;
        this.n = ColorStateList.valueOf(-16777216);
    L26:
        this.t = r15.getBoolean(9, false);
        this.s = r15.getBoolean(10, false);
        int r111 = r15.getInt(11, -2);
        if (r111 == (-2)) goto L29;
        setTileModeX(o(r111));
        setTileModeY(o(r111));
    L29:
        int r112 = r15.getInt(12, -2);
        if (r112 == (-2)) goto L32;
        setTileModeX(o(r112));
    L32:
        int r113 = r15.getInt(13, -2);
        if (r113 == (-2)) goto L35;
        setTileModeY(o(r113));
    L35:
        u();
        Drawable r114 = t(getBackground(), true);
        if (this.t == false) goto L38;
        super.setBackgroundDrawable(r114);
    L38:
        r15.recycle();
        return;
    L15:
        if (r18 >= 0.0f) goto L17;
        r18 = 0.0f;
    L17:
        int r3 = this.m.length;
        int r4 = 0;
    L18:
        if (r4 >= r3) goto L20;
        this.m[r4] = r18;
        r4 = r4 + 1;
        goto L18
    L5:
        r17 = ImageView.ScaleType.FIT_CENTER;
        goto L6
    }

    private void n() {
        Drawable r0 = getDrawable();
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.q == false) goto L11;
        Drawable r1 = r0.mutate();
        if (this.r == false) goto L12;
        r1.setColorFilter(this.p);
        return;
    L12:
        return;
    }

    private static Shader.TileMode o(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return null;
    L10:
        return Shader.TileMode.MIRROR;
    L12:
        return Shader.TileMode.REPEAT;
    L14:
        return Shader.TileMode.CLAMP;
    }

    private Drawable p() {
        Resources r0 = getResources();
        Drawable r1 = null;
        if (r0 != null) goto L5;
        return null;
    L5:
        int r2 = this.v;
        if (r2 == 0) goto L12;
        r1 = r0.getDrawable(r2);     // Catch: Exception -> L9
    L9:
        e = move-exception;
        Log.w("RoundedImageView", "Unable to find resource: " + this.v, e);
        this.v = 0;
    L12:
        return com.yy.weight.image.a.e(r1);
    }

    private Drawable q() {
        Resources r0 = getResources();
        Drawable r1 = null;
        if (r0 != null) goto L5;
        return null;
    L5:
        int r2 = this.u;
        if (r2 == 0) goto L12;
        r1 = r0.getDrawable(r2);     // Catch: Exception -> L9
    L9:
        e = move-exception;
        Log.w("RoundedImageView", "Unable to find resource: " + this.u, e);
        this.u = 0;
    L12:
        return com.yy.weight.image.a.e(r1);
    }

    private void s(Drawable r5, ImageView.ScaleType r6) {
        if (r5 != null) goto L4;
        return;
    L4:
        int r1 = 0;
        if ((r5 instanceof com.yy.weight.image.a) == false) goto L11;
        com.yy.weight.image.a r7 = (com.yy.weight.image.a) r5;
        r7.m(r6).i(this.o).h(this.n).l(this.s).n(this.x).o(this.y);
        float[] r8 = this.m;
        if (r8 == null) goto L9;
        r7.k(r8[0], r8[1], r8[2], r8[3]);
    L9:
        n();
        return;
    L11:
        if ((r5 instanceof LayerDrawable) == false) goto L17;
        LayerDrawable r9 = (LayerDrawable) r5;
        int r0 = r9.getNumberOfLayers();
    L13:
        if (r1 >= r0) goto L18;
        s(r9.getDrawable(r1), r6);
        r1 = r1 + 1;
        goto L13
    L18:
        return;
    }

    private Drawable t(Drawable r2, boolean r3) {
        if (this.t == false) goto L8;
        if (r2 == null) goto L8;
        if (r3 == false) goto L7;
        r2 = com.yy.weight.image.a.e(r2);
    L7:
        s(r2, ImageView.ScaleType.FIT_XY);
    L8:
        return r2;
    }

    private void u() {
        s(getDrawable(), this.w);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        invalidate();
    }

    @ColorInt
    public int getBorderColor() {
        return this.n.getDefaultColor();
    }

    public ColorStateList getBorderColors() {
        return this.n;
    }

    public float getBorderWidth() {
        return this.o;
    }

    public float getCornerRadius() {
        return getMaxCornerRadius();
    }

    public float getMaxCornerRadius() {
        float[] r0 = this.m;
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

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return this.w;
    }

    public Shader.TileMode getTileModeX() {
        return this.x;
    }

    public Shader.TileMode getTileModeY() {
        return this.y;
    }

    @Override // com.yy.base.imageloader.view.RecycleImageView, com.yy.base.memoryrecycle.views.YYImageView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public void r(float r7, float r8, float r9, float r10) {
        float[] r0 = this.m;
        if (r0[0] == r7) goto L5;
    L11:
        r0[0] = r7;
        r0[1] = r8;
        r0[3] = r9;
        r0[2] = r10;
        u();
        t(getBackground(), false);
        invalidate();
        return;
    L5:
        if (r0[1] != r8) goto L11;
        if (r0[2] != r10) goto L11;
        if (r0[3] != r9) goto L11;
    }

    @Override // android.view.View
    public void setBackground(Drawable r1) {
        setBackgroundDrawable(r1);
    }

    @Override // android.view.View
    public void setBackgroundColor(int r2) {
        setBackgroundDrawable(new ColorDrawable(r2));
    }

    @Override // com.yy.base.imageloader.view.RecycleImageView, com.yy.base.memoryrecycle.views.YYImageView, android.view.View
    @Deprecated
    public void setBackgroundDrawable(Drawable r2) {
        super.setBackgroundDrawable(t(r2, true));
    }

    @Override // com.yy.base.memoryrecycle.views.YYImageView, android.view.View
    public void setBackgroundResource(@DrawableRes int r2) {
        if (this.v == r2) goto L6;
        this.v = r2;
        setBackgroundDrawable(p());
        return;
    }

    public void setBorderColor(@ColorInt int r1) {
        setBorderColor(ColorStateList.valueOf(r1));
    }

    public void setBorderColor(ColorStateList r2) {
        if (this.n.equals(r2) == false) goto L5;
        return;
    L5:
        if (r2 != null) goto L8;
        r2 = ColorStateList.valueOf(-16777216);
    L8:
        this.n = r2;
        u();
        t(getBackground(), false);
        if (this.o <= 0.0f) goto L12;
        invalidate();
        return;
    }

    public void setBorderWidth(float r2) {
        if (this.o != r2) goto L5;
        return;
    L5:
        this.o = r2;
        u();
        t(getBackground(), false);
        invalidate();
    }

    public void setBorderWidth(@DimenRes int r2) {
        setBorderWidth(getResources().getDimension(r2));
    }

    @Override // android.widget.ImageView
    public void setColorFilter(ColorFilter r2) {
        if (this.p == r2) goto L6;
        this.p = r2;
        this.r = true;
        this.q = true;
        n();
        invalidate();
        return;
    }

    public void setCornerRadius(float r1) {
        r(r1, r1, r1, r1);
    }

    public void setCornerRadiusDimen(@DimenRes int r2) {
        float r3 = getResources().getDimension(r2);
        r(r3, r3, r3, r3);
    }

    @Override // com.yy.base.memoryrecycle.views.YYImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap r2) {
        this.u = 0;
        com.yy.weight.image.a r3 = com.yy.weight.image.a.d(r2);
        s(r3, this.w);
        super.setImageDrawable(r3);
    }

    @Override // com.yy.base.imageloader.view.RecycleImageView, com.yy.base.memoryrecycle.views.YYImageView, android.widget.ImageView
    public void setImageDrawable(Drawable r2) {
        this.u = 0;
        Drawable r3 = com.yy.weight.image.a.e(r2);
        s(r3, this.w);
        super.setImageDrawable(r3);
    }

    @Override // com.yy.base.memoryrecycle.views.YYImageView, android.widget.ImageView
    public void setImageResource(@DrawableRes int r2) {
        if (this.u == r2) goto L6;
        this.u = r2;
        Drawable r3 = q();
        s(r3, this.w);
        super.setImageDrawable(r3);
        return;
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri r1) {
        super.setImageURI(r1);
        setImageDrawable(getDrawable());
    }

    public void setOval(boolean r2) {
        this.s = r2;
        u();
        t(getBackground(), false);
        invalidate();
    }

    public void setRadius(float r1) {
        setCornerRadius(r1);
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType r3) {
        if (this.w == r3) goto L10;
        this.w = r3;
        switch(a.a[r3.ordinal()]) {
            case 1: goto L7;
            case 2: goto L7;
            case 3: goto L7;
            case 4: goto L7;
            case 5: goto L7;
            case 6: goto L7;
            case 7: goto L7;
            default: goto L8;
        };
    L7:
        r3 = ImageView.ScaleType.FIT_XY;
    L8:
        super.setScaleType(r3);
        u();
        t(getBackground(), false);
        invalidate();
        return;
    }

    public void setTileModeX(Shader.TileMode r2) {
        if (this.x != r2) goto L5;
        return;
    L5:
        this.x = r2;
        u();
        t(getBackground(), false);
        invalidate();
    }

    public void setTileModeY(Shader.TileMode r2) {
        if (this.y != r2) goto L5;
        return;
    L5:
        this.y = r2;
        u();
        t(getBackground(), false);
        invalidate();
    }
}
