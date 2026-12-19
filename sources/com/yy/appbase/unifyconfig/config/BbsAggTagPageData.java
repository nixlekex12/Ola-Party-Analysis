package com.yy.appbase.unifyconfig.config;

import androidx.annotation.Keep;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public final class BbsAggTagPageData {

    @Nullable
    private final List<String> appEntryCountry;

    /* JADX WARN: Multi-variable type inference failed */
    public BbsAggTagPageData() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public BbsAggTagPageData(@Nullable List<String> r1) {
        this.appEntryCountry = r1;
    }

    public /* synthetic */ BbsAggTagPageData(List r1, int r2, DefaultConstructorMarker r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = null;
    L5:
        this(r1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BbsAggTagPageData copy$default(BbsAggTagPageData r0, List r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L6;
        r1 = r0.appEntryCountry;
    L6:
        return r0.copy(r1);
    }

    @Nullable
    public final List<String> component1() {
        return this.appEntryCountry;
    }

    @NotNull
    public final BbsAggTagPageData copy(@Nullable List<String> r2) {
        return new BbsAggTagPageData(r2);
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof BbsAggTagPageData) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.appEntryCountry, ((BbsAggTagPageData) r4).appEntryCountry) == true) goto L11;
        return false;
    L11:
        return true;
    }

    @Nullable
    public final List<String> getAppEntryCountry() {
        return this.appEntryCountry;
    }

    public int hashCode() {
        List<String> r0 = this.appEntryCountry;
        if (r0 != null) goto L6;
        return 0;
    L6:
        return r0.hashCode();
    }

    @NotNull
    public String toString() {
        return "BbsAggTagPageData(appEntryCountry=" + this.appEntryCountry + ')';
    }
}
