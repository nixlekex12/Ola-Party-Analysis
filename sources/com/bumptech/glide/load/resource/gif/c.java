package com.bumptech.glide.load.resource.gif;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.Gravity;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.load.resource.gif.gifdecoder.GifDecoder;
import com.bumptech.glide.util.l;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class c extends Drawable implements g.b, Animatable {
    private final a a;
    private boolean b;
    private boolean c;
    private boolean d;
    private boolean f;
    private int g;
    private int h;
    private boolean i;
    private Paint j;
    private Rect k;
    private List<androidx.vectordrawable.graphics.drawable.b> l;

    static final class a extends Drawable.ConstantState {

        @VisibleForTesting
        final g a;

        a(g r1) {
            this.a = r1;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable() {
            return new c(this);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable(Resources r1) {
            return newDrawable();
        }
    }

    public c(Context r10, GifDecoder r11, com.bumptech.glide.load.i<Bitmap> r12, int r13, int r14, Bitmap r15) {
        this(new a(new g(com.bumptech.glide.c.d(r10), r11, r13, r14, r12, r15)));
    }

    c(a r2) {
        this.f = true;
        this.h = -1;
        this.a = (a) l.d(r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Drawable.Callback b() {
        Drawable.Callback r0 = getCallback();
    L4:
        if ((r0 instanceof Drawable) == false) goto L6;
        r0 = ((Drawable) r0).getCallback();
        goto L4
    L6:
        return r0;
    }

    private Rect d() {
        if (this.k != null) goto L6;
        this.k = new Rect();
    L6:
        return this.k;
    }

    private Paint h() {
        if (this.j != null) goto L6;
        this.j = new Paint(2);
    L6:
        return this.j;
    }

    private void j() {
        List<androidx.vectordrawable.graphics.drawable.b> r0 = this.l;
        if (r0 == null) goto L7;
        int r1 = 0;
        int r2 = r0.size();
    L5:
        if (r1 >= r2) goto L9;
        this.l.get(r1).onAnimationEnd(this);
        r1 = r1 + 1;
        goto L5
    L9:
        return;
    }

    private void l() {
        this.g = 0;
    }

    private void n() {
        l.a(!this.d, "You cannot start a recycled Drawable. Ensure thatyou clear any references to the Drawable when clearing the corresponding request.");
        if (this.a.a.f() != 1) goto L6;
    L4:
        invalidateSelf();
        return;
    L6:
        if (this.b == true) goto L9;
        this.b = true;
        this.a.a.r(this);
        goto L4
    }

    private void o() {
        this.b = false;
        this.a.a.s(this);
    }

    @Override // com.bumptech.glide.load.resource.gif.g.b
    public void a() {
        if (b() != null) goto L6;
        stop();
        invalidateSelf();
        return;
    L6:
        invalidateSelf();
        if (g() != (f() - 1)) goto L9;
        this.g++;
    L9:
        int r0 = this.h;
        if (r0 != (-1)) goto L12;
        return;
    L12:
        if (this.g < r0) goto L16;
        j();
        stop();
        return;
    }

    public ByteBuffer c() {
        return this.a.a.b();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas r6) {
        if (this.d == false) goto L6;
        return;
    L6:
        if (this.i == false) goto L8;
        Gravity.apply(119, getIntrinsicWidth(), getIntrinsicHeight(), getBounds(), d());
        this.i = false;
    L8:
        r6.drawBitmap(this.a.a.c(), null, d(), h());
    }

    public Bitmap e() {
        return this.a.a.e();
    }

    public int f() {
        return this.a.a.f();
    }

    public int g() {
        return this.a.a.d();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.a.a.h();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.a.a.k();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -2;
    }

    public int i() {
        return this.a.a.j();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.b;
    }

    public void k() {
        this.d = true;
        this.a.a.a();
    }

    public void m(com.bumptech.glide.load.i<Bitmap> r2, Bitmap r3) {
        this.a.a.o(r2, r3);
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect r1) {
        super.onBoundsChange(r1);
        this.i = true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int r2) {
        h().setAlpha(r2);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter r2) {
        h().setColorFilter(r2);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean r3, boolean r4) {
        l.a(!this.d, "Cannot change the visibility of a recycled resource. Ensure that you unset the Drawable from your View before changing the View's visibility.");
        this.f = r3;
        if (r3 == true) goto L6;
        o();
    L9:
        return super.setVisible(r3, r4);
    L6:
        if (this.c == false) goto L9;
        n();
        goto L9
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.c = true;
        l();
        if (this.f == false) goto L6;
        n();
        return;
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.c = false;
        o();
    }
}
