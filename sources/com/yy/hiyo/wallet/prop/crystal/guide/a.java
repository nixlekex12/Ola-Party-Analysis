package com.yy.hiyo.wallet.prop.crystal.guide;

import android.view.View;
import com.yy.hiyo.highlight.shape.HighlightShape;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class a {

    @NotNull
    private final View a;

    @NotNull
    private final HighlightShape b;

    public a(@NotNull View r2, @NotNull HighlightShape r3) {
        Intrinsics.checkNotNullParameter(r2, "highLightView");
        Intrinsics.checkNotNullParameter(r3, "shape");
        this.a = r2;
        this.b = r3;
    }

    @NotNull
    public final View a() {
        return this.a;
    }

    @NotNull
    public final HighlightShape b() {
        return this.b;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof a) == true) goto L8;
        return false;
    L8:
        a r6 = (a) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    @NotNull
    public String toString() {
        return "HighLightViewItem(highLightView=" + this.a + ", shape=" + this.b + ')';
    }
}
