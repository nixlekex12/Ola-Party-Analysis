package androidx.appcompat.widget;

import android.R;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CheckedTextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
class e {

    @NonNull
    private final CheckedTextView a;
    private ColorStateList b;
    private PorterDuff.Mode c;
    private boolean d;
    private boolean e;
    private boolean f;

    e(@NonNull CheckedTextView r1) {
        this.a = r1;
    }

    void a() {
        Drawable r0 = androidx.core.widget.c.a(this.a);
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.d == false) goto L7;
    L8:
        Drawable r1 = androidx.core.graphics.drawable.a.r(r0).mutate();
        if (this.d == false) goto L12;
        androidx.core.graphics.drawable.a.o(r1, this.b);
    L12:
        if (this.e == false) goto L15;
        androidx.core.graphics.drawable.a.p(r1, this.c);
    L15:
        if (r1.isStateful() == false) goto L17;
        r1.setState(this.a.getDrawableState());
    L17:
        this.a.setCheckMarkDrawable(r1);
        return;
    L7:
        if (this.e == true) goto L8;
    }

    ColorStateList b() {
        return this.b;
    }

    PorterDuff.Mode c() {
        return this.c;
    }

    void d(@Nullable AttributeSet r12, int r13) {
        h2 r0 = h2.v(this.a.getContext(), r12, new int[]{R.attr.checkMark, com.live.party.R.attr.checkMarkCompat, com.live.party.R.attr.checkMarkTint, com.live.party.R.attr.checkMarkTintMode}, r13, 0);
        CheckedTextView r4 = this.a;
        ViewCompat.v0(r4, r4.getContext(), new int[]{R.attr.checkMark, com.live.party.R.attr.checkMarkCompat, com.live.party.R.attr.checkMarkTint, com.live.party.R.attr.checkMarkTintMode}, r12, r0.r(), r13, 0);
        boolean r14 = true;
    L25:
        th = move-exception;
        r0.w();
        throw th;
    L4:
        if (r0.s(1) == false) goto L10;
        int r15 = r0.n(1, 0);     // Catch: Throwable -> L25
        if (r15 == 0) goto L10;
        CheckedTextView r1 = this.a;     // Catch: Resources.NotFoundException -> L9 Throwable -> L25
        r1.setCheckMarkDrawable(androidx.appcompat.content.res.a.b(r1.getContext(), r15));     // Catch: Resources.NotFoundException -> L9 Throwable -> L25
    L11:
        if (r14 == true) goto L18;
        if (r0.s(0) == false) goto L18;
        int r16 = r0.n(0, 0);     // Catch: Throwable -> L25
        if (r16 == 0) goto L18;
        CheckedTextView r17 = this.a;     // Catch: Throwable -> L25
        r17.setCheckMarkDrawable(androidx.appcompat.content.res.a.b(r17.getContext(), r16));     // Catch: Throwable -> L25
    L18:
        if (r0.s(2) == false) goto L21;
        androidx.core.widget.c.b(this.a, r0.c(2));     // Catch: Throwable -> L25
    L21:
        if (r0.s(3) == false) goto L23;
        androidx.core.widget.c.c(this.a, k1.e(r0.k(3, -1), null));     // Catch: Throwable -> L25
    L23:
        r0.w();
        return;
    L10:
        r14 = false;
        goto L11
    }

    void e() {
        if (this.f == false) goto L6;
        this.f = false;
        return;
    L6:
        this.f = true;
        a();
    }

    void f(ColorStateList r1) {
        this.b = r1;
        this.d = true;
        a();
    }

    void g(@Nullable PorterDuff.Mode r1) {
        this.c = r1;
        this.e = true;
        a();
    }
}
