package androidx.appcompat.widget;

import android.R;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes.dex */
class g0 extends d0 {
    private final SeekBar d;
    private Drawable e;
    private ColorStateList f;
    private PorterDuff.Mode g;
    private boolean h;
    private boolean i;

    g0(SeekBar r1) {
        super(r1);
        this.d = r1;
    }

    private void f() {
        Drawable r0 = this.e;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.h == false) goto L7;
    L8:
        Drawable r1 = androidx.core.graphics.drawable.a.r(r0.mutate());
        this.e = r1;
        if (this.h == false) goto L12;
        androidx.core.graphics.drawable.a.o(r1, this.f);
    L12:
        if (this.i == false) goto L15;
        androidx.core.graphics.drawable.a.p(this.e, this.g);
    L15:
        if (this.e.isStateful() == false) goto L20;
        this.e.setState(this.d.getDrawableState());
        return;
    L20:
        return;
    L7:
        if (this.i == true) goto L8;
    }

    @Override // androidx.appcompat.widget.d0
    void c(AttributeSet r12, int r13) {
        super.c(r12, r13);
        h2 r0 = h2.v(this.d.getContext(), r12, new int[]{R.attr.thumb, com.live.party.R.attr.tickMark, com.live.party.R.attr.tickMarkTint, com.live.party.R.attr.tickMarkTintMode}, r13, 0);
        SeekBar r4 = this.d;
        ViewCompat.v0(r4, r4.getContext(), new int[]{R.attr.thumb, com.live.party.R.attr.tickMark, com.live.party.R.attr.tickMarkTint, com.live.party.R.attr.tickMarkTintMode}, r12, r0.r(), r13, 0);
        Drawable r14 = r0.h(0);
        if (r14 == null) goto L5;
        this.d.setThumb(r14);
    L5:
        j(r0.g(1));
        if (r0.s(3) == false) goto L9;
        this.g = k1.e(r0.k(3, -1), this.g);
        this.i = true;
    L9:
        if (r0.s(2) == false) goto L11;
        this.f = r0.c(2);
        this.h = true;
    L11:
        r0.w();
        f();
    }

    void g(Canvas r7) {
        if (this.e == null) goto L18;
        int r0 = this.d.getMax();
        int r1 = 1;
        if (r0 <= 1) goto L19;
        int r2 = this.e.getIntrinsicWidth();
        int r3 = this.e.getIntrinsicHeight();
        if (r2 < 0) goto L9;
        int r4 = r2 / 2;
    L10:
        if (r3 < 0) goto L12;
        r1 = r3 / 2;
    L12:
        this.e.setBounds(-r4, -r1, r4, r1);
        float r5 = ((this.d.getWidth() - this.d.getPaddingLeft()) - this.d.getPaddingRight()) / r0;
        int r6 = r7.save();
        r7.translate(this.d.getPaddingLeft(), this.d.getHeight() / 2);
        int r8 = 0;
    L13:
        if (r8 > r0) goto L15;
        this.e.draw(r7);
        r7.translate(r5, 0.0f);
        r8 = r8 + 1;
        goto L13
    L15:
        r7.restoreToCount(r6);
        return;
    L9:
        r4 = 1;
        goto L10
    L19:
        return;
    }

    void h() {
        Drawable r0 = this.e;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isStateful() == true) goto L7;
        return;
    L7:
        if (r0.setState(this.d.getDrawableState()) == false) goto L12;
        this.d.invalidateDrawable(r0);
        return;
    }

    void i() {
        Drawable r0 = this.e;
        if (r0 == null) goto L6;
        r0.jumpToCurrentState();
        return;
    }

    void j(@Nullable Drawable r3) {
        Drawable r0 = this.e;
        if (r0 == null) goto L5;
        r0.setCallback(null);
    L5:
        this.e = r3;
        if (r3 == null) goto L11;
        r3.setCallback(this.d);
        androidx.core.graphics.drawable.a.m(r3, ViewCompat.G(this.d));
        if (r3.isStateful() == false) goto L10;
        r3.setState(this.d.getDrawableState());
    L10:
        f();
    L11:
        this.d.invalidate();
    }
}
