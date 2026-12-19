package com.yy.im.module.room.refactor.game;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewStub;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.commons.core.configs.CrashConfig;
import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.im.GameMessageModel;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.g1;
import com.yy.base.utils.j1;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.game.base.GameWinLossResult;
import com.yy.hiyo.game.base.IMGameCancelReqBean;
import com.yy.hiyo.game.base.IMGameReqBean;
import com.yy.hiyo.game.base.IMPKAcceptReqBean;
import com.yy.hiyo.game.base.bean.BasicGameInfo;
import com.yy.hiyo.game.base.bean.DownloadGameErrorInfo;
import com.yy.hiyo.game.base.bean.GameDownloadInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.bean.GameInviteData;
import com.yy.hiyo.game.base.bean.IndieGameInviteData;
import com.yy.hiyo.game.base.gamemode.GameModeInfo;
import com.yy.hiyo.game.base.gamemode.MultiModeInfo;
import com.yy.hiyo.game.base.helper.GameModeHelper;
import com.yy.hiyo.game.base.singlegame.indie.IndieGamePlayContext;
import com.yy.hiyo.game.base.teamgame.TeamInviteResCodeHelper;
import com.yy.hiyo.game.base.teamgame.utils.GameModeSP;
import com.yy.hiyo.game.service.IGameService;
import com.yy.hiyo.game.service.bean.GameContextDef$GameFrom;
import com.yy.hiyo.game.service.bean.GameContextDef$JoinFrom;
import com.yy.hiyo.game.service.callback.v;
import com.yy.hiyo.game.service.s;
import com.yy.hiyo.game.service.w;
import com.yy.hiyo.im.base.ImRecommendGameInfoManager;
import com.yy.hiyo.im.base.data.ListDataState;
import com.yy.im.chatim.IMContext;
import com.yy.im.chatim.IMViewModel;
import com.yy.im.module.room.data.ImGameCardInfo;
import com.yy.im.module.room.refactor.viewmodel.HiidoReportVM;
import com.yy.im.module.room.refactor.viewmodel.ImMsgVM;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.j0;
import kotlin.collections.r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class IMGameVM extends IMViewModel implements com.yy.hiyo.game.service.callback.d, t, com.yy.im.module.room.refactor.callback.a {

    @NotNull
    public static final a F = null;
    private static final int G = 0;

    @NotNull
    private final List<GameInviteData> A;
    private boolean B;

    @Nullable
    private GameModeInfo C;

    @Nullable
    private v D;

    @NotNull
    private final kotlin.j E;
    private int f;

    @Nullable
    private GameInfo g;

    @Nullable
    private String h;
    private boolean i;

    @Nullable
    private GameInfo j;
    private boolean k;

    @Nullable
    private String l;

    @Nullable
    private String m;
    private int n;
    private int o;
    private boolean p;

    @NotNull
    private final kotlin.j q;

    @Nullable
    private ViewStub r;

    @Nullable
    private View s;
    private int t;

    @Nullable
    private com.yy.im.chatim.interceptor.b u;

    @Nullable
    private GameInfo v;

    @NotNull
    private final kotlin.j w;

    @NotNull
    private final kotlin.j x;

    @NotNull
    private final kotlin.j y;
    private final int z;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.callback.b<Integer> {
        final /* synthetic */ Function1<Integer, Unit> a;

        /* JADX WARN: Multi-variable type inference failed */
        b(Function1<? super Integer, Unit> r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Integer r1, Object[] r2) {
            a(r1.intValue(), r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            this.a.invoke(-1);
        }

        public void a(int r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            this.a.invoke(Integer.valueOf(r2));
        }
    }

    public static final class c implements com.yy.appbase.callback.b<List<? extends Map<String, ? extends GameWinLossResult>>> {
        final /* synthetic */ IMGameVM a;

        c(IMGameVM r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(List<? extends Map<String, ? extends GameWinLossResult>> r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
        }

        public void a(@Nullable List<? extends Map<String, GameWinLossResult>> r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            if (r3 != null) goto L6;
            return;
        L6:
            if (r3.size() == 2) goto L8;
            return;
        L8:
            Map<String, GameWinLossResult> r5 = r3.get(0);
            com.yy.im.module.room.f r0 = com.yy.im.module.room.f.a;
            GameWinLossResult r6 = r5.get(r0.e());
            if (r6 != null) goto L11;
            return;
        L11:
            GameWinLossResult r7 = r3.get(1).get(r0.e());
            if (r7 != null) goto L14;
            return;
        L14:
            r0.q(r6.getWinCount(), r7.getWinCount());
            com.yy.im.chatim.interceptor.b r8 = IMGameVM.m807if(this.a);
            if (r8 == null) goto L18;
            r8.c(this.a.getMvpContext().D().lf(), r6.isExitFromGame());
            return;
        }
    }

    public static final class d implements com.yy.hiyo.game.service.callback.l {
        final /* synthetic */ IMGameVM a;
        final /* synthetic */ String b;
        final /* synthetic */ GameInfo c;

        d(IMGameVM r1, String r2, GameInfo r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.hiyo.game.service.callback.l
        public void a(@NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, "roomId");
            this.a.pg(true);
            IndieGamePlayContext r5 = new IndieGamePlayContext.Builder(GameContextDef$JoinFrom.FROM_NOTIFY).roomId(r4).payload(this.b).build();
            r5.addExtendValue("first_ent_type", 15);
            r5.addExtendValue("second_ent_type", 1);
            r5.addExtendValue("third_ent_type", 0);
            r5.addExtendValue("comment_field", "");
            HiidoReportVM r0 = this.a.getMvpContext().r();
            String r1 = this.c.gid;
            Intrinsics.checkNotNullExpressionValue(r1, "gameInfo.gid");
            r0.rf(r1);
            ((com.yy.hiyo.game.service.f) this.a.getServiceManager().U(com.yy.hiyo.game.service.f.class)).Yx(this.c, r5);
        }

        @Override // com.yy.hiyo.game.service.callback.l
        public void b(long r2, @NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, "roomId");
            TeamInviteResCodeHelper.showToast(r2);
        }
    }

    @SourceDebugExtension
    public static final class e implements Runnable {
        final /* synthetic */ IMGameVM a;

        public e(IMGameVM r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            IMGameVM.hf(this.a);
        }
    }

    public static final class f implements h0 {
        final /* synthetic */ com.yy.framework.core.ui.dialog.frame.h a;
        final /* synthetic */ IMGameVM b;

        f(com.yy.framework.core.ui.dialog.frame.h r1, IMGameVM r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
            this.a.a();
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            this.b.getMvpContext().G().uf();
        }
    }

    static {
        F = new a(null);
        G = 1003;
    }

    public IMGameVM() {
        this.n = 99;
        this.q = kotlin.k.b(IMGameVM$gameInviteHelper$2.INSTANCE);
        this.w = kotlin.k.b(new IMGameVM$mPkGameListener$2(this));
        this.x = kotlin.k.b(new IMGameVM$mIMTeamGameListener$2(this));
        this.y = kotlin.k.b(new IMGameVM$gameInviteListener$2(this));
        this.A = new ArrayList();
        this.E = kotlin.k.b(new IMGameVM$mIMGameInvitePresenter$2(this));
    }

    private final void Af(long r3, String r5, Function1<? super Integer, Unit> r6) {
        ((com.yy.hiyo.game.service.q) ServiceManagerProxy.getService(com.yy.hiyo.game.service.q.class)).zi(r3, r5, new b(r6));
    }

    private static final void Ef(IMGameVM r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.Cf();
    }

    private final void Gf() {
        if (Ye() > 0) goto L5;
        return;
    L5:
        if (com.yy.appbase.account.b.n() >= 0) goto L8;
        return;
    L8:
        if (getServiceManager().U(IGameService.class) == null) goto L12;
        ((IGameService) getServiceManager().U(IGameService.class)).jj(r.p(new String[]{String.valueOf(com.yy.appbase.account.b.n()), String.valueOf(Ye())}), r.p(new List[]{r.e(String.valueOf(com.yy.appbase.account.b.n())), r.e(String.valueOf(Ye()))}), new c(this));
        return;
    }

    private static final void Lf(IMGameVM r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        ToastUtils.m(r2.Xe(), R.string.game_invalid, CrashConfig.DEFAULT_MAX_NO_OF_LINES);
    }

    private static final void Mf(IMGameVM r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        ToastUtils.q(r2.Xe(), x0.k(R.string.game_invalid), CrashConfig.DEFAULT_MAX_NO_OF_LINES);
    }

    private final void Of(DownloadGameErrorInfo r7) {
        com.yy.base.logger.m.l("FTMessage.Game", "onDownloadError", new Object[0]);
        if (r7 == null) goto L5;
        BasicGameInfo r1 = r7.gameInfo;
    L6:
        if (r1 == null) goto L18;
        com.yy.base.logger.m.l("IMViewModel", "onDownloadError:code=%d, gameId=%s", new Object[]{Integer.valueOf(r7.code), r7.gameInfo.getGid()});
        BasicGameInfo r0 = r7.gameInfo;
        if (r0 != this.g) goto L14;
        getMvpContext().y().m814if(r7.gameInfo);
        if (r7.code != 101) goto L12;
    L11:
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.storage_no_enough), 1);
        return;
    L12:
        ToastUtils.q(Xe(), x0.k(R.string.im_game_load_failed), 1);
        return;
    L14:
        if (r0 != this.v) goto L21;
        getMvpContext().y().m814if(r7.gameInfo);
        if (r7.code != 101) goto L12;
    L21:
        return;
    L18:
        return;
    L5:
        r1 = null;
        goto L6
    }

    private final void Pf(GameInfo r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        com.yy.base.logger.m.l("IMViewModel", "游戏通知下载:" + r5.getGid(), new Object[0]);
        if (r5.isGameIdEquals(this.g) == false) goto L12;
        com.yy.base.logger.m.l("IMViewModel", "onDownloadSucceed mReceiveSendGameInfo", new Object[0]);
        Map<String, Object> r0 = getMvpContext().y().getExtendInfo();
        GameInfo r1 = this.g;
        String r2 = this.h;
        GameMessageModel r3 = getMvpContext().Q().j();
        if (r3 == null) goto L9;
        int r4 = r3.getSource();
    L10:
        Kf(r1, r2, r4, r0);
        Yf(this.h);
        this.g = null;
        this.h = null;
        getMvpContext().y().jf(r5);
        return;
    L9:
        r4 = -1;
        goto L10
    L12:
        if (r5.isGameIdEquals(this.v) == false) goto L14;
        getMvpContext().y().qf(r5);
        return;
    L14:
        getMvpContext().y().jf(r5);
        com.yy.base.logger.m.l("IMViewModel", "游戏下载:" + r5.getGid(), new Object[0]);
    }

    private static final void Tf(IMGameVM r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.Gf();
    }

    private final void ag(GameInfo r9, String r10) {
        GameMessageModel r0 = getMvpContext().Q().j();
        if (r0 == null) goto L5;
        int r1 = r0.getSource();
    L6:
        dg(r9, 1, r10, r1);
        com.yy.hiyo.game.service.j r2 = (com.yy.hiyo.game.service.j) getServiceManager().U(com.yy.hiyo.game.service.j.class);
        if (r2 == null) goto L9;
        r2.KD(r10);
    L9:
        com.yy.im.module.room.refactor.callback.a.C2620a.a(this, "cancel_pk_game", r9, r10, 0, 8, null);
        HiidoReportVM r11 = getMvpContext().r();
        String r12 = r9.gid;
        Intrinsics.checkNotNullExpressionValue(r12, "gameInfo.gid");
        r11.dg(r12);
        return;
    L5:
        r1 = -1;
        goto L6
    }

    public static /* synthetic */ void bf(IMGameVM r0) {
        Tf(r0);
    }

    private final void bg() {
        ImRecommendGameInfoManager r0 = ImRecommendGameInfoManager.INSTANCE;
        List<GameInfo> r1 = r0.getImRecommendGameInfoList(Ye());
        if (r1 != null) goto L5;
    L8:
        ((com.yy.hiyo.game.service.i) getServiceManager().U(com.yy.hiyo.game.service.i.class)).getIMMainGameInfoList(qf());
        r0.setCurrentImRecommend(false, "", Ye());
        return;
    L5:
        if (r1.size() == 0) goto L8;
        com.yy.base.logger.m.l("IMViewModel", "从im推荐获取到数据" + r1.size(), new Object[0]);
        r0.setCurrentImRecommend(true, getMvpContext().Q().h(), Ye());
        mg(r1);
    }

    public static /* synthetic */ void cf(IMGameVM r0) {
        Lf(r0);
    }

    public static /* synthetic */ void df(IMGameVM r0) {
        Mf(r0);
    }

    private final void dg(GameInfo r8, int r9, String r10, int r11) {
        if (r8.getGameMode() != 6) goto L5;
        return;
    L5:
        GameMessageModel r0 = new GameMessageModel();
        r0.setGameId(r8.getGid());
        r0.setGameName(r8.getGname());
        r0.setToUserId(Ye());
        r0.setPkId(r10);
        r0.setToUserName("");
        r0.setType(r9);
        r0.setIconUrl(r8.getImIconUrl());
        r0.setSource(r11);
        if (r9 != 0) goto L8;
        gg(this, r8, null, null, 4, null);
        return;
    L8:
        if (r9 != 1) goto L10;
    L14:
        jg(r0);
        return;
    L10:
        if (r9 == 2) goto L14;
        if (r9 == 3) goto L14;
    }

    public static /* synthetic */ void ef(IMGameVM r0, String r1, String r2, String r3) {
        lg(r0, r1, r2, r3);
    }

    public static /* synthetic */ void ff(IMGameVM r0, List r1) {
        rf(r0, r1);
    }

    public static /* synthetic */ void gf(IMGameVM r0, View r1) {
        Ef(r0, r1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void gg(IMGameVM r0, GameInfo r1, GameModeInfo r2, Map r3, int r4, Object r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = j0.h();
    L8:
        r0.fg(r1, r2, r3);
    }

    public static final /* synthetic */ void hf(IMGameVM r0) {
        r0.kf();
    }

    /* JADX INFO: renamed from: if, reason: not valid java name */
    public static final /* synthetic */ com.yy.im.chatim.interceptor.b m807if(IMGameVM r0) {
        return r0.u;
    }

    private final void ig(GameInfo r9, com.yy.im.module.room.callback.b r10) {
        if (r9 != null) goto L4;
        return;
    L4:
        MultiModeInfo r0 = r9.getMultiModeInfo();
        if (r0 != null) goto L7;
        return;
    L7:
        gg(this, r9, r0.findAvailModeById(GameModeSP.getGameSelectedMode(r9.getGid())), null, 4, null);
        if (r10 == null) goto L11;
        r10.a();
        return;
    }

    private final void jg(GameMessageModel r3) {
        if (af(Ye()) == false) goto L5;
        j1.e(Xe(), x0.k(R.string.im_add_black_tips));
        return;
    L5:
        eg(r3);
    }

    private final void kf() {
        int r1 = getMvpContext().Q().o();
        if (r1 != 19) goto L5;
        GameInfo r6 = ((com.yy.hiyo.game.service.i) getServiceManager().U(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(getMvpContext().Q().g());
        if (r6 != null) goto L15;
        return;
    L15:
        com.yy.base.logger.m.l("IMGameVM", "current game mode: " + r6.getGameMode(), new Object[0]);
        int r0 = r6.getGameMode();
        if (r0 != 4) goto L18;
        com.yy.base.logger.m.l("IMViewModel", "not support team game.", new Object[0]);
        return;
    L18:
        if (r0 == 8) goto L20;
        GameModeInfo r7 = null;
        Map r8 = null;
        int r9 = 6;
    L11:
        gg(this, r6, r7, r8, r9, null);
        return;
    L20:
        pf(r6);
        return;
    L5:
        if (r1 != 20) goto L25;
        r6 = ((com.yy.hiyo.game.service.i) getServiceManager().U(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(getMvpContext().Q().g());
        if (r6 != null) goto L10;
        return;
    L10:
        com.yy.base.logger.m.l("IMGameVM", "external share current game mode: " + r6.getGameMode(), new Object[0]);
        r7 = null;
        r8 = j0.e(kotlin.o.a("is_send_from_other_platform_share_landing_page", Boolean.TRUE));
        r9 = 2;
        goto L11
    }

    private final void kg() {
        final String r0 = com.yy.hiyo.im.v.e(com.yy.appbase.account.b.n(), Ye());
        final String r1 = com.yy.base.utils.json.a.e().toString();
        Intrinsics.checkNotNullExpressionValue(r1, "obtainJSONObject().toString()");
        final String r3 = com.yy.base.utils.json.a.e().toString();
        Intrinsics.checkNotNullExpressionValue(r3, "obtainJSONObject().toString()");
        u.q(new com.yy.im.module.room.refactor.game.c(this, r0, r1, r3));
    }

    private final boolean lf() {
        if (com.yy.base.env.a.e() == false) goto L6;
        return false;
    L6:
        if (com.yy.appbase.extensions.f.d(getMvpContext().I().pf()) == false) goto L8;
        return false;
    L8:
        SharedPreferences r0 = g1.a.e(Xe(), "im_game_icon", 0);
        boolean r2 = r0.getBoolean("showGuide", true);
        if (r2 == false) goto L11;
        r0.edit().putBoolean("showGuide", false).apply();
    L11:
        return r2;
    }

    private static final void lg(IMGameVM r10, String r11, String r12, String r13) {
        Intrinsics.checkNotNullParameter(r10, "this$0");
        Intrinsics.checkNotNullParameter(r12, "$contentJson");
        Intrinsics.checkNotNullParameter(r13, "$pushPayloadJson");
        com.yy.hiyo.im.base.m r14 = com.yy.hiyo.im.n.a.z(r10.Ye(), G, r11, r12, r13, "");
        if (ServiceManagerProxy.d() == null) goto L12;
        c0 r15 = ServiceManagerProxy.d();
        if (r15 == null) goto L13;
        com.yy.hiyo.im.r r16 = (com.yy.hiyo.im.r) r15.U(com.yy.hiyo.im.r.class);
        if (r16 == null) goto L14;
        com.yy.hiyo.im.l r17 = r16.wx();
        if (r17 == null) goto L15;
        r17.a(r14, null);
        return;
    L15:
        return;
    L14:
        return;
    L13:
        return;
    }

    private final void mf(GameMessageModel r3, String r4) {
        if (TextUtils.isEmpty(r3.getPkId()) == true) goto L6;
        r4 = r3.getPkId();
        Intrinsics.checkNotNullExpressionValue(r4, "{\n            gameMessageModel.pkId\n        }");
    L6:
        if (getServiceManager().U(com.yy.hiyo.game.service.j.class) != null) goto L8;
    L10:
        GameInfo r5 = ((com.yy.hiyo.game.service.i) getServiceManager().U(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r3.getGameId());
        if (r5 == null) goto L14;
        Za(r5, r4);
        return;
    L14:
        return;
    L8:
        if (((com.yy.hiyo.game.service.j) getServiceManager().U(com.yy.hiyo.game.service.j.class)).Ei(r4) == false) goto L10;
        ((com.yy.hiyo.game.service.j) getServiceManager().U(com.yy.hiyo.game.service.j.class)).KD(r4);
        goto L10
    }

    private final void ng() {
        if (getMvpContext().Q().g().length() != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L9;
        return;
    L9:
        if (getMvpContext().Q().k() == false) goto L19;
        UserInfoKS r1 = ((com.yy.appbase.service.g0) getServiceManager().U(com.yy.appbase.service.g0.class)).u3(com.yy.appbase.account.b.n());
        Intrinsics.checkNotNullExpressionValue(r1, "getServiceManager().getS…nfo(AccountUtil.getUid())");
        GameInfo r2 = ((com.yy.hiyo.game.service.i) getServiceManager().U(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(getMvpContext().Q().g());
        if (r2 != null) goto L13;
        return;
    L13:
        IMGameReqBean r3 = IMGameReqBean.newBuilder().gameId(getMvpContext().Q().g()).mySex(r1.sex).targetUid(Ye()).myNick(r1.nick).myPicUrl(r1.avatar).gameVerion(r2.getModulerVer()).isGoldGame(r2.isGoldMode()).isExperiment(this.i).build();
        com.yy.hiyo.game.service.j r4 = (com.yy.hiyo.game.service.j) getServiceManager().U(com.yy.hiyo.game.service.j.class);
        if (r4 == null) goto L20;
        w r5 = r4.yn();
        if (r5 == null) goto L21;
        r5.rj(r3, zf());
        return;
    L21:
        return;
    L20:
        return;
    L19:
        return;
    L5:
        r0 = false;
        goto L6
    }

    private final void pf(GameInfo r6) {
        String r0 = ((com.yy.appbase.service.g0) getServiceManager().U(com.yy.appbase.service.g0.class)).u3(com.yy.appbase.account.b.n()).nick;
        Intrinsics.checkNotNullExpressionValue(r0, "getServiceManager().getS…ccountUtil.getUid()).nick");
        Bundle r1 = new Bundle();
        r1.putLong("uid", Ye());
        r1.putString("gid", r6.gid);
        r1.putString("room_name", x0.l(R.string.title_find_friend_new_channel_name, new Object[]{r0}));
        Message r7 = Message.obtain();
        r7.what = com.yy.appbase.a.d.K0;
        r7.setData(r1);
        com.yy.framework.core.v.r().v(r7);
    }

    private final v qf() {
        if (this.D != null) goto L5;
        this.D = new g(this);
    L5:
        v r0 = this.D;
        Intrinsics.e(r0);
        return r0;
    }

    private final void qg() {
        if (lf() == false) goto L14;
        getMvpContext().n().ff(true);
        ViewStub r0 = this.r;
        View r1 = null;
        if (r0 == null) goto L7;
        ViewParent r2 = r0.getParent();
    L8:
        if (r2 == null) goto L15;
        ViewStub r3 = this.r;
        if (r3 == null) goto L12;
        r1 = r3.inflate();
    L12:
        this.s = r1;
        return;
    L15:
        return;
    L7:
        r2 = null;
        goto L8
    }

    private static final void rf(IMGameVM r3, List r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        StringBuilder r0 = new StringBuilder();
        r0.append("从数据库获取到数据");
        if (r4 == null) goto L5;
        int r2 = r4.size();
    L6:
        r0.append(r2);
        com.yy.base.logger.m.l("IMViewModel", r0.toString(), new Object[0]);
        r3.mg(com.yy.im.module.room.utils.g.a(r4, ((com.yy.hiyo.game.service.i) r3.getServiceManager().U(com.yy.hiyo.game.service.i.class)).getIMGameInfoList()));
        return;
    L5:
        r2 = 0;
        goto L6
    }

    private final com.yy.im.module.room.refactor.game.a sf() {
        return (com.yy.im.module.room.refactor.game.a) this.q.getValue();
    }

    private final l tf() {
        return (l) this.y.getValue();
    }

    private final GameInviteData uf(String r5) {
        List<GameInviteData> r0 = vf(com.yy.appbase.account.b.n(), Ye());
        if (com.yy.base.utils.r.f(r0) == true) goto L14;
        Intrinsics.e(r0);
        Iterator<GameInviteData> r1 = r0.iterator();
    L6:
        if (r1.hasNext() == false) goto L14;
        GameInviteData r2 = r1.next();
        if (r2 == null) goto L10;
        String r3 = r2.mPkId;
    L12:
        if (p1.k(r3, r5) == false) goto L6;
        return r2;
    L10:
        r3 = null;
    L14:
        return null;
    }

    private final List<GameInviteData> vf(long r3, long r5) {
        return ((com.yy.hiyo.game.service.j) getServiceManager().U(com.yy.hiyo.game.service.j.class)).yw(r3, r5);
    }

    private final com.yy.im.module.room.h wf() {
        return (com.yy.im.module.room.h) this.E.getValue();
    }

    private final k xf() {
        return (k) this.x.getValue();
    }

    private final PkGameListener zf() {
        return (PkGameListener) this.w.getValue();
    }

    @Override // com.yy.im.module.room.refactor.callback.a
    public void Aa() {
        if (getServiceManager().U(com.yy.hiyo.game.service.j.class) == null) goto L6;
        ((com.yy.hiyo.game.service.j) getServiceManager().U(com.yy.hiyo.game.service.j.class)).Ct(Ye());
        return;
    }

    @Override // com.yy.im.module.room.refactor.callback.a
    public int Bd() {
        return this.n;
    }

    public final void Bf(@NotNull Message r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.MessageBody.MSG);
        ToastUtils.q(Xe(), x0.k(R.string.tip_game_version_incompatible), 1);
        GameMessageModel r7 = (GameMessageModel) r6.obj;
        if (r7 != null) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r7.getPkId()) == true) goto L9;
        String r0 = "";
    L7:
        mf(r7, r0);
        return;
    L9:
        if (r7.getFromUserId() == Ye()) goto L11;
        return;
    L11:
        if (TextUtils.isEmpty(this.m) == false) goto L13;
        return;
    L13:
        if (kotlin.text.h.A(this.m, r7.getGameId(), false, 2, null) == false) goto L19;
        r0 = this.l;
        Intrinsics.e(r0);
        goto L7
    }

    public final void Cf() {
        View r0 = this.s;
        if (r0 == null) goto L7;
        r0.setVisibility(8);
        return;
    }

    public final void Df(@Nullable ViewStub r4) {
        this.r = r4;
        getMvpContext().n().cf(new com.yy.im.module.room.refactor.game.f(this));
        com.yy.im.chatim.interceptor.a r5 = new com.yy.im.chatim.interceptor.a(getMvpContext());
        getMvpContext().A().sf(r5);
        this.u = new com.yy.im.chatim.interceptor.b(getMvpContext(), Ye(), this);
        ImMsgVM r6 = getMvpContext().A();
        com.yy.im.chatim.interceptor.b r0 = this.u;
        Intrinsics.e(r0);
        r6.sf(r0);
    }

    public void Ff(@Nullable GameInfo r17, @Nullable String r18, long r19, @Nullable String r21, @Nullable Map<String, ? extends Object> r22, long r23, int r25, int r26) {
        com.yy.base.logger.m.l("IMViewModel", "insertGameCardMsg state:%d gameInfo:%s", new Object[]{Integer.valueOf(r25), r17});
        com.yy.im.model.a r0 = com.yy.im.module.room.utils.b.b(r17, r18, r19, r21, r22, r23, r25, getMvpContext().I().mf(), Ye(), r26);
        ImMsgVM r1 = getMvpContext().A();
        Intrinsics.checkNotNullExpressionValue(r0, "chatMessageData");
        r1.nf(r0, false);
    }

    public final void Hf(int r18, boolean r19, @Nullable GameInfo r20, @Nullable String r21, @Nullable Map<String, ? extends Object> r22) {
        if (r20 != null) goto L5;
        return;
    L5:
        boolean r14 = true;
        com.yy.base.logger.m.l("IMViewModel", "inviteOperate operate=%d, gameId=%s, pkId=%s isTimeout=%b", new Object[]{Integer.valueOf(r18), r20.getGid(), r21, Boolean.valueOf(r19)});
        this.f = r18;
        int r0 = -1;
        Object r6 = null;
        if (r18 != 0) goto L14;
        if (r19 == true) goto L12;
        GameMessageModel r1 = getMvpContext().Q().j();
        if (r1 == null) goto L11;
        r0 = r1.getSource();
    L11:
        dg(r20, 1, r21, r0);
        int r4 = 0;
        int r5 = 8;
        String r2 = "cancel_pk_game";
        Object r7 = null;
    L13:
        com.yy.im.module.room.refactor.callback.a.C2620a.a(this, r2, r20, r21, r4, r5, r7);
        Za(r20, r21);
        ((com.yy.hiyo.game.service.j) getServiceManager().U(com.yy.hiyo.game.service.j.class)).KD(r21);
        getMvpContext().r().nf(r20);
    L52:
        if (r19 == true) goto L54;
    L60:
        if (r19 == false) goto L68;
        if (r14 == false) goto L68;
        if (r22 == null) goto L64;
        boolean r3 = Intrinsics.c(r22.get("is_send_from_other_platform_share_landing_page"), Boolean.TRUE);
    L65:
        if (r3 == false) goto L68;
        if (r18 == 2) goto L68;
        com.yy.im.model.a r8 = com.yy.im.module.room.utils.b.d(r20, com.yy.appbase.account.b.n(), Ye());
        ImMsgVM r9 = getMvpContext().A();
        Intrinsics.checkNotNullExpressionValue(r8, "chatMessageData");
        ImMsgVM.pf(r9, r8, false, 2, r6);
        return;
    L64:
        r3 = false;
    L68:
        String r10 = r20.getGname();
        Intrinsics.checkNotNullExpressionValue(r10, "gameInfo.gname");
        rg(r18, r14, r19, r10);
        return;
    L54:
        if (r22 == null) goto L56;
        Object r11 = r22.get("isSelf");
    L58:
        if ((r11 instanceof Boolean) == false) goto L60;
        Object r12 = r22.get("isSelf");
        Intrinsics.f(r12, "null cannot be cast to non-null type kotlin.Boolean");
        r14 = ((Boolean) r12).booleanValue();
        goto L60
    L56:
        r11 = r6;
        goto L58
    L12:
        r4 = 0;
        r5 = 8;
        r7 = null;
        r2 = "me_pk_game_timeout";
        goto L13
    L14:
        r6 = null;
        if (1 != r18) goto L24;
        if (r19 == true) goto L21;
        Yf(r21);
        GameMessageModel r13 = getMvpContext().Q().j();
        if (r13 == null) goto L20;
        r0 = r13.getSource();
    L20:
        dg(r20, 2, r21, r0);
        int r15 = 0;
        int r16 = 8;
        Object r17 = null;
        String r23 = "game_invite_dec_click";
    L22:
        com.yy.im.module.room.refactor.callback.a.C2620a.a(this, r23, r20, r21, r15, r16, r17);
        this.g = null;
        this.h = null;
        cg(null, false);
        getMvpContext().r().qf(r20);
        Za(r20, r21);
        goto L52
    L21:
        r15 = 0;
        r16 = 8;
        r17 = null;
        r23 = "opponent_pk_game_timeout";
        goto L22
    L24:
        if (2 != r18) goto L52;
        this.g = r20;
        this.h = r21;
        cg(r20, false);
        if (r22 == null) goto L28;
        Object r24 = r22.get("key_is_from_pk_recommend");
    L30:
        if ((r24 instanceof Boolean) == false) goto L32;
        Boolean r25 = (Boolean) r24;
    L33:
        if (r25 == null) goto L35;
        boolean r26 = r25.booleanValue();
    L36:
        if (r26 == false) goto L38;
        int r27 = 2;
    L39:
        k6("game_invite_join_click", r20, r21, r27);
        if (Jf(r20) == false) goto L50;
        Map<String, Object> r28 = getMvpContext().y().getExtendInfo();
        if (r28 != null) goto L44;
        r28 = new LinkedHashMap();
    L44:
        if (r22 == null) goto L46;
        r28.putAll(r22);
    L46:
        GameMessageModel r29 = getMvpContext().Q().j();
        if (r29 == null) goto L49;
        r0 = r29.getSource();
    L49:
        Kf(r20, r21, r0, r28);
    L51:
        Yf(r21);
        getMvpContext().r().pf(r20);
        goto L52
    L50:
        getMvpContext().y().Jf(r20);
        goto L51
    L38:
        r27 = 0;
        goto L39
    L35:
        r26 = false;
        goto L36
    L32:
        r25 = null;
        goto L33
    L28:
        r24 = null;
        goto L30
    }

    public final boolean If() {
        ArrayList r0 = new ArrayList();
        Iterator<T> r1 = getMvpContext().D().lf().iterator();
    L3:
        boolean r3 = false;
        if (r1.hasNext() == false) goto L19;
        com.yy.hiyo.im.base.data.c r2 = (com.yy.hiyo.im.base.data.c) r1.next();
        ImMessageDBBean r4 = r2.a();
        if (r4 != null) goto L8;
    L10:
        if (r3 == false) goto L3;
        Intrinsics.f(r2, "null cannot be cast to non-null type com.yy.im.model.ChatMessageData");
        int r5 = com.yy.base.utils.json.a.f(((com.yy.im.model.a) r2).a.getExtra()).optInt("mGameState", 1);
        if (r5 == 1) goto L16;
        if (r5 != 2) goto L3;
    L16:
        r0.add(r2);
        if (r5 != 1) goto L3;
        return true;
    L8:
        if (r4.getMsgType() != 55) goto L10;
        r3 = true;
        goto L10
    L19:
        return false;
    }

    public final boolean Jf(@NotNull GameInfo r4) {
        Intrinsics.checkNotNullParameter(r4, "gameInfo");
        r4.downloadInfo.setFrom(GameDownloadInfo.DownloadFrom.im);
        if (getMvpContext().Q().A() == false) goto L5;
        GameDownloadInfo.DownloadType r0 = GameDownloadInfo.DownloadType.no_pause;
    L6:
        IGameService r1 = (IGameService) getServiceManager().U(IGameService.class);
        if (r1 != null) goto L11;
        return false;
    L11:
        return r1.Wf(r4, r0);
    L5:
        r0 = GameDownloadInfo.DownloadType.by_hand;
        goto L6
    }

    public final void Kf(@Nullable GameInfo r10, @Nullable String r11, int r12, @Nullable Map<String, ? extends Object> r13) {
        if (getMvpContext().k().df() == true) goto L5;
        return;
    L5:
        if (r10 != null) goto L7;
    L8:
        u.W(new com.yy.im.module.room.refactor.game.d(this));
    L9:
        UserInfoKS r1 = ((com.yy.appbase.service.g0) getServiceManager().U(com.yy.appbase.service.g0.class)).u3(com.yy.appbase.account.b.n());
        Intrinsics.checkNotNullExpressionValue(r1, "getServiceManager().getS…nfo(AccountUtil.getUid())");
        GameInviteData r2 = uf(r11);
        if (r2 == null) goto L12;
        int r3 = r2.mGameTimeLimitType;
    L13:
        Intrinsics.e(r10);
        if (r10.getGameMode() == 6) goto L18;
        if (r10.getGameMode() == 9) goto L18;
    L21:
        String r4 = null;
        if (r13 == null) goto L24;
        Object r5 = r13.get("coinGradeType");
    L26:
        if ((r5 instanceof String) == false) goto L28;
        String r6 = (String) r5;
    L29:
        int r7 = p1.V(r6);
        if (r13 == null) goto L32;
        Object r14 = r13.get("isGold");
    L34:
        if ((r14 instanceof String) == false) goto L36;
        r4 = (String) r14;
    L36:
        IMPKAcceptReqBean r15 = IMPKAcceptReqBean.newBuilder().pk_id(r11).my_sex(r1.sex).accept(true).isGoldGame(p1.S(r4)).my_nick(r1.nick).my_pic_url(r1.avatar).gameVersion(r10.getModulerVer()).coinGradeType(r7).build();
        if (IMPKAcceptReqBean.checkBean(r15) == true) goto L40;
        u.W(new com.yy.im.module.room.refactor.game.e(this));
        return;
    L40:
        getMvpContext().k().cf();
        com.yy.hiyo.game.service.j r0 = (com.yy.hiyo.game.service.j) getServiceManager().U(com.yy.hiyo.game.service.j.class);
        if (r0 != null) goto L43;
    L50:
        getMvpContext().o().ff(Ye());
        getMvpContext().r().Hf(this.z, r12);
        return;
    L43:
        if (GameModeHelper.isTeamMode(r10) == false) goto L48;
        if (r0.I0() == null) goto L50;
        r0.I0().y6(r10.getGid(), this.t, r11, true, Ye(), xf());
        goto L50
    L48:
        if (r0.yn() == null) goto L50;
        r0.yn().mO(r15, zf());
        goto L50
    L32:
        r14 = null;
        goto L34
    L28:
        r6 = null;
        goto L29
    L24:
        r5 = null;
    L18:
        if (r3 != 2) goto L21;
        if (r13 == null) goto L52;
        String r16 = (String) r13.get("roomId");
        String r17 = (String) r13.get("infoPayload");
        getMvpContext().k().cf();
        Za(r10, r11);
        ((com.yy.hiyo.game.service.j) getServiceManager().U(com.yy.hiyo.game.service.j.class)).gl().lz(r16, new d(this, r17, r10));
        return;
    L52:
        return;
    L12:
        r3 = 1;
        goto L13
    L7:
        if (TextUtils.isEmpty(r11) == false) goto L9;
        goto L8
    }

    public final void Nf(@Nullable String r5, int r6) {
        c0 r0 = ServiceManagerProxy.d();
        Intrinsics.e(r0);
        GameInfo r1 = ((com.yy.hiyo.game.service.i) r0.U(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r5);
        boolean r2 = false;
        if (r1 == null) goto L10;
        c0 r3 = ServiceManagerProxy.d();
        if (r3 == null) goto L10;
        IGameService r4 = (IGameService) r3.U(IGameService.class);
        if (r4 == null) goto L10;
        r2 = r4.ry(r1);
    L10:
        if (r6 != 4) goto L12;
    L14:
        wf().l(r5, r6);
        return;
    L12:
        if (r6 == 5) goto L14;
        getMvpContext().r().Ef(r2, r5, r6);
        goto L14
    }

    @Override // com.yy.im.module.room.refactor.callback.a
    public int P4() {
        return this.o;
    }

    public final void Qf(@NotNull Message r10) {
        Intrinsics.checkNotNullParameter(r10, RemoteMessageConst.MessageBody.MSG);
        GameMessageModel r11 = (GameMessageModel) r10.obj;
        if (r11 != null) goto L5;
        return;
    L5:
        if (getServiceManager().U(com.yy.hiyo.game.service.j.class) != null) goto L7;
    L18:
        GameInfo r0 = ((com.yy.hiyo.game.service.i) getServiceManager().U(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r11.getGameId());
        if (r0 == null) goto L23;
        Za(r0, r11.getPkId());
        return;
    L23:
        return;
    L7:
        if (((com.yy.hiyo.game.service.j) getServiceManager().U(com.yy.hiyo.game.service.j.class)).Ei(r11.getPkId()) == true) goto L9;
    L12:
        com.yy.hiyo.game.service.i r2 = (com.yy.hiyo.game.service.i) getServiceManager().U(com.yy.hiyo.game.service.i.class);
        if (r2 == null) goto L18;
        if (GameModeHelper.isTeamMode(r2.getGameInfoByGid(r11.getGameId())) == false) goto L17;
        ((com.yy.hiyo.game.service.j) getServiceManager().U(com.yy.hiyo.game.service.j.class)).I0().fw(r11.getGameId(), r11.getPkId(), r11.getFromUserId(), false, null);
        goto L18
    L17:
        IMGameCancelReqBean r3 = IMGameCancelReqBean.newBuilder().pkId(r11.getPkId()).target_uid(r11.getFromUserId()).build();
        ((com.yy.hiyo.game.service.j) getServiceManager().U(com.yy.hiyo.game.service.j.class)).yn().YN(r3, r11.getGameId(), false, zf());
        goto L18
    L9:
        if (com.yy.im.module.room.utils.e.a() == true) goto L11;
        ((com.yy.hiyo.game.service.j) getServiceManager().U(com.yy.hiyo.game.service.j.class)).KD(r11.getPkId());
    L11:
        ToastUtils.q(Xe(), x0.k(R.string.tips_game_friend_not_support), 1);
        goto L12
    }

    public final void Rf(@Nullable String r2, @Nullable String r3, @Nullable String r4) {
        sf().a(r2, r3, r4);
    }

    public void Sf(@NotNull IMContext r4) {
        Intrinsics.checkNotNullParameter(r4, "mvpContext");
        super.onInit(r4);
        ImRecommendGameInfoManager r5 = ImRecommendGameInfoManager.INSTANCE;
        if (com.yy.base.utils.r.f(r5.getImRecommendGameInfoList(Ye())) == false) goto L5;
        r5.requestIMRecommendGameInfoList(Ye());
    L5:
        com.yy.hiyo.game.service.j r6 = (com.yy.hiyo.game.service.j) getServiceManager().U(com.yy.hiyo.game.service.j.class);
        if (r6 == null) goto L10;
        w r7 = r6.yn();
        if (r7 == null) goto L10;
        r7.XA(zf());
    L10:
        ((com.yy.hiyo.game.service.j) getServiceManager().U(com.yy.hiyo.game.service.j.class)).I0().nM(xf());
        z r8 = z.i();
        r8.p(com.yy.framework.core.e.e, this);
        r8.p(com.yy.hiyo.im.q.j, this);
        ((com.yy.hiyo.game.service.j) getServiceManager().U(com.yy.hiyo.game.service.j.class)).KN(this);
        ((com.yy.hiyo.game.service.j) getServiceManager().U(com.yy.hiyo.game.service.j.class)).ck(tf());
        z.i().p(com.yy.appbase.notify.a.j, this);
        z.i().p(com.yy.appbase.notify.a.k, this);
        bg();
        u.W(new com.yy.im.module.room.refactor.game.b(this));
    }

    public final void Uf(@Nullable GameInfo r1, @Nullable com.yy.im.module.room.callback.b r2) {
        ig(r1, r2);
    }

    @Override // com.yy.im.module.room.refactor.callback.a
    public void V3() {
        wf().b(this.l, this.n);
    }

    @Override // com.yy.im.module.room.refactor.callback.a
    public void Vc(@NotNull GameInfo r13, @Nullable String r14, @Nullable String r15, int r16, @NotNull Map<String, ? extends Object> r17) {
        Intrinsics.checkNotNullParameter(r13, "gameInfo");
        Intrinsics.checkNotNullParameter(r17, "payLoad");
        Ff(r13, r14, System.currentTimeMillis(), null, r17, Ye(), 1, r16);
        getMvpContext().y().Ef(r13);
        com.yy.im.module.room.refactor.callback.a.C2620a.a(this, "game_active_invite_show", r13, r14, 0, 8, null);
    }

    public final void Vf(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "gid");
        if (r4.length() != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L8;
        return;
    L8:
        com.yy.hiyo.game.service.i r1 = (com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class);
        if (r1 == null) goto L21;
        GameInfo r5 = r1.getGameInfoByGid(r4);
        if (r5 != null) goto L13;
        return;
    L13:
        if (r5.getGameMode() == 1) goto L16;
        com.yy.base.logger.m.l("IMViewModel", "not support game mode " + r5.getGameMode(), new Object[0]);
        return;
    L16:
        com.yy.hiyo.game.service.bean.i r2 = new com.yy.hiyo.game.service.bean.i(GameContextDef$JoinFrom.FROM_HOME);
        if (r5.getExt() == null) goto L19;
        r2.addAllKV(r5.getExt());
    L19:
        r2.addExtendValue("game_from", GameContextDef$GameFrom.IM_RANDOM_MATCH.getId());
        ((com.yy.hiyo.game.service.f) getServiceManager().U(com.yy.hiyo.game.service.f.class)).R6(r5, r2, null);
        return;
    L21:
        return;
    L5:
        r0 = false;
        goto L6
    }

    public final void Wf(@NotNull Message r11) {
        Intrinsics.checkNotNullParameter(r11, RemoteMessageConst.MessageBody.MSG);
        Object r0 = r11.obj;
        if ((r0 instanceof GameMessageModel) == true) goto L5;
        return;
    L5:
        if (r11.arg1 != 1) goto L7;
        boolean r1 = true;
    L8:
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.appbase.im.GameMessageModel");
        GameMessageModel r2 = (GameMessageModel) r0;
        if (r2.getToUserId() != Ye()) goto L11;
        com.yy.im.module.room.h r3 = wf();
        Object r4 = r11.obj;
        Intrinsics.f(r4, "null cannot be cast to non-null type com.yy.appbase.im.GameMessageModel");
        r3.p((GameMessageModel) r4, r1, r11.arg2);
        com.yy.framework.core.v.r().a(com.yy.im.msg.a.N);
        return;
    L11:
        com.yy.base.logger.m.l("IMViewModel", "IM_SEND_LOCAL_GAME_INVITE msg ignore, gameMessageModel toUserId: %d is not targetUid: %d", new Object[]{Long.valueOf(r2.getToUserId()), Long.valueOf(Ye())});
        return;
    L7:
        r1 = false;
        goto L8
    }

    public final void Xf() {
        com.yy.base.logger.m.l("IMViewModel", "removeAllGameCardMsg", new Object[0]);
        String r3 = "";
        ArrayList r0 = new ArrayList();     // Catch: Throwable -> L36 Exception -> L38
        Iterator<T> r7 = getMvpContext().D().lf().iterator();     // Catch: Throwable -> L36 Exception -> L38
        int r8 = 0;
    L61:
        if (r7.hasNext() == false) goto L22;
        com.yy.hiyo.im.base.data.c r9 = (com.yy.hiyo.im.base.data.c) r7.next();     // Catch: Throwable -> L32 Exception -> L34
        ImMessageDBBean r10 = r9.a();     // Catch: Throwable -> L32 Exception -> L34
        if (r10 != null) goto L10;
    L12:
        boolean r11 = false;
    L13:
        if (r11 == false) goto L61;
        Intrinsics.f(r9, "null cannot be cast to non-null type com.yy.im.model.ChatMessageData");     // Catch: Throwable -> L32 Exception -> L34
        com.yy.im.model.a r12 = (com.yy.im.model.a) r9;     // Catch: Throwable -> L32 Exception -> L34
        int r13 = com.yy.base.utils.json.a.f(((com.yy.im.model.a) r9).a.getExtra()).optInt("mGameState", 1);     // Catch: Throwable -> L32 Exception -> L34
        if (r13 != 1) goto L61;
        r0.add(r9);     // Catch: Throwable -> L32 Exception -> L34
        if (r13 != 1) goto L61;
        ImGameCardInfo r14 = (ImGameCardInfo) new com.google.gson.e().l(r12.a.getExtra(), ImGameCardInfo.class);     // Catch: Throwable -> L32 Exception -> L34
        GameInfo r15 = r14.mGameInfo;     // Catch: Throwable -> L32 Exception -> L34
        Intrinsics.checkNotNullExpressionValue(r15, "imGameCardInfo.mGameInfo");     // Catch: Throwable -> L32 Exception -> L34
        String r16 = r14.mPkId;     // Catch: Throwable -> L32 Exception -> L34
        Intrinsics.checkNotNullExpressionValue(r16, "imGameCardInfo.mPkId");     // Catch: Throwable -> L32 Exception -> L34
        ag(r15, r16);     // Catch: Exception -> L30 Throwable -> L49
        r8 = r8 + 1;     // Catch: Exception -> L30 Throwable -> L49
        String r17 = r14.mGameInfo.getGname();     // Catch: Exception -> L30 Throwable -> L49
        Intrinsics.checkNotNullExpressionValue(r17, "imGameCardInfo.mGameInfo.gname");     // Catch: Exception -> L30 Throwable -> L49
        r3 = r17;
    L30:
        e = e;
    L40:
        e.printStackTrace();     // Catch: Throwable -> L49
        if (r8 <= 0) goto L81;
        int r1 = 0;
    L43:
        if (r1 >= r8) goto L82;
        String r18 = com.yy.im.utils.b.a.d(0, true, false, r3);
        if (TextUtils.isEmpty(r18) == true) goto L47;
        com.yy.im.model.a r19 = com.yy.im.module.room.utils.b.f(Ye(), r18, System.currentTimeMillis(), true);
        ImMsgVM r20 = getMvpContext().A();
        Intrinsics.checkNotNullExpressionValue(r19, "chatMessageData");
        ImMsgVM.pf(r20, r19, false, 2, null);
    L47:
        r1 = r1 + 1;
        goto L43
    L82:
        return;
    L81:
        return;
    L10:
        if (r10.getMsgType() != 55) goto L12;
        r11 = true;
        goto L13
    L22:
        getMvpContext().A().wf(r0);     // Catch: Exception -> L30 Throwable -> L49
        if (r8 <= 0) goto L48;
        int r2 = 0;
    L25:
        if (r2 >= r8) goto L83;
        String r110 = com.yy.im.utils.b.a.d(0, true, false, r3);
        if (TextUtils.isEmpty(r110) == true) goto L29;
        com.yy.im.model.a r21 = com.yy.im.module.room.utils.b.f(Ye(), r110, System.currentTimeMillis(), true);
        ImMsgVM r22 = getMvpContext().A();
        Intrinsics.checkNotNullExpressionValue(r21, "chatMessageData");
        ImMsgVM.pf(r22, r21, false, 2, null);
    L29:
        r2 = r2 + 1;
        goto L25
    L83:
        return;
    L48:
        return;
    L34:
        e = e;
    L32:
        th = th;
    L50:
        if (r8 <= 0) goto L57;
        int r23 = 0;
    L52:
        if (r23 >= r8) goto L57;
        String r111 = com.yy.im.utils.b.a.d(0, true, false, r3);
        if (TextUtils.isEmpty(r111) == true) goto L56;
        com.yy.im.model.a r24 = com.yy.im.module.room.utils.b.f(Ye(), r111, System.currentTimeMillis(), true);
        ImMsgVM r112 = getMvpContext().A();
        Intrinsics.checkNotNullExpressionValue(r24, "chatMessageData");
        ImMsgVM.pf(r112, r24, false, 2, null);
    L56:
        r23 = r23 + 1;
    L57:
        throw th;
    L49:
        th = th;
    L38:
        e = e;
        r8 = 0;
    L36:
        th = th;
        r8 = 0;
        goto L50
    }

    @Override // com.yy.hiyo.game.service.callback.d
    public void YE(@Nullable GameInviteData r4) {
        com.yy.base.logger.m.l("IMViewModel", "onGameInviteTimeout", new Object[0]);
        Intrinsics.e(r4);
        long r0 = r4.mTargetUid;
        Ye();
    }

    public final void Yf(@Nullable String r4) {
        com.yy.base.logger.m.l("IMViewModel", "removeGameInvite pkId=%s", new Object[]{r4});
        ((com.yy.hiyo.game.service.j) getServiceManager().U(com.yy.hiyo.game.service.j.class)).KD(r4);
    }

    @Override // com.yy.im.module.room.refactor.callback.a
    public void Za(@Nullable GameInfo r2, @Nullable String r3) {
        getMvpContext().D().Za(r2, r3);
    }

    public final void Zf() {
        String r2 = "";
        ArrayList r0 = new ArrayList();     // Catch: Throwable -> L34 Exception -> L36
        Iterator<T> r7 = getMvpContext().D().lf().iterator();     // Catch: Throwable -> L34 Exception -> L36
        int r8 = 0;
    L61:
        if (r7.hasNext() == false) goto L20;
        com.yy.hiyo.im.base.data.c r9 = (com.yy.hiyo.im.base.data.c) r7.next();     // Catch: Throwable -> L30 Exception -> L32
        ImMessageDBBean r10 = r9.a();     // Catch: Throwable -> L30 Exception -> L32
        if (r10 != null) goto L10;
    L12:
        boolean r11 = false;
    L13:
        if (r11 == false) goto L61;
        Intrinsics.f(r9, "null cannot be cast to non-null type com.yy.im.model.ChatMessageData");     // Catch: Throwable -> L30 Exception -> L32
        com.yy.im.model.a r12 = (com.yy.im.model.a) r9;     // Catch: Throwable -> L30 Exception -> L32
        if (com.yy.base.utils.json.a.f(((com.yy.im.model.a) r9).a.getExtra()).optInt("mGameState", 1) != 1) goto L61;
        r0.add(r9);     // Catch: Throwable -> L30 Exception -> L32
        ImGameCardInfo r13 = (ImGameCardInfo) new com.google.gson.e().l(r12.a.getExtra(), ImGameCardInfo.class);     // Catch: Throwable -> L30 Exception -> L32
        GameInfo r14 = r13.mGameInfo;     // Catch: Throwable -> L30 Exception -> L32
        Intrinsics.checkNotNullExpressionValue(r14, "imGameCardInfo.mGameInfo");     // Catch: Throwable -> L30 Exception -> L32
        String r15 = r13.mPkId;     // Catch: Throwable -> L30 Exception -> L32
        Intrinsics.checkNotNullExpressionValue(r15, "imGameCardInfo.mPkId");     // Catch: Throwable -> L30 Exception -> L32
        ag(r14, r15);     // Catch: Exception -> L28 Throwable -> L47
        r8 = r8 + 1;     // Catch: Exception -> L28 Throwable -> L47
        String r16 = r13.mGameInfo.getGname();     // Catch: Exception -> L28 Throwable -> L47
        Intrinsics.checkNotNullExpressionValue(r16, "imGameCardInfo.mGameInfo.gname");     // Catch: Exception -> L28 Throwable -> L47
        r2 = r16;
    L28:
        e = e;
    L38:
        e.printStackTrace();     // Catch: Throwable -> L47
        if (r8 <= 0) goto L79;
        int r1 = 0;
    L41:
        if (r1 >= r8) goto L80;
        String r17 = com.yy.im.utils.b.a.d(0, true, false, r2);
        if (TextUtils.isEmpty(r17) == true) goto L45;
        com.yy.im.model.a r18 = com.yy.im.module.room.utils.b.f(Ye(), r17, System.currentTimeMillis(), true);
        ImMsgVM r19 = getMvpContext().A();
        Intrinsics.checkNotNullExpressionValue(r18, "chatMessageData");
        ImMsgVM.pf(r19, r18, false, 2, null);
    L45:
        r1 = r1 + 1;
        goto L41
    L80:
        return;
    L79:
        return;
    L47:
        th = th;
    L48:
        if (r8 <= 0) goto L55;
        int r20 = 0;
    L50:
        if (r20 >= r8) goto L55;
        String r110 = com.yy.im.utils.b.a.d(0, true, false, r2);
        if (TextUtils.isEmpty(r110) == true) goto L54;
        com.yy.im.model.a r21 = com.yy.im.module.room.utils.b.f(Ye(), r110, System.currentTimeMillis(), true);
        ImMsgVM r111 = getMvpContext().A();
        Intrinsics.checkNotNullExpressionValue(r21, "chatMessageData");
        ImMsgVM.pf(r111, r21, false, 2, null);
    L54:
        r20 = r20 + 1;
    L55:
        throw th;
    L10:
        if (r10.getMsgType() != 55) goto L12;
        r11 = true;
        goto L13
    L20:
        getMvpContext().A().wf(r0);     // Catch: Exception -> L28 Throwable -> L47
        getMvpContext().A().Df(new com.yy.hiyo.im.base.data.e(r0, ListDataState.DEL));     // Catch: Exception -> L28 Throwable -> L47
        if (r8 <= 0) goto L46;
        int r3 = 0;
    L23:
        if (r3 >= r8) goto L81;
        String r112 = com.yy.im.utils.b.a.d(0, true, false, r2);
        if (TextUtils.isEmpty(r112) == true) goto L27;
        com.yy.im.model.a r22 = com.yy.im.module.room.utils.b.f(Ye(), r112, System.currentTimeMillis(), true);
        ImMsgVM r23 = getMvpContext().A();
        Intrinsics.checkNotNullExpressionValue(r22, "chatMessageData");
        ImMsgVM.pf(r23, r22, false, 2, null);
    L27:
        r3 = r3 + 1;
        goto L23
    L81:
        return;
    L46:
        return;
    L32:
        e = e;
    L30:
        th = th;
        goto L48
    L36:
        e = e;
        r8 = 0;
    L34:
        th = th;
        r8 = 0;
        goto L48
    }

    public final void cg(@Nullable GameInfo r1, boolean r2) {
        this.j = r1;
        this.k = r2;
    }

    @Override // com.yy.im.module.room.refactor.callback.a
    public void dd(@Nullable String r1, @Nullable String r2) {
        this.l = r1;
        this.m = r2;
    }

    public final void eg(@Nullable GameMessageModel r14) {
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L6;
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.network_error), 0);
        return;
    L6:
        UserInfoKS r3 = ((com.yy.appbase.service.g0) getServiceManager().U(com.yy.appbase.service.g0.class)).u3(com.yy.appbase.account.b.n());
        Intrinsics.checkNotNullExpressionValue(r3, "getServiceManager().getS…nfo(AccountUtil.getUid())");
        Intrinsics.e(r14);
        int r5 = r14.getType();
        if (r5 == 1) goto L30;
        if (r5 == 2) goto L12;
    L40:
        com.yy.im.module.room.lifecycle.a r0 = getMvpContext().N();
        long r1 = Ye();
        String r15 = r14.getGameId();
        Intrinsics.checkNotNullExpressionValue(r15, "gameMessageModel.gameId");
        r0.d(r1, r15);
        return;
    L12:
        if (TextUtils.isEmpty(r14.getPkId()) == false) goto L15;
        return;
    L15:
        if (getServiceManager().U(IGameService.class) == null) goto L28;
        GameInfo r2 = ((com.yy.hiyo.game.service.i) getServiceManager().U(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r14.getGameId());
        if (r2 != null) goto L20;
        return;
    L20:
        if (GameModeHelper.isTeamMode(r2) == true) goto L22;
        IMPKAcceptReqBean r4 = IMPKAcceptReqBean.newBuilder().pk_id(r14.getPkId()).my_sex(r3.sex).accept(false).my_nick(r3.nick).my_pic_url(r3.avatar).refuse_type(0).gameVersion(r2.getModulerVer()).build();
        if (getServiceManager().U(com.yy.hiyo.game.service.j.class) == null) goto L27;
        ((com.yy.hiyo.game.service.j) getServiceManager().U(com.yy.hiyo.game.service.j.class)).yn().mO(r4, zf());
    L27:
        this.t = 0;
        goto L28
    L22:
        if (getServiceManager().U(com.yy.hiyo.game.service.j.class) == null) goto L27;
        ((com.yy.hiyo.game.service.j) getServiceManager().U(com.yy.hiyo.game.service.j.class)).I0().y6(r14.getGameId(), r14.getGameTemplate(), r14.getPkId(), false, Ye(), xf());
    L28:
        getMvpContext().o().ff(Ye());
        getMvpContext().r().lg(this.z, r14);
        goto L40
    L30:
        if (getServiceManager().U(IGameService.class) == null) goto L40;
        GameInfo r6 = ((com.yy.hiyo.game.service.i) getServiceManager().U(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r14.getGameId());
        if (r6 != null) goto L35;
        return;
    L35:
        if (GameModeHelper.isTeamMode(r6) == true) goto L37;
        ((com.yy.hiyo.game.service.j) getServiceManager().U(com.yy.hiyo.game.service.j.class)).IM(r14.getPkId(), r14.getToUserId(), r14.getGameId(), zf());
        goto L40
    L37:
        if (getServiceManager().U(com.yy.hiyo.game.service.j.class) == null) goto L40;
        this.t = 0;
        ((com.yy.hiyo.game.service.j) getServiceManager().U(com.yy.hiyo.game.service.j.class)).I0().Hp(r14.getGameId(), r14.getPkId(), r14.getToUserId(), xf());
        goto L40
    }

    public final void fg(@NotNull GameInfo r13, @Nullable GameModeInfo r14, @NotNull Map<String, ? extends Object> r15) {
        Intrinsics.checkNotNullParameter(r13, "info");
        Intrinsics.checkNotNullParameter(r15, "payload");
        HiidoReportVM r1 = getMvpContext().r();
        if (getMvpContext().Q().w() == false) goto L5;
        String r2 = "discoverpeople";
    L6:
        r1.jg(4, r2);
        UserInfoKS r7 = ((com.yy.appbase.service.g0) getServiceManager().U(com.yy.appbase.service.g0.class)).u3(com.yy.appbase.account.b.n());
        Intrinsics.checkNotNullExpressionValue(r7, "getServiceManager().getS…nfo(AccountUtil.getUid())");
        this.n = r13.getImGameInviteSource();
        this.o = r13.getPrecipitationSource();
        if (If() == false) goto L11;
        this.j = r13;
        this.C = r14;
        this.B = true;
        Zf();
        return;
    L11:
        if (GameModeHelper.isTeamMode(r13) == false) goto L24;
        if (r14 == null) goto L18;
        com.yy.base.logger.m.l("IMViewModel", "sendInvite gameModeInfo=%d", new Object[]{Integer.valueOf(r14.getId())});
        com.yy.hiyo.game.service.j r16 = (com.yy.hiyo.game.service.j) getServiceManager().U(com.yy.hiyo.game.service.j.class);
        if (r16 == null) goto L29;
        s r4 = r16.I0();
        if (r4 == null) goto L29;
        int r6 = r14.getId();
    L23:
        r4.Lz(r13, r6, r7, Ye(), xf(), getMvpContext().Q().w());
    L29:
        com.yy.im.module.room.lifecycle.a r17 = getMvpContext().N();
        long r0 = Ye();
        String r18 = r13.gid;
        Intrinsics.checkNotNullExpressionValue(r18, "info.gid");
        r17.d(r0, r18);
        return;
    L18:
        com.yy.hiyo.game.service.j r19 = (com.yy.hiyo.game.service.j) getServiceManager().U(com.yy.hiyo.game.service.j.class);
        if (r19 == null) goto L29;
        r4 = r19.I0();
        if (r4 == null) goto L29;
        r6 = r13.getTeamTemplate();
        goto L23
    L24:
        IMGameReqBean r110 = IMGameReqBean.newBuilder().gameId(r13.getGid() + "").mySex(r7.sex).targetUid(Ye()).myNick(r7.nick).myPicUrl(r7.avatar).gameVerion(r13.getModulerVer()).isGoldGame(r13.isGoldMode()).isExperiment(this.i).build();
        com.yy.hiyo.game.service.j r3 = (com.yy.hiyo.game.service.j) getServiceManager().U(com.yy.hiyo.game.service.j.class);
        if (r3 == null) goto L29;
        w r5 = r3.yn();
        if (r5 == null) goto L29;
        r5.Yk(r110, zf(), getMvpContext().Q().w(), r15);
        goto L29
    L5:
        r2 = null;
        goto L6
    }

    public final void hg() {
        GameInfo r1 = this.j;
        if (r1 != null) goto L6;
        return;
    L6:
        if (this.B == false) goto L9;
        Intrinsics.e(r1);
        gg(this, r1, this.C, null, 4, null);
        this.j = null;
        this.C = null;
        this.B = false;
        return;
    }

    public final void jf(@NotNull ArrayList<GameInviteData> r2) {
        Intrinsics.checkNotNullParameter(r2, "inviteList");
        this.A.clear();
        if (r2.size() > 0) goto L5;
        return;
    L5:
        this.A.addAll(r2);
    }

    @Override // com.yy.im.module.room.refactor.callback.a
    public void k6(@Nullable String r10, @Nullable GameInfo r11, @Nullable String r12, int r13) {
        if (r11 != null) goto L4;
        return;
    L4:
        int r4 = wf().g(r12);
        int r5 = wf().i(r12);
        HiidoReportVM.Pf(getMvpContext().r(), r10, r11, r12, r4, r5, false, 32, null);
    }

    public final void mg(@Nullable List<? extends GameInfo> r9) {
        List<GameInviteData> r0 = ((com.yy.hiyo.game.service.j) getServiceManager().U(com.yy.hiyo.game.service.j.class)).yw(com.yy.appbase.account.b.n(), Ye());
        Intrinsics.f(r0, "null cannot be cast to non-null type java.util.ArrayList<com.yy.hiyo.game.base.bean.GameInviteData>");
        ArrayList<GameInviteData> r1 = (ArrayList) r0;
        if (r1.size() <= 0) goto L47;
        boolean r2 = false;
        String r3 = null;
        if (getMvpContext().Q().j() == null) goto L19;
        if (r9 == null) goto L19;
        int r4 = r9.size();
        int r5 = 0;
    L8:
        if (r5 >= r4) goto L19;
        GameInfo r6 = r9.get(r5);
        if (r6 == null) goto L18;
        String r7 = r6.getGid();
        GameMessageModel r8 = getMvpContext().Q().j();
        if (r8 == null) goto L14;
        String r10 = r8.getGameId();
    L16:
        if (Intrinsics.c(r7, r10) == false) goto L18;
    L20:
        jf(r1);
        if (getMvpContext().Q().j() == null) goto L35;
        GameMessageModel r11 = getMvpContext().Q().j();
        if (r11 != null) goto L25;
    L27:
        if (r2 == false) goto L35;
        c0 r12 = ServiceManagerProxy.d();
        if (r12 == null) goto L35;
        com.yy.hiyo.game.service.i r13 = (com.yy.hiyo.game.service.i) r12.U(com.yy.hiyo.game.service.i.class);
        GameMessageModel r14 = getMvpContext().Q().j();
        if (r14 == null) goto L33;
        String r15 = r14.getGameId();
    L34:
        r6 = r13.getGameInfoByGid(r15);
        goto L35
    L33:
        r15 = null;
        goto L34
    L25:
        if (r11.getGameTimeLimitType() != 2) goto L27;
        r2 = true;
    L35:
        if (r6 != null) goto L37;
        return;
    L37:
        if (getMvpContext().Q().j() == null) goto L49;
        this.g = r6;
        GameMessageModel r16 = getMvpContext().Q().j();
        if (r16 == null) goto L41;
        r3 = r16.getPkId();
    L41:
        this.h = r3;
        getMvpContext().y().Jf(r6);
        return;
    L49:
        return;
    L14:
        r10 = null;
    L18:
        r5 = r5 + 1;
    L19:
        r6 = null;
        goto L20
    }

    public final boolean nf(@Nullable String r3) {
        return ((IGameService) getServiceManager().U(IGameService.class)).ax(r3);
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable y r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        int r0 = r3.a;
        if (r0 != com.yy.appbase.notify.a.j) goto L10;
        Object r4 = r3.b;
        if ((r4 instanceof GameInfo) == false) goto L15;
        Pf((GameInfo) r4);
        return;
    L15:
        return;
    L10:
        if (r0 != com.yy.appbase.notify.a.k) goto L17;
        Object r5 = r3.b;
        if ((r5 instanceof DownloadGameErrorInfo) == false) goto L18;
        Of((DownloadGameErrorInfo) r5);
        return;
    L18:
        return;
    }

    public final void og(@Nullable GameInfo r1) {
        this.v = r1;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public final void onCreate() {
        if (com.yy.base.env.a.e() == true) goto L6;
        u.X(new e(this), 300);
        return;
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        this.D = null;
        Xf();
        if (getServiceManager().U(com.yy.hiyo.game.service.j.class) == null) goto L6;
        com.yy.base.logger.m.l("IMViewModel", "onWindowDetach解绑游戏监听", new Object[0]);
        ((com.yy.hiyo.game.service.j) getServiceManager().U(com.yy.hiyo.game.service.j.class)).yn().EL(zf());
    L6:
        if (getServiceManager().U(com.yy.hiyo.game.service.j.class) == null) goto L8;
        ((com.yy.hiyo.game.service.j) getServiceManager().U(com.yy.hiyo.game.service.j.class)).I0().Rr(xf());
    L8:
        ((com.yy.hiyo.game.service.j) getServiceManager().U(com.yy.hiyo.game.service.j.class)).vx(this);
        ((com.yy.hiyo.game.service.j) getServiceManager().U(com.yy.hiyo.game.service.j.class)).tz(tf());
        z.i().t(com.yy.hiyo.im.q.j, this);
        z.i().t(com.yy.appbase.notify.a.j, this);
        z.i().t(com.yy.appbase.notify.a.k, this);
        wf().n();
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        Sf((IMContext) r1);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        if (getMvpContext().Q().x() == true) goto L5;
        return;
    L5:
        if (p1.G(getMvpContext().Q().h()) == true) goto L7;
        return;
    L7:
        if (getMvpContext().i().Nz() == false) goto L9;
        ((com.yy.hiyo.wallet.base.h) getServiceManager().U(com.yy.hiyo.wallet.base.h.class)).uJ(true);
    L9:
        GameInfo r0 = ((com.yy.hiyo.game.service.i) getServiceManager().U(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(getMvpContext().Q().h());
        if (r0 != null) goto L12;
    L16:
        getMvpContext().Q().K(false);
        getMvpContext().Q().O("");
        return;
    L12:
        if (r0.getGameMode() != 1) goto L16;
        if (r0.getScreenDire() != 1) goto L16;
        kg();
        goto L16
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        if (getServiceManager().U(com.yy.hiyo.game.service.j.class) == null) goto L5;
        ((com.yy.hiyo.game.service.j) getServiceManager().U(com.yy.hiyo.game.service.j.class)).yn().XA(zf());
    L5:
        ((com.yy.hiyo.game.service.i) getServiceManager().U(com.yy.hiyo.game.service.i.class)).getIMGameInfoList();
        if (com.yy.base.env.a.e() == true) goto L9;
        qg();
        getMvpContext().r().m809if();
        return;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public final void onStart() {
        ng();
    }

    public final void pg(boolean r1) {
        this.p = r1;
    }

    @Override // com.yy.im.module.room.refactor.callback.a
    public void rd(boolean r1) {
        this.p = r1;
    }

    public void rg(int r11, boolean r12, boolean r13, @NotNull String r14) {
        Intrinsics.checkNotNullParameter(r14, "gname");
        com.yy.base.logger.m.l("IMViewModel", "showGameInviteTips operate:%d isTimeout:%b", new Object[]{Integer.valueOf(r11), Boolean.valueOf(r13)});
        if (r11 == 2) goto L8;
        String r6 = com.yy.im.utils.b.a.d(r11, r12, r13, r14);
        if (TextUtils.isEmpty(r6) == true) goto L9;
        com.yy.im.model.a r15 = com.yy.im.module.room.utils.b.f(Ye(), r6, System.currentTimeMillis(), r12);
        ImMsgVM r16 = getMvpContext().A();
        Intrinsics.checkNotNullExpressionValue(r15, "chatMessageData");
        ImMsgVM.pf(r16, r15, false, 2, null);
        return;
    L9:
        return;
    }

    public final void sg() {
        int r2 = 0;
        com.yy.base.logger.m.l("IMViewModel", "showInviteCard size:%d", new Object[]{Integer.valueOf(this.A.size())});
        int r0 = this.A.size();
    L3:
        if (r2 >= r0) goto L14;
        final GameInviteData r1 = this.A.get(r2);
        final HashMap r3 = new HashMap();
        if ((r1 instanceof IndieGameInviteData) == false) goto L7;
        IndieGameInviteData r4 = (IndieGameInviteData) r1;
        String r5 = r4.getRoomId();
        Intrinsics.checkNotNullExpressionValue(r5, "data.roomId");
        r3.put("roomId", r5);
        String r6 = r4.getInfoPayload();
        Intrinsics.checkNotNullExpressionValue(r6, "data.infoPayload");
        r3.put("infoPayload", r6);
    L7:
        long r7 = Ye();
        GameInfo r8 = r1.mGameInfo;
        if (r8 == null) goto L10;
        String r9 = r8.gid;
    L11:
        if (r9 != null) goto L13;
        r9 = "";
    L13:
        Af(r7, r9, new IMGameVM$showInviteCard$1(this, r1, r3));
        r2 = r2 + 1;
        goto L3
    L10:
        r9 = null;
        goto L11
    L14:
        this.A.clear();
    }

    public final boolean tg() {
        com.yy.base.logger.m.l("IMViewModel", "removeAllGameCardMsg", new Object[0]);
        boolean r0 = If();
        if (r0 == false) goto L5;
        com.yy.framework.core.ui.dialog.frame.h r1 = new com.yy.framework.core.ui.dialog.frame.h(Xe());
        r1.x(new f0(x0.k(R.string.tips_dialog_exit_im_cancel_game_invite), x0.k(R.string.btn_dialog_exit_im_cancel_game_invite_confirm), x0.k(R.string.btn_dialog_exit_im_cancel_game_invite_cancel), true, true, new f(r1, this)));
    L5:
        return r0;
    }

    @Override // com.yy.im.module.room.refactor.callback.a
    public void y3() {
        wf().c(this.l, this.o);
    }

    public final boolean yf() {
        return this.p;
    }
}
