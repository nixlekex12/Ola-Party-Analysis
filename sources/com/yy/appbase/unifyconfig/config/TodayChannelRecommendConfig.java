package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import com.yy.base.utils.DontProguardClass;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public final class TodayChannelRecommendConfig {

    @SerializedName("period")
    private int period;

    @SerializedName("show_count")
    private int showCount;

    public TodayChannelRecommendConfig() {
        int r0 = 0;
        this(r0, r0, 3, null);
    }

    public TodayChannelRecommendConfig(int r1, int r2) {
        this.showCount = r1;
        this.period = r2;
    }

    public /* synthetic */ TodayChannelRecommendConfig(int r1, int r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = 5;
    L6:
        if ((r3 & 2) == 0) goto L8;
        r2 = 7;
    L8:
        this(r1, r2);
    }

    public static /* synthetic */ TodayChannelRecommendConfig copy$default(TodayChannelRecommendConfig r0, int r1, int r2, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = r0.showCount;
    L6:
        if ((r3 & 2) == 0) goto L9;
        r2 = r0.period;
    L9:
        return r0.copy(r1, r2);
    }

    public final int component1() {
        return this.showCount;
    }

    public final int component2() {
        return this.period;
    }

    @NotNull
    public final TodayChannelRecommendConfig copy(int r2, int r3) {
        return new TodayChannelRecommendConfig(r2, r3);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof TodayChannelRecommendConfig) == true) goto L8;
        return false;
    L8:
        TodayChannelRecommendConfig r6 = (TodayChannelRecommendConfig) r5;
        if (this.showCount == r6.showCount) goto L12;
        return false;
    L12:
        if (this.period == r6.period) goto L14;
        return false;
    L14:
        return true;
    }

    public final int getPeriod() {
        return this.period;
    }

    public final int getShowCount() {
        return this.showCount;
    }

    public int hashCode() {
        return (this.showCount * 31) + this.period;
    }

    public final void setPeriod(int r1) {
        this.period = r1;
    }

    public final void setShowCount(int r1) {
        this.showCount = r1;
    }

    @NotNull
    public String toString() {
        return "TodayChannelRecommendConfig(showCount=" + this.showCount + ", period=" + this.period + ')';
    }
}
