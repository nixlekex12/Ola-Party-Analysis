package com.yy.hiyo.channel.follow.room;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class RoomFollowData extends e {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private final String cid;

    @KvoFieldAnnotation(name = "isFollowedRoom")
    private int followStatus;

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

    public RoomFollowData(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        this.cid = r2;
    }

    @NotNull
    public final String getCid() {
        return this.cid;
    }

    public final int getFollowStatus() {
        return this.followStatus;
    }

    public final void setFollowStatus(int r2) {
        setValue("isFollowedRoom", Integer.valueOf(r2));
    }
}
