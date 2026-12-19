package com.yy.appbase.unifyconfig.config;

import androidx.annotation.Keep;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public final class RevenueSdkConfigData {
    private final boolean orderReportFilter;
    private final boolean paymentFailureRetries;

    @NotNull
    private final Map<String, Float> reportSamplingRate;
    private final boolean sdkGiftCache;
    private final boolean setProfileId;
    private final boolean visibleHotPropsOnly;

    public RevenueSdkConfigData() {
        this(false, null, false, false, false, false, 63, null);
    }

    public RevenueSdkConfigData(boolean r2, @NotNull Map<String, Float> r3, boolean r4, boolean r5, boolean r6, boolean r7) {
        Intrinsics.checkNotNullParameter(r3, "reportSamplingRate");
        this.paymentFailureRetries = r2;
        this.reportSamplingRate = r3;
        this.visibleHotPropsOnly = r4;
        this.orderReportFilter = r5;
        this.sdkGiftCache = r6;
        this.setProfileId = r7;
    }

    public /* synthetic */ RevenueSdkConfigData(boolean r6, Map r7, boolean r8, boolean r9, boolean r10, boolean r11, int r12, DefaultConstructorMarker r13) {
        if ((r12 & 1) == 0) goto L5;
        boolean r14 = false;
    L7:
        if ((r12 & 2) == 0) goto L9;
        r7 = kotlin.collections.j0.h();
    L9:
        Map r1 = r7;
        if ((r12 & 4) == 0) goto L12;
        boolean r2 = false;
    L14:
        if ((r12 & 8) == 0) goto L16;
        boolean r3 = false;
    L18:
        if ((r12 & 16) == 0) goto L20;
        boolean r4 = false;
    L22:
        if ((r12 & 32) == 0) goto L24;
        boolean r15 = false;
    L25:
        this(r14, r1, r2, r3, r4, r15);
        return;
    L24:
        r15 = r11;
        goto L25
    L20:
        r4 = r10;
        goto L22
    L16:
        r3 = r9;
        goto L18
    L12:
        r2 = r8;
        goto L14
    L5:
        r14 = r6;
        goto L7
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RevenueSdkConfigData copy$default(RevenueSdkConfigData r4, boolean r5, Map r6, boolean r7, boolean r8, boolean r9, boolean r10, int r11, Object r12) {
        if ((r11 & 1) == 0) goto L6;
        r5 = r4.paymentFailureRetries;
    L6:
        if ((r11 & 2) == 0) goto L8;
        r6 = r4.reportSamplingRate;
    L8:
        Map r13 = r6;
        if ((r11 & 4) == 0) goto L11;
        r7 = r4.visibleHotPropsOnly;
    L11:
        boolean r0 = r7;
        if ((r11 & 8) == 0) goto L14;
        r8 = r4.orderReportFilter;
    L14:
        boolean r1 = r8;
        if ((r11 & 16) == 0) goto L17;
        r9 = r4.sdkGiftCache;
    L17:
        boolean r2 = r9;
        if ((r11 & 32) == 0) goto L20;
        r10 = r4.setProfileId;
    L20:
        boolean r14 = r5;
        return r4.copy(r14, r13, r0, r1, r2, r10);
    }

    public final boolean component1() {
        return this.paymentFailureRetries;
    }

    @NotNull
    public final Map<String, Float> component2() {
        return this.reportSamplingRate;
    }

    public final boolean component3() {
        return this.visibleHotPropsOnly;
    }

    public final boolean component4() {
        return this.orderReportFilter;
    }

    public final boolean component5() {
        return this.sdkGiftCache;
    }

    public final boolean component6() {
        return this.setProfileId;
    }

    @NotNull
    public final RevenueSdkConfigData copy(boolean r9, @NotNull Map<String, Float> r10, boolean r11, boolean r12, boolean r13, boolean r14) {
        Intrinsics.checkNotNullParameter(r10, "reportSamplingRate");
        return new RevenueSdkConfigData(r9, r10, r11, r12, r13, r14);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof RevenueSdkConfigData) == true) goto L8;
        return false;
    L8:
        RevenueSdkConfigData r6 = (RevenueSdkConfigData) r5;
        if (this.paymentFailureRetries == r6.paymentFailureRetries) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.reportSamplingRate, r6.reportSamplingRate) == true) goto L15;
        return false;
    L15:
        if (this.visibleHotPropsOnly == r6.visibleHotPropsOnly) goto L18;
        return false;
    L18:
        if (this.orderReportFilter == r6.orderReportFilter) goto L21;
        return false;
    L21:
        if (this.sdkGiftCache == r6.sdkGiftCache) goto L24;
        return false;
    L24:
        if (this.setProfileId == r6.setProfileId) goto L26;
        return false;
    L26:
        return true;
    }

    public final boolean getOrderReportFilter() {
        return this.orderReportFilter;
    }

    public final boolean getPaymentFailureRetries() {
        return this.paymentFailureRetries;
    }

    @NotNull
    public final Map<String, Float> getReportSamplingRate() {
        return this.reportSamplingRate;
    }

    public final boolean getSdkGiftCache() {
        return this.sdkGiftCache;
    }

    public final boolean getSetProfileId() {
        return this.setProfileId;
    }

    public final boolean getVisibleHotPropsOnly() {
        return this.visibleHotPropsOnly;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v11, types: [int] */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r0v9, types: [int] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v5, types: [int] */
    /* JADX WARN: Type inference failed for: r2v7, types: [int] */
    /* JADX WARN: Type inference failed for: r2v9 */
    public int hashCode() {
        boolean r0 = this.paymentFailureRetries;
        ?? r1 = 1;
        ?? r2 = r0;
        if (r0 == false) goto L5;
        r2 = 1;
    L5:
        int r3 = ((r2 * 31) + this.reportSamplingRate.hashCode()) * 31;
        boolean r4 = this.visibleHotPropsOnly;
        ?? r5 = r4;
        if (r4 == false) goto L8;
        r5 = 1;
    L8:
        int r6 = (r3 + r5) * 31;
        boolean r7 = this.orderReportFilter;
        ?? r8 = r7;
        if (r7 == false) goto L11;
        r8 = 1;
    L11:
        int r9 = (r6 + r8) * 31;
        boolean r10 = this.sdkGiftCache;
        ?? r11 = r10;
        if (r10 == false) goto L14;
        r11 = 1;
    L14:
        int r12 = (r9 + r11) * 31;
        boolean r13 = this.setProfileId;
        if (r13 == true) goto L19;
        r1 = r13;
    L19:
        return r12 + r1;
    }

    @NotNull
    public String toString() {
        return "RevenueSdkConfigData(paymentFailureRetries=" + this.paymentFailureRetries + ", reportSamplingRate=" + this.reportSamplingRate + ", visibleHotPropsOnly=" + this.visibleHotPropsOnly + ", orderReportFilter=" + this.orderReportFilter + ", sdkGiftCache=" + this.sdkGiftCache + ", setProfileId=" + this.setProfileId + ')';
    }
}
