package com.yy.hiyo.wallet.ad.appopen;

import androidx.annotation.Keep;
import com.yy.appbase.account.b;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@Keep
@SourceDebugExtension
public final class AllRecord {
    private long showAt;
    private int totalCount;

    @NotNull
    private Map<Long, Map<Integer, Record>> uidRecords;

    public AllRecord() {
        this.uidRecords = new LinkedHashMap();
    }

    public final int getMyTotalCount() {
        Map<Integer, Record> r0 = this.uidRecords.get(Long.valueOf(b.n()));
        int r1 = 0;
        if (r0 == null) goto L10;
        Collection<Record> r2 = r0.values();
        if (r2 == null) goto L10;
        Iterator<T> r3 = r2.iterator();
    L8:
        if (r3.hasNext() == false) goto L10;
        r1 = r1 + ((Record) r3.next()).getCount();
    L10:
        return r1;
    }

    @NotNull
    public final Record getRecord(int r11) {
        Map<Long, Map<Integer, Record>> r0 = this.uidRecords;
        Long r1 = Long.valueOf(b.n());
        Map<Integer, Record> r2 = r0.get(r1);
        if (r2 != null) goto L5;
        r2 = new LinkedHashMap();
        r0.put(r1, r2);
    L5:
        Map<Integer, Record> r3 = r2;
        Integer r4 = Integer.valueOf(r11);
        Record r5 = r3.get(r4);
        if (r5 != null) goto L9;
        r5 = new Record(0, r11, 0, 5, null);
        r3.put(r4, r5);
    L9:
        return r5;
    }

    public final long getShowAt() {
        return this.showAt;
    }

    public final int getTotalCount() {
        return this.totalCount;
    }

    @NotNull
    public final Map<Long, Map<Integer, Record>> getUidRecords() {
        return this.uidRecords;
    }

    public final void setShowAt(long r1) {
        this.showAt = r1;
    }

    public final void setTotalCount(int r1) {
        this.totalCount = r1;
    }

    public final void setUidRecords(@NotNull Map<Long, Map<Integer, Record>> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.uidRecords = r2;
    }

    @NotNull
    public String toString() {
        return "AllRecord(totalCount=" + this.totalCount + ", records=" + this.uidRecords + ", showAt=" + this.showAt + ", myTotalCount=" + getMyTotalCount() + ')';
    }

    public final void updateRecord(@NotNull Record r4) {
        Intrinsics.checkNotNullParameter(r4, "record");
        Map<Long, Map<Integer, Record>> r0 = this.uidRecords;
        Long r1 = Long.valueOf(b.n());
        Map<Integer, Record> r2 = r0.get(r1);
        if (r2 != null) goto L5;
        r2 = new LinkedHashMap();
        r0.put(r1, r2);
    L5:
        r2.put(Integer.valueOf(r4.getAdId()), r4);
    }
}
