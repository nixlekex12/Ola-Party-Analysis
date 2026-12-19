package com.yy.hiyo.game.base.bean;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class MatchPoolInviteAnswerReq {
    private final boolean accept;

    @Nullable
    private final String gameId;
    private final long gameVer;

    @Nullable
    private final String inviteId;

    @Nullable
    private final String inviteeAvatar;

    @Nullable
    private final String inviteeNick;
    private final long inviteeSex;
    private final long inviteeUid;
    private final boolean needDownload;

    public static final class Builder {
        private boolean accept;

        @Nullable
        private String gameId;
        private long gameVer;

        @Nullable
        private String inviteId;

        @Nullable
        private String inviteeAvatar;

        @Nullable
        private String inviteeNick;
        private long inviteeSex;
        private long inviteeUid;
        private boolean needDownload;

        public Builder() {
            this.needDownload = true;
        }

        @NotNull
        public final MatchPoolInviteAnswerReq build() {
            return new MatchPoolInviteAnswerReq(this, null);
        }

        public final boolean getAccept() {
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

        @Nullable
        public final String getInviteeAvatar() {
            return this.inviteeAvatar;
        }

        @Nullable
        public final String getInviteeNick() {
            return this.inviteeNick;
        }

        public final long getInviteeSex() {
            return this.inviteeSex;
        }

        public final long getInviteeUid() {
            return this.inviteeUid;
        }

        public final boolean getNeedDownload() {
            return this.needDownload;
        }

        public final void setAccept(boolean r1) {
            this.accept = r1;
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

        public final void setInviteeAvatar(@Nullable String r1) {
            this.inviteeAvatar = r1;
        }

        public final void setInviteeNick(@Nullable String r1) {
            this.inviteeNick = r1;
        }

        public final void setInviteeSex(long r1) {
            this.inviteeSex = r1;
        }

        public final void setInviteeUid(long r1) {
            this.inviteeUid = r1;
        }

        public final void setNeedDownload(boolean r1) {
            this.needDownload = r1;
        }
    }

    private MatchPoolInviteAnswerReq(Builder r3) {
        this.inviteId = r3.getInviteId();
        this.inviteeUid = r3.getInviteeUid();
        this.inviteeSex = r3.getInviteeSex();
        this.inviteeNick = r3.getInviteeNick();
        this.inviteeAvatar = r3.getInviteeAvatar();
        this.gameId = r3.getGameId();
        this.gameVer = r3.getGameVer();
        this.needDownload = r3.getNeedDownload();
        this.accept = r3.getAccept();
    }

    public /* synthetic */ MatchPoolInviteAnswerReq(Builder r1, DefaultConstructorMarker r2) {
        this(r1);
    }

    public final boolean getAccept() {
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

    @Nullable
    public final String getInviteeAvatar() {
        return this.inviteeAvatar;
    }

    @Nullable
    public final String getInviteeNick() {
        return this.inviteeNick;
    }

    public final long getInviteeSex() {
        return this.inviteeSex;
    }

    public final long getInviteeUid() {
        return this.inviteeUid;
    }

    public final boolean getNeedDownload() {
        return this.needDownload;
    }

    @NotNull
    public final Builder newBuilder() {
        Builder r0 = new Builder();
        r0.setAccept(this.accept);
        r0.setInviteId(this.inviteId);
        r0.setInviteeUid(this.inviteeUid);
        r0.setInviteeSex(this.inviteeSex);
        r0.setInviteeNick(this.inviteeNick);
        r0.setInviteeAvatar(this.inviteeAvatar);
        r0.setNeedDownload(this.needDownload);
        r0.setGameId(this.gameId);
        r0.setGameVer(this.gameVer);
        return r0;
    }

    @NotNull
    public String toString() {
        return "MatchPoolInviteAnswerReq{inviteId='" + this.inviteId + "', inviteeUid=" + this.inviteeUid + ", inviteeSex=" + this.inviteeSex + ", inviteeNick='" + this.inviteeNick + "', inviteeAvatar='" + this.inviteeAvatar + "', gameId='" + this.gameId + "', gameVer=" + this.gameVer + ", needDownload=" + this.needDownload + ", accept=" + this.accept + '}';
    }
}
