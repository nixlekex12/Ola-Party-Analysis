package com.yy.hiyo.game.base.bean;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class MatchPoolDownloadFinishReq {

    @Nullable
    private final String gameId;
    private final long gameVer;

    @Nullable
    private final String inviteId;

    public static final class Builder {

        @Nullable
        private String gameId;
        private long gameVer;

        @Nullable
        private String inviteId;

        public Builder() {
        }

        @NotNull
        public final MatchPoolDownloadFinishReq build() {
            return new MatchPoolDownloadFinishReq(this, null);
        }

        @Nullable
        public final String getGameId() {
            return this.gameId;
        }

        public final long getGameVer() {
            return this.gameVer;
        }

        @Nullable
        public final String getInviteId() {
            return this.inviteId;
        }

        public final void setGameId(@Nullable String r1) {
            this.gameId = r1;
        }

        public final void setGameVer(long r1) {
            this.gameVer = r1;
        }

        public final void setInviteId(@Nullable String r1) {
            this.inviteId = r1;
        }
    }

    private MatchPoolDownloadFinishReq(Builder r3) {
        this.inviteId = r3.getInviteId();
        this.gameId = r3.getGameId();
        this.gameVer = r3.getGameVer();
    }

    public /* synthetic */ MatchPoolDownloadFinishReq(Builder r1, DefaultConstructorMarker r2) {
        this(r1);
    }

    @Nullable
    public final String getGameId() {
        return this.gameId;
    }

    public final long getGameVer() {
        return this.gameVer;
    }

    @Nullable
    public final String getInviteId() {
        return this.inviteId;
    }

    @NotNull
    public final Builder newBuilder() {
        Builder r0 = new Builder();
        r0.setInviteId(this.inviteId);
        r0.setGameId(this.gameId);
        r0.setGameVer(this.gameVer);
        return r0;
    }

    @NotNull
    public String toString() {
        return "MatchPoolDownloadFinishReq{inviteId='" + this.inviteId + "', gameId='" + this.gameId + "', gameVer=" + this.gameVer + '}';
    }
}
