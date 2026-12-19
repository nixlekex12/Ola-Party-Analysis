package com.yy.appbase.push;

import androidx.annotation.Keep;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public final class NotifyIdInfo {
    private final int groupId;
    private final int notifyId;

    public NotifyIdInfo(int r1, int r2) {
        this.notifyId = r1;
        this.groupId = r2;
    }

    public static /* synthetic */ NotifyIdInfo copy$default(NotifyIdInfo r0, int r1, int r2, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = r0.notifyId;
    L6:
        if ((r3 & 2) == 0) goto L9;
        r2 = r0.groupId;
    L9:
        return r0.copy(r1, r2);
    }

    public final int component1() {
        return this.notifyId;
    }

    public final int component2() {
        return this.groupId;
    }

    @NotNull
    public final NotifyIdInfo copy(int r2, int r3) {
        return new NotifyIdInfo(r2, r3);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof NotifyIdInfo) == true) goto L8;
        return false;
    L8:
        NotifyIdInfo r6 = (NotifyIdInfo) r5;
        if (this.notifyId == r6.notifyId) goto L12;
        return false;
    L12:
        if (this.groupId == r6.groupId) goto L14;
        return false;
    L14:
        return true;
    }

    public final int getGroupId() {
        return this.groupId;
    }

    public final int getNotifyId() {
        return this.notifyId;
    }

    public int hashCode() {
        return (this.notifyId * 31) + this.groupId;
    }

    @NotNull
    public String toString() {
        return "{\n    \"notifyId\": " + this.notifyId + ",\n    \"groupId\": " + this.groupId + "\n}";
    }
}
