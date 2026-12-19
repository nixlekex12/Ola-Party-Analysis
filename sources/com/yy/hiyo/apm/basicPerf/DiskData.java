package com.yy.hiyo.apm.basicPerf;

import com.yy.base.utils.DontProguardClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public final class DiskData {
    private final long diskAvailableSize;
    private final long diskUsedSize;

    public DiskData(long r1, long r3) {
        this.diskAvailableSize = r1;
        this.diskUsedSize = r3;
    }

    public static /* synthetic */ DiskData copy$default(DiskData r0, long r1, long r3, int r5, Object r6) {
        if ((r5 & 1) == 0) goto L6;
        r1 = r0.diskAvailableSize;
    L6:
        if ((r5 & 2) == 0) goto L9;
        r3 = r0.diskUsedSize;
    L9:
        return r0.copy(r1, r3);
    }

    public final long component1() {
        return this.diskAvailableSize;
    }

    public final long component2() {
        return this.diskUsedSize;
    }

    @NotNull
    public final DiskData copy(long r2, long r4) {
        return new DiskData(r2, r4);
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof DiskData) == true) goto L8;
        return false;
    L8:
        DiskData r9 = (DiskData) r8;
        if (this.diskAvailableSize == r9.diskAvailableSize) goto L12;
        return false;
    L12:
        if (this.diskUsedSize == r9.diskUsedSize) goto L14;
        return false;
    L14:
        return true;
    }

    public final long getDiskAvailableSize() {
        return this.diskAvailableSize;
    }

    public final long getDiskUsedSize() {
        return this.diskUsedSize;
    }

    public int hashCode() {
        return (androidx.privacysandbox.ads.adservices.adselection.b.a(this.diskAvailableSize) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.diskUsedSize);
    }

    @NotNull
    public String toString() {
        return "DiskData(diskAvailableSize=" + this.diskAvailableSize + ", diskUsedSize=" + this.diskUsedSize + ')';
    }
}
