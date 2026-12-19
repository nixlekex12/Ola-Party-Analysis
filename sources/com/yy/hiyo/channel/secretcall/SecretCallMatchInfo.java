package com.yy.hiyo.channel.secretcall;

import com.yy.base.event.kvo.e;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class SecretCallMatchInfo extends e {
    private long heartBeat;
    private int inviteType;

    @NotNull
    private String matchId;
    private int matchPath;
    private long otherUid;

    @NotNull
    private String sid;

    @NotNull
    private SecretCallStatus status;

    public SecretCallMatchInfo() {
        this.status = SecretCallStatus.NONE;
        this.matchId = "";
        this.sid = "";
    }

    public final long getHeartBeat() {
        return this.heartBeat;
    }

    public final int getInviteType() {
        return this.inviteType;
    }

    @NotNull
    public final String getMatchId() {
        return this.matchId;
    }

    public final int getMatchPath() {
        return this.matchPath;
    }

    public final long getOtherUid() {
        return this.otherUid;
    }

    @NotNull
    public final String getSid() {
        return this.sid;
    }

    @NotNull
    public final SecretCallStatus getStatus() {
        return this.status;
    }

    public final void setHeartBeat(long r1) {
        this.heartBeat = r1;
    }

    public final void setInviteType(int r1) {
        this.inviteType = r1;
    }

    public final void setMatchId(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.matchId = r2;
    }

    public final void setMatchPath(int r1) {
        this.matchPath = r1;
    }

    public final void setOtherUid(long r1) {
        this.otherUid = r1;
    }

    public final void setSid(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.sid = r2;
    }

    public final void setStatus(@NotNull SecretCallStatus r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.status = r2;
    }
}
