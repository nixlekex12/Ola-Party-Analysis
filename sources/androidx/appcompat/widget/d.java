package androidx.appcompat.widget;

import android.R;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes.dex */
class d {

    @NonNull
    private final View a;
    private final g b;
    private int c;
    private f2 d;
    private f2 e;
    private f2 f;

    d(@NonNull View r2) {
        this.c = -1;
        this.a = r2;
        this.b = g.b();
    }

    private boolean a(@NonNull Drawable r4) {
        if (this.f != null) goto L5;
        this.f = new f2();
    L5:
        f2 r0 = this.f;
        r0.a();
        ColorStateList r1 = ViewCompat.w(this.a);
        if (r1 == null) goto L8;
        r0.d = true;
        r0.a = r1;
    L8:
        PorterDuff.Mode r2 = ViewCompat.x(this.a);
        if (r2 == null) goto L12;
        r0.c = true;
        r0.b = r2;
    L12:
        if (r0.d == false) goto L14;
    L18:
        g.i(r4, r0, this.a.getDrawableState());
        return true;
    L14:
        if (r0.c == true) goto L18;
        return false;
    }

    private boolean k() {
        int r0 = Build.VERSION.SDK_INT;
        if (r0 > 21) goto L5;
        if (r0 != 21) goto L11;
        return true;
    L11:
        return false;
    L5:
        if (this.d != null) goto L12;
        return false;
    L12:
        return true;
    }

    void b() {
        Drawable r0 = this.a.getBackground();
        if (r0 != null) goto L5;
        return;
    L5:
        if (k() == true) goto L7;
    L9:
        f2 r1 = this.e;
        if (r1 == null) goto L12;
        g.i(r0, r1, this.a.getDrawableState());
        return;
    L12:
        f2 r2 = this.d;
        if (r2 == null) goto L18;
        g.i(r0, r2, this.a.getDrawableState());
        return;
    L18:
        return;
    L7:
        if (a(r0) == false) goto L9;
    }

    ColorStateList c() {
        f2 r0 = this.e;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.a;
    }

    PorterDuff.Mode d() {
        f2 r0 = this.e;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.b;
    }

    void e(@Nullable AttributeSet r12, int r13) {
        h2 r0 = h2.v(this.a.getContext(), r12, new int[]{R.attr.background, com.live.party.R.attr.backgroundTint, com.live.party.R.attr.backgroundTintMode}, r13, 0);
        View r4 = this.a;
        ViewCompat.v0(r4, r4.getContext(), new int[]{R.attr.background, com.live.party.R.attr.backgroundTint, com.live.party.R.attr.backgroundTintMode}, r12, r0.r(), r13, 0);
    L16:
        th = move-exception;
        r0.w();
        throw th;
    L4:
        if (r0.s(0) == false) goto L9;
        this.c = r0.n(0, -1);     // Catch: Throwable -> L16
        ColorStateList r14 = this.b.f(this.a.getContext(), this.c);     // Catch: Throwable -> L16
        if (r14 == null) goto L9;
        h(r14);     // Catch: Throwable -> L16
    L9:
        if (r0.s(1) == false) goto L12;
        ViewCompat.D0(this.a, r0.c(1));     // Catch: Throwable -> L16
    L12:
        if (r0.s(2) == false) goto L14;
        ViewCompat.E0(this.a, k1.e(r0.k(2, -1), null));     // Catch: Throwable -> L16
    L14:
        r0.w();
    }

    void f(Drawable r1) {
        this.c = -1;
        h(null);
        b();
    }

    void g(int r3) {
        this.c = r3;
        g r0 = this.b;
        if (r0 == null) goto L5;
        ColorStateList r4 = r0.f(this.a.getContext(), r3);
    L6:
        h(r4);
        b();
        return;
    L5:
        r4 = null;
        goto L6
    }

    void h(ColorStateList r2) {
        if (r2 != null) goto L4;
        this.d = null;
    L8:
        b();
        return;
    L4:
        if (this.d != null) goto L6;
        this.d = new f2();
    L6:
        f2 r0 = this.d;
        r0.a = r2;
        r0.d = true;
        goto L8
    }

    void i(ColorStateList r2) {
        if (this.e != null) goto L5;
        this.e = new f2();
    L5:
        f2 r0 = this.e;
        r0.a = r2;
        r0.d = true;
        b();
    }

    void j(PorterDuff.Mode r2) {
        if (this.e != null) goto L5;
        this.e = new f2();
    L5:
        f2 r0 = this.e;
        r0.b = r2;
        r0.c = true;
        b();
    }
}
