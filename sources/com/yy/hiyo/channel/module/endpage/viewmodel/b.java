package com.yy.hiyo.channel.module.endpage.viewmodel;

import kotlin.jvm.internal.Intrinsics;
import moneycom.yy.hiyo.proto.EPrizeType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class b {
    private final int a;
    private final long b;
    private final float c;
    private final int d;

    @Nullable
    private final RewardResource e;

    public b(int r1, long r2, float r4, int r5, @Nullable RewardResource r6) {
        this.a = r1;
        this.b = r2;
        this.c = r4;
        this.d = r5;
        this.e = r6;
    }

    public final long a() {
        return this.b;
    }

    @Nullable
    public final RewardResource b() {
        return this.e;
    }

    public final int c() {
        return this.d;
    }

    public final boolean d() {
        if (this.d != EPrizeType.EPrizeMedal.getValue()) goto L5;
    L22:
        return true;
    L5:
        if (this.d == EPrizeType.EPrizeInShow.getValue()) goto L22;
        if (this.d == EPrizeType.EPrizeChatBubble.getValue()) goto L22;
        if (this.d == EPrizeType.EPrizeRoomBgPic.getValue()) goto L22;
        if (this.d == EPrizeType.EPrizeHeadIcon.getValue()) goto L22;
        if (this.d == EPrizeType.EPrizeBigEmoji.getValue()) goto L22;
        RewardResource r0 = this.e;
        if (r0 == null) goto L17;
        Boolean r1 = Boolean.valueOf(r0.isTimeUnit());
    L19:
        if (com.yy.appbase.extension.a.a(r1) == true) goto L22;
        return false;
    L17:
        r1 = null;
        goto L19
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof b) == true) goto L8;
        return false;
    L8:
        b r9 = (b) r8;
        if (this.a == r9.a) goto L12;
        return false;
    L12:
        if (this.b == r9.b) goto L15;
        return false;
    L15:
        if (Float.compare(this.c, r9.c) == 0) goto L18;
        return false;
    L18:
        if (this.d == r9.d) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.e, r9.e) == true) goto L23;
        return false;
    L23:
        return true;
    }

    public int hashCode() {
        int r0 = ((((((this.a * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.b)) * 31) + Float.floatToIntBits(this.c)) * 31) + this.d) * 31;
        RewardResource r1 = this.e;
        if (r1 != null) goto L5;
        int r2 = 0;
    L7:
        return r0 + r2;
    L5:
        r2 = r1.hashCode();
        goto L7
    }

    @NotNull
    public String toString() {
        return "Reward(rewardId=" + this.a + ", amount=" + this.b + ", price=" + this.c + ", type=" + this.d + ", resource=" + this.e + ')';
    }
}
