package com.yy.appbase.unifyconfig.config;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public final class GameLoadingNativeAdData {

    @SerializedName("ad_id")
    private final int ad_id;

    @SerializedName("maxShowPerDay")
    private final long maxShowPerDay;

    @SerializedName("pk")
    private final boolean pk;

    @SerializedName("waitSeconds")
    private final long waitSeconds;

    public GameLoadingNativeAdData() {
        this(0, 0, 0, false, 15, null);
    }

    public GameLoadingNativeAdData(int r1, long r2, long r4, boolean r6) {
        this.ad_id = r1;
        this.maxShowPerDay = r2;
        this.waitSeconds = r4;
        this.pk = r6;
    }

    public /* synthetic */ GameLoadingNativeAdData(int r6, long r7, long r9, boolean r11, int r12, DefaultConstructorMarker r13) {
        if ((r12 & 1) == 0) goto L5;
        int r14 = 0;
    L7:
        if ((r12 & 2) == 0) goto L9;
        r7 = 1;
    L9:
        long r1 = r7;
        if ((r12 & 4) == 0) goto L12;
        r9 = 2;
    L12:
        long r3 = r9;
        if ((r12 & 8) == 0) goto L15;
        boolean r15 = false;
    L16:
        this(r14, r1, r3, r15);
        return;
    L15:
        r15 = r11;
        goto L16
    L5:
        r14 = r6;
        goto L7
    }

    public final int getAd_id() {
        return this.ad_id;
    }

    public final long getMaxShowPerDay() {
        return this.maxShowPerDay;
    }

    public final boolean getPk() {
        return this.pk;
    }

    public final long getWaitSeconds() {
        return this.waitSeconds;
    }
}
