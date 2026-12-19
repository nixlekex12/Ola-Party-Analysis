package com.yy.hiyo.component.publicscreen.msg;

import com.live.party.R;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class ChallengeRankMsg extends BaseImMsg {
    private long rank;
    private long streakWins;
    private long uid;

    public ChallengeRankMsg() {
    }

    public ChallengeRankMsg(@Nullable BaseImMsg r1) {
        super(r1);
    }

    public final long getRank() {
        return this.rank;
    }

    @Override // com.yy.hiyo.channel.publicscreen.BaseImMsg
    @Nullable
    public CharSequence getSessionTips() {
        return x0.k(R.string.title_session_game_rank);
    }

    public final long getStreakWins() {
        return this.streakWins;
    }

    public final long getUid() {
        return this.uid;
    }

    public final void setRank(long r1) {
        this.rank = r1;
    }

    public final void setStreakWins(long r1) {
        this.streakWins = r1;
    }

    public final void setUid(long r1) {
        this.uid = r1;
    }
}
