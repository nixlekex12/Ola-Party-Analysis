package androidx.appcompat.widget;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public abstract class o1 implements View.OnTouchListener, View.OnAttachStateChangeListener {
    private final float a;
    private final int b;
    private final int c;
    final View d;
    private Runnable f;
    private Runnable g;
    private boolean h;
    private int i;
    private final int[] j;

    private class a implements Runnable {
        final /* synthetic */ o1 a;

        a(o1 r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewParent r0 = this.a.d.getParent();
            if (r0 == null) goto L6;
            r0.requestDisallowInterceptTouchEvent(true);
            return;
        }
    }

    private class b implements Runnable {
        final /* synthetic */ o1 a;

        b(o1 r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.e();
        }
    }

    public o1(View r3) {
        this.j = new int[2];
        this.d = r3;
        r3.setLongClickable(true);
        r3.addOnAttachStateChangeListener(this);
        this.a = ViewConfiguration.get(r3.getContext()).getScaledTouchSlop();
        int r4 = ViewConfiguration.getTapTimeout();
        this.b = r4;
        this.c = (r4 + ViewConfiguration.getLongPressTimeout()) / 2;
    }

    private void a() {
        Runnable r0 = this.g;
        if (r0 == null) goto L5;
        this.d.removeCallbacks(r0);
    L5:
        Runnable r1 = this.f;
        if (r1 == null) goto L9;
        this.d.removeCallbacks(r1);
        return;
    }

    private boolean f(MotionEvent r5) {
        View r0 = this.d;
        androidx.appcompat.view.menu.o r1 = b();
        if (r1 != null) goto L5;
        return false;
    L5:
        if (r1.isShowing() == false) goto L26;
        m1 r2 = (m1) r1.a();
        if (r2 != null) goto L10;
        return false;
    L10:
        if (r2.isShown() == false) goto L27;
        MotionEvent r3 = MotionEvent.obtainNoHistory(r5);
        i(r0, r3);
        j(r2, r3);
        boolean r4 = r2.e(r3, this.i);
        r3.recycle();
        int r6 = r5.getActionMasked();
        if (r6 != 1) goto L15;
    L17:
        boolean r7 = false;
    L18:
        if (r4 == false) goto L24;
        if (r7 == false) goto L25;
        return true;
    L25:
        return false;
    L24:
        return false;
    L15:
        if (r6 == 3) goto L17;
        r7 = true;
        goto L18
    L27:
        return false;
    L26:
        return false;
    }

    private boolean g(MotionEvent r6) {
        View r0 = this.d;
        if (r0.isEnabled() == true) goto L5;
        return false;
    L5:
        int r1 = r6.getActionMasked();
        if (r1 != 0) goto L8;
        this.i = r6.getPointerId(0);
        if (this.f != null) goto L24;
        this.f = new a(this);
    L24:
        r0.postDelayed(this.f, this.b);
        if (this.g != null) goto L27;
        this.g = new b(this);
    L27:
        r0.postDelayed(this.g, this.c);
    L28:
        return false;
    L8:
        if (r1 != 1) goto L10;
    L20:
        a();
        goto L28
    L10:
        if (r1 != 2) goto L12;
        int r2 = r6.findPointerIndex(this.i);
        if (r2 < 0) goto L28;
        if (h(r0, r6.getX(r2), r6.getY(r2), this.a) == true) goto L28;
        a();
        r0.getParent().requestDisallowInterceptTouchEvent(true);
        return true;
    L12:
        if (r1 == 3) goto L20;
        goto L20
    }

    private static boolean h(View r2, float r3, float r4, float r5) {
        float r0 = -r5;
        if (r3 >= r0) goto L5;
    L11:
        return false;
    L5:
        if (r4 < r0) goto L11;
        if (r3 >= ((r2.getRight() - r2.getLeft()) + r5)) goto L11;
        if (r4 >= ((r2.getBottom() - r2.getTop()) + r5)) goto L11;
        return true;
    }

    private boolean i(View r3, MotionEvent r4) {
        int[] r0 = this.j;
        r3.getLocationOnScreen(r0);
        r4.offsetLocation(r0[0], r0[1]);
        return true;
    }

    private boolean j(View r3, MotionEvent r4) {
        int[] r0 = this.j;
        r3.getLocationOnScreen(r0);
        r4.offsetLocation(-r0[0], -r0[1]);
        return true;
    }

    public abstract androidx.appcompat.view.menu.o b();

    protected boolean c() {
        androidx.appcompat.view.menu.o r0 = b();
        if (r0 != null) goto L5;
        return true;
    L5:
        if (r0.isShowing() == true) goto L10;
        r0.show();
        return true;
    L10:
        return true;
    }

    protected boolean d() {
        androidx.appcompat.view.menu.o r0 = b();
        if (r0 != null) goto L5;
        return true;
    L5:
        if (r0.isShowing() == false) goto L10;
        r0.dismiss();
        return true;
    L10:
        return true;
    }

    void e() {
        a();
        View r0 = this.d;
        if (r0.isEnabled() == true) goto L5;
        return;
    L5:
        if (r0.isLongClickable() == false) goto L8;
        return;
    L8:
        if (c() == true) goto L10;
        return;
    L10:
        r0.getParent().requestDisallowInterceptTouchEvent(true);
        long r5 = SystemClock.uptimeMillis();
        MotionEvent r1 = MotionEvent.obtain(r5, r5, 3, 0.0f, 0.0f, 0);
        r0.onTouchEvent(r1);
        r1.recycle();
        this.h = true;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View r11, MotionEvent r12) {
        boolean r13 = this.h;
        if (r13 == false) goto L12;
        if (f(r12) == false) goto L7;
    L10:
        boolean r14 = true;
    L19:
        this.h = r14;
        if (r14 == true) goto L25;
        if (r13 == true) goto L26;
        return false;
    L26:
        return true;
    L25:
        return true;
    L7:
        if (d() == false) goto L10;
        r14 = false;
        goto L19
    L12:
        if (g(r12) == true) goto L14;
    L16:
        r14 = false;
    L17:
        if (r14 == false) goto L19;
        long r4 = SystemClock.uptimeMillis();
        MotionEvent r2 = MotionEvent.obtain(r4, r4, 3, 0.0f, 0.0f, 0);
        this.d.onTouchEvent(r2);
        r2.recycle();
        goto L19
    L14:
        if (c() == false) goto L16;
        r14 = true;
        goto L17
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View r1) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View r2) {
        this.h = false;
        this.i = -1;
        Runnable r3 = this.f;
        if (r3 == null) goto L6;
        this.d.removeCallbacks(r3);
        return;
    }
}
