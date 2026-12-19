package com.yy.hiyo.channel.base.bean;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class TeamUpRank extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private final String gid;

    @KvoFieldAnnotation(name = "kvo_gid_rank")
    @NotNull
    private String rank;
    private final long uid;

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

    public TeamUpRank(long r2, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "gid");
        this.uid = r2;
        this.gid = r4;
        this.rank = "";
    }

    @NotNull
    public final String getGid() {
        return this.gid;
    }

    @NotNull
    public final String getRank() {
        return this.rank;
    }

    public final long getUid() {
        return this.uid;
    }

    public final void setRank(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("kvo_gid_rank", r2);
    }
}
