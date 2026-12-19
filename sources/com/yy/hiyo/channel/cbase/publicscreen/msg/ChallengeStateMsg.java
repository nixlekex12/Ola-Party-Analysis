package com.yy.hiyo.channel.cbase.publicscreen.msg;

import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class ChallengeStateMsg extends BaseImMsg {

    @NotNull
    private String cAvatar;
    private long cUid;

    @NotNull
    private String cardId;
    private int challengeState;

    @NotNull
    private String teamId;

    public ChallengeStateMsg() {
        this.teamId = "";
        this.cardId = "";
        this.cAvatar = "";
    }

    public ChallengeStateMsg(@Nullable BaseImMsg r1) {
        super(r1);
        this.teamId = "";
        this.cardId = "";
        this.cAvatar = "";
        setValid(false);
    }

    @NotNull
    public final String getCAvatar() {
        return this.cAvatar;
    }

    public final long getCUid() {
        return this.cUid;
    }

    @NotNull
    public final String getCardId() {
        return this.cardId;
    }

    public final int getChallengeState() {
        return this.challengeState;
    }

    @Override // com.yy.hiyo.channel.publicscreen.BaseImMsg
    @Nullable
    public CharSequence getSessionTips() {
        return null;
    }

    @NotNull
    public final String getTeamId() {
        return this.teamId;
    }

    public final void setCAvatar(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.cAvatar = r2;
    }

    public final void setCUid(long r1) {
        this.cUid = r1;
    }

    public final void setCardId(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.cardId = r2;
    }

    public final void setChallengeState(int r1) {
        this.challengeState = r1;
    }

    public final void setTeamId(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.teamId = r2;
    }
}
