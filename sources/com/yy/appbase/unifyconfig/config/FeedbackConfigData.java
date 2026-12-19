package com.yy.appbase.unifyconfig.config;

import androidx.annotation.Keep;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public final class FeedbackConfigData {
    private final boolean allowReduceZip;
    private final boolean asyncUploadZip;
    private final boolean enableSdk;

    public FeedbackConfigData() {
        this(false, false, false, 7, null);
    }

    public FeedbackConfigData(boolean r1, boolean r2, boolean r3) {
        this.enableSdk = r1;
        this.asyncUploadZip = r2;
        this.allowReduceZip = r3;
    }

    public /* synthetic */ FeedbackConfigData(boolean r2, boolean r3, boolean r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 1) == 0) goto L6;
        r2 = true;
    L6:
        if ((r5 & 2) == 0) goto L9;
        r3 = true;
    L9:
        if ((r5 & 4) == 0) goto L11;
        r4 = true;
    L11:
        this(r2, r3, r4);
    }

    public static /* synthetic */ FeedbackConfigData copy$default(FeedbackConfigData r0, boolean r1, boolean r2, boolean r3, int r4, Object r5) {
        if ((r4 & 1) == 0) goto L6;
        r1 = r0.enableSdk;
    L6:
        if ((r4 & 2) == 0) goto L9;
        r2 = r0.asyncUploadZip;
    L9:
        if ((r4 & 4) == 0) goto L12;
        r3 = r0.allowReduceZip;
    L12:
        return r0.copy(r1, r2, r3);
    }

    public final boolean component1() {
        return this.enableSdk;
    }

    public final boolean component2() {
        return this.asyncUploadZip;
    }

    public final boolean component3() {
        return this.allowReduceZip;
    }

    @NotNull
    public final FeedbackConfigData copy(boolean r2, boolean r3, boolean r4) {
        return new FeedbackConfigData(r2, r3, r4);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof FeedbackConfigData) == true) goto L8;
        return false;
    L8:
        FeedbackConfigData r6 = (FeedbackConfigData) r5;
        if (this.enableSdk == r6.enableSdk) goto L12;
        return false;
    L12:
        if (this.asyncUploadZip == r6.asyncUploadZip) goto L15;
        return false;
    L15:
        if (this.allowReduceZip == r6.allowReduceZip) goto L17;
        return false;
    L17:
        return true;
    }

    public final boolean getAllowReduceZip() {
        return this.allowReduceZip;
    }

    public final boolean getAsyncUploadZip() {
        return this.asyncUploadZip;
    }

    public final boolean getEnableSdk() {
        return this.enableSdk;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    public int hashCode() {
        boolean r0 = this.enableSdk;
        ?? r1 = 1;
        ?? r2 = r0;
        if (r0 == false) goto L5;
        r2 = 1;
    L5:
        int r3 = r2 * 31;
        boolean r4 = this.asyncUploadZip;
        ?? r5 = r4;
        if (r4 == false) goto L8;
        r5 = 1;
    L8:
        int r6 = (r3 + r5) * 31;
        boolean r7 = this.allowReduceZip;
        if (r7 == true) goto L13;
        r1 = r7;
    L13:
        return r6 + r1;
    }

    @NotNull
    public String toString() {
        return "FeedbackConfigData(enableSdk=" + this.enableSdk + ", asyncUploadZip=" + this.asyncUploadZip + ", allowReduceZip=" + this.allowReduceZip + ')';
    }
}
