package com.yy.hiyo.bbs.base.bean.discoverpeople;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import com.yy.base.event.kvo.set.b;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class DiscoverPeopleModuleData extends e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "discoverTabDiscoverPeopleList")
    @NotNull
    private final com.yy.base.event.kvo.list.a<Object> discoverTabDiscoverPeopleList;

    @KvoFieldAnnotation(name = "hasFollowAction")
    private boolean hasFollowAction;

    @KvoFieldAnnotation(name = "homeDiscoverPeopleList")
    @NotNull
    private final com.yy.base.event.kvo.list.a<Object> homeDiscoverPeopleList;

    @KvoFieldAnnotation(name = "homeRecommendPeopleList")
    @NotNull
    private final com.yy.base.event.kvo.list.a<Object> homeRecommendPeopleList;

    @KvoFieldAnnotation(name = "joinedActivities")
    @NotNull
    private final b<String> joinedActivities;

    @KvoFieldAnnotation(name = "nearbyTabDiscoverPeopleList")
    @NotNull
    private final com.yy.base.event.kvo.list.a<Object> nearbyDiscoverPeopleList;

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

    public DiscoverPeopleModuleData() {
        this.homeDiscoverPeopleList = new com.yy.base.event.kvo.list.a(this, "homeDiscoverPeopleList");
        this.homeRecommendPeopleList = new com.yy.base.event.kvo.list.a(this, "homeRecommendPeopleList");
        this.discoverTabDiscoverPeopleList = new com.yy.base.event.kvo.list.a(this, "discoverTabDiscoverPeopleList");
        this.nearbyDiscoverPeopleList = new com.yy.base.event.kvo.list.a(this, "nearbyTabDiscoverPeopleList");
        this.joinedActivities = new b(this, "joinedActivities");
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<Object> getDiscoverTabDiscoverPeopleList() {
        return this.discoverTabDiscoverPeopleList;
    }

    public final boolean getHasFollowAction() {
        return this.hasFollowAction;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<Object> getHomeDiscoverPeopleList() {
        return this.homeDiscoverPeopleList;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<Object> getHomeRecommendPeopleList() {
        return this.homeRecommendPeopleList;
    }

    @NotNull
    public final b<String> getJoinedActivities() {
        return this.joinedActivities;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<Object> getNearbyDiscoverPeopleList() {
        return this.nearbyDiscoverPeopleList;
    }

    public final void setHasFollowAction(boolean r1) {
        this.hasFollowAction = r1;
    }
}
