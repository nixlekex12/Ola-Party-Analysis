package com.yy.appbase.unifyconfig.config;

import androidx.annotation.Keep;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public final class HiidoSdkConfigData {

    @NotNull
    private final String backupReportHost;

    @NotNull
    private final String reportHost;
    private final boolean requestTrustAllCerts;

    public HiidoSdkConfigData() {
        this(false, null, null, 7, null);
    }

    public HiidoSdkConfigData(boolean r2, @NotNull String r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r3, "reportHost");
        Intrinsics.checkNotNullParameter(r4, "backupReportHost");
        this.requestTrustAllCerts = r2;
        this.reportHost = r3;
        this.backupReportHost = r4;
    }

    public /* synthetic */ HiidoSdkConfigData(boolean r2, String r3, String r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 1) == 0) goto L6;
        r2 = true;
    L6:
        if ((r5 & 2) == 0) goto L9;
        r3 = "";
    L9:
        if ((r5 & 4) == 0) goto L11;
        r4 = "";
    L11:
        this(r2, r3, r4);
    }

    public static /* synthetic */ HiidoSdkConfigData copy$default(HiidoSdkConfigData r0, boolean r1, String r2, String r3, int r4, Object r5) {
        if ((r4 & 1) == 0) goto L6;
        r1 = r0.requestTrustAllCerts;
    L6:
        if ((r4 & 2) == 0) goto L9;
        r2 = r0.reportHost;
    L9:
        if ((r4 & 4) == 0) goto L12;
        r3 = r0.backupReportHost;
    L12:
        return r0.copy(r1, r2, r3);
    }

    public final boolean component1() {
        return this.requestTrustAllCerts;
    }

    @NotNull
    public final String component2() {
        return this.reportHost;
    }

    @NotNull
    public final String component3() {
        return this.backupReportHost;
    }

    @NotNull
    public final HiidoSdkConfigData copy(boolean r2, @NotNull String r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r3, "reportHost");
        Intrinsics.checkNotNullParameter(r4, "backupReportHost");
        return new HiidoSdkConfigData(r2, r3, r4);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof HiidoSdkConfigData) == true) goto L8;
        return false;
    L8:
        HiidoSdkConfigData r6 = (HiidoSdkConfigData) r5;
        if (this.requestTrustAllCerts == r6.requestTrustAllCerts) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.reportHost, r6.reportHost) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.backupReportHost, r6.backupReportHost) == true) goto L17;
        return false;
    L17:
        return true;
    }

    @NotNull
    public final String getBackupReportHost() {
        return this.backupReportHost;
    }

    @NotNull
    public final String getReportHost() {
        return this.reportHost;
    }

    public final boolean getRequestTrustAllCerts() {
        return this.requestTrustAllCerts;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    public int hashCode() {
        boolean r0 = this.requestTrustAllCerts;
        ?? r1 = r0;
        if (r0 == false) goto L6;
        r1 = 1;
    L6:
        return (((r1 * 31) + this.reportHost.hashCode()) * 31) + this.backupReportHost.hashCode();
    }

    @NotNull
    public String toString() {
        return "HiidoSdkConfigData(requestTrustAllCerts=" + this.requestTrustAllCerts + ", reportHost=" + this.reportHost + ", backupReportHost=" + this.backupReportHost + ')';
    }
}
