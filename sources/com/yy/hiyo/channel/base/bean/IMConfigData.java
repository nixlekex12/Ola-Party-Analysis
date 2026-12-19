package com.yy.hiyo.channel.base.bean;

import com.google.gson.annotations.SerializedName;
import com.yy.base.utils.DontProguardClass;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@DontProguardClass
public final class IMConfigData {

    @NotNull
    private final IMReportData report;

    @SerializedName("shareSmallCallNeedPush")
    private final boolean shareSmallCallNeedPush;

    public IMConfigData(@NotNull IMReportData r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "report");
        this.report = r2;
        this.shareSmallCallNeedPush = r3;
    }

    public /* synthetic */ IMConfigData(IMReportData r1, boolean r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = true;
    L5:
        this(r1, r2);
    }

    public static /* synthetic */ IMConfigData copy$default(IMConfigData r0, IMReportData r1, boolean r2, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = r0.report;
    L6:
        if ((r3 & 2) == 0) goto L9;
        r2 = r0.shareSmallCallNeedPush;
    L9:
        return r0.copy(r1, r2);
    }

    @NotNull
    public final IMReportData component1() {
        return this.report;
    }

    public final boolean component2() {
        return this.shareSmallCallNeedPush;
    }

    @NotNull
    public final IMConfigData copy(@NotNull IMReportData r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "report");
        return new IMConfigData(r2, r3);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof IMConfigData) == true) goto L8;
        return false;
    L8:
        IMConfigData r6 = (IMConfigData) r5;
        if (Intrinsics.c(this.report, r6.report) == true) goto L12;
        return false;
    L12:
        if (this.shareSmallCallNeedPush == r6.shareSmallCallNeedPush) goto L14;
        return false;
    L14:
        return true;
    }

    @NotNull
    public final IMReportData getReport() {
        return this.report;
    }

    public final boolean getShareSmallCallNeedPush() {
        return this.shareSmallCallNeedPush;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    public int hashCode() {
        int r0 = this.report.hashCode() * 31;
        boolean r1 = this.shareSmallCallNeedPush;
        ?? r2 = r1;
        if (r1 == false) goto L6;
        r2 = 1;
    L6:
        return r0 + r2;
    }

    @NotNull
    public String toString() {
        return "IMConfigData(report=" + this.report + ", shareSmallCallNeedPush=" + this.shareSmallCallNeedPush + ')';
    }
}
