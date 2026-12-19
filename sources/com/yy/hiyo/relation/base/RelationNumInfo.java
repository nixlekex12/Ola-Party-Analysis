package com.yy.hiyo.relation.base;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class RelationNumInfo extends e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "channelNum")
    private long channelNum;

    @KvoFieldAnnotation(name = "fansNum")
    private long fansNum;

    @KvoFieldAnnotation(name = "followNum")
    private long followNum;

    @KvoFieldAnnotation(name = "friendNum")
    private long friendNum;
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

    public RelationNumInfo(long r1) {
        this.uid = r1;
        this.followNum = -1;
    }

    public final long getChannelNum() {
        return this.channelNum;
    }

    public final long getFansNum() {
        return this.fansNum;
    }

    public final long getFollowNum() {
        return this.followNum;
    }

    public final long getFriendNum() {
        return this.friendNum;
    }

    public final long getUid() {
        return this.uid;
    }

    public final void setChannelNum(long r1) {
        setValue("channelNum", Long.valueOf(r1));
    }

    public final void setFansNum(long r1) {
        setValue("fansNum", Long.valueOf(r1));
    }

    public final void setFollowNum(long r1) {
        setValue("followNum", Long.valueOf(r1));
    }

    public final void setFriendNum(long r1) {
        setValue("friendNum", Long.valueOf(r1));
    }
}
