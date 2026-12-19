package com.yy.hiyo.relation.base;

import com.yy.appbase.data.relation.BlacklistInfo;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import com.yy.base.event.kvo.list.KvoPageList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class RelationModuleData extends e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "blacklist")
    @NotNull
    private final com.yy.base.event.kvo.list.a<BlacklistInfo> blacklist;

    @NotNull
    private final KvoPageList<com.yy.hiyo.relation.base.fans.a> fanList;

    @NotNull
    private final KvoPageList<com.yy.hiyo.relation.base.follow.b> followList;

    @KvoFieldAnnotation(name = "followOtherNotify")
    @Nullable
    private b followOtherNotify;

    @KvoFieldAnnotation(name = "relationChangeNotify")
    @Nullable
    private b relationChangeNotify;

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

    public RelationModuleData() {
        this.followList = new KvoPageList();
        this.fanList = new KvoPageList();
        this.blacklist = new com.yy.base.event.kvo.list.a(this, "blacklist");
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<BlacklistInfo> getBlacklist() {
        return this.blacklist;
    }

    @NotNull
    public final KvoPageList<com.yy.hiyo.relation.base.fans.a> getFanList() {
        return this.fanList;
    }

    @NotNull
    public final KvoPageList<com.yy.hiyo.relation.base.follow.b> getFollowList() {
        return this.followList;
    }

    @Nullable
    public final b getFollowOtherNotify() {
        return this.followOtherNotify;
    }

    @Nullable
    public final b getRelationChangeNotify() {
        return this.relationChangeNotify;
    }

    public final void setFollowOtherNotify(@Nullable b r2) {
        setValue("followOtherNotify", r2);
    }

    public final void setRelationChangeNotify(@Nullable b r2) {
        setValue("relationChangeNotify", r2);
    }
}
