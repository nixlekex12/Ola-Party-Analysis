package com.duowan.hiyo.dress.innner.business.mall.panels;

import android.view.View;
import com.duowan.hiyo.dress.innner.service.MallBaseItem;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    @NotNull
    private final View a;

    @NotNull
    private final MallBaseItem b;

    public a(@NotNull View r2, @NotNull MallBaseItem r3) {
        Intrinsics.checkNotNullParameter(r2, "anchor");
        Intrinsics.checkNotNullParameter(r3, "item");
        this.a = r2;
        this.b = r3;
    }

    @NotNull
    public final View a() {
        return this.a;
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
        return "AnchorViewData(anchor=" + this.a + ", item=" + this.b + ')';
    }
}
