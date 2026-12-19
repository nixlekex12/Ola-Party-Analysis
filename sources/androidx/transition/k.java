package androidx.transition;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.live.party.R;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"ViewConstructor"})
class k extends ViewGroup implements h {
    ViewGroup a;
    View b;
    final View c;
    int d;

    @Nullable
    private Matrix f;
    private final ViewTreeObserver.OnPreDrawListener g;

    class a implements ViewTreeObserver.OnPreDrawListener {
        final /* synthetic */ k a;

        a(k r1) {
            this.a = r1;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            ViewCompat.o0(this.a);
            k r0 = this.a;
            ViewGroup r1 = r0.a;
            if (r1 == null) goto L9;
            View r2 = r0.b;
            if (r2 == null) goto L10;
            r1.endViewTransition(r2);
            ViewCompat.o0(this.a.a);
            k r3 = this.a;
            r3.a = null;
            r3.b = null;
            return true;
        L10:
            return true;
        L9:
            return true;
        }
    }

    k(View r2) {
        super(r2.getContext());
        this.g = new a(this);
        this.c = r2;
        setWillNotDraw(false);
        setLayerType(2, null);
    }

    static k b(View r4, ViewGroup r5, Matrix r6) {
        if ((r4.getParent() instanceof ViewGroup) == false) goto L22;
        i r0 = i.b(r5);
        k r1 = e(r4);
        int r2 = 0;
        if (r1 == null) goto L9;
        i r3 = (i) r1.getParent();
        if (r3 == r0) goto L9;
        r2 = r1.d;
        r3.removeView(r1);
        r1 = null;
    L9:
        if (r1 != null) goto L17;
        if (r6 != null) goto L12;
        r6 = new Matrix();
        c(r4, r5, r6);
    L12:
        r1 = new k(r4);
        r1.h(r6);
        if (r0 != null) goto L15;
        r0 = new i(r5);
    L16:
        d(r5, r0);
        d(r5, r1);
        r0.a(r1);
        r1.d = r2;
    L19:
        r1.d++;
        return r1;
    L15:
        r0.g();
        goto L16
    L17:
        if (r6 == null) goto L19;
        r1.h(r6);
        goto L19
    L22:
        throw new IllegalArgumentException("Ghosted views must be parented by a ViewGroup");
    }

    static void c(View r1, ViewGroup r2, Matrix r3) {
        ViewGroup r4 = (ViewGroup) r1.getParent();
        r3.reset();
        l0.j(r4, r3);
        r3.preTranslate(-r4.getScrollX(), -r4.getScrollY());
        l0.k(r2, r3);
    }

    static void d(View r4, View r5) {
        l0.g(r5, r5.getLeft(), r5.getTop(), r5.getLeft() + r4.getWidth(), r5.getTop() + r4.getHeight());
    }

    static k e(View r1) {
        return (k) r1.getTag(R.id.ghost_view);
    }

    static void f(View r1) {
        k r2 = e(r1);
        if (r2 == null) goto L8;
        int r0 = r2.d - 1;
        r2.d = r0;
        if (r0 > 0) goto L9;
        ((i) r2.getParent()).removeView(r2);
        return;
    L9:
        return;
    }

    static void g(@NonNull View r1, @Nullable k r2) {
        r1.setTag(R.id.ghost_view, r2);
    }

    @Override // androidx.transition.h
    public void a(ViewGroup r1, View r2) {
        this.a = r1;
        this.b = r2;
    }

    void h(@NonNull Matrix r1) {
        this.f = r1;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        g(this.c, this);
        this.c.getViewTreeObserver().addOnPreDrawListener(this.g);
        l0.i(this.c, 4);
        if (this.c.getParent() == null) goto L6;
        ((View) this.c.getParent()).invalidate();
        return;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        this.c.getViewTreeObserver().removeOnPreDrawListener(this.g);
        l0.i(this.c, 0);
        g(this.c, null);
        if (this.c.getParent() == null) goto L5;
        ((View) this.c.getParent()).invalidate();
    L5:
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onDraw(Canvas r5) {
        d.a(r5, true);
        r5.setMatrix(this.f);
        l0.i(this.c, 0);
        this.c.invalidate();
        l0.i(this.c, 4);
        drawChild(r5, this.c, getDrawingTime());
        d.a(r5, false);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
    }

    @Override // android.view.View, androidx.transition.h
    public void setVisibility(int r2) {
        super.setVisibility(r2);
        if (e(this.c) != this) goto L9;
        if (r2 != 0) goto L6;
        int r3 = 4;
    L7:
        l0.i(this.c, r3);
        return;
    L6:
        r3 = 0;
        goto L7
    }
}
