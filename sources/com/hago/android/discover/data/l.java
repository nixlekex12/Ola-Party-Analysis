package com.hago.android.discover.data;

import androidx.annotation.StringRes;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class l implements m {

    @NotNull
    private final DiscoverModuleType a;
    private final int b;
    private final int c;

    public l(@NotNull DiscoverModuleType r2, @StringRes int r3, @StringRes int r4) {
        Intrinsics.checkNotNullParameter(r2, "moduleType");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    @NotNull
    public final DiscoverModuleType a() {
        return this.a;
    }

    public final int b() {
        return this.c;
    }

    public final int c() {
        return this.b;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof l) == true) goto L8;
        return false;
    L8:
        l r6 = (l) r5;
        if (this.a == r6.a) goto L12;
        return false;
    L12:
        if (this.b == r6.b) goto L15;
        return false;
    L15:
        if (this.c == r6.c) goto L17;
        return false;
    L17:
        return true;
    }

    public int hashCode() {
        return (((this.a.hashCode() * 31) + this.b) * 31) + this.c;
    }

    @NotNull
    public String toString() {
        return "DiscoverTitleItem(moduleType=" + this.a + ", title=" + this.b + ", moreTxt=" + this.c + ')';
    }
}
