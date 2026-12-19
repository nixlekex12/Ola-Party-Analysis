package com.yy.hiyo.module.homepage.guide;

import android.os.Message;
import com.yy.appbase.abtest.newab.d;
import com.yy.appbase.common.c;
import com.yy.appbase.unifyconfig.config.r2;
import com.yy.base.logger.m;
import com.yy.base.utils.d1;
import com.yy.base.utils.s1;
import com.yy.framework.core.e;
import com.yy.framework.core.k;
import com.yy.framework.core.v;
import com.yy.framework.core.y;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.game.base.GameNotificationDef;
import com.yy.hiyo.game.base.SimpleGameResultBean;
import com.yy.hiyo.game.base.bean.GameDef;
import com.yy.hiyo.game.service.bean.GameContextDef$JoinFrom;
import com.yy.yylite.commonbase.hiido.i;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class GameUserToChannelGuideController extends k {

    @NotNull
    public static final a d = null;

    @NotNull
    private final String a;

    @NotNull
    private final j b;

    @NotNull
    private final j c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements c {
        final /* synthetic */ String a;

        b(String r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.common.c
        public void onFinish() {
            m.l("GameUserToChannelGuideController", "sendOfficialImMsg success gameId: " + this.a, new Object[0]);
        }
    }

    static {
        d = new a(null);
    }

    public GameUserToChannelGuideController(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
        this.a = "NoneConfigGame";
        this.b = kotlin.k.b(GameUserToChannelGuideController$commonConfigData$2.INSTANCE);
        this.c = kotlin.k.b(GameUserToChannelGuideController$gameChannelGuideModel$2.INSTANCE);
    }

    private final String AO(String r4) {
        return "KeySaveTime_" + r4 + com.yy.appbase.account.b.n();
    }

    private final String BO() {
        return "KeyGuideMsgSendTime_" + com.yy.appbase.account.b.n();
    }

    private final String CO(String r4) {
        return "KeyWinCount_" + r4 + com.yy.appbase.account.b.n();
    }

    private final String tO() {
        return "KeyAllGameSaveTime_" + com.yy.appbase.account.b.n();
    }

    private final String uO() {
        return "KeyAllGameWinCount_" + com.yy.appbase.account.b.n();
    }

    private final r2 vO() {
        return (r2) this.b.getValue();
    }

    private final String wO() {
        return "GameToChannelFreezeTime_" + com.yy.appbase.account.b.n();
    }

    private final GameChannelGuideModel xO() {
        return (GameChannelGuideModel) this.c.getValue();
    }

    private final String yO() {
        return "KeyToggleOfficialMsgGameId_" + com.yy.appbase.account.b.n();
    }

    private final String zO() {
        return "KeyToggleOfficialMsgTime_" + com.yy.appbase.account.b.n();
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r5) {
        super.handleMessage(r5);
        String r0 = null;
        if (r5 == null) goto L5;
        Integer r1 = Integer.valueOf(r5.what);
    L6:
        int r2 = com.yy.appbase.a.d.U;
        if (r1 != null) goto L10;
        return;
    L10:
        if (r1.intValue() != r2) goto L23;
        Object r3 = r5.obj;
        if ((r3 instanceof EnterParam) == false) goto L14;
        EnterParam r4 = (EnterParam) r3;
    L15:
        if (r4 == null) goto L24;
        int r6 = r5.arg1;
        Object r7 = r4.extra.get("key_guide_game_id");
        if ((r7 instanceof String) == false) goto L19;
        r0 = (String) r7;
    L19:
        if (r0 != null) goto L21;
        r0 = "";
    L21:
        Message r8 = Message.obtain();
        r8.what = com.yy.appbase.a.d.f;
        r8.obj = r4;
        v.r().v(r8);
        d1.x("GameToChannelFreezeTime_" + com.yy.appbase.account.b.n(), System.currentTimeMillis());
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20035809").p("function_id", "enter_channel_click").p("remind_type", String.valueOf(r6)).p("gid", r0));
        return;
    L24:
        return;
    L14:
        r4 = null;
        goto L15
    L23:
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(@Nullable y r13) {
        super.notify(r13);
        Integer r0 = null;
        if (r13 == null) goto L5;
        Integer r1 = Integer.valueOf(r13.a);
    L6:
        int r2 = GameNotificationDef.GAME_RESULT;
        boolean r5 = true;
        if (r1 != null) goto L10;
    L60:
        int r14 = e.k;
        if (r1 != null) goto L64;
    L69:
        int r15 = com.yy.appbase.notify.a.B;
        if (r1 != null) goto L73;
        return;
    L73:
        if (r1.intValue() == r15) goto L75;
        return;
    L75:
        if (Intrinsics.c(d.s.getTest(), com.yy.appbase.abtest.newab.a.d) == true) goto L77;
        return;
    L77:
        String r16 = d1.p(yO(), "");
        Intrinsics.checkNotNullExpressionValue(r16, "toggleGameId");
        if (r16.length() > 0) goto L81;
        r5 = false;
    L81:
        if (r5 == false) goto L96;
        long r3 = System.currentTimeMillis();
        if (s1.r(d1.n(zO(), 0), r3) == true) goto L85;
        return;
    L85:
        if (Intrinsics.c(r16, this.a) == false) goto L87;
        r16 = "";
    L87:
        xO().e(r16, new b(r16));
        d1.x(BO(), r3);
        d1.y(yO(), "");
        return;
    L96:
        return;
    L64:
        if (r1.intValue() != r14) goto L69;
        if (Intrinsics.c(d.s.getTest(), com.yy.appbase.abtest.newab.a.d) == true) goto L68;
        return;
    L68:
        xO().d();
        return;
    L10:
        if (r1.intValue() != r2) goto L60;
        if (Intrinsics.c(d.s.getTest(), com.yy.appbase.abtest.newab.a.d) == true) goto L14;
        return;
    L14:
        Object r17 = r13.b;
        Intrinsics.f(r17, "null cannot be cast to non-null type com.yy.hiyo.game.base.SimpleGameResultBean");
        SimpleGameResultBean r18 = (SimpleGameResultBean) r17;
        StringBuilder r4 = new StringBuilder();
        r4.append("GAME_RESULT: ");
        r4.append(r18.getResult());
        r4.append(" gameId: ");
        r4.append(r18.getGameId());
        r4.append(" playFrom: ");
        r4.append(r18.getPlayFrom());
        r4.append(" configData: ");
        r4.append(xO().b());
        r4.append(' ');
        r2 r7 = vO();
        if (r7 == null) goto L17;
        r0 = Integer.valueOf(r7.J1);
    L17:
        r4.append(r0);
        r4.append(' ');
        r4.append(xO().c());
        r4.append(' ');
        r4.append(xO().a());
        m.l("GameUserToChannelGuideController", r4.toString(), new Object[0]);
        if (r18.getResult() == GameDef.GameResult.GAME_WIN) goto L20;
        return;
    L20:
        if (r18.getGameId().length() != 0) goto L22;
        boolean r6 = true;
    L23:
        if (r6 == true) goto L89;
        d1.y("key_last_win_game_id", r18.getGameId());
        long r8 = System.currentTimeMillis();
        if (r18.getPlayFrom() != GameContextDef$JoinFrom.FROM_HAGO_GROUP) goto L30;
        m.l("GameUserToChannelGuideController", "频道内玩游戏结果不计入统计, gameId: " + r18.getGameId(), new Object[0]);
        return;
    L30:
        if (s1.r(d1.n(BO(), 0), r8) == false) goto L33;
        m.l("GameUserToChannelGuideController", "today has send guide msg", new Object[0]);
        return;
    L33:
        long r9 = s1.c.a(r8 - d1.n(wO(), 0));
        r2 r10 = vO();
        if (r10 == null) goto L36;
        int r11 = r10.J1;
    L38:
        if (r9 > r11) goto L42;
        m.l("GameUserToChannelGuideController", "处于一周的冷却期内", new Object[0]);
        return;
    L42:
        if (xO().b().contains(r18.getGameId()) == false) goto L51;
        if (s1.r(d1.n(AO(r18.getGameId()), 0), r8) == false) goto L49;
        int r12 = d1.l(CO(r18.getGameId()), 0) + 1;
        if (r12 < xO().c()) goto L48;
        d1.y(yO(), r18.getGameId());
    L55:
        d1.x(zO(), r8);
        return;
    L48:
        d1.w(CO(r18.getGameId()), r12);
        return;
    L49:
        d1.x(AO(r18.getGameId()), r8);
        String r19 = CO(r18.getGameId());
    L58:
        d1.w(r19, 1);
        return;
    L51:
        if (s1.r(d1.n(tO(), 0), r8) == false) goto L57;
        int r110 = d1.l(uO(), 0) + 1;
        if (r110 < xO().a()) goto L56;
        d1.y(yO(), this.a);
        goto L55
    L56:
        d1.w(uO(), r110);
        return;
    L57:
        d1.x(tO(), r8);
        r19 = uO();
        goto L58
    L36:
        r11 = 7;
        goto L38
    L89:
        return;
    L22:
        r6 = false;
        goto L23
    L5:
        r1 = null;
        goto L6
    }
}
