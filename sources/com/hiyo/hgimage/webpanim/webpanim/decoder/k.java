package com.hiyo.hgimage.webpanim.webpanim.decoder;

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
import com.bumptech.glide.load.resource.gif.gifdecoder.GifDecoder;
import com.hiyo.hgimage.glide.RuntimeContextKt;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class k extends Drawable implements n.b, Animatable {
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

    static class a extends Drawable.ConstantState {
        final com.bumptech.glide.load.engine.bitmap_recycle.d a;
        final n b;

        public a(com.bumptech.glide.load.engine.bitmap_recycle.d r1, n r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new k(this);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources r1) {
            return newDrawable();
        }
    }

    public k(Context r10, GifDecoder r11, com.bumptech.glide.load.engine.bitmap_recycle.d r12, com.bumptech.glide.load.i<Bitmap> r13, int r14, int r15, Bitmap r16) {
        this(new a(r12, new n(com.bumptech.glide.c.d(r10), r11, r14, r15, r13, r16)));
    }

    k(a r2) {
        this.f = true;
        this.h = -1;
        this.a = (a) com.bumptech.glide.util.l.d(r2);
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

    private void k() {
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

    private void n() {
        this.g = 0;
    }

    private void p() {
        com.bumptech.glide.util.l.a(!this.d, "You cannot start a recycled Drawable. Ensure thatyou clear any references to the Drawable when clearing the corresponding request.");
        if (this.a.b.f() != 1) goto L6;
    L4:
        invalidateSelf();
        return;
    L6:
        if (this.b == true) goto L9;
        this.b = true;
        this.a.b.t(this);
        goto L4
    }

    private void q() {
        this.b = false;
        this.a.b.u(this);
    }

    @Override // com.hiyo.hgimage.webpanim.webpanim.decoder.n.b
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
        k();
        stop();
        return;
    }

    public ByteBuffer c() {
        return this.a.b.b();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas r6) {
        if (j() == false) goto L6;
        return;
    L6:
        if (this.i == false) goto L8;
        Gravity.apply(119, getIntrinsicWidth(), getIntrinsicHeight(), getBounds(), d());
        this.i = false;
    L8:
        r6.drawBitmap(this.a.b.c(), null, d(), h());
    }

    public Bitmap e() {
        return this.a.b.e();
    }

    public int f() {
        return this.a.b.f();
    }

    public int g() {
        return this.a.b.d();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.a.b.i();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.a.b.m();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -2;
    }

    public int i() {
        return this.a.b.l();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.b;
    }

    boolean j() {
        return this.d;
    }

    public void l() {
        this.d = true;
        this.a.b.a();
    }

    public void m(@NonNull androidx.vectordrawable.graphics.drawable.b r2) {
        if (r2 != null) goto L5;
        return;
    L5:
        if (this.l != null) goto L7;
        this.l = new ArrayList();
    L7:
        this.l.add(r2);
    }

    public void o(int r2) {
        int r0 = -1;
        if (r2 > 0) goto L9;
        if (r2 == (-1)) goto L9;
        if (r2 == 0) goto L9;
        throw new IllegalArgumentException("Loop count must be greater than 0, or equal to LOOP_FOREVER, or equal to LOOP_INTRINSIC");
    L9:
        if (r2 != 0) goto L15;
        int r3 = this.a.b.j();
        if (r3 == 0) goto L14;
        r0 = r3;
    L14:
        this.h = r0;
        return;
    L15:
        this.h = r2;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect r1) {
        super.onBoundsChange(r1);
        this.i = true;
    }

    public boolean r(@NonNull androidx.vectordrawable.graphics.drawable.b r2) {
        List<androidx.vectordrawable.graphics.drawable.b> r0 = this.l;
        if (r0 == null) goto L8;
        if (r2 != null) goto L7;
        return false;
    L7:
        return r0.remove(r2);
    L8:
        return false;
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
    public boolean setVisible(boolean r5, boolean r6) {
        com.hiyo.hgimage.glide.j r0 = RuntimeContextKt.e();
        if (r0 == null) goto L5;
        r0.error("webpanim", "visible " + r5 + " restart " + r6 + " drawable " + this, null);
    L5:
        com.bumptech.glide.util.l.a(!this.d, "Cannot change the visibility of a recycled resource. Ensure that you unset the Drawable from your View before changing the View's visibility.");
        this.f = r5;
        if (r5 == true) goto L9;
        q();
    L12:
        return super.setVisible(r5, r6);
    L9:
        if (this.c == false) goto L12;
        p();
        goto L12
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.c = true;
        n();
        if (this.f == false) goto L6;
        p();
        return;
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.c = false;
        q();
    }
}
