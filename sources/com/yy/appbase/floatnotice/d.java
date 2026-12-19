package com.yy.appbase.floatnotice;

import android.graphics.drawable.Drawable;
import android.widget.TextView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class d {

    @NotNull
    private final CharSequence a;

    @Nullable
    private Integer b;

    @Nullable
    private Float c;

    @Nullable
    private Drawable d;

    public d(@NotNull CharSequence r2) {
        Intrinsics.checkNotNullParameter(r2, "text");
        this.a = r2;
    }

    @NotNull
    public final CharSequence a() {
        return this.a;
    }

    public final void b(@Nullable Drawable r1) {
        this.d = r1;
    }

    public final void c(@Nullable Integer r1) {
        this.b = r1;
    }

    public final void d(@Nullable Float r1) {
        this.c = r1;
    }

    public final void e(@NotNull TextView r2) {
        Intrinsics.checkNotNullParameter(r2, "tv");
        r2.setText(this.a);
        Integer r0 = this.b;
        if (r0 == null) goto L5;
        r2.setTextColor(r0.intValue());
    L5:
        Float r1 = this.c;
        if (r1 == null) goto L8;
        r2.setTextSize(r1.floatValue());
    L8:
        Drawable r3 = this.d;
        if (r3 == null) goto L12;
        r2.setBackground(r3);
        return;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 == null) goto L8;
        Class<?> r2 = r5.getClass();
    L10:
        if (Intrinsics.c(d.class, r2) == true) goto L12;
        return false;
    L12:
        Intrinsics.f(r5, "null cannot be cast to non-null type com.yy.appbase.floatnotice.TextStyle");
        d r6 = (d) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L16;
        return false;
    L16:
        if (Intrinsics.c(this.b, r6.b) == true) goto L19;
        return false;
    L19:
        if (Intrinsics.b(this.c, r6.c) == true) goto L22;
        return false;
    L22:
        if (Intrinsics.c(this.d, r6.d) == true) goto L24;
        return false;
    L24:
        return true;
    L8:
        r2 = null;
        goto L10
    }

    public int hashCode() {
        int r0 = this.a.hashCode() * 31;
        Integer r1 = this.b;
        int r2 = 0;
        if (r1 == null) goto L5;
        int r3 = r1.intValue();
    L6:
        int r4 = (r0 + r3) * 31;
        Float r5 = this.c;
        if (r5 == null) goto L9;
        int r6 = r5.hashCode();
    L10:
        int r7 = (r4 + r6) * 31;
        Drawable r8 = this.d;
        if (r8 == null) goto L14;
        r2 = r8.hashCode();
    L14:
        return r7 + r2;
    L9:
        r6 = 0;
        goto L10
    L5:
        r3 = 0;
        goto L6
    }
}
