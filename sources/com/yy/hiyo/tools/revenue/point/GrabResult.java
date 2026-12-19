package com.yy.hiyo.tools.revenue.point;

import androidx.annotation.Keep;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@Keep
public final class GrabResult {
    private final boolean hasGrab;

    @NotNull
    private final List<GrabReward> rewards;

    public GrabResult(boolean r2, @NotNull List<GrabReward> r3) {
        Intrinsics.checkNotNullParameter(r3, "rewards");
        this.hasGrab = r2;
        this.rewards = r3;
    }

    public /* synthetic */ GrabResult(boolean r1, List r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = r.m();
    L5:
        this(r1, r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GrabResult copy$default(GrabResult r0, boolean r1, List r2, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = r0.hasGrab;
    L6:
        if ((r3 & 2) == 0) goto L9;
        r2 = r0.rewards;
    L9:
        return r0.copy(r1, r2);
    }

    public final boolean component1() {
        return this.hasGrab;
    }

    @NotNull
    public final List<GrabReward> component2() {
        return this.rewards;
    }

    @NotNull
    public final GrabResult copy(boolean r2, @NotNull List<GrabReward> r3) {
        Intrinsics.checkNotNullParameter(r3, "rewards");
        return new GrabResult(r2, r3);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof GrabResult) == true) goto L8;
        return false;
    L8:
        GrabResult r6 = (GrabResult) r5;
        if (this.hasGrab == r6.hasGrab) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.rewards, r6.rewards) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public final boolean getHasGrab() {
        return this.hasGrab;
    }

    @NotNull
    public final List<GrabReward> getRewards() {
        return this.rewards;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    public int hashCode() {
        boolean r0 = this.hasGrab;
        ?? r1 = r0;
        if (r0 == false) goto L6;
        r1 = 1;
    L6:
        return (r1 * 31) + this.rewards.hashCode();
    }

    @NotNull
    public String toString() {
        return "GrabResult(hasGrab=" + this.hasGrab + ", rewards=" + this.rewards + ')';
    }
}
