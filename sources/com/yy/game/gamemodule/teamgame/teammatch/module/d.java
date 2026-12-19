package com.yy.game.gamemodule.teamgame.teammatch.module;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.hiyo.grace.v1;
import com.live.party.R;
import com.yy.appbase.http.BaseResponseBean;
import com.yy.appbase.http.HttpUtil;
import com.yy.appbase.http.INetRespOriginJsonParseCallback;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.appbase.ui.dialog.m0;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.GroupChatClassificationData;
import com.yy.appbase.unifyconfig.config.TeamMatchGameGroupThemeConfig;
import com.yy.appbase.unifyconfig.config.c5;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.event.kvo.list.KvoListHelper;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.e0;
import com.yy.game.gamemodule.teamgame.teammatch.model.TeamInfo;
import com.yy.game.gamemodule.teamgame.teammatch.provider.TeamRoomDataModel;
import com.yy.game.gamemodule.teamgame.teammatch.ui.AbsTeamMatchWindow;
import com.yy.game.gamemodule.teamgame.teammatch.ui.TeamMatchLandWindow;
import com.yy.game.gamerecom.RecomGameApi;
import com.yy.hiyo.channel.base.bean.o0;
import com.yy.hiyo.game.base.BarrageInfo;
import com.yy.hiyo.game.base.GameModel;
import com.yy.hiyo.game.base.GameNotificationDef;
import com.yy.hiyo.game.base.TeamUserInfo;
import com.yy.hiyo.game.base.bean.CheckGoinConifg;
import com.yy.hiyo.game.base.bean.GameGroupEnterParams;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.bean.IGameDialogCallback;
import com.yy.hiyo.game.base.config.GameShareConfig;
import com.yy.hiyo.game.base.gamemode.GameModeInfo;
import com.yy.hiyo.game.base.teamgame.GameGroupInviteInfo;
import com.yy.hiyo.game.base.teamgame.IInviteCallback;
import com.yy.hiyo.game.base.teamgame.InviteEntrance;
import com.yy.hiyo.game.base.teamgame.InviteEntranceItem;
import com.yy.hiyo.game.base.teamgame.InviteFriendData;
import com.yy.hiyo.game.base.teamgame.InviteFriendItem;
import com.yy.hiyo.game.framework.bean.GamePlayCountBean;
import com.yy.hiyo.game.framework.report.GameStateDef$GAME_FINISH_REASON;
import com.yy.hiyo.game.service.IGameService;
import com.yy.hiyo.game.service.bean.GameContextDef$JoinFrom;
import com.yy.hiyo.user.base.profilesource.ProfileReportBean;
import com.yy.webservice.WebEnvSettings;
import com.yy.webservice.client.IWebBusinessCallBack;
import com.yy.webservice.client.IWebBusinessHandler;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import net.ihago.act.api.goldcoingame.GameResultState;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public class d extends com.yy.framework.core.l implements com.yy.game.gamemodule.teamgame.teammatch.module.b {
    protected int A;
    private List<com.yy.game.gamerecom.bean.a> B;
    private long C;
    protected TeamMatchGameGroupThemeConfig D;
    private boolean E;
    private boolean F;
    private IInviteCallback G;
    private com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.o H;
    private com.yy.game.gamemodule.teamgame.teammatch.services.a I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private com.yy.game.gamemodule.teamgame.teammatch.services.i f902J;
    private volatile int K;
    protected final com.yy.base.event.kvo.helper.a L;
    public int M;
    String[] N;
    public com.yy.game.gamemodule.teamgame.teammatch.services.k a;
    public AbsTeamMatchWindow b;
    public volatile String c;
    public UserInfoKS d;
    public List<UserInfoKS> f;
    protected int g;
    public boolean h;
    private com.yy.appbase.util.m i;
    public int j;
    private long k;
    public long l;
    private boolean m;
    private com.yy.game.gamemodule.teamgame.teammatch.interfaces.c n;
    public volatile boolean o;
    public GameInfo p;
    protected List<TeamUserInfo> q;
    protected boolean r;
    protected int s;
    protected boolean t;
    protected com.yy.hiyo.game.service.bean.l u;
    protected boolean v;
    protected List<Long> w;
    private List<Long> x;
    protected long y;
    protected long z;

    class a implements h0 {
        final /* synthetic */ d a;

        a(d r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
            this.a.TO(false);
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
            this.a.bP();
        }
    }

    class a0 implements com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.f {
        final /* synthetic */ d a;

        a0(d r1) {
            this.a = r1;
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.f
        public void a(TeamInfo r5) {
            d r0 = this.a;
            if (r0.b != null) goto L6;
            return;
        L6:
            if (r5 != null) goto L9;
            com.yy.base.logger.m.d("TeamMatchWindowController", "getPlayingTeamInfo teamino=null", new Object[0]);
            return;
        L9:
            com.yy.game.gamemodule.teamgame.teammatch.services.k r1 = r0.a;
            if (r1 != null) goto L12;
            return;
        L12:
            if (r1.a() != null) goto L14;
            return;
        L14:
            if (this.a.a.a().l() != null) goto L16;
            return;
        L16:
            if (r5.getGameId().equals(this.a.a.a().l().getGid()) == true) goto L18;
            this.a.eP(r5);
        L18:
            com.yy.base.logger.m.l("TeamMatchWindowController", "getPlayingTeamInfo teamino=%s", new Object[]{r5});
            this.a.c = r5.getTeamId();
            this.a.LP(r5);
            if (com.yy.base.g.f == false) goto L29;
            boolean r6 = d1.g("gameautofirstpagerandom", false);
            boolean r2 = d1.g("gameautofirstpage", false);
            boolean r3 = d1.g("gameautoopen", false);
            if (r2 == true) goto L24;
            if (r3 == true) goto L24;
            if (r6 == true) goto L24;
            return;
        L24:
            com.yy.base.logger.m.l("qiantao", "retry game", new Object[0]);
            this.a.NO();
            return;
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.f
        public void b(long r5) {
            if (this.a.b != null) goto L5;
            return;
        L5:
            com.yy.base.logger.m.l("TeamMatchWindowController", "onTeamInfoGetFailed teamino=%d", new Object[]{Long.valueOf(r5)});
            if (r5 != 10000) goto L9;
            ToastUtils.q(d.GO(this.a), x0.k(R.string.team_info_get_fail), 0);
            this.a.TO(false);
            return;
        }
    }

    class b implements DialogInterface.OnCancelListener {
        final /* synthetic */ d a;

        b(d r1) {
            this.a = r1;
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface r2) {
            this.a.TO(false);
        }
    }

    class b0 implements com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.e {
        final /* synthetic */ d a;

        b0(d r1) {
            this.a = r1;
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.e
        public void a(long r3) {
            d r0 = this.a;
            if (r0.b != null) goto L5;
            return;
        L5:
            r0.WO();
            com.yy.base.logger.m.l("TeamMatchWindowController", "获取游戏房间信息失败，code=%d", new Object[]{Long.valueOf(r3)});
            ToastUtils.q(d.IO(this.a), x0.k(R.string.game_info_get_fail), 0);
            this.a.TO(false);
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.e
        public void b(String r3, String r4, int r5, String r6, List<TeamUserInfo> r7) {
            if (this.a.b != null) goto L5;
            return;
        L5:
            com.yy.base.logger.m.l("TeamMatchWindowController", "获取游戏房间信息成功，gameid=%s,roomid=%s", new Object[]{r3, r4});
            this.a.WO();
            d.HO(this.a, r3, r4, r6, r7);
        }
    }

    class c implements h0 {
        final /* synthetic */ d a;

        c(d r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
            this.a.TO(false);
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
            this.a.cP();
        }
    }

    class c0 implements com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.r {
        final /* synthetic */ d a;

        c0(d r1) {
            this.a = r1;
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.r
        public void a(String r2, String r3, long r4) {
            this.a.CP(r2, r3, r4);
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.r
        public void b(String r7, int r8, String r9, String r10) {
            d r0 = this.a;
            r0.DP(r7, r8, r9, r10, r0.p);
        }
    }

    /* JADX INFO: renamed from: com.yy.game.gamemodule.teamgame.teammatch.module.d$d, reason: collision with other inner class name */
    class DialogInterfaceOnCancelListenerC0940d implements DialogInterface.OnCancelListener {
        final /* synthetic */ d a;

        DialogInterfaceOnCancelListenerC0940d(d r1) {
            this.a = r1;
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface r2) {
            this.a.TO(false);
        }
    }

    class d0 implements Runnable {
        private String a;
        private String b;
        private List<TeamUserInfo> c;
        final /* synthetic */ d d;

        d0(d r1, String r2, String r3, List<TeamUserInfo> r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = new ArrayList(r4);
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.game.gamemodule.teamgame.teammatch.services.k r0 = this.d.a;
            if (r0 != null) goto L5;
            return;
        L5:
            if (r0.a() != null) goto L7;
            return;
        L7:
            if (this.d.a.a().l() == null) goto L12;
            d r1 = this.d;
            d.HO(r1, r1.a.a().l().getGid(), this.a, this.b, this.c);
            return;
        }
    }

    class e implements com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.o {
        final /* synthetic */ d a;

        class a implements com.yy.appbase.service.callback.t {
            final /* synthetic */ e a;

            a(e r1) {
                this.a = r1;
            }

            @Override // com.yy.appbase.service.callback.t
            public void a(String r1, long r2) {
                if (this.a.a.b != null) goto L5;
                return;
            L5:
                com.yy.base.logger.m.l("TeamMatchWindowController", "get cancelled match userinfo failed", new Object[0]);
            }

            @Override // com.yy.appbase.service.callback.t
            public void b(@NonNull List<UserInfoKS> r3) {
                if (this.a.a.b != null) goto L5;
                return;
            L5:
                if (r3 != null) goto L7;
                return;
            L7:
                if (r3.size() <= 0) goto L12;
                UserInfoKS r4 = r3.get(0);
                com.yy.appbase.ui.toast.h.c(d.JO(this.a.a, r4), 0);
                return;
            }
        }

        e(d r1) {
            this.a = r1;
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.o
        public void a(String r4, String r5, TeamUserInfo r6) {
            if (r6 != null) goto L4;
            return;
        L4:
            if (r6.getUid() == com.yy.appbase.account.b.n()) goto L9;
            ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).EB(r6.getUid(), new a(this));
            return;
        }
    }

    class f implements com.yy.appbase.callback.b<List<com.yy.game.gamerecom.bean.a>> {
        final /* synthetic */ d a;

        f(d r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(List<com.yy.game.gamerecom.bean.a> r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, String r2, Object... r3) {
        }

        public void a(List<com.yy.game.gamerecom.bean.a> r1, Object... r2) {
            d.KO(this.a, r1);
        }
    }

    class g implements com.yy.game.gamemodule.teamgame.teammatch.services.a {
        final /* synthetic */ d a;

        g(d r1) {
            this.a = r1;
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.services.a
        public void a(List<BarrageInfo> r1) {
        }
    }

    class h implements com.yy.game.gamemodule.teamgame.teammatch.services.i {
        final /* synthetic */ d a;

        class a implements Runnable {
            final /* synthetic */ TeamInfo a;
            final /* synthetic */ h b;

            a(h r1, TeamInfo r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                d r0 = this.b.a;
                if (r0.b == null) goto L8;
                com.yy.base.logger.m.l("TeamMatchWindowController", "onTeamMatchSuccess=unbind -mTeamId=%s", new Object[]{r0.c});
                d r2 = this.b.a;
                r2.NP(r2.c);
                this.b.a.c = this.a.getTeamId();
                com.yy.base.logger.m.l("TeamMatchWindowController", "onTeamMatchSuccess=bind -mTeamId=%s", new Object[]{this.b.a.c});
                if (p1.G(this.b.a.c) == false) goto L9;
                d r1 = this.b.a;
                d.LO(r1, r1.c);
                return;
            L9:
                return;
            }
        }

        h(d r1) {
            this.a = r1;
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.services.i
        public void a(TeamInfo r8) {
            if (com.yy.hiyo.game.framework.report.metric.a.a <= 0) goto L5;
            long r0 = SystemClock.elapsedRealtime() - com.yy.hiyo.game.framework.report.metric.a.a;
        L6:
            com.yy.hiyo.game.framework.report.metric.a.a = 0;
            if (this.a.b != null) goto L9;
            return;
        L9:
            int r3 = 0;
            if (r8 != null) goto L13;
            com.yy.base.logger.m.l("TeamMatchWindowController", "onTeamMatchSuccess teamInfo=null", new Object[0]);
            com.yy.hiyo.game.framework.report.metric.b.a("pkGame/TeamMatchNotify", r0, "2006");
            return;
        L13:
            com.yy.hiyo.game.framework.report.metric.b.a("pkGame/TeamMatchNotify", r0, "0");
            com.yy.base.taskexecutor.u.W(new a(this, r8));
            if (r8.getTeamUserInfoList() == null) goto L16;
            int r1 = r8.getTeamUserInfoList().size();
        L17:
            StringBuilder r2 = new StringBuilder();
        L18:
            if (r3 >= r1) goto L23;
            r2.append(r8.getTeamUserInfoList().get(r3).getUid());
            if (r3 == (r1 - 1)) goto L22;
            r2.append(",");
        L22:
            r3 = r3 + 1;
            goto L18
        L23:
            com.yy.yylite.commonbase.hiido.a r9 = this.a.TP("match_success");
            r9.p("member_num", String.valueOf(this.a.M));
            r9.p("match_time", String.valueOf(System.currentTimeMillis() - this.a.l));
            d r4 = this.a;
            r9.p("team_time", String.valueOf(r4.l - d.vO(r4)));
            r9.p("opponent_uid", r2.toString());
            int r5 = this.a.g;
            if (r5 <= 0) goto L27;
            if (r1 != r5) goto L27;
            r9.p("open_time", String.valueOf(System.currentTimeMillis() - d.vO(this.a)));
        L27:
            com.yy.yylite.commonbase.hiido.i.O(r9);
            return;
        L16:
            r1 = 0;
            goto L17
        L5:
            r0 = 0;
            goto L6
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.services.i
        public void b(long r1) {
        }
    }

    class i implements Runnable {
        final /* synthetic */ List a;
        final /* synthetic */ d b;

        i(d r1, List r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            d.wO(this.b, this.a);
        }
    }

    class j implements com.yy.appbase.service.callback.a0 {
        final /* synthetic */ List a;
        final /* synthetic */ d b;

        class a implements Runnable {
            final /* synthetic */ j a;

            a(j r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                d r0 = this.a.b;
                r0.XP(r0.f);
            }
        }

        j(d r1, List r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.service.callback.a0
        public void a(int r4, String r5, String r6) {
            if (this.b.b == null) goto L25;
            int r7 = 0;
            com.yy.base.logger.m.l("TeamMatchWindowController", "load user info failed, msg = %s", new Object[]{r5});
            if (this.a.size() <= 0) goto L26;
            com.yy.game.gamemodule.teamgame.teammatch.services.k r8 = this.b.a;
            if (r8 != null) goto L9;
            return;
        L9:
            if (r8.b() != null) goto L11;
            return;
        L11:
            if (this.b.a.b().wp(this.b.c) == null) goto L29;
            List<TeamUserInfo> r9 = this.b.a.b().wp(this.b.c).getTeamUserInfoList();
            if (r9 != null) goto L15;
            return;
        L15:
            if (this.a.equals(r9) == false) goto L31;
            this.b.f.clear();
        L18:
            if (r7 >= r9.size()) goto L20;
            this.b.f.add(((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(r9.get(r7).getUid()));
            r7 = r7 + 1;
            goto L18
        L20:
            com.yy.base.taskexecutor.u.W(new a(this));
            if (d.xO(this.b) != 0) goto L32;
            d.zO(this.b);
            this.b.vP(this.a);
            return;
        L32:
            return;
        L31:
            return;
        L29:
            return;
        L26:
            return;
        }

        @Override // com.yy.appbase.service.callback.a0
        public void b(int r10, List<UserInfoKS> r11) {
            int r12 = 0;
            com.yy.base.logger.m.l("TeamMatchWindowController", "load user info success", new Object[0]);
            d r0 = this.b;
            if (r0.b == null) goto L27;
            d.yO(r0, 0);
            if (r11 != null) goto L7;
            return;
        L7:
            this.b.f.clear();
        L9:
            if (r12 >= this.a.size()) goto L19;
            TeamUserInfo r1 = (TeamUserInfo) this.a.get(r12);
            UserInfoKS r2 = null;
            Iterator<UserInfoKS> r3 = r11.iterator();
        L12:
            if (r3.hasNext() == false) goto L16;
            UserInfoKS r4 = r3.next();
            if (r1.getUid() != r4.uid) goto L12;
            r2 = r4;
        L16:
            if (r2 != null) goto L18;
            r2 = ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(r1.getUid());
        L18:
            this.b.f.add(r2);
            r12 = r12 + 1;
            goto L9
        L19:
            d r13 = this.b;
            r13.XP(r13.f);
            return;
        }

        @Override // com.yy.appbase.service.callback.a0
        public int id() {
            return 0;
        }
    }

    class k implements com.yy.appbase.callback.b<com.yy.hiyo.game.coins.a> {
        final /* synthetic */ d a;

        k(d r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(com.yy.hiyo.game.coins.a r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, String r2, Object... r3) {
        }

        public void a(com.yy.hiyo.game.coins.a r8, Object... r9) {
            AbsTeamMatchWindow r0 = this.a.b;
            if (r0 == null) goto L13;
            if (r8 != null) goto L6;
            return;
        L6:
            if (r8.f() != GameResultState.kStateReachLimit.getValue()) goto L8;
            int r10 = R.string.tips_up_to_limit;
        L9:
            r0.hd(x0.k(r10), r8.b(), r8.a(), true);
            if (r8.a() <= 0) goto L15;
            this.a.b.gd();
            return;
        L15:
            return;
        L8:
            r10 = R.string.tips_my_coins;
            goto L9
        }
    }

    class l implements Runnable {
        final /* synthetic */ d a;

        l(d r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.RP();
        }
    }

    class m implements com.yy.appbase.service.callback.a0 {
        final /* synthetic */ List a;
        final /* synthetic */ d b;

        m(d r1, List r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.service.callback.a0
        public void a(int r1, String r2, String r3) {
        }

        @Override // com.yy.appbase.service.callback.a0
        public void b(int r9, List<UserInfoKS> r10) {
            if (this.b.b != null) goto L5;
            return;
        L5:
            ArrayList r11 = new ArrayList();
            if (r10 == null) goto L16;
            Iterator r0 = this.a.iterator();
        L9:
            if (r0.hasNext() == false) goto L16;
            long r1 = ((Long) r0.next()).longValue();
            Iterator<UserInfoKS> r3 = r10.iterator();
        L12:
            if (r3.hasNext() == false) goto L9;
            UserInfoKS r4 = r3.next();
            if (r4.uid != r1) goto L12;
            r11.add(r4);
        L16:
            this.b.b.Vc(r11);
        }

        @Override // com.yy.appbase.service.callback.a0
        public int id() {
            return 0;
        }
    }

    class n implements com.yy.appbase.callback.b<CheckGoinConifg> {
        final /* synthetic */ d a;

        class a implements com.yy.appbase.callback.b<CheckGoinConifg> {
            final /* synthetic */ n a;

            a(n r1) {
                this.a = r1;
            }

            @Override // com.yy.appbase.callback.b
            public /* bridge */ /* synthetic */ void O1(CheckGoinConifg r1, Object[] r2) {
                a(r1, r2);
            }

            @Override // com.yy.appbase.callback.b
            public void W8(int r1, String r2, Object... r3) {
            }

            public void a(CheckGoinConifg r5, Object... r6) {
                if (r5 == null) goto L8;
                com.yy.base.logger.m.l("TeamMatchWindowController", "check opponent user coins back,status:%d", new Object[]{Integer.valueOf(r5.status)});
                if (r5.status != 1) goto L6;
                d.AO(this.a.a);
                return;
            L6:
                ToastUtils.q(d.BO(this.a.a), x0.k(R.string.tips_someone_coin_not_enought), 0);
                return;
            }
        }

        n(d r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(CheckGoinConifg r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, String r2, Object... r3) {
            com.yy.base.featurelog.d.b("FTGameCoins", "TeamMatchWindowController onMatchClicked MSG_CHECK_SELF_COIN_ENOUGH failed", new Object[0]);
        }

        public void a(CheckGoinConifg r12, Object... r13) {
            Object[] r0 = new Object[1];
            if (r12 != null) goto L5;
            int r2 = 0;
        L6:
            r0[0] = Integer.valueOf(r2);
            com.yy.base.featurelog.d.b("FTGameCoins", "TeamMatchWindowController onMatchClicked MSG_CHECK_SELF_COIN_ENOUGH success state: %s", r0);
            d r1 = this.a;
            if (r1.b != null) goto L10;
            com.yy.base.featurelog.d.b("FTGameCoins", "TeamMatchWindowController onMatchClicked MSG_CHECK_SELF_COIN_ENOUGH, mTeamMatchWindow = null", new Object[0]);
            return;
        L10:
            Object r3 = r1.sendMessageSync(com.yy.hiyo.game.framework.msg.a.x);
            if ((r3 instanceof Long) == false) goto L15;
            d r4 = this.a;
            if (r4.t == false) goto L15;
            r4.b.hd(x0.k(R.string.tips_my_coins), ((Long) r3).longValue(), 0, false);
        L15:
            if (r12 != null) goto L17;
            return;
        L17:
            if (r12.status != 1) goto L44;
            TeamInfo r14 = TeamRoomDataModel.instance.getTeamInfo(this.a.c);
            if (r14 == null) goto L36;
            List<TeamUserInfo> r15 = r14.getTeamUserInfoList();
            ArrayList r5 = new ArrayList();
            Iterator<TeamUserInfo> r16 = r15.iterator();
        L22:
            if (r16.hasNext() == false) goto L27;
            TeamUserInfo r6 = r16.next();
            if (r6 == null) goto L22;
            r5.add(Long.valueOf(r6.getUid()));
            goto L22
        L27:
            if (r5.size() == 1) goto L29;
        L31:
            r5.remove(Long.valueOf(com.yy.appbase.account.b.n()));
            com.yy.base.logger.m.d("TeamMatchWindowController", "check other coins:%s", new Object[]{r5});
            if (r5.isEmpty() == false) goto L35;
            d.AO(this.a);
            return;
        L35:
            this.a.sendMessage(com.yy.hiyo.game.framework.msg.a.v, -1, -1, new CheckGoinConifg(new a(this), this.a.p, r5));
            return;
        L29:
            if (r5.contains(Long.valueOf(com.yy.appbase.account.b.n())) == false) goto L31;
            d.AO(this.a);
            return;
        L36:
            com.yy.base.logger.m.d("TeamMatchWindowController", "team info null, match fail!", new Object[0]);
            return;
        L44:
            return;
        L5:
            r2 = r12.status;
            goto L6
        }
    }

    class o implements IGameDialogCallback {
        final /* synthetic */ d a;

        o(d r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.base.bean.IGameDialogCallback
        public void onCancel() {
        }

        @Override // com.yy.hiyo.game.base.bean.IGameDialogCallback
        public void onOk() {
            d.CO(this.a);
        }
    }

    class p implements com.yy.game.gamerecom.a {
        final /* synthetic */ d a;

        p(d r1) {
            this.a = r1;
        }

        @Override // com.yy.game.gamerecom.a
        public void a(@NotNull com.yy.game.gamerecom.bean.b r1, @NotNull String r2) {
            d.CO(this.a);
        }

        @Override // com.yy.game.gamerecom.a
        public void c(@NotNull GameInfo r1, boolean r2, @NotNull String r3) {
            d.CO(this.a);
        }
    }

    class q implements h0 {
        final /* synthetic */ d a;

        q(d r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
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
            this.a.TO(true);
        }
    }

    class r implements h0 {
        final /* synthetic */ d a;

        r(d r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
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
            this.a.tc();
        }
    }

    class s implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ int b;
        final /* synthetic */ d c;

        class a implements IWebBusinessCallBack {
            final /* synthetic */ s a;

            a(s r1) {
                this.a = r1;
            }

            @Override // com.yy.webservice.client.IWebBusinessCallBack
            public void onWebBusinessCreated(IWebBusinessHandler r1) {
            }

            @Override // com.yy.webservice.client.IWebBusinessCallBack
            public void onWebBusinessDestroyed(IWebBusinessHandler r2) {
                com.yy.yylite.commonbase.hiido.i.O(this.a.c.TP("click_return_game_rule"));
            }
        }

        s(d r1, String r2, int r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            WebEnvSettings r0 = new WebEnvSettings();
            r0.url = this.a;
            r0.usePageTitle = true;
            r0.isFullScreen = false;
            r0.disablePullRefresh = true;
            r0.backBtnResId = R.drawable.icon_nav_back;
            r0.webviewFeature = 1;
            r0.orientation = this.b;
            com.yy.appbase.service.h0 r1 = (com.yy.appbase.service.h0) this.c.getServiceManager().U(com.yy.appbase.service.h0.class);
            if (r1 == null) goto L6;
            r1.loadUrl(r0);
            r1.Ze(new a(this));
            return;
        }
    }

    class t implements com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.n {
        final /* synthetic */ d a;

        t(d r1) {
            this.a = r1;
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.n
        public void a(String r3) {
            d r4 = this.a;
            if (r4.b != null) goto L5;
            return;
        L5:
            r4.WO();
            com.yy.base.logger.m.l("TeamMatchWindowController", "team match cancel success", new Object[0]);
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.n
        public void b(String r3, long r4) {
            d r5 = this.a;
            if (r5.b != null) goto L5;
            return;
        L5:
            r5.WO();
            ToastUtils.q(d.DO(this.a), x0.k(R.string.cancel_match_fail), 0);
            com.yy.base.logger.m.l("TeamMatchWindowController", "team match cancel failed, code = %d", new Object[]{Long.valueOf(r4)});
        }
    }

    class u implements INetRespOriginJsonParseCallback<String> {
        final /* synthetic */ d a;

        u(d r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ long getCacheEffectiveTime() {
            return com.yy.appbase.http.f.a(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ v1 getRetryStrategy() {
            return com.yy.appbase.http.f.b(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ boolean needToken() {
            return com.yy.appbase.http.f.c(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onError(com.hiyo.grace.g r1, Exception r2, int r3) {
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onResponse(String r1, BaseResponseBean<String> r2, int r3) {
        }
    }

    class v implements Runnable {
        final /* synthetic */ d a;

        v(d r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.yylite.commonbase.hiido.a r0 = this.a.TP("show");
            com.yy.game.gamemodule.teamgame.teammatch.services.k r1 = this.a.a;
            if (r1 != null) goto L5;
        L13:
            ArrayList r2 = new ArrayList(this.a.a.c().d().rawFriends);
            r0.p("friend_info", d.tO(this.a, r2));
            com.yy.yylite.commonbase.hiido.i.O(r0);
            return;
        L5:
            if (r1.b() == null) goto L13;
            TeamInfo r3 = this.a.a.b().wp(this.a.c);
            if (r3 == null) goto L13;
            if (r3.getTeamUserInfoList() == null) goto L11;
            int r4 = r3.getTeamUserInfoList().size();
        L12:
            r0.p("member_num", String.valueOf(r4));
            goto L13
        L11:
            r4 = 0;
            goto L12
        }
    }

    class w implements Runnable {
        final /* synthetic */ d a;

        w(d r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.yylite.commonbase.hiido.a r0 = this.a.TP("online_friends");
            ArrayList r1 = new ArrayList(this.a.a.c().d().rawFriends);
            r0.p("friend_info", d.tO(this.a, r1));
            com.yy.yylite.commonbase.hiido.i.O(r0);
        }
    }

    class x implements IInviteCallback {
        final /* synthetic */ d a;

        class a implements com.yy.game.gamemodule.teamgame.teammatch.module.panel.view.f {
            final /* synthetic */ x a;

            a(x r1) {
                this.a = r1;
            }

            @Override // com.yy.game.gamemodule.teamgame.teammatch.module.panel.view.f
            public void a(com.yy.game.gamemodule.teamgame.teammatch.module.panel.bean.b r2) {
                this.a.a.mP(r2.b);
            }

            @Override // com.yy.game.gamemodule.teamgame.teammatch.module.panel.view.f
            public void b(com.yy.game.gamemodule.teamgame.teammatch.module.panel.bean.c r2) {
                d.EO(this.a.a).onInviteClick(r2.c);
            }
        }

        x(d r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.base.teamgame.IInviteCallback
        public void onHagoClick() {
            com.yy.game.gamemodule.teamgame.teammatch.services.k r0 = this.a.a;
            if (r0 != null) goto L5;
            return;
        L5:
            if (r0.b() != null) goto L7;
            return;
        L7:
            if (this.a.a.a() != null) goto L9;
            return;
        L9:
            if (this.a.a.a().l() == null) goto L19;
            d r1 = this.a;
            AbsTeamMatchWindow r2 = r1.b;
            if (r2 != null) goto L14;
            return;
        L14:
            com.yy.game.gamemodule.teamgame.teammatch.services.h r3 = r1.a.c();
            com.yy.game.gamemodule.teamgame.teammatch.module.panel.d r4 = r3.b(r2 instanceof TeamMatchLandWindow, d.uO(this.a), this.a.p.gid, true);
            r4.setItemClick(new a(this));
            ((DefaultWindow) this.a.getCurrentWindow()).getPanelLayer().xc(r4, false);
            return;
        }

        @Override // com.yy.hiyo.game.base.teamgame.IInviteCallback
        public void onInviteClick(InviteFriendData r2) {
            this.a.hP(r2);
        }

        @Override // com.yy.hiyo.game.base.teamgame.IInviteCallback
        public void onSharePlatformClick(int r2) {
            this.a.iP(r2);
        }
    }

    class y implements com.yy.game.gamemodule.teamgame.teammatch.services.d {
        final /* synthetic */ GameInfo a;
        final /* synthetic */ com.yy.hiyo.game.service.bean.l b;
        final /* synthetic */ d c;

        y(d r1, GameInfo r2, com.yy.hiyo.game.service.bean.l r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.services.d
        public void a(String r3) {
            this.c.FP(r3, this.a.getTeamTemplate());
            d.FO(this.c);
            com.yy.hiyo.game.service.bean.l r4 = this.b;
            if (r4 != null) goto L5;
            return;
        L5:
            if (r4.l() == false) goto L9;
            this.c.SP(false);
            return;
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.services.d
        public void b(long r2) {
            this.c.EP(r2);
        }
    }

    class z implements com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.j {
        final /* synthetic */ d a;

        z(d r1) {
            this.a = r1;
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.j
        public void a(TeamInfo r3) {
            d r0 = this.a;
            r0.AP(r3, r0.p);
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.j
        public void b(String r9, String r10, long r11, long r13, int r15) {
            this.a.zP(r9, r10, r11, r13, r15);
        }
    }

    public d(com.yy.framework.core.m r3, com.yy.game.gamemodule.teamgame.teammatch.services.k r4, com.yy.game.gamemodule.teamgame.teammatch.interfaces.c r5) {
        super(r3);
        this.f = new ArrayList();
        this.h = false;
        this.j = GameContextDef$JoinFrom.FROM_HOME.getId();
        this.k = 0;
        this.l = 0;
        this.m = false;
        this.o = false;
        this.r = false;
        this.s = 0;
        this.v = false;
        this.w = new ArrayList();
        this.x = new ArrayList();
        this.y = 2000;
        this.z = 500;
        this.A = 0;
        this.F = true;
        this.G = new x(this);
        this.H = new e(this);
        this.I = new g(this);
        this.f902J = new h(this);
        this.K = 0;
        this.L = new com.yy.base.event.kvo.helper.a(this);
        this.M = 1;
        this.N = new String[]{"middle_page", "match_page", "team_page"};
        this.a = r4;
        this.i = new com.yy.appbase.util.m();
        this.n = r5;
    }

    static /* synthetic */ void AO(d r0) {
        r0.yP();
    }

    static /* synthetic */ Context BO(d r0) {
        return r0.mContext;
    }

    static /* synthetic */ void CO(d r0) {
        r0.JP();
    }

    static /* synthetic */ Context DO(d r0) {
        return r0.mContext;
    }

    static /* synthetic */ IInviteCallback EO(d r0) {
        return r0.G;
    }

    static /* synthetic */ void FO(d r0) {
        r0.lP();
    }

    static /* synthetic */ Context GO(d r0) {
        return r0.mContext;
    }

    static /* synthetic */ void HO(d r0, String r1, String r2, String r3, List r4) {
        r0.XO(r1, r2, r3, r4);
    }

    static /* synthetic */ Context IO(d r0) {
        return r0.mContext;
    }

    static /* synthetic */ String JO(d r0, UserInfoKS r1) {
        return r0.wP(r1);
    }

    private void JP() {
        if (p1.E(this.c) == false) goto L6;
        xP();
    L5:
        TO(true);
        return;
    L6:
        com.yy.game.gamemodule.teamgame.teammatch.services.k r0 = this.a;
        if (r0 != null) goto L9;
        return;
    L9:
        if (r0.b() == null) goto L17;
        TeamInfo r1 = this.a.b().wp(this.c);
        if (r1 != null) goto L13;
        com.yy.base.logger.m.l("TeamMatchWindowController", "onBackClicked==teamInfo=null", new Object[0]);
        goto L5
    L13:
        com.yy.base.logger.m.l("TeamMatchWindowController", "onBackClicked==teamInfo=%s", new Object[]{r1});
        OO(r1.getStatus());
        return;
    }

    static /* synthetic */ List KO(d r0, List r1) {
        r0.B = r1;
        return r1;
    }

    static /* synthetic */ void LO(d r0, String r1) {
        r0.MP(r1);
    }

    private void MO() {
        if (this.t == false) goto L13;
        int r0 = this.s;
        if (r0 <= 0) goto L14;
        AbsTeamMatchWindow r1 = this.b;
        if (r1 == null) goto L15;
        Context r2 = this.mContext;
        if (r2 == null) goto L16;
        r1.uc(r2, r0);
        return;
    L16:
        return;
    L15:
        return;
    L14:
        return;
    }

    private void MP(String r2) {
        com.yy.game.gamemodule.teamgame.teammatch.services.k r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.b() == null) goto L9;
        LP(this.a.b().wp(r2));
        return;
    }

    private void OO(int r3) {
        if (r3 == 0) goto L14;
        if (r3 == 1) goto L14;
        if (r3 != 2) goto L8;
    L13:
        PO();
        return;
    L8:
        if (r3 != 4) goto L10;
        uP();
        return;
    L10:
        if (r3 == 5) goto L13;
    L14:
        TO(true);
    }

    private void OP(String r9, int r10) {
        if (this.d != null) goto L5;
        this.d = ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(com.yy.appbase.account.b.n());
    L5:
        String r11 = Integer.toHexString(r10 & 16777215);
        UserInfoKS r1 = this.d;
        BarrageInfo r0 = new BarrageInfo(new BarrageInfo.User(r1.uid, r1.avatar, r1.nick, r1.sex), new BarrageInfo.Barrage(r9, System.currentTimeMillis(), r11));
        this.a.d().a(this.c, r0);
    }

    private void PO() {
        this.mDialogLinkManager.x(new f0(x0.k(R.string.confirm_cancel_match), x0.k(R.string.dialog_btn_yes), x0.k(R.string.dialog_btn_no), true, new r(this)));
    }

    private void PP() {
        com.yy.game.gamemodule.teamgame.teammatch.services.k r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.c() == null) goto L13;
        com.yy.game.gamemodule.teamgame.teammatch.services.h r1 = this.a.c();
        if (r1 != null) goto L10;
        com.yy.base.logger.m.d("TeamMatchWindowController", "setupInvite iTeamInviteServices is null", new Object[0]);
        return;
    L10:
        TeamInviteServicesController.InviteFriendContainer r2 = r1.d();
        com.yy.base.event.kvo.a.h(r2, this, "onInviteFriendsChange");
        com.yy.base.event.kvo.a.a(r2, this, "onInviteFriendsChange");
        this.b.setInviteCallback(this.G);
        return;
    }

    private synchronized void UO(GameInfo r8, UserInfoKS r9, com.yy.hiyo.game.service.bean.l r10) {
        monitor-enter(this);
        if (r8 != null) goto L10;
        com.yy.base.logger.m.l("TeamMatchWindowController", "createTeam:gameinfo = null", new Object[0]);     // Catch: Throwable -> L8
        monitor-exit(this);
        return;
    L10:
        if (r9 != null) goto L14;
        com.yy.base.logger.m.l("TeamMatchWindowController", "createTeam:userInfo = null", new Object[0]);     // Catch: Throwable -> L8
        monitor-exit(this);
        return;
    L14:
        com.yy.base.logger.m.l("TeamMatchWindowController", "createTeam:gameinfo = %s,userinfo = %s", new Object[]{r8.toString(), r9.toString()});     // Catch: Throwable -> L8
        com.yy.game.gamemodule.teamgame.teammatch.services.k r1 = this.a;     // Catch: Throwable -> L8
        if (r1 != null) goto L17;
    L22:
        com.yy.base.logger.m.l("TeamMatchWindowController", "createTeam getTeamRoomService null", new Object[0]);     // Catch: Throwable -> L8
        monitor-exit(this);
        return;
    L17:
        if (r1.b() == null) goto L22;
        this.a.b().qF(r8, r8.getTeamTemplate(), this.r, r9, new y(this, r8, r10));     // Catch: Throwable -> L8
        monitor-exit(this);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    private void VO() {
        com.yy.game.gamemodule.teamgame.teammatch.services.k r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.b() != null) goto L7;
        return;
    L7:
        if (TextUtils.isEmpty(this.c) == true) goto L9;
        this.a.b().mo709if(this.c, this.a.a().l(), this.a.a().l().getTeamTemplate(), true, this.r);
        return;
    L9:
        com.yy.base.logger.m.l("TeamMatchWindowController", "directQuickGame mteamid=null", new Object[0]);
    }

    private void XO(String r9, String r10, String r11, List<TeamUserInfo> r12) {
        if (this.b != null) goto L6;
        return;
    L6:
        if (((com.yy.hiyo.game.service.i) getServiceManager().U(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r9) != null) goto L9;
        com.yy.appbase.ui.toast.h.g(x0.k(R.string.game_info_get_fail), 0);
        TO(false);
        return;
    L9:
        this.m = true;
        com.yy.game.gamemodule.teamgame.teammatch.interfaces.c r2 = this.n;
        if (r2 == null) goto L12;
        r2.d(this.c, r9, r10, r11, r12);
    L12:
        TO(false);
    }

    private void YO() {
        if (this.p == null) goto L10;
        RecomGameApi r0 = new RecomGameApi();
        if (this.p.gid.contains("langrensha") == false) goto L7;
        String r1 = "ludoduliyouxi_yn";
    L8:
        r0.g(r1, new f(this));
        return;
    L7:
        r1 = this.p.gid;
        goto L8
    }

    private void YP(List<UserInfoKS> r5) {
        if (this.b != null) goto L5;
        return;
    L5:
        int r0 = 0;
        if (r5 == null) goto L8;
        int r1 = r5.size();
    L9:
        com.yy.base.logger.m.o();
    L10:
        if (r0 >= r1) goto L13;
        UserInfoKS r2 = r5.get(r0);
        this.b.tb(r0, r2);
        r0 = r0 + 1;
    L13:
        if (r1 >= this.g) goto L15;
        this.b.setSeatUnready(r1);
        r1 = r1 + 1;
        goto L13
    L15:
        return;
    L8:
        r1 = 0;
        goto L9
    }

    private String ZO(List<com.yy.appbase.kvo.a> r18) {
        com.google.gson.h r0 = new com.google.gson.h();
        if (r18 == null) goto L50;
        if (r18.isEmpty() == true) goto L50;
        Iterator<com.yy.appbase.kvo.a> r1 = r18.iterator();
        int r3 = 0;
        int r4 = 0;
        int r5 = 0;
        int r6 = 0;
        int r7 = 0;
        int r8 = 0;
        int r9 = 0;
        int r10 = 0;
    L8:
        if (r1.hasNext() == false) goto L30;
        com.yy.appbase.kvo.a r11 = r1.next();
        long r12 = r11.h();
        boolean r13 = r11.m();
        if (r12 == 0) goto L11;
        if (r12 == 1) goto L16;
        if (r12 == 2) goto L21;
        if (r12 != 3) goto L8;
        if (r13 == true) goto L27;
        r9 = r9 + 1;
        goto L8
    L27:
        r10 = r10 + 1;
        goto L8
    L21:
        if (r13 == true) goto L22;
        r8 = r8 + 1;
        goto L8
    L22:
        r7 = r7 + 1;
        goto L8
    L16:
        if (r13 == true) goto L17;
        r6 = r6 + 1;
        goto L8
    L17:
        r5 = r5 + 1;
        goto L8
    L11:
        if (r13 == true) goto L12;
        r4 = r4 + 1;
        goto L8
    L12:
        r3 = r3 + 1;
        goto L8
    L30:
        if (r3 <= 0) goto L32;
        com.google.gson.m r15 = new com.google.gson.m();
        r15.o("friend_type", "facebook");
        r15.n("friends_num", Integer.valueOf(r3));
        r15.n("online_flag", 1);
        r0.l(r15);
    L32:
        if (r4 <= 0) goto L35;
        com.google.gson.m r14 = new com.google.gson.m();
        r14.o("friend_type", "facebook");
        r14.n("friends_num", Integer.valueOf(r4));
        r14.n("online_flag", 0);
        r0.l(r14);
    L35:
        if (r5 <= 0) goto L37;
        com.google.gson.m r16 = new com.google.gson.m();
        r16.o("friend_type", "contact");
        r16.n("friends_num", Integer.valueOf(r5));
        r16.n("online_flag", 1);
        r0.l(r16);
    L37:
        if (r6 <= 0) goto L40;
        com.google.gson.m r17 = new com.google.gson.m();
        r17.o("friend_type", "contact");
        r17.n("friends_num", Integer.valueOf(r6));
        r17.n("online_flag", 0);
        r0.l(r17);
    L40:
        if (r7 <= 0) goto L42;
        com.google.gson.m r19 = new com.google.gson.m();
        r19.o("friend_type", "nearby");
        r19.n("friends_num", Integer.valueOf(r7));
        r19.n("online_flag", 1);
        r0.l(r19);
    L42:
        if (r8 <= 0) goto L45;
        com.google.gson.m r20 = new com.google.gson.m();
        r20.o("friend_type", "nearby");
        r20.n("friends_num", Integer.valueOf(r8));
        r20.n("online_flag", 0);
        r0.l(r20);
    L45:
        if (r10 <= 0) goto L47;
        com.google.gson.m r21 = new com.google.gson.m();
        r21.o("friend_type", "hago");
        r21.n("friends_num", Integer.valueOf(r10));
        r21.n("online_flag", 1);
        r0.l(r21);
    L47:
        if (r9 <= 0) goto L50;
        com.google.gson.m r22 = new com.google.gson.m();
        r22.o("friend_type", "hago");
        r22.n("friends_num", Integer.valueOf(r9));
        r22.n("online_flag", 0);
        r0.l(r22);
    L50:
        return r0.toString();
    }

    private void aP() {
        if (this.r == false) goto L9;
        com.yy.hiyo.game.service.bean.l r0 = this.u;
        if (r0 == null) goto L9;
        if (r0.getFrom() != GameContextDef$JoinFrom.FROM_GAME) goto L9;
    L10:
        sendMessage(com.yy.hiyo.game.framework.msg.a.u, -1, -1, new k(this));
        return;
    L9:
        if (this.u.getFrom() == GameContextDef$JoinFrom.FROM_PLAY_AGAIN) goto L10;
    }

    private void fP() {
        long r1 = d1.n("key_team_match_room_online_time", 0);
        long r6 = d1.n("key_team_match_game_group_guide_save_time", -1);
        if (d1.g("key_team_match_room_online_tips_click", false) == false) goto L5;
    L11:
        d1.x("key_team_match_room_online_time", r1 + (System.currentTimeMillis() - this.C));
        return;
    L5:
        if (r1 <= 7200000) goto L11;
        if (r6 != (-1)) goto L9;
    L10:
        d1.x("key_team_match_game_group_guide_save_time", System.currentTimeMillis());
        goto L11
    L9:
        if ((System.currentTimeMillis() - r6) < 604800000) goto L11;
        goto L10
    }

    private void gP() {
        this.C = System.currentTimeMillis();
        if (this.E == true) goto L5;
        return;
    L5:
        long r4 = d1.n("key_team_match_game_group_guide_save_time", -1);
        StringBuilder r1 = new StringBuilder();
        r1.append("onlineTime = ");
        r1.append(d1.n("key_team_match_room_online_time", 0));
        r1.append(" ");
        boolean r12 = true;
        if (d1.n("key_team_match_room_online_time", 0) <= 7200000) goto L8;
        boolean r10 = true;
    L9:
        r1.append(r10);
        com.yy.base.logger.m.b("cpt", r1.toString(), new Object[0]);
        StringBuilder r2 = new StringBuilder();
        r2.append("saveTime = ");
        r2.append(r4);
        r2.append(" ");
        if (r4 != (-1)) goto L12;
    L15:
        r2.append(r12);
        com.yy.base.logger.m.b("cpt", r2.toString(), new Object[0]);
        if (d1.g("key_team_match_room_online_tips_click", false) == false) goto L18;
        return;
    L18:
        if (d1.n("key_team_match_room_online_time", 0) <= 7200000) goto L25;
        if (r4 != (-1)) goto L21;
    L22:
        this.b.Oc();
        return;
    L21:
        if ((System.currentTimeMillis() - r4) >= 604800000) goto L22;
        return;
    L25:
        return;
    L12:
        if ((System.currentTimeMillis() - r4) >= 604800000) goto L15;
        r12 = false;
        goto L15
    L8:
        r10 = false;
        goto L9
    }

    private void jP() {
        if (this.b == null) goto L6;
        f0 r0 = new f0(x0.k(R.string.team_game_game_in_progress), x0.k(R.string.dialog_btn_yes), x0.k(R.string.dialog_btn_no), true, false, new a(this));
        r0.c(new b(this));
        this.mDialogLinkManager.x(r0);
        return;
    }

    private void kP() {
        if (this.b == null) goto L6;
        f0 r0 = new f0(x0.k(R.string.team_game_game_in_team), x0.k(R.string.dialog_btn_yes), x0.k(R.string.dialog_btn_no), true, false, new c(this));
        r0.c(new DialogInterfaceOnCancelListenerC0940d(this));
        this.mDialogLinkManager.x(r0);
        return;
    }

    private void lP() {
        com.yy.hiyo.game.service.bean.l r0 = this.u;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.G == null) goto L22;
        Object r1 = r0.getExtendValue("coins_game_invite_data", null);
        if (r1 != null) goto L11;
        com.yy.base.featurelog.d.b("FTGameCoins", "handlerGameGroupInviteData inviteData is null", new Object[0]);
        return;
    L11:
        if ((r1 instanceof GameGroupInviteInfo) == false) goto L23;
        GameGroupInviteInfo r2 = (GameGroupInviteInfo) r1;
        com.yy.base.featurelog.d.b("FTGameCoins", "handlerGameGroupInviteData get inviteData: %s", new Object[]{r2});
        int r3 = r2.inviteType;
        if (r3 != 2) goto L16;
        this.G.onHagoClick();
        return;
    L16:
        if (r3 != 3) goto L18;
        this.G.onSharePlatformClick(r2.platform);
        return;
    L18:
        if (r3 != 1) goto L26;
        this.G.onInviteClick(r2.mInviteFriendData);
        return;
    L26:
        return;
    L23:
        return;
    }

    private void pP() {
        TeamMatchGameGroupThemeConfig r0 = (TeamMatchGameGroupThemeConfig) UnifyConfig.INSTANCE.getConfigData(BssCode.TEAM_MATCH_ROOM_GAME_GROUP_THEME);
        this.D = r0;
        if (r0 != null) goto L5;
        return;
    L5:
        TeamMatchGameGroupThemeConfig.GameGroupThemeBean r1 = r0.a(this.p.gid);
        if (r1 != null) goto L8;
        return;
    L8:
        boolean r2 = r1.getEntranceIsShow();
        this.E = r2;
        if (r2 == false) goto L12;
        this.b.Nc();
        return;
    }

    static /* synthetic */ String tO(d r0, List r1) {
        return r0.ZO(r1);
    }

    static /* synthetic */ Context uO(d r0) {
        return r0.mContext;
    }

    private void uP() {
        this.mDialogLinkManager.x(new f0(x0.k(R.string.confirm_leave_room), x0.k(R.string.dialog_btn_yes), x0.k(R.string.dialog_btn_no), true, new q(this)));
    }

    static /* synthetic */ long vO(d r2) {
        return r2.k;
    }

    static /* synthetic */ void wO(d r0, List r1) {
        r0.YP(r1);
    }

    private String wP(UserInfoKS r12) {
        if (r12 == null) goto L6;
        String r13 = r12.nick;
        if (r13 == null) goto L6;
    L7:
        StringBuilder r0 = new StringBuilder(r13);
        int r14 = x0.d(R.dimen.global_toast_text_size);
        Paint r1 = new Paint();
        r1.setTextSize(r14);
        int r15 = w0.j(getCurrentWindow().getContext());
        int r2 = w0.d(10.0f);
        String r4 = String.format(x0.k(R.string.team_game_cancel_match_toast), new Object[]{r0.toString()});
        String r6 = r4;
    L19:
    L16:
        e = move-exception;
        com.yy.base.logger.m.d("TeamMatchWindowController", "measureCancelToastMsg exception: " + e.getMessage(), new Object[0]);
        return r4;
    L9:
        if ((r1.measureText(r6) + (r2 * 2)) <= r15) goto L24;
        int r7 = r0.length();     // Catch: Exception -> L16
        if (r7 < 2) goto L24;
        r0.delete(r7 - 2, r7);     // Catch: Exception -> L16
        r6 = String.format(x0.k(R.string.team_game_cancel_match_toast), new Object[]{r0.toString() + "..."});     // Catch: Exception -> L16
    L24:
        return r6;
    L6:
        r13 = "";
        goto L7
    }

    static /* synthetic */ int xO(d r0) {
        return r0.K;
    }

    private void xP() {
        if (this.b != null) goto L6;
        return;
    L6:
        if (p1.E(this.c) == false) goto L8;
        return;
    L8:
        com.yy.game.gamemodule.teamgame.teammatch.services.k r0 = this.a;
        if (r0 != null) goto L11;
        return;
    L11:
        if (r0.b() == null) goto L23;
        com.yy.game.gamemodule.teamgame.teammatch.services.k r1 = this.a;
        if (r1 != null) goto L16;
    L20:
        QP();
        this.a.b().U5(this.c, new t(this));
        com.yy.yylite.commonbase.hiido.i.O(TP("cancle_match"));
        return;
    L16:
        if (r1.a() == null) goto L20;
        if (this.a.a().l() == null) goto L20;
        GameModel r2 = GameModel.newBuilder().gameInfo(this.a.a().l()).roomid(this.c).build();
        com.yy.hiyo.game.framework.report.h.m(r2, (int) (System.currentTimeMillis() - this.l), this.j, GameStateDef$GAME_FINISH_REASON.FORCE_FINISH.value(), 1, r2.getGameInfo().isGoldMode());
        goto L20
    }

    static /* synthetic */ int yO(d r0, int r1) {
        r0.K = r1;
        return r1;
    }

    private void yP() {
        com.yy.game.gamemodule.teamgame.teammatch.services.k r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.b() != null) goto L7;
        return;
    L7:
        if (TextUtils.isEmpty(this.c) == false) goto L9;
        return;
    L9:
        if (this.a.b().wp(this.c) == null) goto L34;
        int r1 = this.a.b().wp(this.c).getStatus();
        if (r1 == 6) goto L21;
        com.yy.yylite.commonbase.hiido.a r3 = TP("click_match");
        TeamInfo r4 = this.a.b().wp(this.c);
        if (r4 != null) goto L15;
    L19:
        com.yy.yylite.commonbase.hiido.i.O(r3);
        goto L21
    L15:
        if (r4.getTeamUserInfoList() == null) goto L17;
        int r5 = r4.getTeamUserInfoList().size();
    L18:
        r3.p("member_num", String.valueOf(r5));
        r3.p("opponent_uid", UP(r4).toString());
        goto L19
    L17:
        r5 = 0;
    L21:
        if (this.a.a() != null) goto L23;
        return;
    L23:
        if (this.a.a().l() != null) goto L25;
        return;
    L25:
        if (this.a.b().wp(this.c).getTeamUserInfoList() == null) goto L27;
        this.M = this.a.b().wp(this.c).getTeamUserInfoList().size();
    L27:
        if (r1 != 6) goto L29;
        SP(true);
        return;
    L29:
        SP(false);
        return;
    }

    static /* synthetic */ int zO(d r2) {
        int r0 = r2.K;
        r2.K = r0 + 1;
        return r0;
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.module.b
    public void A0() {
        com.yy.game.gamemodule.teamgame.teammatch.services.k r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.a() == null) goto L20;
        GameInfo r1 = this.a.a().l();
        if (r1 != null) goto L10;
        return;
    L10:
        String r2 = this.a.a().js(r1.gid);
        if (p1.E(r2) == false) goto L14;
        return;
    L14:
        if (r1.getScreenDire() != 2) goto L16;
        int r3 = 0;
    L17:
        com.yy.base.taskexecutor.u.W(new s(this, r2, r3));
        com.yy.yylite.commonbase.hiido.i.O(TP("click_game_rule"));
        return;
    L16:
        r3 = 3;
        goto L17
    }

    public void AP(TeamInfo r5, GameInfo r6) {
        this.o = true;
        WO();
        GP();
        com.yy.game.gamemodule.teamgame.teammatch.interfaces.c r1 = this.n;
        if (r1 == null) goto L6;
        r1.b(r5.getTeamId());
    L6:
        if (this.b != null) goto L8;
        return;
    L8:
        if (r5 != null) goto L11;
        com.yy.base.logger.m.l("TeamMatchWindowController", "join team success, teamInfo = null", new Object[0]);
        return;
    L11:
        com.yy.base.logger.m.l("TeamMatchWindowController", "join team success, team id = %s", new Object[]{r5.getTeamId()});
        LP(r5);
        this.a.c().h(r5.getTeamId(), r6, r5.getTeamTemplate());
    }

    protected void BP() {
        AbsTeamMatchWindow r0 = this.b;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.Fc();
        com.yy.base.taskexecutor.u.X(new l(this), 500);
    }

    public void CP(String r1, String r2, long r3) {
        if (this.b != null) goto L5;
        return;
    L5:
        WO();
        this.o = true;
        com.yy.base.logger.m.l("TeamMatchWindowController", "onPlayAgainFailedInner，teamId=%s", new Object[]{Long.valueOf(r3)});
        com.yy.appbase.ui.toast.h.g(x0.k(R.string.error_team_game_full), 0);
        TO(false);
    }

    public void DP(String r2, int r3, String r4, String r5, GameInfo r6) {
        if (this.b != null) goto L5;
        return;
    L5:
        this.o = true;
        WO();
        com.yy.base.logger.m.l("TeamMatchWindowController", "onPlayAgainSuccessInner，teamId=%s", new Object[]{r5});
        this.c = r5;
        MP(r5);
        NO();
        GP();
        com.yy.game.gamemodule.teamgame.teammatch.interfaces.c r7 = this.n;
        if (r7 == null) goto L8;
        r7.b(r5);
    L8:
        this.a.c().h(r5, r6, r3);
    }

    synchronized void EP(long r6) {
        monitor-enter(this);
        this.o = true;     // Catch: Throwable -> L55
        if (this.b == null) goto L53;
        WO();     // Catch: Throwable -> L55
        com.yy.base.logger.m.l("TeamMatchWindowController", "create room failed, code = %d", new Object[]{Long.valueOf(r6)});     // Catch: Throwable -> L55
        if (r6 != 2003) goto L21;
        if (com.yy.base.g.f == false) goto L19;
        boolean r7 = d1.g("gameautofirstpagerandom", false);     // Catch: Throwable -> L55
        boolean r8 = d1.g("gameautofirstpage", false);     // Catch: Throwable -> L55
        boolean r0 = d1.g("gameautoopen", false);     // Catch: Throwable -> L55
        if (r8 == true) goto L16;
        if (r0 == true) goto L16;
        if (r7 == true) goto L16;
        jP();     // Catch: Throwable -> L55
    L17:
        monitor-exit(this);
        return;
    L16:
        com.yy.base.logger.m.l("qiantao", "retry game", new Object[0]);     // Catch: Throwable -> L55
        bP();     // Catch: Throwable -> L55
        goto L17
    L19:
        jP();     // Catch: Throwable -> L55
        goto L53
    L21:
        if (r6 != 2005) goto L35;
        if (com.yy.base.g.f == false) goto L33;
        boolean r9 = d1.g("gameautofirstpagerandom", false);     // Catch: Throwable -> L55
        boolean r10 = d1.g("gameautofirstpage", false);     // Catch: Throwable -> L55
        boolean r1 = d1.g("gameautoopen", false);     // Catch: Throwable -> L55
        if (r10 == true) goto L30;
        if (r1 == true) goto L30;
        if (r9 == true) goto L30;
        kP();     // Catch: Throwable -> L55
    L31:
        monitor-exit(this);
        return;
    L30:
        com.yy.base.logger.m.l("qiantao", "retry game", new Object[0]);     // Catch: Throwable -> L55
        cP();     // Catch: Throwable -> L55
    L33:
        kP();     // Catch: Throwable -> L55
        goto L53
    L35:
        if (r6 != 2010) goto L48;
        if (com.yy.base.g.f == false) goto L33;
        boolean r11 = d1.g("gameautofirstpagerandom", false);     // Catch: Throwable -> L55
        boolean r12 = d1.g("gameautofirstpage", false);     // Catch: Throwable -> L55
        boolean r2 = d1.g("gameautoopen", false);     // Catch: Throwable -> L55
        if (r12 == true) goto L44;
        if (r2 == true) goto L44;
        if (r11 == true) goto L44;
        kP();     // Catch: Throwable -> L55
    L45:
        monitor-exit(this);
        return;
    L44:
        com.yy.base.logger.m.l("qiantao", "retry game", new Object[0]);     // Catch: Throwable -> L55
        cP();     // Catch: Throwable -> L55
        goto L45
    L48:
        if (r6 != 10000) goto L51;
        ToastUtils.q(this.mContext, x0.k(R.string.team_creat_fail), 0);     // Catch: Throwable -> L55
    L50:
        TO(false);     // Catch: Throwable -> L55
        goto L53
    L51:
        ToastUtils.q(this.mContext, x0.k(R.string.team_creat_fail), 0);     // Catch: Throwable -> L55
    L53:
        monitor-exit(this);
        return;
    L55:
        th = move-exception;
        throw th;
    }

    synchronized void FP(String r6, int r7) {
        monitor-enter(this);
        this.o = true;     // Catch: Throwable -> L19
        GP();     // Catch: Throwable -> L19
        com.yy.game.gamemodule.teamgame.teammatch.interfaces.c r1 = this.n;     // Catch: Throwable -> L19
        if (r1 == null) goto L8;
        r1.b(r6);     // Catch: Throwable -> L19
    L8:
        if (this.b == null) goto L17;
        WO();     // Catch: Throwable -> L19
        com.yy.base.logger.m.l("TeamMatchWindowController", "create room success, team id = %s", new Object[]{r6});     // Catch: Throwable -> L19
        this.c = r6;     // Catch: Throwable -> L19
        MP(r6);     // Catch: Throwable -> L19
        NO();     // Catch: Throwable -> L19
        if (GameContextDef$JoinFrom.FROM_HAGO_GROUP.equals(this.u.mFrom) == false) goto L12;
        com.yy.base.logger.m.l("TeamMatchWindowController", "join from group send invite link", new Object[0]);     // Catch: Throwable -> L19
        ((com.yy.hiyo.game.service.j) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.j.class)).Ya().rl(this.c, this.p.gid, this.u.a(), this.u.b());     // Catch: Throwable -> L19
    L12:
        com.yy.game.gamemodule.teamgame.teammatch.services.k r0 = this.a;     // Catch: Throwable -> L19
        if (r0 == null) goto L17;
        if (r0.c() == null) goto L17;
        this.a.c().h(r6, this.p, r7);     // Catch: Throwable -> L19
    L17:
        monitor-exit(this);
        return;
    L19:
        th = move-exception;
        throw th;
    }

    protected void GP() {
        RO();
    }

    public void HP() {
        GameInfo r0 = this.a.a().l();
        if (this.b == null) goto L11;
        if (r0 == null) goto L13;
        this.g = this.p.getPlayerCount();
        this.b.Jc(r0.getGname(), String.format(x0.k(R.string.team_game_room_player_count_tips), new Object[]{Integer.valueOf(this.g)}), this.g);
        if (p1.E(r0.getTeamTmpStaticUrl()) == false) goto L9;
        this.b.Ic(this.a.a().wK(r0.gid), this.a.a().An(r0.gid), this.a.a().DB());
        return;
    L9:
        this.b.Ic(r0.getTeamTmpStaticUrl(), false, this.a.a().DB());
        return;
    L13:
        return;
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.module.b
    public void I8() {
    }

    public void IP(String r9, int r10) {
        com.yy.base.logger.m.l("TeamMatchWindowController", "playAgain，roomId=%s,seatNumber=%d", new Object[]{r9, Integer.valueOf(r10)});
        com.yy.game.gamemodule.teamgame.teammatch.services.k r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.a() != null) goto L7;
        return;
    L7:
        if (this.a.a().l() != null) goto L9;
        return;
    L9:
        if (this.a.b() == null) goto L16;
        GameInfo r2 = this.a.a().l();
        this.a.b().Fi(r2, r2.getTeamTemplate(), this.d, r9, r10, new c0(this));
        return;
    }

    protected void KP() {
        this.x.clear();
        this.x.addAll(this.w);
    }

    public void LP(TeamInfo r3) {
        if (r3 != null) goto L5;
        com.yy.base.logger.m.l("TeamMatchWindowController", "roomDataBinding teamino =null", new Object[0]);
        return;
    L5:
        this.L.d(r3);
        com.yy.game.gamemodule.teamgame.teammatch.services.k r4 = this.a;
        if (r4 != null) goto L8;
    L12:
        com.yy.game.gamemodule.teamgame.teammatch.services.k r5 = this.a;
        if (r5 != null) goto L15;
        return;
    L15:
        if (r5.d() == null) goto L19;
        TeamGameBarrageController.DefaultBarrages r6 = this.a.d().f();
        com.yy.base.event.kvo.a.h(r6, this, "defaultBarragesChange");
        com.yy.base.event.kvo.a.a(r6, this, "defaultBarragesChange");
        TeamGameBarrageController.BarrageData r7 = this.a.d().c();
        com.yy.base.event.kvo.a.h(r7, this, "reveiveBarrageMsg");
        com.yy.base.event.kvo.a.a(r7, this, "reveiveBarrageMsg");
        return;
    L19:
        return;
    L8:
        if (r4.a() == null) goto L12;
        if (this.a.a().l() == null) goto L12;
        this.L.d(this.a.a().Ap(this.a.a().l().gid));
        goto L12
    }

    public void NO() {
        if (com.yy.base.g.f == false) goto L10;
        boolean r0 = d1.g("gameautofirstpagerandom", false);
        boolean r2 = d1.g("gameautofirstpage", false);
        boolean r3 = d1.g("gameautoopen", false);
        if (r2 == true) goto L8;
        if (r3 == true) goto L8;
        if (r0 == true) goto L8;
        return;
    L8:
        com.yy.base.logger.m.l("qiantao", "autoJoinGameForTest", new Object[0]);
        u2();
        return;
    }

    public void NP(String r2) {
        if (p1.G(r2) == false) goto L11;
        com.yy.game.gamemodule.teamgame.teammatch.services.k r0 = this.a;
        if (r0 == null) goto L11;
        if (r0.b() == null) goto L11;
        if (this.a.b().wp(r2) == null) goto L11;
        this.L.b(TeamInfo.class.getName());
    L11:
        this.L.b(GamePlayCountBean.class.getName());
        com.yy.game.gamemodule.teamgame.teammatch.services.k r3 = this.a;
        if (r3 != null) goto L14;
        return;
    L14:
        if (r3.d() == null) goto L18;
        com.yy.base.event.kvo.a.h(this.a.d().f(), this, "defaultBarragesChange");
        com.yy.base.event.kvo.a.h(this.a.d().c(), this, "reveiveBarrageMsg");
        return;
    }

    public void QO(boolean r2) {
        if (r2 == false) goto L4;
        this.i.a(getActivity());
        return;
    L4:
        this.i.b(getActivity());
    }

    protected void QP() {
        com.yy.framework.core.ui.dialog.frame.h r0 = this.mDialogLinkManager;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.x(new m0());
    }

    protected void RO() {
        SO();
    }

    protected void RP() {
        if (this.b != null) goto L5;
        return;
    L5:
        ArrayList r0 = new ArrayList();
        Iterator<Long> r1 = this.w.iterator();
    L7:
        if (r1.hasNext() == false) goto L12;
        Long r2 = r1.next();
        if (this.x.contains(r2) == true) goto L7;
        r0.add(r2);
        goto L7
    L12:
        ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).z(r0, new m(this, r0));
    }

    protected boolean SO() {
        if (this.b == null) goto L18;
        com.yy.game.gamemodule.teamgame.teammatch.services.k r0 = this.a;
        if (r0 == null) goto L18;
        if (r0.a() == null) goto L18;
        if (this.a.a().ec(this.p.getGid()) == false) goto L18;
        GameInfo r1 = this.p;
        if (r1 == null) goto L18;
        if (r1.getGid().equals("langrensha7_yn") == false) goto L18;
        if (d1.g("team_tip_show", true) == false) goto L18;
        this.b.ed();
        d1.u("team_tip_show", false);
        return true;
    L18:
        return false;
    }

    public void SP(boolean r8) {
        if (sP() == true) goto L5;
        return;
    L5:
        GameInfo r3 = this.a.a().l();
        if (r3 != null) goto L8;
        return;
    L8:
        this.a.b().mo709if(this.c, r3, r3.getTeamTemplate(), r8, this.r);
    }

    public void TD() {
    }

    public void TO(boolean r3) {
        AbsTeamMatchWindow r0 = this.b;
        if (r0 == null) goto L6;
        this.b = null;
        r0.xc();
        this.mWindowMgr.p(r3, r0);
        return;
    }

    public com.yy.yylite.commonbase.hiido.a TP(String r5) {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20025731");
        com.yy.game.gamemodule.teamgame.teammatch.services.k r1 = this.a;
        if (r1 != null) goto L5;
    L11:
        AbsTeamMatchWindow r6 = this.b;
        if (r6 == null) goto L14;
        r0.p("page_id", this.N[r6.getPageType()]);
    L14:
        return r0;
    L5:
        if (r1.a() == null) goto L11;
        com.yy.game.gamemodule.teamgame.teammatch.services.b r2 = this.a.a();
        r0.p("functionId", r5).p("page_source", String.valueOf(this.j));
        if (r2.l() == null) goto L11;
        r0.p("gid", r2.l().getGid());
        GameModeInfo r7 = r2.C2();
        if (r7 == null) goto L11;
        r0.p("mid", "" + r7.getId());
        goto L11
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.module.b
    public void U1(int r7) {
        if (this.b != null) goto L5;
        return;
    L5:
        com.yy.game.gamemodule.teamgame.teammatch.services.k r0 = this.a;
        if (r0 != null) goto L8;
    L26:
        com.yy.base.logger.m.d("TeamMatchWindowController", "onSeatClick getTeamRoomService null", new Object[0]);
        return;
    L8:
        if (r0.b() == null) goto L26;
        TeamInfo r1 = this.a.b().wp(this.c);
        if (r1 != null) goto L13;
        return;
    L13:
        int r3 = r1.getStatus();
        if (r3 != 2) goto L16;
        return;
    L16:
        if (r3 == 5) goto L31;
        if (r7 >= 0) goto L20;
        return;
    L20:
        if (r7 >= this.f.size()) goto L32;
        UserInfoKS r8 = this.f.get(r7);
        if (r8 == null) goto L30;
        this.b.xc();
        com.yy.base.logger.m.l("TeamMatchWindowController", "open profile window:%s", new Object[]{String.valueOf(r8.uid)});
        ProfileReportBean r2 = new ProfileReportBean();
        r2.setUid(Long.valueOf(r8.uid));
        r2.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.u()));
        r2.setGid(r1.getGameId());
        r2.setSource(11);
        sendMessage(com.yy.framework.core.d.MSG_OPEN_PROFILE_NEW_WINDOW, 6, -1, r2);
        com.yy.yylite.commonbase.hiido.a r4 = TP("click_photo");
        r4.p("opponent_uid", String.valueOf(r8.uid));
        com.yy.yylite.commonbase.hiido.i.O(r4);
        return;
    L30:
        return;
    L32:
        return;
    }

    public StringBuilder UP(TeamInfo r5) {
        StringBuilder r0 = new StringBuilder();
        if (r5 != null) goto L5;
    L14:
        return r0;
    L5:
        if (r5.getTeamUserInfoList() == null) goto L14;
        ArrayList r1 = new ArrayList(r5.getTeamUserInfoList());
        int r6 = 0;
    L9:
        if (r6 >= r1.size()) goto L14;
        r0.append(((TeamUserInfo) r1.get(r6)).getUid());
        if (r6 == (r1.size() - 1)) goto L13;
        r0.append(",");
    L13:
        r6 = r6 + 1;
        goto L9
    }

    protected void VP(boolean r2) {
        if (this.t == false) goto L8;
        AbsTeamMatchWindow r0 = this.b;
        if (r0 == null) goto L9;
        r0.id(r2);
        return;
    L9:
        return;
    }

    protected void WO() {
        com.yy.framework.core.ui.dialog.frame.h r0 = this.mDialogLinkManager;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.a();
    }

    public void WP() {
        if (this.a.a() != null) goto L5;
        return;
    L5:
        if (this.a.a().l() == null) goto L9;
        this.a.a().U9(this.a.a().l().gid);
        return;
    }

    public void XP(List<UserInfoKS> r2) {
        com.yy.base.taskexecutor.u.W(new i(this, r2));
    }

    public String Yq() {
        GameInfo r0 = this.p;
        if (r0 != null) goto L6;
        return "";
    L6:
        return r0.getTeamTmpDynamicUrl();
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.module.b
    public void Z4(String r1, int r2) {
        OP(r1, r2);
        com.yy.yylite.commonbase.hiido.i.O(TP("click_quick_mes"));
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.module.b
    public void ZA(String r1, int r2) {
        OP(r1, r2);
        com.yy.yylite.commonbase.hiido.i.O(TP("send_diybarrage"));
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.module.b
    public void a3() {
        HttpUtil.httpReq(p1.p("http://i-test-863.ihago.net/pkgame/team_add_ai?data={\"tid\":\"%s\"}", new Object[]{this.c}), null, 1, new u(this));
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.module.b
    public void aN() {
        com.yy.base.logger.m.l("TeamMatchWindowController", "点击匹配的时候的teamId:" + this.c, new Object[0]);
        if (this.r == false) goto L7;
        GameInfo r0 = this.p;
        if (r0 == null) goto L7;
        com.yy.base.featurelog.d.b("FTGameCoins", "TeamMatchWindowController onMatchClicked gid: %s is isGoldGame", new Object[]{r0.getGid()});
        sendMessage(com.yy.framework.core.d.MSG_CHECK_SELF_COIN_ENOUGH, -1, -1, new CheckGoinConifg(new n(this), this.p, 2));
        return;
    L7:
        yP();
    }

    public void bP() {
        com.yy.base.logger.m.l("TeamMatchWindowController", "获取游戏房间信息", new Object[0]);
        QP();
        com.yy.game.gamemodule.teamgame.teammatch.services.k r1 = this.a;
        if (r1 != null) goto L5;
    L9:
        com.yy.base.logger.m.l("TeamMatchWindowController", "获取游戏房间信息null", new Object[0]);
        return;
    L5:
        if (r1.b() == null) goto L9;
        this.a.b().lJ(new b0(this));
    }

    public void cP() {
        com.yy.base.logger.m.l("TeamMatchWindowController", "getPlayingTeamInfo", new Object[0]);
        com.yy.game.gamemodule.teamgame.teammatch.services.k r1 = this.a;
        if (r1 != null) goto L5;
    L9:
        com.yy.base.logger.m.l("TeamMatchWindowController", "获取游戏房间信息null", new Object[0]);
        return;
    L5:
        if (r1.b() == null) goto L9;
        this.a.b().gI(new a0(this));
    }

    public com.yy.game.gamemodule.teamgame.teammatch.services.k dP() {
        return this.a;
    }

    @KvoMethodAnnotation(name = "mDefBarrages", sourceClass = TeamGameBarrageController.DefaultBarrages.class, thread = 1)
    public void defaultBarragesChange(com.yy.base.event.kvo.b r4) {
        if (this.b != null) goto L5;
        return;
    L5:
        List<String> r5 = (List) r4.o();
        com.yy.base.logger.m.l("TeamMatchWindowController", "update default barrages : %s", new Object[]{r5});
        if (r5 == null) goto L9;
        this.b.setDefaultBarrages(r5);
        return;
    }

    public void eP(TeamInfo r5) {
        if (this.b != null) goto L5;
        return;
    L5:
        GameInfo r0 = ((com.yy.hiyo.game.service.i) getServiceManager().U(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r5.getGameId());
        if (r0 != null) goto L9;
        com.yy.appbase.ui.toast.h.g(x0.k(R.string.game_info_get_fail), 0);
        TO(false);
        return;
    L9:
        TO(false);
        com.yy.hiyo.game.service.bean.l r1 = new com.yy.hiyo.game.service.bean.l(GameContextDef$JoinFrom.FROM_HOME);
        r1.setGameInfo(r0);
        r1.x(r5.getTeamTemplate());
        r1.A(r5.getTeamId());
        r1.w(com.yy.appbase.account.b.n());
        ((com.yy.hiyo.game.service.f) getServiceManager().U(com.yy.hiyo.game.service.f.class)).jf(r0, r1);
    }

    protected void hP(InviteFriendData r4) {
        AbsTeamMatchWindow r0 = this.b;
        if (r0 == null) goto L5;
        r0.Bc();
        this.b.Ec();
    L5:
        if (r4 != null) goto L7;
        return;
    L7:
        com.yy.game.gamemodule.teamgame.teammatch.services.k r1 = this.a;
        if (r1 != null) goto L10;
        return;
    L10:
        if (r1.a() != null) goto L12;
        return;
    L12:
        if (this.a.b() == null) goto L18;
        GameInfo r2 = this.a.a().l();
        rP(this.a.b().Js(), r2, r4);
        com.yy.yylite.commonbase.hiido.a r3 = TP("invite");
        ArrayList r5 = new ArrayList();
        r5.add(r4.mFriends);
        r3.p("friend_info", ZO(r5));
        r3.p("opponent_uid", String.valueOf(r4.mFriends.i()));
        com.yy.yylite.commonbase.hiido.i.O(r3);
        return;
    }

    @KvoMethodAnnotation(name = "captainUid", sourceClass = TeamInfo.class, thread = 1)
    void homeOwnerChange(com.yy.base.event.kvo.b r7) {
        if (this.b != null) goto L6;
        return;
    L6:
        if (r7.o() != null) goto L9;
        return;
    L9:
        if (((Long) r7.o()).longValue() != com.yy.appbase.account.b.n()) goto L11;
        boolean r0 = true;
    L12:
        com.yy.base.logger.m.l("TeamMatchWindowController", "home owner changed %b", new Object[]{Boolean.valueOf(r0)});
        AbsTeamMatchWindow r8 = this.b;
        if (r8 == null) goto L16;
        r8.setHomeOwner(r0);
        return;
    L16:
        return;
    L11:
        r0 = false;
        goto L12
    }

    protected void iP(int r7) {
        AbsTeamMatchWindow r0 = this.b;
        if (r0 == null) goto L5;
        r0.Bc();
    L5:
        com.yy.game.gamemodule.teamgame.teammatch.services.k r1 = this.a;
        if (r1 != null) goto L8;
        return;
    L8:
        if (r1.c() != null) goto L10;
        return;
    L10:
        if (this.a.a() == null) goto L36;
        this.a.c().i(this.mContext, r7, this.a.a().l(), this.c);
        com.yy.yylite.commonbase.hiido.a r2 = TP("share");
        int r3 = 0;
        if (r7 != 1) goto L15;
        r2.p("channel_id", "Facebook");
        r3 = 1;
    L26:
        if (this.a.a() != null) goto L28;
    L32:
        com.yy.yylite.commonbase.hiido.i.O(r2);
        return;
    L28:
        if (this.a.a().l() == null) goto L32;
        if (this.a.a().l().getGid() == null) goto L32;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023801").p("function_id", "1").p("page_id", "8").p("share_channel", String.valueOf(r3)).p("gid", this.a.a().l().getGid()));
        goto L32
    L15:
        if (r7 != 2) goto L18;
        r2.p("channel_id", "Line");
        r3 = 2;
        goto L26
    L18:
        if (r7 != 4) goto L20;
        r2.p("channel_id", "Messenger");
        r3 = 7;
        goto L26
    L20:
        if (r7 != 3) goto L23;
        r2.p("channel_id", "Whatsapp");
        r3 = 3;
        goto L26
    L23:
        if (r7 != 5) goto L26;
        r3 = 6;
        goto L26
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.module.b
    public void il() {
        com.yy.yylite.commonbase.hiido.i.O(TP("click_barrage"));
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.module.b
    public void jH() {
        if (this.p != null) goto L5;
        return;
    L5:
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.GROUP_CHAT_CLASSIFICATION);
        GameGroupEnterParams r1 = new GameGroupEnterParams();
        r1.setGameId(this.p.gid);
        r1.setFirstType(3);
        if ((r0 instanceof c5) == false) goto L22;
        List<GroupChatClassificationData> r2 = ((c5) r0).a();
        if (com.yy.base.utils.r.f(r2) == true) goto L22;
        Iterator<GroupChatClassificationData> r3 = r2.iterator();
    L11:
        if (r3.hasNext() == false) goto L22;
        GroupChatClassificationData r4 = r3.next();
        if (r4.getId() != 3) goto L11;
        List<GroupChatClassificationData> r5 = r4.getSubClassification();
        if (com.yy.base.utils.r.f(r5) == true) goto L22;
        Iterator<GroupChatClassificationData> r6 = r5.iterator();
    L18:
        if (r6.hasNext() == false) goto L22;
        GroupChatClassificationData r7 = r6.next();
        if (this.p.gid.equals(r7.getGameId()) == false) goto L18;
        r1.setSecondType(Integer.valueOf(r7.getId()));
    L22:
        com.yy.base.logger.m.l("cpt", "onMatchClicked: " + r1.toString(), new Object[0]);
        e0 r8 = ((DefaultWindow) getCurrentWindow()).getPanelLayer();
        Context r9 = this.mContext;
        if (this.p.getScreenDire() != 2) goto L25;
        boolean r10 = true;
    L26:
        r8.xc(new com.yy.game.group.f(r9, r1, r10), false);
        return;
    L25:
        r10 = false;
        goto L26
    }

    protected void mP(o0 r6) {
        AbsTeamMatchWindow r0 = this.b;
        if (r0 == null) goto L6;
        r0.Bc();
        this.b.Ec();
    L6:
        if (r6 != null) goto L9;
        com.yy.base.logger.m.l("TeamMatchWindowController", "handlerInviteChannel channel is null", new Object[0]);
        return;
    L9:
        com.yy.game.gamemodule.teamgame.teammatch.services.k r2 = this.a;
        if (r2 != null) goto L12;
    L23:
        com.yy.base.logger.m.l("TeamMatchWindowController", "handlerInviteChannel getTeamRoomService null", new Object[0]);
        return;
    L12:
        if (r2.b() == null) goto L23;
        GameInfo r3 = this.a.a().l();
        String r4 = this.a.b().Js();
        if (r3 != null) goto L17;
    L21:
        com.yy.base.logger.m.l("TeamMatchWindowController", "info or teamId is empty: %s", new Object[]{r4});
        return;
    L17:
        if (com.yy.base.utils.r.e(r4) == true) goto L21;
        ((com.yy.hiyo.game.service.j) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.j.class)).Ya().rl(this.c, r3.gid, r6.cid, r6.name);
    }

    public void nP() {
        if (this.b != null) goto L6;
        com.yy.base.logger.m.l("TeamMatchWindowController", "handleInviteFriends window null", new Object[0]);
        return;
    L6:
        com.yy.game.gamemodule.teamgame.teammatch.services.k r0 = this.a;
        if (r0 != null) goto L9;
    L71:
        com.yy.base.logger.m.l("TeamMatchWindowController", "getTeamRoomService null", new Object[0]);
        return;
    L9:
        if (r0.b() == null) goto L71;
        com.yy.game.gamemodule.teamgame.teammatch.services.h r1 = this.a.c();
        if (r1 != null) goto L14;
        return;
    L14:
        List<InviteFriendData> r3 = r1.d().friends;
        GameShareConfig r4 = r1.a();
        TeamInfo r5 = this.a.b().wp(this.c);
        HashSet r6 = new HashSet();
        if (r5 != null) goto L17;
    L24:
        com.yy.base.logger.m.l("TeamMatchWindowController", "seat users:%s", new Object[]{r6});
        com.yy.game.gamemodule.teamgame.teammatch.module.panel.d r2 = this.a.c().b(false, this.mContext, this.p.gid, false);
        if (r2 == null) goto L27;
        r2.Z(r6);
    L27:
        r1.d().resetInviteState(r6);
        ArrayList r7 = new ArrayList();
        int r8 = 0;
        int r9 = 0;
    L29:
        if (r8 >= r3.size()) goto L41;
        InviteFriendData r10 = r3.get(r8);
        if (r10.mFriends.m() == false) goto L39;
        if (r6.contains(Long.valueOf(r10.mFriends.i())) == true) goto L39;
        if (r10.mFriends.i() == com.yy.appbase.account.b.n()) goto L39;
        r9 = r9 + 1;
        if (r9 > 6) goto L39;
        r7.add(new InviteFriendItem(r10));
    L39:
        r8 = r8 + 1;
        goto L29
    L41:
        if (r9 <= 6) goto L43;
        String r11 = x0.l(R.string.x_online, new Object[]{Integer.valueOf(r9)});
    L44:
        r7.add(new InviteEntranceItem(new InviteEntrance(0, r11)));
        if (r4 == null) goto L69;
        List<String> r12 = r4.shareType;
        if (r12 == null) goto L69;
        if (r12.isEmpty() == true) goto L69;
        Iterator<String> r13 = r4.shareType.iterator();
    L52:
        if (r13.hasNext() == false) goto L69;
        String r14 = r13.next();
        if (r14.equals("Whatsapp") == true) goto L55;
        if (r14.equals("Messenger") == true) goto L59;
        if (r14.equals("Line") == true) goto L62;
        if (r14.equals("Facebook") == true) goto L65;
        if (r14.equals("vk") == false) goto L52;
        InviteEntranceItem r15 = new InviteEntranceItem(new InviteEntrance(5));
    L56:
        r7.add(r15);
        goto L52
    L65:
        r15 = new InviteEntranceItem(new InviteEntrance(1));
        goto L56
    L62:
        r15 = new InviteEntranceItem(new InviteEntrance(2));
        goto L56
    L59:
        r15 = new InviteEntranceItem(new InviteEntrance(4));
        goto L56
    L55:
        r15 = new InviteEntranceItem(new InviteEntrance(3));
    L69:
        this.b.setInviteDatas(r7);
        return;
    L43:
        r11 = "";
        goto L44
    L17:
        if (r5.getTeamUserInfoList() == null) goto L24;
        Iterator r16 = new ArrayList(r5.getTeamUserInfoList()).iterator();
    L20:
        if (r16.hasNext() == false) goto L24;
        TeamUserInfo r17 = (TeamUserInfo) r16.next();
        if (r17 == null) goto L20;
        r6.add(Long.valueOf(r17.getUid()));
        goto L20
    }

    public void oP(com.yy.hiyo.game.service.bean.l r4) {
        if (p1.E(this.c) == true) goto L5;
        tP(this.c, r4.e());
        return;
    L5:
        if (r4.getFrom() != GameContextDef$JoinFrom.FROM_PLAY_AGAIN) goto L7;
        IP(r4.g(), r4.h());
        return;
    L7:
        UO(this.a.a().l(), this.d, r4);
    }

    @KvoMethodAnnotation(name = "friends", sourceClass = TeamInviteServicesController.InviteFriendContainer.class, thread = 1)
    public void onInviteFriendsChange(com.yy.base.event.kvo.b r1) {
        nP();
        if (this.F == false) goto L5;
        com.yy.base.taskexecutor.u.q(new v(this));
    L5:
        this.F = false;
        if (this.a.c().d().rawFriends.isEmpty() == true) goto L9;
        com.yy.base.taskexecutor.u.q(new w(this));
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowAttach(AbstractWindow r3) {
        super.onWindowAttach(r3);
        ((IGameService) getServiceManager().U(IGameService.class)).on("team_match_game");
        this.k = System.currentTimeMillis();
        this.l = System.currentTimeMillis();
        com.yy.game.gamemodule.teamgame.teammatch.services.k r4 = this.a;
        if (r4 != null) goto L5;
    L7:
        com.yy.game.gamemodule.teamgame.teammatch.services.k r5 = this.a;
        if (r5 != null) goto L10;
    L12:
        PP();
        aP();
        YO();
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.a(GameNotificationDef.TEAM_GAME_START));
        gP();
        return;
    L10:
        if (r5.d() == null) goto L12;
        this.a.d().e(this.I);
        goto L12
    L5:
        if (r4.b() == null) goto L7;
        this.a.b().Mw(this.f902J);
        this.a.b().Ss(this.H);
        goto L7
    }

    @Override // com.yy.framework.core.b
    protected boolean onWindowBackKeyEvent() {
        AbsTeamMatchWindow r0 = this.b;
        if (r0 != null) goto L5;
    L7:
        v();
        return true;
    L5:
        if (r0.Ac() == false) goto L7;
        return true;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(AbstractWindow r3) {
        super.onWindowDetach(r3);
        fP();
        if (p1.G(this.c) == false) goto L9;
        com.yy.game.gamemodule.teamgame.teammatch.services.k r4 = this.a;
        if (r4 == null) goto L9;
        if (r4.b() == null) goto L9;
        this.a.b().Tl(this.c, null);
    L9:
        this.L.a();
        NP(this.c);
        com.yy.game.gamemodule.teamgame.teammatch.services.k r5 = this.a;
        if (r5 != null) goto L12;
    L14:
        com.yy.game.gamemodule.teamgame.teammatch.services.k r6 = this.a;
        if (r6 != null) goto L17;
    L19:
        WO();
        com.yy.game.gamemodule.teamgame.teammatch.services.k r7 = this.a;
        if (r7 != null) goto L22;
    L26:
        com.yy.game.gamemodule.teamgame.teammatch.interfaces.c r8 = this.n;
        if (r8 == null) goto L30;
        r8.c(this.A);
        this.n = null;
    L30:
        if (this.b == null) goto L32;
        this.b = null;
    L32:
        QO(false);
        if (this.m == true) goto L35;
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.a(GameNotificationDef.TEAM_GAME_DESTORY));
    L35:
        ((IGameService) getServiceManager().U(IGameService.class)).Ou("team_match_game");
        return;
    L22:
        if (r7.c() == null) goto L26;
        if (this.a.c().d() == null) goto L26;
        com.yy.base.event.kvo.a.h(this.a.c().d(), this, "onInviteFriendsChange");
        goto L26
    L17:
        if (r6.d() == null) goto L19;
        this.a.d().g(this.I);
        goto L19
    L12:
        if (r5.b() == null) goto L14;
        this.a.b().kq(this.f902J);
        this.a.b().kE(this.H);
        goto L14
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowHidden(AbstractWindow r1) {
        super.onWindowHidden(r1);
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowShown(AbstractWindow r1) {
        super.onWindowShown(r1);
        if (this.o == true) goto L5;
        QP();
    L5:
        WP();
    }

    @KvoMethodAnnotation(name = "totalCount", sourceClass = GamePlayCountBean.class, thread = 1)
    void playCountChange(com.yy.base.event.kvo.b r4) {
        if (this.b != null) goto L5;
        return;
    L5:
        int r5 = ((Integer) r4.n(0)).intValue();
        com.yy.base.logger.m.l("TeamMatchWindowController", "play count changed : %d", new Object[]{Integer.valueOf(r5)});
        AbsTeamMatchWindow r0 = this.b;
        if (r0 == null) goto L9;
        r0.setPlayCount(r5);
        return;
    }

    public boolean qP(com.yy.hiyo.game.service.bean.l r13) {
        if (r13 != null) goto L5;
    L43:
        com.yy.base.logger.m.l("TeamMatchWindowController", "teamMatchContext gameinfo=null", new Object[0]);
        return false;
    L5:
        if (r13.getGameInfo() == null) goto L43;
        this.u = r13;
        this.r = r13.n();
        this.s = r13.d();
        GameContextDef$JoinFrom r2 = r13.mFrom;
        if (r2 != GameContextDef$JoinFrom.FROM_GAME) goto L10;
    L13:
        boolean r3 = true;
    L14:
        this.v = r3;
        this.t = ((Boolean) r13.getExtendValue("coins_game_show_flag_ui", Boolean.FALSE)).booleanValue();
        com.yy.game.gamemodule.teamgame.teammatch.services.k r4 = this.a;
        if (r4 != null) goto L17;
    L41:
        com.yy.base.logger.m.l("TeamMatchWindowController", "mTeamServiceManager=null", new Object[0]);
        return false;
    L17:
        if (r4.b() == null) goto L41;
        if (this.a.a() == null) goto L41;
        this.c = r13.i();
        com.yy.base.logger.m.l("TeamMatchWindowController", "initWindow=mTeamId=%s", new Object[]{this.c});
        this.d = ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(com.yy.appbase.account.b.n());
        GameInfo r0 = this.a.a().l();
        this.p = r0;
        if (r0 != null) goto L26;
        com.yy.appbase.ui.toast.h.g(x0.k(R.string.game_info_error), 0);
        return false;
    L26:
        if (this.d != null) goto L28;
        return false;
    L28:
        this.j = r13.getFrom().getId();
        AbsTeamMatchWindow r1 = com.yy.game.gamemodule.teamgame.teammatch.factory.a.a().b(r13.getGameInfo(), this.mContext, this);
        this.b = r1;
        r1.wc(this.mContext, this.p.gid);
        this.b.id(this.t);
        this.mWindowMgr.r(this.b, r13.o());
        boolean r5 = this.a.a().ec(this.p.gid);
        this.h = r5;
        this.b.setHasRulesEnter(r5);
        this.a.d().b(this.p.gid);
        UserInfoKS r6 = this.d;
        if (r6 == null) goto L31;
        this.b.Kc(r6.avatar, r6.sex);
        this.f.add(this.d);
        this.w.add(Long.valueOf(this.d.uid));
    L31:
        HP();
        oP(r13);
        MO();
        if (this.r == false) goto L39;
        Object r14 = sendMessageSync(com.yy.hiyo.game.framework.msg.a.x);
        if ((r14 instanceof Long) == true) goto L36;
    L38:
        this.b.setInviteListTotalGone(true);
        goto L39
    L36:
        if (this.t == false) goto L38;
        this.b.hd(x0.k(R.string.tips_my_coins), ((Long) r14).longValue(), 0, false);
    L39:
        pP();
        return true;
    L10:
        if (r2 == GameContextDef$JoinFrom.FROM_PLAY_AGAIN) goto L13;
        r3 = false;
        goto L14
    }

    public void rP(String r4, GameInfo r5, InviteFriendData r6) {
        if (TextUtils.isEmpty(r4) == true) goto L6;
        this.a.c().f(((com.yy.hiyo.game.service.j) getServiceManager().U(com.yy.hiyo.game.service.j.class)).I0(), r4, r5, r6);
        return;
    }

    @KvoMethodAnnotation(name = "barrages", sourceClass = TeamGameBarrageController.BarrageData.class)
    public void reveiveBarrageMsg(com.yy.base.event.kvo.b r8) {
        if (this.b != null) goto L6;
        return;
    L6:
        if (KvoListHelper.b(r8) != KvoListHelper.KvoListChangeType.KvoEventArg_Type_Insert) goto L31;
        List r0 = (List) r8.o();
        KvoListHelper.a r9 = KvoListHelper.a(r8);
        int r1 = r9.a;
        Iterator r10 = r0.subList(r1, r9.b + r1).iterator();
    L9:
        if (r10.hasNext() == false) goto L38;
        BarrageInfo r2 = (BarrageInfo) r10.next();
        BarrageInfo.User r3 = r2.user;
        String r4 = "";
        if (r3 == null) goto L13;
        String r5 = r3.avatar;
    L14:
        BarrageInfo.Barrage r6 = r2.mDanmu;
        if (r6 == null) goto L17;
        r4 = r6.txt;
    L17:
        int r7 = -16126;
        if (r6 != null) goto L32;
        String r11 = null;
    L22:
        if (TextUtils.isEmpty(r11) == true) goto L30;
        if (r11.startsWith("#") == false) goto L27;
        int r12 = Color.parseColor(r11);     // Catch: Exception -> L29
    L28:
        r7 = r12;
        goto L30
    L27:
        r12 = Integer.parseInt(r11, 16) | (-16777216);
    L30:
        com.yy.base.logger.m.l("TeamMatchWindowController", "reveive barrage: %s", new Object[]{r4});
        this.b.Mc(r5, r4, r7);
        goto L9
    L32:
        r11 = r6.color;     // Catch: Exception -> L29
    L29:
        com.yy.base.logger.m.d("TeamMatchWindowController", "parse color exception", new Object[0]);
        goto L30
    L13:
        r5 = "";
        goto L14
    L38:
        return;
    }

    @KvoMethodAnnotation(name = "canPlay", sourceClass = TeamInfo.class, thread = 1)
    void roomCanPlayChange(com.yy.base.event.kvo.b r3) {
        if (this.b != null) goto L6;
        return;
    L6:
        if (r3.o() != null) goto L10;
        com.yy.base.logger.m.l("TeamMatchWindowController", "roomCanPlayChange=null", new Object[0]);
        return;
    L10:
        if (((Boolean) r3.o()).booleanValue() == false) goto L12;
        this.b.dd();
        return;
    L12:
        this.b.Tc();
    }

    @KvoMethodAnnotation(name = "teamUserInfoList", sourceClass = TeamInfo.class, thread = 1)
    void roomPlayerChange(com.yy.base.event.kvo.b r10) {
        if (this.b != null) goto L6;
        com.yy.base.logger.m.l("TeamMatchWindowController", "roomPlayerChange but window null", new Object[0]);
        return;
    L6:
        List<TeamUserInfo> r11 = (List) r10.o();
        com.yy.base.logger.m.l("TeamMatchWindowController", "team user list changed : %s", new Object[]{r11});
        if (r11 != null) goto L10;
        return;
    L10:
        if (r11.size() <= 0) goto L12;
        vP(r11);
    L12:
        nP();
        ArrayList r1 = new ArrayList();
        r1.addAll(r11);
        List<TeamUserInfo> r2 = this.q;
        if (r2 != null) goto L15;
    L25:
        int r0 = r11.size();
        Iterator r3 = r1.iterator();
    L27:
        if (r3.hasNext() == false) goto L29;
        TeamUserInfo r4 = (TeamUserInfo) r3.next();
        com.yy.yylite.commonbase.hiido.a r5 = TP("new_mumber");
        r5.p("mumber_num", "" + r0);
        r5.p("opponent_uid", "" + r4.getUid());
        com.yy.yylite.commonbase.hiido.i.O(r5);
        goto L27
    L29:
        this.q = r11;
        return;
    L15:
        if (r2.size() <= 0) goto L25;
        int r6 = r1.size() - 1;
    L17:
        if (r6 < 0) goto L25;
        TeamUserInfo r7 = (TeamUserInfo) r1.get(r6);
        Iterator<TeamUserInfo> r8 = this.q.iterator();
    L20:
        if (r8.hasNext() == false) goto L24;
        if (r7.getUid() != r8.next().getUid()) goto L20;
        r1.remove(r6);
    L24:
        r6 = r6 - 1;
        goto L17
    }

    @KvoMethodAnnotation(name = "status", sourceClass = TeamInfo.class, thread = 1)
    void roomStatChange(com.yy.base.event.kvo.b r18) {
        if (this.b != null) goto L6;
        return;
    L6:
        if (r18.o() != null) goto L8;
        return;
    L8:
        if (r18.p() == null) goto L85;
        int r1 = ((Integer) r18.o()).intValue();
        int r2 = ((Integer) r18.p()).intValue();
        boolean r3 = true;
        VP(true);
        int r7 = 0;
        com.yy.base.logger.m.l("TeamMatchWindowController", "room status changed, current = %d, old = %d", new Object[]{Integer.valueOf(r1), Integer.valueOf(r2)});
        if (r1 != 1) goto L20;
        this.b.bd();
        if (r2 != 2) goto L19;
        TeamInviteServicesController.InviteFriendContainer r4 = this.a.c().d();
        if (r4 == null) goto L19;
        if (r4.hasOnlineCanInviteFriends == false) goto L19;
    L18:
        this.b.Sc();
    L19:
        XP(this.f);
    L64:
        if (5 == r1) goto L68;
        if (2 == r1) goto L68;
        r3 = false;
    L68:
        QO(r3);
        if (r1 == 2) goto L71;
        if (r1 == 5) goto L71;
    L82:
        this.A = r1;
        return;
    L71:
        this.l = System.currentTimeMillis();
        com.yy.yylite.commonbase.hiido.a r5 = TP("match");
        com.yy.game.gamemodule.teamgame.teammatch.services.k r6 = this.a;
        if (r6 != null) goto L74;
    L81:
        com.yy.yylite.commonbase.hiido.i.O(r5);
        goto L82
    L74:
        if (r6.b() == null) goto L81;
        TeamInfo r8 = this.a.b().wp(this.c);
        if (r8 == null) goto L81;
        if (r8.getTeamUserInfoList() == null) goto L80;
        r7 = r8.getTeamUserInfoList().size();
    L80:
        r5.p("member_num", String.valueOf(r7));
        r5.p("opponent_uid", UP(r8).toString());
        goto L81
    L20:
        if (r1 != 2) goto L23;
    L21:
        VP(false);
        this.b.Ec();
        this.b.ad();
        XP(this.f);
        KP();
        goto L64
    L23:
        if (r1 != 4) goto L31;
        this.b.cd();
        if (r2 != 5) goto L19;
        TeamInviteServicesController.InviteFriendContainer r9 = this.a.c().d();
        if (r9 == null) goto L19;
        if (r9.hasOnlineCanInviteFriends == false) goto L19;
    L31:
        if (r1 == 5) goto L21;
        if (r1 != 6) goto L37;
        this.b.dd();
        goto L64
    L37:
        if (r1 != 7) goto L62;
        int r10 = this.A;
        if (r10 != 7) goto L41;
        return;
    L41:
        if (r10 == 2) goto L45;
        if (r10 == 5) goto L45;
        long r11 = this.z;
        this.b.Uc();
    L46:
        com.yy.game.gamemodule.teamgame.teammatch.services.k r12 = this.a;
        if (r12 == null) goto L64;
        if (r12.b() == null) goto L64;
        TeamInfo r13 = this.a.b().wp(this.c);
        com.yy.game.gamemodule.teamgame.teammatch.services.k r14 = this.a;
        if (r14 != null) goto L53;
    L58:
        if (r13 == null) goto L60;
        com.yy.base.taskexecutor.u.X(new d0(this, r13.getRoomId(), r13.getUrl(), r13.getTeamUserInfoList()), r11);
        goto L64
    L60:
        com.yy.appbase.ui.toast.h.g(x0.k(R.string.game_info_get_fail), 0);
        TO(false);
        com.yy.base.logger.m.l("TeamMatchWindowController", "TeamStatus.SUCCESS,mTeamId=%s,TeamInfo = null", new Object[]{this.c});
        goto L64
    L53:
        if (r14.a() == null) goto L58;
        if (this.a.a().l() == null) goto L58;
        if (r13 == null) goto L58;
        com.yy.hiyo.game.framework.report.h.m(GameModel.newBuilder().gameInfo(this.a.a().l()).roomid(r13.getRoomId()).build(), (int) (System.currentTimeMillis() - this.l), this.j, GameStateDef$GAME_FINISH_REASON.FINISH.value(), 1, r13.isGoldGame());
    L45:
        r11 = this.y;
        BP();
        goto L46
    L62:
        if (r1 != 8) goto L64;
        ToastUtils.q(this.mContext, x0.k(R.string.error_team_invalid), 0);
        TO(false);
        goto L64
    }

    public boolean sP() {
        com.yy.game.gamemodule.teamgame.teammatch.services.k r0 = this.a;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.c() != null) goto L7;
        return false;
    L7:
        if (this.a.a() != null) goto L9;
        return false;
    L9:
        if (this.a.b() != null) goto L11;
        return false;
    L11:
        if (this.a.d() == null) goto L20;
        return true;
    L20:
        return false;
    }

    public void tP(String r10, long r11) {
        com.yy.game.gamemodule.teamgame.teammatch.services.k r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.a() != null) goto L7;
        return;
    L7:
        if (this.a.a().l() != null) goto L9;
        return;
    L9:
        if (this.a.b() == null) goto L16;
        GameInfo r2 = this.a.a().l();
        this.a.b().sa(r2, r2.getTeamTemplate(), r10, this.d, r11, new z(this));
        return;
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.module.b
    public void tc() {
        xP();
        com.yy.base.featurelog.d.b("FTGameCoins", "onMatchCancel isGoldGame: %s isFromGame: %s", new Object[]{Boolean.valueOf(this.r), Boolean.valueOf(this.v)});
        if (this.r == true) goto L5;
        return;
    L5:
        if (this.v == true) goto L9;
        TO(true);
        return;
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.module.b
    public void u2() {
        VO();
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.module.b
    public void v() {
        if (com.yy.base.utils.r.f(this.B) == true) goto L9;
        com.yy.framework.core.ui.dialog.frame.h r0 = this.mDialogLinkManager;
        o r2 = new o(this);
        List<com.yy.game.gamerecom.bean.a> r3 = this.B;
        p r4 = new p(this);
        GameInfo r5 = this.p;
        if (r5 == null) goto L7;
        String r6 = r5.gid;
    L8:
        r0.x(new com.yy.game.gamerecom.ui.v2.n(r2, r3, r4, r6));
        return;
    L7:
        r6 = "-1";
        goto L8
    L9:
        JP();
    }

    public void vP(List<TeamUserInfo> r6) {
        com.yy.base.logger.m.l("TeamMatchWindowController", "start load user info", new Object[0]);
        if (r6 != null) goto L5;
        return;
    L5:
        this.w.clear();
        Iterator<TeamUserInfo> r0 = r6.iterator();
    L7:
        if (r0.hasNext() == false) goto L9;
        TeamUserInfo r1 = r0.next();
        this.w.add(Long.valueOf(r1.getUid()));
        goto L7
    L9:
        ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).z(this.w, new j(this, r6));
    }

    @KvoMethodAnnotation(name = "winCount", sourceClass = GamePlayCountBean.class, thread = 1)
    void winCountChange(com.yy.base.event.kvo.b r4) {
        int r5 = ((Integer) r4.n(0)).intValue();
        com.yy.base.logger.m.l("TeamMatchWindowController", "win count changed : %d", new Object[]{Integer.valueOf(r5)});
        AbsTeamMatchWindow r0 = this.b;
        if (r0 == null) goto L6;
        r0.setWinCount(r5);
        return;
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.module.b
    public void ye() {
        d1.u("key_team_match_room_online_time", true);
    }

    public void zP(String r1, String r2, long r3, long r5, int r7) {
        this.o = true;
        if (this.b == null) goto L29;
        WO();
        if (r5 != 2001) goto L9;
        int r4 = R.string.team_invalid;
    L7:
        com.yy.appbase.ui.toast.h.c(x0.k(r4), 0);
        UO(this.a.a().l(), this.d, null);
        return;
    L9:
        if (r5 != 2005) goto L12;
        kP();
        return;
    L12:
        if (r5 != 2004) goto L15;
        r4 = R.string.error_invite_leaved;
        goto L7
    L15:
        if (r5 != 2003) goto L18;
        jP();
        return;
    L18:
        if (r5 != 2010) goto L21;
        r4 = R.string.team_in_matching;
        goto L7
    L21:
        if (r5 != 10000) goto L25;
        Context r6 = this.mContext;
        int r8 = R.string.team_join_fail;
    L23:
        ToastUtils.q(r6, x0.k(r8), 0);
        TO(false);
        return;
    L25:
        if (r5 != 2000) goto L27;
        r4 = R.string.error_team_game_full;
        goto L7
    L27:
        if (r5 != 2000) goto L34;
        r6 = this.mContext;
        r8 = R.string.game_maintening;
        goto L23
    L34:
        return;
    }
}
