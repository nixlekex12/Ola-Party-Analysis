package androidx.appcompat.widget;

import android.R;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class k {

    @NonNull
    private final ImageView a;
    private f2 b;
    private f2 c;
    private f2 d;
    private int e;

    public k(@NonNull ImageView r1) {
        this.a = r1;
    }

    private boolean a(@NonNull Drawable r4) {
        if (this.d != null) goto L5;
        this.d = new f2();
    L5:
        f2 r0 = this.d;
        r0.a();
        ColorStateList r1 = androidx.core.widget.k.a(this.a);
        if (r1 == null) goto L8;
        r0.d = true;
        r0.a = r1;
    L8:
        PorterDuff.Mode r2 = androidx.core.widget.k.b(this.a);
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

    private boolean l() {
        int r0 = Build.VERSION.SDK_INT;
        if (r0 > 21) goto L5;
        if (r0 != 21) goto L11;
        return true;
    L11:
        return false;
    L5:
        if (this.b != null) goto L12;
        return false;
    L12:
        return true;
    }

    void b() {
        if (this.a.getDrawable() == null) goto L6;
        this.a.getDrawable().setLevel(this.e);
        return;
    }

    void c() {
        Drawable r0 = this.a.getDrawable();
        if (r0 == null) goto L5;
        k1.b(r0);
    L5:
        if (r0 != null) goto L7;
        return;
    L7:
        if (l() == true) goto L9;
    L11:
        f2 r1 = this.c;
        if (r1 == null) goto L14;
        g.i(r0, r1, this.a.getDrawableState());
        return;
    L14:
        f2 r2 = this.b;
        if (r2 == null) goto L20;
        g.i(r0, r2, this.a.getDrawableState());
        return;
    L20:
        return;
    L9:
        if (a(r0) == false) goto L11;
    }

    ColorStateList d() {
        f2 r0 = this.c;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.a;
    }

    PorterDuff.Mode e() {
        f2 r0 = this.c;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.b;
    }

    boolean f() {
        if ((this.a.getBackground() instanceof RippleDrawable) == false) goto L6;
        return false;
    L6:
        return true;
    }

    public void g(AttributeSet r10, int r11) {
        h2 r0 = h2.v(this.a.getContext(), r10, new int[]{R.attr.src, com.live.party.R.attr.srcCompat, com.live.party.R.attr.tint, com.live.party.R.attr.tintMode}, r11, 0);
        ImageView r2 = this.a;
        ViewCompat.v0(r2, r2.getContext(), new int[]{R.attr.src, com.live.party.R.attr.srcCompat, com.live.party.R.attr.tint, com.live.party.R.attr.tintMode}, r10, r0.r(), r11, 0);
        Drawable r12 = this.a.getDrawable();     // Catch: Throwable -> L20
        if (r12 != null) goto L10;
        int r1 = r0.n(1, -1);     // Catch: Throwable -> L20
        if (r1 == (-1)) goto L10;
        r12 = androidx.appcompat.content.res.a.b(this.a.getContext(), r1);     // Catch: Throwable -> L20
        if (r12 == null) goto L10;
        this.a.setImageDrawable(r12);     // Catch: Throwable -> L20
    L10:
        if (r12 == null) goto L13;
        k1.b(r12);     // Catch: Throwable -> L20
    L13:
        if (r0.s(2) == false) goto L16;
        androidx.core.widget.k.c(this.a, r0.c(2));     // Catch: Throwable -> L20
    L16:
        if (r0.s(3) == false) goto L18;
        androidx.core.widget.k.d(this.a, k1.e(r0.k(3, -1), null));     // Catch: Throwable -> L20
    L18:
        r0.w();
        return;
    L20:
        th = move-exception;
        r0.w();
        throw th;
    }

    void h(@NonNull Drawable r1) {
        this.e = r1.getLevel();
    }

    public void i(int r2) {
        if (r2 == 0) goto L7;
        Drawable r3 = androidx.appcompat.content.res.a.b(this.a.getContext(), r2);
        if (r3 == null) goto L6;
        k1.b(r3);
    L6:
        this.a.setImageDrawable(r3);
    L8:
        c();
        return;
    L7:
        this.a.setImageDrawable(null);
        goto L8
    }

    void j(ColorStateList r2) {
        if (this.c != null) goto L5;
        this.c = new f2();
    L5:
        f2 r0 = this.c;
        r0.a = r2;
        r0.d = true;
        c();
    }

    void k(PorterDuff.Mode r2) {
        if (this.c != null) goto L5;
        this.c = new f2();
    L5:
        f2 r0 = this.c;
        r0.b = r2;
        r0.c = true;
        c();
    }
}
