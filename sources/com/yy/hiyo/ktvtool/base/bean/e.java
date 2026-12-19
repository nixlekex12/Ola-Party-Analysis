package com.yy.hiyo.ktvtool.base.bean;

import kotlin.jvm.internal.Intrinsics;
import net.ihago.ktv.srv.popularity.PopStageConf;
import net.ihago.ktv.srv.popularity.RoomPopStageInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    @NotNull
    private final RoomPopStageInfo a;

    @Nullable
    private final PopStageConf b;

    public e(@NotNull RoomPopStageInfo r2, @Nullable PopStageConf r3) {
        Intrinsics.checkNotNullParameter(r2, "stageInfo");
        this.a = r2;
        this.b = r3;
    }

    @Nullable
    public final PopStageConf a() {
        return this.b;
    }

    @NotNull
    public final RoomPopStageInfo b() {
        return this.a;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof e) == true) goto L8;
        return false;
    L8:
        e r6 = (e) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public int hashCode() {
        int r0 = this.a.hashCode() * 31;
        PopStageConf r1 = this.b;
        if (r1 != null) goto L5;
        int r2 = 0;
    L7:
        return r0 + r2;
    L5:
        r2 = r1.hashCode();
        goto L7
    }

    @NotNull
    public String toString() {
        return "KTVRoomPopStageInfo(stageInfo=" + this.a + ", config=" + this.b + ')';
    }
}
