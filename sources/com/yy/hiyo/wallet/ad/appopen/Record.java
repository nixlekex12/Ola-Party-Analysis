package com.yy.hiyo.wallet.ad.appopen;

import androidx.annotation.Keep;
import androidx.privacysandbox.ads.adservices.adselection.b;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@Keep
public final class Record {
    private final int adId;
    private final int count;
    private final long showAt;

    public Record() {
        this(0, 0, 0, 7, null);
    }

    public Record(int r1, int r2, long r3) {
        this.count = r1;
        this.adId = r2;
        this.showAt = r3;
    }

    public /* synthetic */ Record(int r2, int r3, long r4, int r6, DefaultConstructorMarker r7) {
        if ((r6 & 1) == 0) goto L6;
        r2 = 0;
    L6:
        if ((r6 & 2) == 0) goto L9;
        r3 = 0;
    L9:
        if ((r6 & 4) == 0) goto L11;
        r4 = 0;
    L11:
        this(r2, r3, r4);
    }

    public static /* synthetic */ Record copy$default(Record r0, int r1, int r2, long r3, int r5, Object r6) {
        if ((r5 & 1) == 0) goto L6;
        r1 = r0.count;
    L6:
        if ((r5 & 2) == 0) goto L9;
        r2 = r0.adId;
    L9:
        if ((r5 & 4) == 0) goto L12;
        r3 = r0.showAt;
    L12:
        return r0.copy(r1, r2, r3);
    }

    public final int component1() {
        return this.count;
    }

    public final int component2() {
        return this.adId;
    }

    public final long component3() {
        return this.showAt;
    }

    @NotNull
    public final Record copy(int r2, int r3, long r4) {
        return new Record(r2, r3, r4);
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof Record) == true) goto L8;
        return false;
    L8:
        Record r9 = (Record) r8;
        if (this.count == r9.count) goto L12;
        return false;
    L12:
        if (this.adId == r9.adId) goto L15;
        return false;
    L15:
        if (this.showAt == r9.showAt) goto L17;
        return false;
    L17:
        return true;
    }

    public final int getAdId() {
        return this.adId;
    }

    public final int getCount() {
        return this.count;
    }

    public final long getShowAt() {
        return this.showAt;
    }

    public int hashCode() {
        return (((this.count * 31) + this.adId) * 31) + b.a(this.showAt);
    }

    @NotNull
    public String toString() {
        return "Record(count=" + this.count + ", adId=" + this.adId + ", showAt=" + this.showAt + ')';
    }
}
