package com.yy.hiyo.channel.cbase.publicscreen.msg;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import com.live.party.R;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.utils.i;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.game.base.bean.GameInfo;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class GameChallengeMsg extends BaseImMsg {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private String cardId;

    @Nullable
    private ChallengeLv challengeLv;

    @KvoFieldAnnotation(name = "challengeState")
    private int challengeState;

    @KvoFieldAnnotation(name = "challengerUid")
    private long challengerUid;

    @Nullable
    private GameInfo gameInfo;
    private boolean gameValid;
    private long sponsorUid;

    @NotNull
    private String teamId;
    private int winStreak;
    private int winStreakAll;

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

    public GameChallengeMsg() {
        this.teamId = "";
        this.cardId = "";
    }

    public GameChallengeMsg(@Nullable BaseImMsg r1) {
        super(r1);
        this.teamId = "";
        this.cardId = "";
    }

    @NotNull
    public final String getCardId() {
        return this.cardId;
    }

    @Nullable
    public final ChallengeLv getChallengeLv() {
        return this.challengeLv;
    }

    public final int getChallengeState() {
        return this.challengeState;
    }

    public final long getChallengerUid() {
        return this.challengerUid;
    }

    @Nullable
    public final GameInfo getGameInfo() {
        return this.gameInfo;
    }

    public final boolean getGameValid() {
        return this.gameValid;
    }

    @Override // com.yy.hiyo.channel.publicscreen.BaseImMsg
    @Nullable
    public CharSequence getSessionTips() {
        return parseGameSessionTips(x0.k(R.string.title_session_game_mystery));
    }

    public final long getSponsorUid() {
        return this.sponsorUid;
    }

    @NotNull
    public final String getTeamId() {
        return this.teamId;
    }

    public final int getWinStreak() {
        return this.winStreak;
    }

    public final int getWinStreakAll() {
        return this.winStreakAll;
    }

    @Nullable
    public final SpannableStringBuilder parseGameSessionTips(@Nullable String r6) {
        if (r6 != null) goto L4;
        r6 = "";
    L4:
        SpannableStringBuilder r0 = new SpannableStringBuilder();
        String r1 = x0.k(R.string.title_session_game);
        r0.append(r1);
        r0.setSpan(new ForegroundColorSpan(i.e("#FFC102")), 0, r1.length(), 17);
        r0.append(r6);
        return r0;
    }

    public final void setCardId(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.cardId = r2;
    }

    public final void setChallengeLv(@Nullable ChallengeLv r1) {
        this.challengeLv = r1;
    }

    public final void setChallengeState(int r2) {
        setValue("challengeState", Integer.valueOf(r2));
    }

    public final void setChallengerUid(long r1) {
        setValue("challengerUid", Long.valueOf(r1));
    }

    public final void setGameInfo(@Nullable GameInfo r1) {
        this.gameInfo = r1;
    }

    public final void setGameValid(boolean r1) {
        this.gameValid = r1;
    }

    public final void setSponsorUid(long r1) {
        this.sponsorUid = r1;
    }

    public final void setTeamId(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.teamId = r2;
    }

    public final void setWinStreak(int r1) {
        this.winStreak = r1;
    }

    public final void setWinStreakAll(int r1) {
        this.winStreakAll = r1;
    }
}
