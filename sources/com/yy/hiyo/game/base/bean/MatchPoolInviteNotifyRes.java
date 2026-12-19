package com.yy.hiyo.game.base.bean;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class MatchPoolInviteNotifyRes {

    @Nullable
    private Boolean accept;

    @Nullable
    private final String gameId;
    private final long gameVer;

    @Nullable
    private final String inviteId;
    private final long inviteeUid;

    @Nullable
    private final String inviterAvatar;

    @Nullable
    private final String inviterNick;
    private final long inviterSex;
    private final long inviterUid;

    public static final class Builder {

        @Nullable
        private String gameId;
        private long gameVer;

        @Nullable
        private String inviteId;
        private long inviteeUid;

        @Nullable
        private String inviterAvatar;

        @Nullable
        private String inviterNick;
        private long inviterSex;
        private long inviterUid;

        public Builder() {
        }

        @NotNull
        public final MatchPoolInviteNotifyRes build() {
            return new MatchPoolInviteNotifyRes(this, null);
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

        public final long getInviteeUid() {
            return this.inviteeUid;
        }

        @Nullable
        public final String getInviterAvatar() {
            return this.inviterAvatar;
        }

        @Nullable
        public final String getInviterNick() {
            return this.inviterNick;
        }

        public final long getInviterSex() {
            return this.inviterSex;
        }

        public final long getInviterUid() {
            return this.inviterUid;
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

        public final void setInviteeUid(long r1) {
            this.inviteeUid = r1;
        }

        public final void setInviterAvatar(@Nullable String r1) {
            this.inviterAvatar = r1;
        }

        public final void setInviterNick(@Nullable String r1) {
            this.inviterNick = r1;
        }

        public final void setInviterSex(long r1) {
            this.inviterSex = r1;
        }

        public final void setInviterUid(long r1) {
            this.inviterUid = r1;
        }
    }

    private MatchPoolInviteNotifyRes(Builder r3) {
        this.inviteId = r3.getInviteId();
        this.gameId = r3.getGameId();
        this.gameVer = r3.getGameVer();
        this.inviteeUid = r3.getInviteeUid();
        this.inviterUid = r3.getInviterUid();
        this.inviterSex = r3.getInviterSex();
        this.inviterNick = r3.getInviterNick();
        this.inviterAvatar = r3.getInviterAvatar();
    }

    public /* synthetic */ MatchPoolInviteNotifyRes(Builder r1, DefaultConstructorMarker r2) {
        this(r1);
    }

    @Nullable
    public final Boolean getAccept() {
        return this.accept;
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

    public final long getInviteeUid() {
        return this.inviteeUid;
    }

    @Nullable
    public final String getInviterAvatar() {
        return this.inviterAvatar;
    }

    @Nullable
    public final String getInviterNick() {
        return this.inviterNick;
    }

    public final long getInviterSex() {
        return this.inviterSex;
    }

    public final long getInviterUid() {
        return this.inviterUid;
    }

    @NotNull
    public final Builder newBuilder() {
        Builder r0 = new Builder();
        r0.setInviteId(this.inviteId);
        r0.setInviteeUid(this.inviteeUid);
        r0.setInviterUid(this.inviterUid);
        r0.setInviterSex(this.inviterSex);
        r0.setInviterNick(this.inviterNick);
        r0.setInviterAvatar(this.inviterAvatar);
        r0.setGameId(this.gameId);
        r0.setGameVer(this.gameVer);
        return r0;
    }

    public final void setAccept(@Nullable Boolean r1) {
        this.accept = r1;
    }

    @NotNull
    public String toString() {
        return "MatchPoolInviteNotifyRes{inviteId='" + this.inviteId + "', gameId='" + this.gameId + "', gameVer=" + this.gameVer + ", inviteeUid=" + this.inviteeUid + ", inviterUid=" + this.inviterUid + ", inviterSex=" + this.inviterSex + ", inviterNick='" + this.inviterNick + "', inviterAvatar='" + this.inviterAvatar + "'}";
    }
}
