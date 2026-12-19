package com.yy.hiyo.component.publicscreen.transform;

import biz.IMSecType;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.channel.base.bean.MsgSection;
import com.yy.hiyo.channel.cbase.publicscreen.msg.ChallengeLv;
import com.yy.hiyo.channel.cbase.publicscreen.msg.GameChallengeMsg;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.IGameService;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class e extends d {

    @NotNull
    public static final a a = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        a = new a(null);
    }

    public e() {
    }

    private final ChallengeLv f(int r2) {
        if (r2 == 1) goto L9;
        if (r2 == 2) goto L11;
        return ChallengeLv.HIGH;
    L11:
        return ChallengeLv.MIDDLE;
    L9:
        return ChallengeLv.LOW;
    }

    private final void h(String r14, GameChallengeMsg r15) {
        List<MsgSection> r16 = r15.getSections();
        if (r16 != null) goto L5;
        return;
    L5:
        if ((!r16.isEmpty()) == false) goto L42;
        Iterator<MsgSection> r17 = r16.iterator();
    L8:
        if (r17.hasNext() == false) goto L43;
        MsgSection r0 = r17.next();
        if (r0.getType() != IMSecType.IST_CLG_CREATE.getValue()) goto L11;
        String r1 = r0.getContent();
        com.yy.base.logger.m.l("ChallengeGameTransform", "hide sys msg content:%s", new Object[]{r1});
        JSONObject r2 = com.yy.base.utils.json.a.f(r1);     // Catch: JSONException -> L31
        int r3 = r2.optInt("winStreakAll");     // Catch: JSONException -> L31
        int r6 = r2.optInt("winStreak");     // Catch: JSONException -> L31
        String r7 = r2.optString("game_id");     // Catch: JSONException -> L31
        int r8 = r2.optInt("level", ChallengeLv.LOW.getIndex());     // Catch: JSONException -> L31
        long r9 = r2.optLong("sponsorUid");     // Catch: JSONException -> L31
        String r11 = r2.optString("team_id");     // Catch: JSONException -> L31
        String r4 = r2.optString("card_id");     // Catch: JSONException -> L31
        Intrinsics.checkNotNullExpressionValue(r11, "teamId");     // Catch: JSONException -> L31
        r15.setTeamId(r11);     // Catch: JSONException -> L31
        Intrinsics.checkNotNullExpressionValue(r4, "cardId");     // Catch: JSONException -> L31
        r15.setCardId(r4);     // Catch: JSONException -> L31
        r15.setWinStreak(r6);     // Catch: JSONException -> L31
        r15.setWinStreakAll(r3);     // Catch: JSONException -> L31
        r15.setChallengeLv(f(r8));     // Catch: JSONException -> L31
        r15.setSponsorUid(r9);     // Catch: JSONException -> L31
        com.yy.appbase.service.c0 r5 = ServiceManagerProxy.d();     // Catch: JSONException -> L31
        if (r5 == null) goto L19;
        com.yy.hiyo.game.service.i r10 = (com.yy.hiyo.game.service.i) r5.U(com.yy.hiyo.game.service.i.class);     // Catch: JSONException -> L31
        if (r10 == null) goto L19;
        GameInfo r12 = r10.getGameInfoByGid(r7);     // Catch: JSONException -> L31
    L20:
        if (r12 != null) goto L22;
        com.yy.base.logger.m.d("ChallengeGameTransform", "game  " + r7 + '!', new Object[0]);     // Catch: JSONException -> L31
        r15.setGameValid(false);     // Catch: JSONException -> L31
        r15.setChallengeState(1);     // Catch: JSONException -> L31
    L29:
        com.yy.base.logger.m.l("ChallengeGameTransform", "challengeState : " + r15.getChallengeState(), new Object[0]);     // Catch: JSONException -> L31
        goto L8
    L22:
        com.yy.appbase.service.c0 r13 = ServiceManagerProxy.d();     // Catch: JSONException -> L31
        if (r13 == null) goto L27;
        IGameService r18 = (IGameService) r13.U(IGameService.class);     // Catch: JSONException -> L31
        if (r18 == null) goto L27;
        boolean r19 = r18.ry(r12);     // Catch: JSONException -> L31
    L28:
        r15.setGameValid(r19);     // Catch: JSONException -> L31
        r15.setGameInfo(r12);     // Catch: JSONException -> L31
        i(r15, r9, r15.getGameValid());     // Catch: JSONException -> L31
    L27:
        r19 = false;
    L19:
        r12 = null;
    L31:
        e = move-exception;
        e.printStackTrace();
        com.yy.base.logger.m.d("ChallengeGameTransform", "parse hide msg exception!!!content:%s", new Object[]{r1});
        goto L8
    L11:
        com.yy.base.logger.m.l("ChallengeGameTransform", "type is not withdraw!!!", new Object[0]);
        return;
    L43:
        return;
    }

    private final void i(GameChallengeMsg r4, long r5, boolean r7) {
        if (r4.getChallengeState() != 3) goto L7;
        if (r4.getChallengeState() != 4) goto L7;
        return;
    L7:
        if (r5 != com.yy.appbase.account.b.n()) goto L11;
        if (r7 == false) goto L10;
        int r6 = 2;
    L12:
        r4.setChallengeState(r6);
        return;
    L10:
        r6 = 0;
        goto L12
    L11:
        r6 = 5;
        goto L12
    }

    @NotNull
    public BaseImMsg g(@Nullable String r2, @Nullable BaseImMsg r3) {
        GameChallengeMsg r0 = new GameChallengeMsg(r3);
        h(r2, r0);
        return r0;
    }
}
