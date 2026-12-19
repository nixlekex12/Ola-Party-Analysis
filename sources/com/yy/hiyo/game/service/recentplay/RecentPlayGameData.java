package com.yy.hiyo.game.service.recentplay;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class RecentPlayGameData extends e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "all_list")
    @NotNull
    private com.yy.base.event.kvo.list.a<b> gamePlayInfoList;

    @KvoFieldAnnotation(name = "snapshot_list")
    @NotNull
    private com.yy.base.event.kvo.list.a<b> snapshotGamePlayInfoList;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new a(null);
    }

    public RecentPlayGameData() {
        this.gamePlayInfoList = new com.yy.base.event.kvo.list.a(this, "all_list");
        this.snapshotGamePlayInfoList = new com.yy.base.event.kvo.list.a(this, "snapshot_list");
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<b> getGamePlayInfoList() {
        return this.gamePlayInfoList;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<b> getSnapshotGamePlayInfoList() {
        return this.snapshotGamePlayInfoList;
    }

    public final boolean isEmpty() {
        return this.gamePlayInfoList.isEmpty();
    }

    public final void setGamePlayInfoList(@NotNull com.yy.base.event.kvo.list.a<b> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.gamePlayInfoList = r2;
    }

    public final void setSnapshotGamePlayInfoList(@NotNull com.yy.base.event.kvo.list.a<b> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.snapshotGamePlayInfoList = r2;
    }
}
