package com.yy.hiyo.game.base.bean;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class MatchPoolAnswerNotifyRes {
    private final boolean accepted;

    @Nullable
    private final String inviteId;

    @Nullable
    private final String inviteeAvatar;

    @Nullable
    private final String inviteeNick;
    private final long inviteeSex;
    private final long inviteeUid;
    private final long inviterUid;

    public static final class Builder {
        private boolean accepted;

        @Nullable
        private String inviteId;

        @Nullable
        private String inviteeAvatar;

        @Nullable
        private String inviteeNick;
        private long inviteeSex;
        private long inviteeUid;
        private long inviterUid;

        public Builder() {
        }

        @NotNull
        public final MatchPoolAnswerNotifyRes build() {
            return new MatchPoolAnswerNotifyRes(this, null);
        }

        public final boolean getAccepted() {
            return this.accepted;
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

        public final long getInviterUid() {
            return this.inviterUid;
        }

        public final void setAccepted(boolean r1) {
            this.accepted = r1;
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

        public final void setInviterUid(long r1) {
            this.inviterUid = r1;
        }
    }

    private MatchPoolAnswerNotifyRes(Builder r3) {
        this.accepted = r3.getAccepted();
        this.inviteId = r3.getInviteId();
        this.inviterUid = r3.getInviterUid();
        this.inviteeUid = r3.getInviteeUid();
        this.inviteeSex = r3.getInviteeSex();
        this.inviteeNick = r3.getInviteeNick();
        this.inviteeAvatar = r3.getInviteeAvatar();
    }

    public /* synthetic */ MatchPoolAnswerNotifyRes(Builder r1, DefaultConstructorMarker r2) {
        this(r1);
    }

    public final boolean getAccepted() {
        return this.accepted;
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

    public final long getInviterUid() {
        return this.inviterUid;
    }

    @NotNull
    public final Builder newBuilder() {
        Builder r0 = new Builder();
        r0.setAccepted(this.accepted);
        r0.setInviteId(this.inviteId);
        r0.setInviterUid(this.inviterUid);
        r0.setInviteeUid(this.inviteeUid);
        r0.setInviteeSex(this.inviteeSex);
        r0.setInviteeNick(this.inviteeNick);
        r0.setInviteeAvatar(this.inviteeAvatar);
        return r0;
    }

    @NotNull
    public String toString() {
        return "MatchPoolAnswerNotifyRes{accepted=" + this.accepted + ", inviteId='" + this.inviteId + "', inviterUid=" + this.inviterUid + ", inviteeUid=" + this.inviteeUid + ", inviteeSex=" + this.inviteeSex + ", inviteeNick='" + this.inviteeNick + "', inviteeAvatar='" + this.inviteeAvatar + "'}";
    }
}
