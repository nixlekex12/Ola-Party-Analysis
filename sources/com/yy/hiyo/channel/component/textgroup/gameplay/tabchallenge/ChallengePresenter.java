package com.yy.hiyo.channel.component.textgroup.gameplay.tabchallenge;

import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.base.service.v0;
import com.yy.hiyo.channel.base.service.w0;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter;
import com.yy.hiyo.channel.cbase.publicscreen.callback.j;
import com.yy.hiyo.channel.cbase.publicscreen.msg.ChallengeStateMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.GameChallengeMsg;
import com.yy.hiyo.channel.component.textgroup.gameplay.tabchallenge.setting.ChallengeGameSettingPresenter;
import com.yy.hiyo.channel.module.mini.l;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.game.base.bean.GameDownloadInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.IGameService;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class ChallengePresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> {

    @NotNull
    public static final a o = null;

    @Nullable
    private com.yy.hiyo.channel.component.textgroup.gameplay.tabchallenge.a h;

    @Nullable
    private v0.b i;

    @NotNull
    private String j;

    @NotNull
    private String k;

    @Nullable
    private l l;

    @NotNull
    private String m;

    @NotNull
    private String n;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements l {
        final /* synthetic */ ChallengePresenter a;

        b(ChallengePresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.module.mini.l
        public void a() {
            boolean r0 = false;
            m.l("ChallengePresenter", "notifyMiniClose", new Object[0]);
            if (ChallengePresenter.kf(this.a).length() <= 0) goto L5;
            boolean r1 = true;
        L6:
            if (r1 == true) goto L8;
        L12:
            v.r().a(com.yy.framework.core.d.REAL_EXIT_CHANNEL);
            return;
        L8:
            if (ChallengePresenter.jf(this.a).length() <= 0) goto L10;
            r0 = true;
        L10:
            if (r0 == false) goto L12;
            ChallengePresenter r2 = this.a;
            ChallengePresenter.qf(r2, ChallengePresenter.kf(r2), ChallengePresenter.jf(this.a), true);
            return;
        L5:
            r1 = false;
            goto L6
        }
    }

    public static final class c implements v0.b {
        final /* synthetic */ ChallengePresenter a;

        c(ChallengePresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.v0.b
        public /* synthetic */ void Hb(BaseImMsg r1, long r2, String r4) {
            w0.f(this, r1, r2, r4);
        }

        @Override // com.yy.hiyo.channel.base.service.v0.b
        public /* synthetic */ void He(BaseImMsg r1, BaseImMsg r2, int r3) {
            w0.e(this, r1, r2, r3);
        }

        @Override // com.yy.hiyo.channel.base.service.v0.b
        public /* synthetic */ void S(boolean r1) {
            w0.d(this, r1);
        }

        @Override // com.yy.hiyo.channel.base.service.v0.b
        public /* synthetic */ boolean Ud(String r1, BaseImMsg r2) {
            return w0.a(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.v0.b
        public /* synthetic */ void W(BaseImMsg r1, int r2) {
            w0.g(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.v0.b
        public /* synthetic */ void af(String r1, long r2) {
            w0.i(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.v0.b
        public /* synthetic */ void lg(String r1, String r2) {
            w0.c(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.v0.b
        public /* synthetic */ boolean y(int r1) {
            return w0.b(this, r1);
        }

        @Override // com.yy.hiyo.channel.base.service.v0.b
        public void ye(@Nullable BaseImMsg r6) {
            if ((r6 instanceof GameChallengeMsg) == false) goto L8;
            GameChallengeMsg r7 = (GameChallengeMsg) r6;
            if (r7.getSponsorUid() != com.yy.appbase.account.b.n()) goto L19;
            ChallengePresenter.pf(this.a, r7.getTeamId());
            ChallengePresenter.nf(this.a, r7.getCardId());
            return;
        L19:
            return;
        L8:
            if ((r6 instanceof ChallengeStateMsg) == false) goto L21;
            ChallengeStateMsg r8 = (ChallengeStateMsg) r6;
            if (Intrinsics.c(r8.getCardId(), ChallengePresenter.jf(this.a)) == true) goto L12;
            return;
        L12:
            if (Intrinsics.c(r8.getTeamId(), ChallengePresenter.kf(this.a)) == true) goto L14;
            return;
        L14:
            if (r8.getChallengeState() != 4) goto L16;
        L17:
            ChallengePresenter.pf(this.a, "");
            ChallengePresenter.nf(this.a, "");
            return;
        L16:
            if (r8.getChallengeState() == 3) goto L17;
            return;
        }
    }

    public static final class d implements com.yy.hiyo.channel.base.callback.m<Long> {
        final /* synthetic */ ChallengePresenter a;

        d(ChallengePresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.callback.m
        public void a(long r1, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        }

        public void b(@Nullable Long r2) {
            ChallengePresenter.pf(this.a, "");
            ChallengePresenter.nf(this.a, "");
        }

        @Override // com.yy.hiyo.channel.base.callback.m
        public /* bridge */ /* synthetic */ void onSuccess(Long r1) {
            b(r1);
        }
    }

    public static final class e implements com.yy.hiyo.channel.base.callback.m<Long> {
        final /* synthetic */ ChallengePresenter a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;

        e(ChallengePresenter r1, String r2, String r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.hiyo.channel.base.callback.m
        public void a(long r1, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        }

        public void b(@Nullable Long r9) {
            com.yy.hiyo.channel.cbase.publicscreen.callback.g r0 = ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8();
            com.yy.hiyo.channel.cbase.context.c r10 = (com.yy.hiyo.channel.cbase.context.c) this.a.getMvpContext();
            if (r10 == null) goto L7;
            e0 r11 = r10.getChannel();
            if (r11 == null) goto L7;
            String r12 = r11.e();
        L8:
            String r1 = r12;
            com.yy.hiyo.channel.cbase.context.c r13 = (com.yy.hiyo.channel.cbase.context.c) this.a.getMvpContext();
            if (r13 == null) goto L15;
            e0 r14 = r13.getChannel();
            if (r14 == null) goto L15;
            d1 r15 = r14.t3();
            if (r15 == null) goto L15;
            int r2 = r15.d4();
        L16:
            ChallengeStateMsg r16 = r0.a0(r1, r2, com.yy.appbase.account.b.n(), this.b, 3, this.c);
            if (r16 == null) goto L26;
            com.yy.hiyo.channel.cbase.context.c r3 = (com.yy.hiyo.channel.cbase.context.c) this.a.getMvpContext();
            if (r3 == null) goto L27;
            IPublicScreenModulePresenter r4 = (IPublicScreenModulePresenter) r3.getPresenter(IPublicScreenModulePresenter.class);
            if (r4 == null) goto L28;
            j r5 = r4.pf();
            if (r5 == null) goto L29;
            r5.U3(r16);
            return;
        L29:
            return;
        L28:
            return;
        L27:
            return;
        L26:
            return;
        L15:
            r2 = 0;
        L7:
            r12 = null;
            goto L8
        }

        @Override // com.yy.hiyo.channel.base.callback.m
        public /* bridge */ /* synthetic */ void onSuccess(Long r1) {
            b(r1);
        }
    }

    public static final class f implements h0 {
        final /* synthetic */ ChallengePresenter a;
        final /* synthetic */ String b;
        final /* synthetic */ long c;
        final /* synthetic */ String d;

        f(ChallengePresenter r1, String r2, long r3, String r5) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r5;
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
            ChallengePresenter r0 = this.a;
            ChallengePresenter.lf(r0, ChallengePresenter.kf(r0), ChallengePresenter.jf(this.a));
            ChallengePresenter.mf(this.a, this.b, this.c, this.d);
        }
    }

    public static final class g implements com.yy.hiyo.channel.base.callback.m<List<? extends Integer>> {
        final /* synthetic */ ChallengePresenter a;

        g(ChallengePresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.callback.m
        public void a(long r1, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        }

        public void b(@Nullable List<Integer> r3) {
            com.yy.hiyo.channel.cbase.context.c r0 = (com.yy.hiyo.channel.cbase.context.c) this.a.getMvpContext();
            if (r0 == null) goto L8;
            ChallengeGameSettingPresenter r1 = (ChallengeGameSettingPresenter) r0.getPresenter(ChallengeGameSettingPresenter.class);
            if (r1 == null) goto L9;
            r1.qf(r3);
            return;
        L9:
            return;
        }

        @Override // com.yy.hiyo.channel.base.callback.m
        public /* bridge */ /* synthetic */ void onSuccess(List<? extends Integer> r1) {
            b(r1);
        }
    }

    public static final class h implements h0 {
        final /* synthetic */ boolean a;
        final /* synthetic */ ChallengePresenter b;
        final /* synthetic */ String c;
        final /* synthetic */ String d;

        h(boolean r1, ChallengePresenter r2, String r3, String r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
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
            if (this.a == false) goto L5;
            v.r().a(com.yy.framework.core.d.REAL_EXIT_CHANNEL);
        L5:
            ChallengePresenter.lf(this.b, this.c, this.d);
        }
    }

    static {
        o = new a(null);
    }

    public ChallengePresenter() {
        this.j = "";
        this.k = "";
        this.m = "";
        this.n = "";
    }

    private final void Ef(String r4, String r5, boolean r6) {
        f0 r7 = new f0.e().e(p1.p(x0.k(R.string.short_tips_cancel_clg), new Object[0])).c(true).g(true).h(x0.k(R.string.dialog_btn_no)).f(x0.k(R.string.dialog_btn_yes)).d(new h(r6, this, r4, r5)).a();
        getDialogLinkManager().x(r7);
    }

    private final com.yy.framework.core.ui.dialog.frame.h getDialogLinkManager() {
        com.yy.framework.core.ui.dialog.frame.h r0 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getDialogLinkManager();
        Intrinsics.checkNotNullExpressionValue(r0, "mvpContext.dialogLinkManager");
        return r0;
    }

    public static final /* synthetic */ String jf(ChallengePresenter r0) {
        return r0.n;
    }

    public static final /* synthetic */ String kf(ChallengePresenter r0) {
        return r0.m;
    }

    public static final /* synthetic */ void lf(ChallengePresenter r0, String r1, String r2) {
        r0.yf(r1, r2);
    }

    public static final /* synthetic */ void mf(ChallengePresenter r0, String r1, long r2, String r4) {
        r0.zf(r1, r2, r4);
    }

    public static final /* synthetic */ void nf(ChallengePresenter r0, String r1) {
        r0.n = r1;
    }

    public static final /* synthetic */ void pf(ChallengePresenter r0, String r1) {
        r0.m = r1;
    }

    public static final /* synthetic */ void qf(ChallengePresenter r0, String r1, String r2, boolean r3) {
        r0.Ef(r1, r2, r3);
    }

    private final void rf() {
        if (this.l != null) goto L16;
        boolean r1 = true;
        if (this.m.length() <= 0) goto L7;
        boolean r0 = true;
    L8:
        if (r0 == true) goto L10;
        return;
    L10:
        if (this.n.length() > 0) goto L13;
        r1 = false;
    L13:
        if (r1 == false) goto L18;
        this.l = new b(this);
        v.r().e(com.yy.framework.core.d.ADD_EXIT_CHANNEL_INTERCEPTOR, this.l);
        return;
    L18:
        return;
    L7:
        r0 = false;
        goto L8
    }

    private final com.yy.hiyo.channel.component.textgroup.gameplay.tabchallenge.a uf() {
        if (this.h != null) goto L5;
        this.h = new com.yy.hiyo.channel.component.textgroup.gameplay.tabchallenge.a();
    L5:
        com.yy.hiyo.channel.component.textgroup.gameplay.tabchallenge.a r0 = this.h;
        Intrinsics.e(r0);
        return r0;
    }

    private final v0.b vf() {
        v0.b r0 = this.i;
        if (r0 == null) goto L6;
        Intrinsics.e(r0);
        return r0;
    L6:
        c r1 = new c(this);
        this.i = r1;
        return r1;
    }

    private final void yf(String r3, String r4) {
        com.yy.hiyo.channel.cbase.context.c r5 = (com.yy.hiyo.channel.cbase.context.c) getMvpContext();
        if (r5 == null) goto L10;
        e0 r6 = r5.getChannel();
        if (r6 == null) goto L11;
        String r7 = r6.e();
        if (r7 == null) goto L12;
        uf().b(r7, r3, new d(this));
        return;
    L12:
        return;
    L11:
        return;
    }

    private final void zf(String r8, long r9, String r11) {
        e0 r0 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getChannel();
        if (r0 == null) goto L8;
        String r2 = r0.e();
        if (r2 == null) goto L9;
        uf().h(r2, r8, r9, new e(this, r8, r11));
        return;
    L9:
        return;
    }

    public void Af(@Nullable GameChallengeMsg r5) {
        com.yy.hiyo.channel.cbase.context.c r0 = (com.yy.hiyo.channel.cbase.context.c) getMvpContext();
        if (r0 == null) goto L15;
        e0 r1 = r0.getChannel();
        if (r1 == null) goto L16;
        String r2 = r1.e();
        if (r2 == null) goto L17;
        if (r5 == null) goto L18;
        String r3 = r5.getTeamId();
        if (r3 != null) goto L12;
        return;
    L12:
        if (TextUtils.equals(r5.getCardId(), this.k) == true) goto L20;
        this.j = r3;
        this.k = r5.getCardId();
        uf().g(r2, r3, "");
        return;
    L20:
        return;
    L18:
        return;
    L17:
        return;
    L16:
        return;
    }

    public void Bf(@NotNull String r9, @NotNull String r10, long r11) {
        Intrinsics.checkNotNullParameter(r9, "teamId");
        Intrinsics.checkNotNullParameter(r10, "cardId");
        if (this.m.length() <= 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == true) goto L8;
    L13:
        zf(r9, r11, r10);
        return;
    L8:
        if (this.n.length() <= 0) goto L10;
        boolean r1 = true;
    L11:
        if (r1 == false) goto L13;
        f0 r12 = new f0.e().e(p1.p(x0.k(R.string.tips_clg_cancel), new Object[0])).c(true).g(true).h(x0.k(R.string.dialog_btn_no)).f(x0.k(R.string.dialog_btn_yes)).d(new f(this, r9, r11, r10)).a();
        getDialogLinkManager().x(r12);
        return;
    L10:
        r1 = false;
        goto L11
    L5:
        r0 = false;
        goto L6
    }

    public final void Cf() {
        com.yy.hiyo.channel.cbase.context.c r0 = (com.yy.hiyo.channel.cbase.context.c) getMvpContext();
        if (r0 == null) goto L10;
        e0 r1 = r0.getChannel();
        if (r1 == null) goto L11;
        String r2 = r1.e();
        if (r2 == null) goto L12;
        uf().i(r2);
        return;
    L12:
        return;
    L11:
        return;
    }

    public void Df() {
        com.yy.hiyo.channel.cbase.context.c r0 = (com.yy.hiyo.channel.cbase.context.c) getMvpContext();
        if (r0 == null) goto L10;
        e0 r1 = r0.getChannel();
        if (r1 == null) goto L11;
        String r2 = r1.e();
        if (r2 == null) goto L12;
        uf().e(r2, new g(this));
        return;
    L12:
        return;
    L11:
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        if (r3 == true) goto L10;
        e0 r4 = getChannel();
        if (r4 == null) goto L11;
        v0 r5 = r4.u3();
        if (r5 == null) goto L12;
        r5.n0(vf());
        return;
    L12:
        return;
    L11:
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void la(@Nullable com.yy.hiyo.channel.cbase.c r1) {
        super.la(r1);
        rf();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        this.l = null;
        e0 r0 = getChannel();
        if (r0 == null) goto L8;
        v0 r1 = r0.u3();
        if (r1 == null) goto L9;
        r1.Fc(vf());
        return;
    L9:
        return;
    }

    public void sf(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "teamId");
        Intrinsics.checkNotNullParameter(r3, "cardId");
        Ef(r2, r3, false);
    }

    public void tf(int r3, @NotNull List<String> r4) {
        Intrinsics.checkNotNullParameter(r4, "gidList");
        com.yy.hiyo.channel.cbase.context.c r0 = (com.yy.hiyo.channel.cbase.context.c) getMvpContext();
        if (r0 == null) goto L10;
        e0 r1 = r0.getChannel();
        if (r1 == null) goto L11;
        String r2 = r1.e();
        if (r2 == null) goto L12;
        uf().d(r2, r3, r4);
        return;
    L12:
        return;
    L11:
        return;
    }

    public void wf(@NotNull com.yy.hiyo.channel.base.callback.m<List<String>> r3) {
        Intrinsics.checkNotNullParameter(r3, "callBack");
        com.yy.hiyo.channel.cbase.context.c r0 = (com.yy.hiyo.channel.cbase.context.c) getMvpContext();
        if (r0 == null) goto L10;
        e0 r1 = r0.getChannel();
        if (r1 == null) goto L11;
        String r2 = r1.e();
        if (r2 == null) goto L12;
        uf().f(r2, r3);
        return;
    L12:
        return;
    L11:
        return;
    }

    public void xf(@Nullable GameChallengeMsg r7) {
        boolean r1 = true;
        if (r7 != null) goto L5;
    L7:
        boolean r3 = false;
    L8:
        if (r3 == false) goto L10;
        sf(r7.getTeamId(), r7.getCardId());
        return;
    L10:
        if (r7 != null) goto L12;
    L14:
        boolean r4 = false;
    L15:
        if (r4 == false) goto L38;
        GameInfo r2 = r7.getGameInfo();
        if (r2 == null) goto L52;
        c0 r5 = ServiceManagerProxy.d();
        String r6 = null;
        if (r5 == null) goto L23;
        IGameService r8 = (IGameService) r5.U(IGameService.class);
        if (r8 == null) goto L23;
        Boolean r9 = Boolean.valueOf(r8.ry(r2));
    L25:
        if (Intrinsics.c(r9, Boolean.TRUE) == false) goto L33;
        Bf(r7.getTeamId(), r7.getCardId(), r7.getSponsorUid());
        com.yy.hiyo.channel.cbase.channelhiido.a r0 = com.yy.hiyo.channel.cbase.channelhiido.a.a;
        GameInfo r10 = r7.getGameInfo();
        if (r10 == null) goto L29;
        r6 = r10.gid;
    L29:
        if (r6 != null) goto L31;
        r6 = "";
    L32:
        r0.e1(r6, r7.getWinStreakAll());
        return;
    L31:
        Intrinsics.checkNotNullExpressionValue(r6, "challengeGameMsg?.gameInfo?.gid ?: \"\"");
        goto L32
    L33:
        c0 r11 = ServiceManagerProxy.d();
        if (r11 == null) goto L54;
        IGameService r12 = (IGameService) r11.U(IGameService.class);
        if (r12 == null) goto L55;
        r12.Wf(r2, GameDownloadInfo.DownloadType.no_pause);
        return;
    L55:
        return;
    L54:
        return;
    L23:
        r9 = null;
        goto L25
    L52:
        return;
    L38:
        if (r7 != null) goto L40;
    L42:
        r1 = false;
    L43:
        if (r1 == true) goto L45;
        return;
    L45:
        if (r7.getSponsorUid() != com.yy.appbase.account.b.n()) goto L48;
        sf(r7.getTeamId(), r7.getCardId());
    L48:
        if (com.yy.base.g.f == false) goto L58;
        ToastUtils.q(getChannel().getContext(), "debug 游戏信息为空" + r7.getChallengeState(), 0);
        return;
    L58:
        return;
    L40:
        if (r7.getChallengeState() != 1) goto L42;
    L12:
        if (r7.getChallengeState() != 5) goto L14;
        r4 = true;
        goto L15
    L5:
        if (r7.getChallengeState() != 2) goto L7;
        r3 = true;
        goto L8
    }
}
