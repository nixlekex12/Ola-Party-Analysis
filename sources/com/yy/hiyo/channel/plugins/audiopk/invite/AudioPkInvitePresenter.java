package com.yy.hiyo.channel.plugins.audiopk.invite;

import androidx.fragment.app.FragmentActivity;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.h0;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.component.bottombar.BottomPresenter;
import com.yy.hiyo.channel.plugins.audiopk.invite.data.AudioPkInviteDataModel;
import com.yy.hiyo.channel.plugins.audiopk.invite.data.LoadState;
import com.yy.hiyo.channel.plugins.audiopk.invite.data.g;
import com.yy.hiyo.channel.plugins.audiopk.invite.data.k;
import com.yy.hiyo.channel.plugins.audiopk.invite.data.l;
import com.yy.hiyo.channel.plugins.audiopk.invite.ui.InviteFloatNotice;
import com.yy.hiyo.channel.plugins.audiopk.invite.ui.InvitePanel;
import com.yy.hiyo.channel.plugins.audiopk.invite.ui.m;
import com.yy.hiyo.channel.plugins.audiopk.invite.ui.search.PkSearchPanel;
import com.yy.hiyo.channel.plugins.audiopk.pk.AudioPkReportTrack;
import com.yy.hiyo.channel.plugins.audiopk.room.AudioPkContext;
import com.yy.hiyo.channel.plugins.audiopk.service.AudioPkSearchService;
import com.yy.hiyo.channel.plugins.audiopk.service.AudioPkService;
import com.yy.hiyo.mvp.base.h;
import com.yy.webservice.WebEnvSettings;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.parqam.BaseJsParam;
import java.util.Arrays;
import java.util.List;
import kotlin.Unit;
import kotlin.j;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.roompk.MatchInviteSwitch;
import net.ihago.channel.srv.roompk.Mode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class AudioPkInvitePresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements m, com.yy.hiyo.channel.plugins.audiopk.invite.ui.b {

    @Nullable
    private InvitePanel h;

    @Nullable
    private PkSearchPanel i;

    @Nullable
    private l j;

    @NotNull
    private final j k;

    @Nullable
    private com.yy.hiyo.channel.plugins.audiopk.invite.data.a l;

    @NotNull
    private String m;

    @NotNull
    private String n;

    @NotNull
    private String o;
    private int p;

    @Nullable
    private MatchInviteSwitch q;
    private boolean r;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[LoadState.values().length];
            r0[LoadState.NONE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L11:
            r0[LoadState.LOADING.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L15:
            r0[LoadState.FAIL.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L6:
            a = r0;
        }
    }

    public static final class b extends com.yy.hiyo.channel.plugins.audiopk.invite.a<Boolean> {
        final /* synthetic */ Function1<Boolean, Unit> a;

        /* JADX WARN: Multi-variable type inference failed */
        b(Function1<? super Boolean, Unit> r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.audiopk.invite.a, com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Object r1, Object[] r2) {
            b(((Boolean) r1).booleanValue(), r2);
        }

        @Override // com.yy.hiyo.channel.plugins.audiopk.invite.a, com.yy.appbase.callback.b
        public void W8(int r2, @Nullable String r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            super.W8(r2, r3, Arrays.copyOf(r4, r4.length));
            this.a.invoke(Boolean.FALSE);
        }

        public void b(boolean r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            super.O1(Boolean.valueOf(r2), Arrays.copyOf(r3, r3.length));
            this.a.invoke(Boolean.TRUE);
        }
    }

    public static final class c extends com.yy.hiyo.channel.plugins.audiopk.invite.a<String> {
        final /* synthetic */ com.yy.hiyo.channel.plugins.audiopk.invite.e a;
        final /* synthetic */ AudioPkInvitePresenter b;

        c(com.yy.hiyo.channel.plugins.audiopk.invite.e r1, AudioPkInvitePresenter r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.plugins.audiopk.invite.a, com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Object r1, Object[] r2) {
            b((String) r1, r2);
        }

        @Override // com.yy.hiyo.channel.plugins.audiopk.invite.a, com.yy.appbase.callback.b
        public void W8(int r2, @Nullable String r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            super.W8(r2, r3, Arrays.copyOf(r4, r4.length));
            com.yy.hiyo.channel.plugins.audiopk.invite.e r5 = this.a;
            if (r5 == null) goto L6;
            r5.a();
            return;
        }

        public void b(@NotNull String r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
            Intrinsics.checkNotNullParameter(r4, "ext");
            com.yy.hiyo.channel.plugins.audiopk.invite.e r5 = this.a;
            if (r5 == null) goto L6;
            r5.c(r3, this.b.Hf());
            return;
        }
    }

    public static final class d extends com.yy.hiyo.channel.plugins.audiopk.invite.a<String> {
        final /* synthetic */ AudioPkInvitePresenter a;
        final /* synthetic */ com.yy.hiyo.channel.plugins.audiopk.invite.data.j b;

        d(AudioPkInvitePresenter r1, com.yy.hiyo.channel.plugins.audiopk.invite.data.j r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.plugins.audiopk.invite.a, com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Object r1, Object[] r2) {
            b((String) r1, r2);
        }

        public void b(@NotNull String r4, @NotNull Object... r5) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
            Intrinsics.checkNotNullParameter(r5, "ext");
            AudioPkInvitePresenter.uf(this.a, r4);
            AudioPkInvitePresenter.qf(this.a);
            AudioPkInvitePresenter.nf(this.a).x(this.b, this.a.Hf(), r4);
        }
    }

    public static final class e extends com.yy.hiyo.channel.plugins.audiopk.invite.a<String> {
        final /* synthetic */ AudioPkInvitePresenter a;
        final /* synthetic */ k b;

        e(AudioPkInvitePresenter r1, k r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.plugins.audiopk.invite.a, com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Object r1, Object[] r2) {
            b((String) r1, r2);
        }

        public void b(@NotNull String r4, @NotNull Object... r5) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
            Intrinsics.checkNotNullParameter(r5, "ext");
            AudioPkInvitePresenter.uf(this.a, r4);
            AudioPkInvitePresenter.qf(this.a);
            AudioPkInvitePresenter.nf(this.a).y(this.b, this.a.Hf(), r4);
        }
    }

    public static final class f extends com.yy.hiyo.channel.plugins.audiopk.invite.a<String> {
        final /* synthetic */ AudioPkInvitePresenter a;

        f(AudioPkInvitePresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.audiopk.invite.a, com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Object r1, Object[] r2) {
            b((String) r1, r2);
        }

        public void b(@NotNull String r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
            Intrinsics.checkNotNullParameter(r4, "ext");
            AudioPkInvitePresenter.vf(this.a, r3);
            AudioPkInvitePresenter.qf(this.a);
            AudioPkInvitePresenter.nf(this.a).z(AudioPkInvitePresenter.sf(this.a), r3);
        }
    }

    public AudioPkInvitePresenter() {
        this.k = kotlin.k.b(new AudioPkInvitePresenter$floatNotice$2(this));
        this.m = "";
        this.n = "";
        this.o = "room";
        this.p = Mode.MODE_4v4.getValue();
    }

    private final InviteFloatNotice Af() {
        return (InviteFloatNotice) this.k.getValue();
    }

    private final AudioPkService Bf() {
        com.yy.hiyo.channel.base.service.pluginservice.a r0 = getChannel().c3(com.yy.hiyo.channel.service.audiopk.a.class);
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.audiopk.service.AudioPkService");
        return (AudioPkService) r0;
    }

    private final AudioPkSearchService Cf() {
        com.yy.hiyo.channel.base.service.pluginservice.a r0 = getChannel().c3(com.yy.hiyo.channel.plugins.audiopk.service.base.a.class);
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.audiopk.service.AudioPkSearchService");
        return (AudioPkSearchService) r0;
    }

    private final void Df() {
        PkSearchPanel r0 = this.i;
        if (r0 == null) goto L5;
        ef().getPanelLayer().jc(r0, true);
    L5:
        this.i = null;
    }

    private static final void Ef(AudioPkInvitePresenter r1, LoadState r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullExpressionValue(r2, "state");
        r1.Qf(r2);
    }

    private static final void Ff(AudioPkInvitePresenter r1, g r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r2 == null) goto L5;
        r1.Lf(r2);
    L5:
        com.yy.hiyo.channel.plugins.audiopk.invite.data.f r3 = r1.Bf().bi().b().f();
        if (r3 == null) goto L9;
        r1.Mf(r3);
        return;
    }

    private static final void Gf(AudioPkInvitePresenter r1, com.yy.hiyo.channel.plugins.audiopk.invite.data.f r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r2 != null) goto L5;
        return;
    L5:
        if (r1.Bf().bi().a().f() == null) goto L9;
        r1.Mf(r2);
        return;
    }

    private final long Jf() {
        g r0 = Bf().bi().a().f();
        if (r0 == null) goto L5;
        int r1 = r0.e();
    L7:
        return ((long) r1) * 1000;
    L5:
        r1 = 30;
        goto L7
    }

    private final void Lf(g r3) {
        InvitePanel r0 = this.h;
        if (r0 == null) goto L6;
        r0.setInviteConfig(r3);
    L6:
        if (this.r == true) goto L8;
        return;
    L8:
        if (this.j != null) goto L18;
        List<l> r1 = r3.g();
        if (r1 != null) goto L12;
    L15:
        boolean r2 = true;
    L16:
        if (r2 == true) goto L18;
        this.j = r3.g().get(0);
        goto L18
    L12:
        if (r1.isEmpty() == true) goto L15;
        r2 = false;
    L18:
        K4();
        this.r = false;
    }

    private final void Mf(com.yy.hiyo.channel.plugins.audiopk.invite.data.f r2) {
        InvitePanel r0 = this.h;
        if (r0 == null) goto L6;
        r0.setInviteList(r2);
        return;
    }

    private final void Nf() {
        InvitePanel r0 = this.h;
        if (r0 == null) goto L6;
        r0.u0();
        return;
    }

    private final void Of() {
        InvitePanel r0 = this.h;
        if (r0 == null) goto L6;
        r0.v0();
        return;
    }

    private final void Qf(LoadState r2) {
        int r3 = a.a[r2.ordinal()];
        if (r3 != 1) goto L5;
    L10:
        Of();
        return;
    L5:
        if (r3 == 2) goto L10;
        if (r3 != 3) goto L13;
        Nf();
        return;
    }

    private final void hideInvitePanel() {
        InvitePanel r0 = this.h;
        if (r0 == null) goto L5;
        ef().getPanelLayer().jc(r0, true);
    L5:
        this.h = null;
    }

    private final void initInvitePanel() {
        Bf().Zh().t(this.o, this.p);
        Bf().Zh().k();
        Bf().Zh().l();
        if (this.h != null) goto L5;
        FragmentActivity r1 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext.context");
        this.h = new InvitePanel(r1, this);
    L5:
        Bf().bi().c().j(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).G2(), new com.yy.hiyo.channel.plugins.audiopk.invite.b(this));
        Bf().bi().a().j(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).G2(), new com.yy.hiyo.channel.plugins.audiopk.invite.c(this));
        Bf().bi().b().j(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).G2(), new com.yy.hiyo.channel.plugins.audiopk.invite.d(this));
    }

    public static /* synthetic */ void jf(AudioPkInvitePresenter r0, g r1) {
        Ff(r0, r1);
    }

    public static /* synthetic */ void kf(AudioPkInvitePresenter r0, LoadState r1) {
        Ef(r0, r1);
    }

    public static /* synthetic */ void lf(AudioPkInvitePresenter r0, com.yy.hiyo.channel.plugins.audiopk.invite.data.f r1) {
        Gf(r0, r1);
    }

    public static final /* synthetic */ void mf(AudioPkInvitePresenter r0, IJsEventCallback r1, int r2, String r3) {
        r0.yf(r1, r2, r3);
    }

    public static final /* synthetic */ InviteFloatNotice nf(AudioPkInvitePresenter r0) {
        return r0.Af();
    }

    public static final /* synthetic */ String pf(AudioPkInvitePresenter r0) {
        return r0.o;
    }

    public static final /* synthetic */ void qf(AudioPkInvitePresenter r0) {
        r0.hideInvitePanel();
    }

    public static final /* synthetic */ void rf(AudioPkInvitePresenter r0) {
        r0.initInvitePanel();
    }

    public static final /* synthetic */ long sf(AudioPkInvitePresenter r2) {
        return r2.Jf();
    }

    public static final /* synthetic */ void tf(AudioPkInvitePresenter r0, boolean r1) {
        r0.r = r1;
    }

    public static final /* synthetic */ void uf(AudioPkInvitePresenter r0, String r1) {
        r0.m = r1;
    }

    public static final /* synthetic */ void vf(AudioPkInvitePresenter r0, String r1) {
        r0.n = r1;
    }

    public static final /* synthetic */ void wf(AudioPkInvitePresenter r0, int r1) {
        r0.p = r1;
    }

    public static final /* synthetic */ void xf(AudioPkInvitePresenter r0, String r1) {
        r0.o = r1;
    }

    private final void yf(IJsEventCallback r4, int r5, String r6) {
        com.yy.base.logger.m.l("FTAPkInvitePresenter", "code: " + r5 + ", msg: " + r6, new Object[0]);
        BaseJsParam r7 = BaseJsParam.errorParam(r5, r6);
        if (r4 == null) goto L6;
        r4.callJs(r7);
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.invite.ui.m
    public void A0(long r2) {
        g r0 = Bf().bi().a().f();
        if (r0 == null) goto L6;
        r0.k(r2);
        Bf().bi().a().n(r0);
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.invite.ui.b
    public void Ae(@NotNull String r4, @NotNull Function1<? super Boolean, Unit> r5) {
        Intrinsics.checkNotNullParameter(r4, "inviteId");
        Intrinsics.checkNotNullParameter(r5, "callback");
        Bf().Zh().h(r4, new b(r5));
        AudioPkReportTrack.a.g("1", e(), com.yy.appbase.account.b.n());
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.invite.ui.l
    @NotNull
    public String B0() {
        return e();
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.invite.ui.m
    public void Ba(@NotNull MatchInviteSwitch r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        this.q = r2;
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.invite.ui.m
    public void D() {
        WebEnvSettings r0 = new WebEnvSettings();
        r0.url = UriProvider.s();
        r0.disablePullRefresh = true;
        c0 r1 = ServiceManagerProxy.d();
        if (r1 == null) goto L8;
        h0 r2 = (h0) r1.U(h0.class);
        if (r2 == null) goto L9;
        r2.loadUrl(r0);
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.invite.ui.m
    public void G1(boolean r3) {
        if (r3 == false) goto L9;
        InvitePanel r4 = this.h;
        if (r4 == null) goto L9;
        Intrinsics.e(r4);
        if (r4.isShowing() == true) goto L11;
        ef().getPanelLayer().xc(this.h, true);
        return;
    L11:
        return;
    L9:
        showInvitePanel();
    }

    public long Hf() {
        g r0 = Bf().bi().a().f();
        if (r0 == null) goto L5;
        int r1 = r0.c();
    L7:
        return ((long) r1) * 1000;
    L5:
        r1 = 30;
        goto L7
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.invite.ui.c
    public void Ic(@NotNull k r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
    }

    public final void If(long r15, @NotNull String r17, boolean r18, @NotNull String r19, @Nullable com.yy.hiyo.channel.plugins.audiopk.invite.e r20) {
        Intrinsics.checkNotNullParameter(r17, "punishId");
        Intrinsics.checkNotNullParameter(r19, "cid");
        g r0 = Bf().bi().a().f();
        if (r0 == null) goto L5;
        long r1 = r0.a();
    L6:
        long r7 = r1;
        AudioPkInviteDataModel.o(Bf().Zh(), r15, r17, r18, r19, r7, new c(r20, this), null, null, 192, null);
        return;
    L5:
        r1 = 0;
        goto L6
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.invite.ui.b
    public void K3(@NotNull String r4, @NotNull Function1<? super Boolean, Unit> r5) {
        Intrinsics.checkNotNullParameter(r4, "inviteId");
        Intrinsics.checkNotNullParameter(r5, "callback");
        this.m = "";
        Bf().Zh().i(r4, r5);
        AudioPkReportTrack.a.g("3", e(), com.yy.appbase.account.b.n());
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.invite.ui.m
    public void K4() {
        l r0 = this.j;
        if (r0 == null) goto L5;
        Bf().Zh().p(r0.a(), new f(this));
        AudioPkReportTrack.a.d(e(), com.yy.appbase.account.b.n());
        Unit r1 = Unit.a;
    L6:
        if (r1 != null) goto L9;
        com.yy.base.logger.m.d("FTAPkInvitePresenter", "onRandomMatch", new Object[0]);
        return;
    L9:
        return;
    L5:
        r1 = null;
        goto L6
    }

    public final void Kf(@NotNull final com.yy.hiyo.channel.cbase.module.audiopk.a r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.PARAM);
        Bf().Nh(new AudioPkInvitePresenter$openInviteList$1(this, r3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.channel.plugins.audiopk.invite.ui.c
    public void Mc(@NotNull k r20, boolean r21) {
        Intrinsics.checkNotNullParameter(r20, "user");
        l r2 = this.j;
        Object r3 = null;
        if (r2 == null) goto L12;
        g r4 = Bf().bi().a().f();
        if (r4 == null) goto L7;
        long r5 = r4.a();
    L8:
        long r12 = r5;
        if (r2.c() == false) goto L11;
        r3 = r2.b();
    L11:
        String r16 = r3;
        AudioPkInviteDataModel.o(Bf().Zh(), r20.d(), r2.a(), false, "", r12, new e(this, r20), null, r16, 64, null);
        r3 = Unit.a;
        goto L12
    L7:
        r5 = 0;
    L12:
        if (r3 != null) goto L14;
        com.yy.base.logger.m.d("FTAPkInvitePresenter", "onInviteClick", new Object[0]);
    L14:
        if (r21 == false) goto L16;
        AudioPkReportTrack.a.p(e(), com.yy.appbase.account.b.n(), r20.d());
        return;
    L16:
        RelationInfo r6 = ((com.yy.hiyo.relation.base.a) ServiceManagerProxy.c().U(com.yy.hiyo.relation.base.a.class)).zE(r20.d());
        if (r6.isFriend() == false) goto L21;
        String r7 = "2";
    L19:
        String r9 = r7;
        AudioPkReportTrack.a.c(e(), com.yy.appbase.account.b.n(), r20.d(), r9);
        return;
    L21:
        if (r6.isFollow() == false) goto L23;
        r7 = "1";
        goto L19
    L23:
        r7 = "3";
        goto L19
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.invite.ui.m
    public void O0(@NotNull l r2) {
        Intrinsics.checkNotNullParameter(r2, "punish");
        this.j = r2;
    }

    public final void Pf(@NotNull final com.yy.hiyo.channel.cbase.module.audiopk.a r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.PARAM);
        if (Af().p() == false) goto L6;
        yf(r3.a(), 1, "success");
        ToastUtils.q(com.yy.base.g.b, x0.k(R.string.matching), 0);
        return;
    L6:
        Bf().Nh(new AudioPkInvitePresenter$startPkMatch$1(this, r3));
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.invite.ui.m
    public void T0(boolean r5) {
        Bf().Zh().u(r5, AudioPkInvitePresenter$onNoticeCheckedChanged$1.INSTANCE);
        if (r5 == false) goto L5;
        String r6 = "2";
    L6:
        AudioPkReportTrack.a.i(e(), com.yy.appbase.account.b.n(), r6);
        return;
    L5:
        r6 = "1";
        goto L6
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.channel.plugins.audiopk.invite.ui.l
    public void V4(@NotNull com.yy.hiyo.channel.plugins.audiopk.invite.data.j r18) {
        Intrinsics.checkNotNullParameter(r18, "room");
        l r2 = this.j;
        Object r3 = null;
        if (r2 == null) goto L12;
        g r4 = Bf().bi().a().f();
        if (r4 == null) goto L7;
        long r5 = r4.a();
    L8:
        long r12 = r5;
        if (r2.c() == false) goto L11;
        r3 = r2.b();
    L11:
        String r16 = r3;
        Bf().Zh().n(0, r2.a(), false, "", r12, new d(this, r18), r18.b(), r16);
        r3 = Unit.a;
        goto L12
    L7:
        r5 = 0;
    L12:
        if (r3 != null) goto L14;
        com.yy.base.logger.m.d("FTAPkInvitePresenter", "onClickSearchRoom", new Object[0]);
    L14:
        AudioPkReportTrack.a.k(e(), com.yy.appbase.account.b.n(), r18.b());
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.invite.ui.l
    @NotNull
    public String a4() {
        return Cf().Nh().getCurSearchContent();
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.invite.ui.m
    @Nullable
    public MatchInviteSwitch bb() {
        return this.q;
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.invite.ui.b
    public void de(@NotNull String r2, @NotNull Function1<? super Boolean, Unit> r3) {
        Intrinsics.checkNotNullParameter(r2, "matchId");
        Intrinsics.checkNotNullParameter(r3, "callback");
        this.n = "";
        Bf().Zh().j(r2, r3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.channel.plugins.audiopk.invite.ui.b
    public boolean e3() {
        if (isDestroyed() == false) goto L5;
        return false;
    L5:
        T r0 = getMvpContext();
        if ((r0 instanceof AudioPkContext) == false) goto L8;
        AudioPkContext r1 = (AudioPkContext) r0;
    L9:
        if (r1 == null) goto L16;
        com.yy.hiyo.pk.base.audio.a r2 = r1.n();
        if (r2 != null) goto L13;
        return false;
    L13:
        if (r2.getPkState() <= 0) goto L18;
        return true;
    L18:
        return false;
    L16:
        return false;
    L8:
        r1 = null;
        goto L9
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.invite.ui.b
    public boolean ec() {
        return true;
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.invite.ui.m
    public void h1() {
        InvitePanel r0 = this.h;
        if (r0 == null) goto L6;
        r0.h1();
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.invite.ui.b
    public void hideMatchingView() {
        ((BottomPresenter) getPresenter(BottomPresenter.class)).hideMatchingView();
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.invite.ui.m
    public void i1() {
        InvitePanel r0 = this.h;
        if (r0 == null) goto L5;
        r0.setUserListVisible(true);
    L5:
        AudioPkReportTrack.a.h(e(), com.yy.appbase.account.b.n());
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r3) {
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        super.mo751if(r3);
        this.l = new com.yy.hiyo.channel.plugins.audiopk.invite.data.a(Af(), e());
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.invite.ui.m
    public void m() {
        this.h = null;
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.invite.ui.b
    public void o0(@NotNull com.yy.appbase.floatnotice.a r2) {
        Intrinsics.checkNotNullParameter(r2, "floatNotice");
        ((BottomPresenter) getPresenter(BottomPresenter.class)).o0(r2);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        boolean r1 = true;
        if (this.m.length() <= 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L9;
        K3(this.m, AnonymousClass1.INSTANCE);
    L9:
        if (this.n.length() > 0) goto L12;
        r1 = false;
    L12:
        if (r1 == false) goto L14;
        de(this.n, AnonymousClass2.INSTANCE);
    L14:
        hideInvitePanel();
        Df();
        Cf().resetData();
        com.yy.hiyo.channel.plugins.audiopk.invite.data.a r2 = this.l;
        if (r2 == null) goto L17;
        r2.a();
    L17:
        Af().q();
        return;
    L5:
        r0 = false;
        goto L6
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.invite.ui.b
    public void showInvitePanel() {
        InvitePanel r0 = this.h;
        if (r0 != null) goto L5;
    L7:
        boolean r1 = false;
    L8:
        if (r1 == false) goto L12;
        com.yy.base.logger.m.d("FTAPkInvitePresenter", "showInvitePanel is showing", new Object[0]);
        return;
    L12:
        if (Af().p() == false) goto L15;
        Af().A();
        return;
    L15:
        this.r = false;
        initInvitePanel();
        ef().getPanelLayer().xc(this.h, true);
        return;
    L5:
        if (r0.isShowing() != true) goto L7;
        r1 = true;
        goto L8
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.invite.ui.m
    public void t8() {
        FragmentActivity r1 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext.context");
        PkSearchPanel r0 = new PkSearchPanel(r1, this, Cf());
        this.i = r0;
        Intrinsics.e(r0);
        if (r0.isShowing() == true) goto L5;
        ef().getPanelLayer().xc(r0, true);
    L5:
        AudioPkReportTrack.a.l(e(), com.yy.appbase.account.b.n());
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.invite.ui.b
    public void wb(@NotNull String r4, @NotNull Function1<? super Boolean, Unit> r5) {
        Intrinsics.checkNotNullParameter(r4, "inviteId");
        Intrinsics.checkNotNullParameter(r5, "callback");
        Bf().Zh().r(r4, r5);
        AudioPkReportTrack.a.g("2", e(), com.yy.appbase.account.b.n());
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.invite.ui.m
    public void z4(@NotNull Function1<? super Boolean, Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        Bf().Zh().m(r2);
    }

    public final void zf() {
        if (Intrinsics.c(this.o, "room") == true) goto L5;
        hideInvitePanel();
    L5:
        this.o = "room";
        this.p = Mode.MODE_4v4.getValue();
        showInvitePanel();
    }
}
