package com.yy.hiyo.channel.cbase.publicscreen.msg;

import com.live.party.R;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class ChallengeResultMsg extends BaseImMsg {

    @Nullable
    private List<String> avatarList;

    @Nullable
    private ChallengeLv challengeLv;

    @NotNull
    private String gid;
    private int winStreakNum;
    private long winnerUid;

    public ChallengeResultMsg() {
        this.gid = "";
    }

    public ChallengeResultMsg(@Nullable BaseImMsg r1) {
        super(r1);
        this.gid = "";
    }

    @Nullable
    public final List<String> getAvatarList() {
        return this.avatarList;
    }

    @Nullable
    public final ChallengeLv getChallengeLv() {
        return this.challengeLv;
    }

    @NotNull
    public final String getGid() {
        return this.gid;
    }

    @Override // com.yy.hiyo.channel.publicscreen.BaseImMsg
    @Nullable
    public CharSequence getSessionTips() {
        return GameInviteMsg.parseGameSessionTips(x0.k(R.string.title_session_game_mystery));
    }

    public final int getWinStreakNum() {
        return this.winStreakNum;
    }

    public final long getWinnerUid() {
        return this.winnerUid;
    }

    public final void setAvatarList(@Nullable List<String> r1) {
        this.avatarList = r1;
    }

    public final void setChallengeLv(@Nullable ChallengeLv r1) {
        this.challengeLv = r1;
    }

    public final void setGid(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.gid = r2;
    }

    public final void setWinStreakNum(int r1) {
        this.winStreakNum = r1;
    }

    public final void setWinnerUid(long r1) {
        this.winnerUid = r1;
    }
}
