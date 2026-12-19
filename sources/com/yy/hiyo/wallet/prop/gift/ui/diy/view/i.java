package com.yy.hiyo.wallet.prop.gift.ui.diy.view;

import com.opensource.svgaplayer.z;
import com.yy.mobile.framework.revenuesdk.gift.callbackresult.GetPropsPartsResult;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class i {

    @NotNull
    private GetPropsPartsResult.PropsPart a;

    @Nullable
    private com.yy.hiyo.wallet.prop.gift.ui.diy.bean.d b;

    @Nullable
    private final List<String> c;

    @Nullable
    private z d;

    public i(@NotNull GetPropsPartsResult.PropsPart r2, @Nullable com.yy.hiyo.wallet.prop.gift.ui.diy.bean.d r3, @Nullable List<String> r4, @Nullable z r5) {
        Intrinsics.checkNotNullParameter(r2, "part");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
    }

    @Nullable
    public final z a() {
        return this.d;
    }

    @Nullable
    public final com.yy.hiyo.wallet.prop.gift.ui.diy.bean.d b() {
        return this.b;
    }

    @Nullable
    public final List<String> c() {
        return this.c;
    }

    @NotNull
    public final GetPropsPartsResult.PropsPart d() {
        return this.a;
    }

    public final void e(@Nullable z r1) {
        this.d = r1;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof i) == true) goto L8;
        return false;
    L8:
        i r6 = (i) r5;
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
        int r0 = this.a.hashCode() * 31;
        com.yy.hiyo.wallet.prop.gift.ui.diy.bean.d r1 = this.b;
        int r2 = 0;
        if (r1 != null) goto L5;
        int r3 = 0;
    L6:
        int r4 = (r0 + r3) * 31;
        List<String> r5 = this.c;
        if (r5 != null) goto L9;
        int r6 = 0;
    L10:
        int r7 = (r4 + r6) * 31;
        z r8 = this.d;
        if (r8 == null) goto L15;
        r2 = r8.hashCode();
    L15:
        return r7 + r2;
    L9:
        r6 = r5.hashCode();
        goto L10
    L5:
        r3 = r1.hashCode();
        goto L6
    }

    @NotNull
    public String toString() {
        return "PropsPartUiCache(part=" + this.a + ", expand=" + this.b + ", keyList=" + this.c + ", entity=" + this.d + ')';
    }
}
