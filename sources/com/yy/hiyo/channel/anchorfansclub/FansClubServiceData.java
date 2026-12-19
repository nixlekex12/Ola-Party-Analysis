package com.yy.hiyo.channel.anchorfansclub;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class FansClubServiceData extends e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "disable_create_fans_club")
    private final boolean disableCreateFansClub;

    @KvoFieldAnnotation(name = "joined_fans_club")
    @NotNull
    private final com.yy.base.event.kvo.list.a<com.yy.hiyo.channel.base.bean.fansgroup.a> joinedClubs;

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

    public FansClubServiceData() {
        this.joinedClubs = new com.yy.base.event.kvo.list.a(this, "joined_fans_club");
    }

    public final boolean getDisableCreateFansClub() {
        return this.disableCreateFansClub;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<com.yy.hiyo.channel.base.bean.fansgroup.a> getJoinedClubs() {
        return this.joinedClubs;
    }
}
