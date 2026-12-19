package com.yy.socialplatform.platform.tiktok.ad;

import android.view.View;
import android.view.ViewGroup;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class a {

    @NotNull
    private final ViewGroup a;

    @NotNull
    private final List<View> b;

    @NotNull
    private final List<View> c;

    @NotNull
    private final View d;

    /* JADX WARN: Multi-variable type inference failed */
    public a(@NotNull ViewGroup r2, @NotNull List<? extends View> r3, @NotNull List<? extends View> r4, @NotNull View r5) {
        Intrinsics.checkNotNullParameter(r2, "adContainer");
        Intrinsics.checkNotNullParameter(r3, "clickViews");
        Intrinsics.checkNotNullParameter(r4, "creativeViews");
        Intrinsics.checkNotNullParameter(r5, "dislikeView");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
    }

    @NotNull
    public final ViewGroup a() {
        return this.a;
    }

    @NotNull
    public final List<View> b() {
        return this.b;
    }

    @NotNull
    public final List<View> c() {
        return this.c;
    }

    @NotNull
    public final View d() {
        return this.d;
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
        if (Intrinsics.c(this.b, r6.b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r6.c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.d, r6.d) == true) goto L20;
        return false;
    L20:
        return true;
    }

    public int hashCode() {
        return (((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode();
    }

    @NotNull
    public String toString() {
        return "AdViewParams(adContainer=" + this.a + ", clickViews=" + this.b + ", creativeViews=" + this.c + ", dislikeView=" + this.d + ')';
    }
}
