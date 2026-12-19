package androidx.appcompat.widget;

import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityManager;
import androidx.annotation.RestrictTo;
import androidx.core.view.ViewCompat;
import androidx.core.view.y2;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
class m2 implements View.OnLongClickListener, View.OnHoverListener, View.OnAttachStateChangeListener {
    private static m2 k;
    private static m2 l;
    private final View a;
    private final CharSequence b;
    private final int c;
    private final Runnable d;
    private final Runnable f;
    private int g;
    private int h;
    private n2 i;
    private boolean j;

    class a implements Runnable {
        final /* synthetic */ m2 a;

        a(m2 r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.g(false);
        }
    }

    class b implements Runnable {
        final /* synthetic */ m2 a;

        b(m2 r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.c();
        }
    }

    private m2(View r2, CharSequence r3) {
        this.d = new a(this);
        this.f = new b(this);
        this.a = r2;
        this.b = r3;
        this.c = y2.c(ViewConfiguration.get(r2.getContext()));
        b();
        r2.setOnLongClickListener(this);
        r2.setOnHoverListener(this);
    }

    private void a() {
        this.a.removeCallbacks(this.d);
    }

    private void b() {
        this.g = Integer.MAX_VALUE;
        this.h = Integer.MAX_VALUE;
    }

    private void d() {
        this.a.postDelayed(this.d, ViewConfiguration.getLongPressTimeout());
    }

    private static void e(m2 r1) {
        m2 r0 = k;
        if (r0 == null) goto L5;
        r0.a();
    L5:
        k = r1;
        if (r1 == null) goto L9;
        r1.d();
        return;
    }

    public static void f(View r2, CharSequence r3) {
        m2 r0 = k;
        if (r0 == null) goto L8;
        if (r0.a != r2) goto L8;
        e(null);
    L8:
        if (TextUtils.isEmpty(r3) == false) goto L15;
        m2 r4 = l;
        if (r4 != null) goto L12;
    L14:
        r2.setOnLongClickListener(null);
        r2.setLongClickable(false);
        r2.setOnHoverListener(null);
        return;
    L12:
        if (r4.a != r2) goto L14;
        r4.c();
        goto L14
    L15:
        new m2(r2, r3);
    }

    private boolean h(MotionEvent r4) {
        int r0 = (int) r4.getX();
        int r5 = (int) r4.getY();
        if (Math.abs(r0 - this.g) <= this.c) goto L5;
    L8:
        this.g = r0;
        this.h = r5;
        return true;
    L5:
        if (Math.abs(r5 - this.h) > this.c) goto L8;
        return false;
    }

    void c() {
        if (l != this) goto L9;
        l = null;
        n2 r0 = this.i;
        if (r0 == null) goto L7;
        r0.c();
        this.i = null;
        b();
        this.a.removeOnAttachStateChangeListener(this);
        goto L9
    L7:
        Log.e("TooltipCompatHandler", "sActiveHandler.mPopup == null");
    L9:
        if (k != this) goto L11;
        e(null);
    L11:
        this.a.removeCallbacks(this.f);
    }

    void g(boolean r8) {
        if (ViewCompat.a0(this.a) == true) goto L5;
        return;
    L5:
        e(null);
        m2 r0 = l;
        if (r0 == null) goto L8;
        r0.c();
    L8:
        l = this;
        this.j = r8;
        n2 r1 = new n2(this.a.getContext());
        this.i = r1;
        r1.e(this.a, this.g, this.h, this.j, this.b);
        this.a.addOnAttachStateChangeListener(this);
        if (this.j == false) goto L12;
        long r2 = 2500;
    L16:
        this.a.removeCallbacks(this.f);
        this.a.postDelayed(this.f, r2);
        return;
    L12:
        if ((ViewCompat.U(this.a) & 1) != 1) goto L14;
        long r3 = 3000;
    L15:
        r2 = r3 - ((long) ViewConfiguration.getLongPressTimeout());
        goto L16
    L14:
        r3 = 15000;
        goto L15
    }

    @Override // android.view.View.OnHoverListener
    public boolean onHover(View r3, MotionEvent r4) {
        if (this.i != null) goto L5;
    L7:
        AccessibilityManager r5 = (AccessibilityManager) this.a.getContext().getSystemService("accessibility");
        if (r5.isEnabled() == true) goto L10;
    L12:
        int r6 = r4.getAction();
        if (r6 == 7) goto L19;
        if (r6 != 10) goto L25;
        b();
        c();
    L25:
        return false;
    L19:
        if (this.a.isEnabled() == false) goto L25;
        if (this.i != null) goto L25;
        if (h(r4) == false) goto L25;
        e(this);
        goto L25
    L10:
        if (r5.isTouchExplorationEnabled() == false) goto L12;
        return false;
    L5:
        if (this.j == false) goto L7;
        return false;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View r2) {
        this.g = r2.getWidth() / 2;
        this.h = r2.getHeight() / 2;
        g(true);
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View r1) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View r1) {
        c();
    }
}
