package androidx.cardview.widget;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi
class d extends Drawable {
    private float a;
    private final Paint b;
    private final RectF c;
    private final Rect d;
    private float e;
    private boolean f;
    private boolean g;
    private ColorStateList h;
    private PorterDuffColorFilter i;
    private ColorStateList j;
    private PorterDuff.Mode k;

    d(ColorStateList r2, float r3) {
        this.g = true;
        this.k = PorterDuff.Mode.SRC_IN;
        this.a = r3;
        this.b = new Paint(5);
        e(r2);
        this.c = new RectF();
        this.d = new Rect();
    }

    private PorterDuffColorFilter a(ColorStateList r3, PorterDuff.Mode r4) {
        if (r3 == null) goto L7;
        if (r4 != null) goto L6;
        return null;
    L6:
        return new PorterDuffColorFilter(r3.getColorForState(getState(), 0), r4);
    L7:
        return null;
    }

    private void e(ColorStateList r4) {
        if (r4 != null) goto L4;
        r4 = ColorStateList.valueOf(0);
    L4:
        this.h = r4;
        this.b.setColor(r4.getColorForState(getState(), this.h.getDefaultColor()));
    }

    private void i(Rect r6) {
        if (r6 != null) goto L4;
        r6 = getBounds();
    L4:
        this.c.set(r6.left, r6.top, r6.right, r6.bottom);
        this.d.set(r6);
        if (this.f == false) goto L8;
        float r7 = e.b(this.e, this.a, this.g);
        this.d.inset((int) Math.ceil(e.a(this.e, this.a, this.g)), (int) Math.ceil(r7));
        this.c.set(this.d);
        return;
    }

    public ColorStateList b() {
        return this.h;
    }

    float c() {
        return this.e;
    }

    public float d() {
        return this.a;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas r5) {
        Paint r0 = this.b;
        if (this.i != null) goto L5;
    L7:
        boolean r1 = false;
    L8:
        RectF r2 = this.c;
        float r3 = this.a;
        r5.drawRoundRect(r2, r3, r3, r0);
        if (r1 == false) goto L12;
        r0.setColorFilter(null);
        return;
    L12:
        return;
    L5:
        if (r0.getColorFilter() != null) goto L7;
        r0.setColorFilter(this.i);
        r1 = true;
        goto L8
    }

    public void f(@Nullable ColorStateList r1) {
        e(r1);
        invalidateSelf();
    }

    void g(float r2, boolean r3, boolean r4) {
        if (r2 == this.e) goto L5;
    L9:
        this.e = r2;
        this.f = r3;
        this.g = r4;
        i(null);
        invalidateSelf();
        return;
    L5:
        if (this.f != r3) goto L9;
        if (this.g != r4) goto L9;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline r3) {
        r3.setRoundRect(this.d, this.a);
    }

    void h(float r2) {
        if (r2 != this.a) goto L5;
        return;
    L5:
        this.a = r2;
        i(null);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList r0 = this.j;
        if (r0 != null) goto L5;
    L6:
        ColorStateList r1 = this.h;
        if (r1 == null) goto L11;
        if (r1.isStateful() == false) goto L11;
    L12:
        return true;
    L11:
        if (super.isStateful() == true) goto L12;
        return false;
    L5:
        if (r0.isStateful() == true) goto L12;
        goto L6
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect r1) {
        super.onBoundsChange(r1);
        i(r1);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] r4) {
        ColorStateList r0 = this.h;
        int r5 = r0.getColorForState(r4, r0.getDefaultColor());
        if (r5 == this.b.getColor()) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == false) goto L8;
        this.b.setColor(r5);
    L8:
        ColorStateList r6 = this.j;
        if (r6 == null) goto L14;
        PorterDuff.Mode r2 = this.k;
        if (r2 == null) goto L14;
        this.i = a(r6, r2);
        return true;
    L14:
        return r1;
    L5:
        r1 = false;
        goto L6
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int r2) {
        this.b.setAlpha(r2);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter r2) {
        this.b.setColorFilter(r2);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList r2) {
        this.j = r2;
        this.i = a(r2, this.k);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode r2) {
        this.k = r2;
        this.i = a(this.j, r2);
        invalidateSelf();
    }
}
