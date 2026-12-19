package com.yy.hiyo.wallet.prop.gift.data.bean;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class b extends c {

    @Nullable
    private final GiftPanelIconInfo a;

    @NotNull
    private final String b;

    @NotNull
    private final String c;

    public b(@Nullable GiftPanelIconInfo r2, @NotNull String r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r3, "rewardPhoto");
        Intrinsics.checkNotNullParameter(r4, "rewardContent");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    @NotNull
    public final String a() {
        return this.c;
    }

    @NotNull
    public final String b() {
        return this.b;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof b) == true) goto L8;
        return false;
    L8:
        b r6 = (b) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r6.c) == true) goto L17;
        return false;
    L17:
        return true;
    }

    @Nullable
    public final GiftPanelIconInfo getIconInfo() {
        return this.a;
    }

    public int hashCode() {
        GiftPanelIconInfo r0 = this.a;
        if (r0 != null) goto L5;
        int r1 = 0;
    L7:
        return (((r1 * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
    L5:
        r1 = r0.hashCode();
        goto L7
    }

    @NotNull
    public String toString() {
        return "ConsumeGuideNotifyInfo(iconInfo=" + this.a + ", rewardPhoto=" + this.b + ", rewardContent=" + this.c + ')';
    }
}
