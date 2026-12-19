package com.yy.hiyo.wallet.prop.gift.ui.bigeffect;

import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class l {

    @NotNull
    private final String a;

    @NotNull
    private final String b;

    @NotNull
    private final String c;

    @NotNull
    private final GiftItemInfo.ReplaceConfig d;

    public l(@NotNull String r2, @NotNull String r3, @NotNull String r4, @NotNull GiftItemInfo.ReplaceConfig r5) {
        Intrinsics.checkNotNullParameter(r2, "giftVideoUrl");
        Intrinsics.checkNotNullParameter(r3, "giftVideoSize");
        Intrinsics.checkNotNullParameter(r4, "repleaceSvga");
        Intrinsics.checkNotNullParameter(r5, "replaceConfig");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
    }

    @NotNull
    public final String a() {
        return this.b;
    }

    @NotNull
    public final String b() {
        return this.a;
    }

    @NotNull
    public final GiftItemInfo.ReplaceConfig c() {
        return this.d;
    }

    @NotNull
    public final String d() {
        return this.c;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof l) == true) goto L8;
        return false;
    L8:
        l r6 = (l) r5;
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
        return "GiftVideoInfo(giftVideoUrl=" + this.a + ", giftVideoSize=" + this.b + ", repleaceSvga=" + this.c + ", replaceConfig=" + this.d + ')';
    }
}
