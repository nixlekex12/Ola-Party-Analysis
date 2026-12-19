package com.yy.hiyo.teamup.base.push.bean;

import com.yy.base.event.kvo.e;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class TeamUpRecommendRoomBean extends e {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private String cid;

    @NotNull
    private String gid;

    @NotNull
    private String statisticEnterType;

    @NotNull
    private final List<Long> uids;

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

    public TeamUpRecommendRoomBean() {
        this.uids = new ArrayList();
        this.cid = "";
        this.gid = "";
        this.statisticEnterType = "";
    }

    @NotNull
    public final String getCid() {
        return this.cid;
    }

    @NotNull
    public final String getGid() {
        return this.gid;
    }

    @NotNull
    public final String getStatisticEnterType() {
        return this.statisticEnterType;
    }

    @NotNull
    public final List<Long> getUids() {
        return this.uids;
    }

    public final void setCid(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.cid = r2;
    }

    public final void setGid(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.gid = r2;
    }

    public final void setStatisticEnterType(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.statisticEnterType = r2;
    }
}
