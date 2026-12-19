package com.hago.android.discover;

import com.yy.base.utils.DontProguardClass;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@DontProguardClass
public final class DiscoverFilterUidData {
    private final long timestamp;

    @NotNull
    private final List<Long> uidList;

    public DiscoverFilterUidData(long r2, @NotNull List<Long> r4) {
        Intrinsics.checkNotNullParameter(r4, "uidList");
        this.timestamp = r2;
        this.uidList = r4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DiscoverFilterUidData copy$default(DiscoverFilterUidData r0, long r1, List r3, int r4, Object r5) {
        if ((r4 & 1) == 0) goto L6;
        r1 = r0.timestamp;
    L6:
        if ((r4 & 2) == 0) goto L9;
        r3 = r0.uidList;
    L9:
        return r0.copy(r1, r3);
    }

    public final long component1() {
        return this.timestamp;
    }

    @NotNull
    public final List<Long> component2() {
        return this.uidList;
    }

    @NotNull
    public final DiscoverFilterUidData copy(long r2, @NotNull List<Long> r4) {
        Intrinsics.checkNotNullParameter(r4, "uidList");
        return new DiscoverFilterUidData(r2, r4);
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof DiscoverFilterUidData) == true) goto L8;
        return false;
    L8:
        DiscoverFilterUidData r9 = (DiscoverFilterUidData) r8;
        if (this.timestamp == r9.timestamp) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.uidList, r9.uidList) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    @NotNull
    public final List<Long> getUidList() {
        return this.uidList;
    }

    public int hashCode() {
        return (androidx.privacysandbox.ads.adservices.adselection.b.a(this.timestamp) * 31) + this.uidList.hashCode();
    }

    @NotNull
    public String toString() {
        return "DiscoverFilterUidData(timestamp=" + this.timestamp + ", uidList=" + this.uidList + ')';
    }
}
