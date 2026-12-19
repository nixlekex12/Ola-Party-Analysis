package com.yy.hiyo.game.framework.module.group.gamegroup.entity;

import androidx.privacysandbox.ads.adservices.adselection.b;
import com.yy.base.utils.DontProguardClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public final class ClearNotice {
    private final long maxSeqId;
    private final long minSeqId;

    public ClearNotice(long r1, long r3) {
        this.maxSeqId = r1;
        this.minSeqId = r3;
    }

    public static /* synthetic */ ClearNotice copy$default(ClearNotice r0, long r1, long r3, int r5, Object r6) {
        if ((r5 & 1) == 0) goto L6;
        r1 = r0.maxSeqId;
    L6:
        if ((r5 & 2) == 0) goto L9;
        r3 = r0.minSeqId;
    L9:
        return r0.copy(r1, r3);
    }

    public final long component1() {
        return this.maxSeqId;
    }

    public final long component2() {
        return this.minSeqId;
    }

    @NotNull
    public final ClearNotice copy(long r2, long r4) {
        return new ClearNotice(r2, r4);
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof ClearNotice) == true) goto L8;
        return false;
    L8:
        ClearNotice r9 = (ClearNotice) r8;
        if (this.maxSeqId == r9.maxSeqId) goto L12;
        return false;
    L12:
        if (this.minSeqId == r9.minSeqId) goto L14;
        return false;
    L14:
        return true;
    }

    public final long getMaxSeqId() {
        return this.maxSeqId;
    }

    public final long getMinSeqId() {
        return this.minSeqId;
    }

    public int hashCode() {
        return (b.a(this.maxSeqId) * 31) + b.a(this.minSeqId);
    }

    @NotNull
    public String toString() {
        return "ClearNotice(maxSeqId=" + this.maxSeqId + ", minSeqId=" + this.minSeqId + ')';
    }
}
