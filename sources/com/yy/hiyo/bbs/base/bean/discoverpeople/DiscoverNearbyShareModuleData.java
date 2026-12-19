package com.yy.hiyo.bbs.base.bean.discoverpeople;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class DiscoverNearbyShareModuleData extends e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "nearbyShareList")
    @NotNull
    private final com.yy.base.event.kvo.list.a<Object> homeDiscoverPeopleList;

    @NotNull
    private final com.yy.base.event.kvo.list.a<Object> nearbyShareList;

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

    public DiscoverNearbyShareModuleData() {
        this.nearbyShareList = new com.yy.base.event.kvo.list.a(this, "nearbyShareList");
        this.homeDiscoverPeopleList = new com.yy.base.event.kvo.list.a(this, "nearbyShareList");
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<Object> getHomeDiscoverPeopleList() {
        return this.homeDiscoverPeopleList;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<Object> getNearbyShareList() {
        return this.nearbyShareList;
    }
}
