package com.yy.hiyo.channel.base.bean;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class BaseRoomGameContext extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "game_id")
    @NotNull
    private String gameId;

    @KvoFieldAnnotation(name = "game_join_ctx")
    @NotNull
    private String gameJoinCtx;

    @KvoFieldAnnotation(name = "game_playing")
    private boolean gamePlaying;

    @KvoFieldAnnotation(name = "start")
    private boolean start;

    @KvoFieldAnnotation(name = "uid")
    private long uid;

    @KvoFieldAnnotation(name = RemoteMessageConst.Notification.URL)
    @NotNull
    private String url;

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

    public BaseRoomGameContext() {
        this.url = "";
        this.gameJoinCtx = "";
        this.gameId = "";
    }

    @NotNull
    public final String getGameId() {
        return this.gameId;
    }

    @NotNull
    public final String getGameJoinCtx() {
        return this.gameJoinCtx;
    }

    public final boolean getGamePlaying() {
        return this.gamePlaying;
    }

    public final boolean getStart() {
        return this.start;
    }

    public final long getUid() {
        return this.uid;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    public final void reset() {
        Boolean r0 = Boolean.FALSE;
        setValue("start", r0);
        setValue("game_id", "");
        setValue(RemoteMessageConst.Notification.URL, "");
        setValue("game_join_ctx", "");
        setValue("game_playing", r0);
    }

    public final void setGameId(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.gameId = r2;
    }

    public final void setGameJoinCtx(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.gameJoinCtx = r2;
    }

    public final void setGamePlaying(boolean r1) {
        this.gamePlaying = r1;
    }

    public final void setStart(boolean r1) {
        this.start = r1;
    }

    public final void setUid(long r1) {
        this.uid = r1;
    }

    public final void setUrl(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.url = r2;
    }
}
