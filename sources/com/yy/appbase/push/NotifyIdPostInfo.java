package com.yy.appbase.push;

import androidx.annotation.Keep;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public final class NotifyIdPostInfo {
    private final int count;

    @NotNull
    private final NotifyIdInfo notifyIdInfo;

    @NotNull
    private final String postId;

    public NotifyIdPostInfo(@NotNull NotifyIdInfo r2, @NotNull String r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "notifyIdInfo");
        Intrinsics.checkNotNullParameter(r3, "postId");
        this.notifyIdInfo = r2;
        this.postId = r3;
        this.count = r4;
    }

    public static /* synthetic */ NotifyIdPostInfo copy$default(NotifyIdPostInfo r0, NotifyIdInfo r1, String r2, int r3, int r4, Object r5) {
        if ((r4 & 1) == 0) goto L6;
        r1 = r0.notifyIdInfo;
    L6:
        if ((r4 & 2) == 0) goto L9;
        r2 = r0.postId;
    L9:
        if ((r4 & 4) == 0) goto L12;
        r3 = r0.count;
    L12:
        return r0.copy(r1, r2, r3);
    }

    @NotNull
    public final NotifyIdInfo component1() {
        return this.notifyIdInfo;
    }

    @NotNull
    public final String component2() {
        return this.postId;
    }

    public final int component3() {
        return this.count;
    }

    @NotNull
    public final NotifyIdPostInfo copy(@NotNull NotifyIdInfo r2, @NotNull String r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "notifyIdInfo");
        Intrinsics.checkNotNullParameter(r3, "postId");
        return new NotifyIdPostInfo(r2, r3, r4);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof NotifyIdPostInfo) == true) goto L8;
        return false;
    L8:
        NotifyIdPostInfo r6 = (NotifyIdPostInfo) r5;
        if (Intrinsics.c(this.notifyIdInfo, r6.notifyIdInfo) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.postId, r6.postId) == true) goto L15;
        return false;
    L15:
        if (this.count == r6.count) goto L17;
        return false;
    L17:
        return true;
    }

    public final int getCount() {
        return this.count;
    }

    @NotNull
    public final NotifyIdInfo getNotifyIdInfo() {
        return this.notifyIdInfo;
    }

    @NotNull
    public final String getPostId() {
        return this.postId;
    }

    public int hashCode() {
        return (((this.notifyIdInfo.hashCode() * 31) + this.postId.hashCode()) * 31) + this.count;
    }

    @NotNull
    public String toString() {
        return "{\n    \"notifyId\": " + this.notifyIdInfo + ",\n    \"postId\": " + this.postId + "\n    \"count\": " + this.count + "\n}";
    }
}
