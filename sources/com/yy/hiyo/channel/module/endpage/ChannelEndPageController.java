package com.yy.hiyo.channel.module.endpage;

import android.annotation.SuppressLint;
import android.os.Message;
import androidx.fragment.app.FragmentActivity;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.g0;
import com.yy.appbase.ui.dialog.k0;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.s9;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d0;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.v;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.ChannelLeaveResp;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.base.service.h1;
import com.yy.hiyo.channel.module.endpage.viewmodel.EndContext;
import com.yy.hiyo.channel.module.endpage.viewmodel.EndVM;
import com.yy.hiyo.channel.module.endpage.viewmodel.StarModel;
import com.yy.hiyo.game.base.bean.GameInfo;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.anchorlevel.GetLiveInfoForCloseRes;
import net.ihago.money.api.anchorlevel.GetShowAnchorCurrentLiveCharmRes;
import net.ihago.room.api.calculator.GetAnchorShowDataRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class ChannelEndPageController extends com.yy.framework.core.k implements n {

    @Nullable
    private ChannelEndPageWindow a;
    private long b;
    private int c;
    private boolean d;

    @Nullable
    private com.yy.hiyo.channel.module.endpage.data.a f;

    @Nullable
    private com.yy.hiyo.channel.module.endpage.data.b g;

    @Nullable
    private ChannelEndPageModel h;
    private long i;
    private double j;
    private int k;
    private boolean l;

    @Nullable
    private EndContext m;

    @NotNull
    private final Runnable n;

    public static final class a implements com.yy.appbase.callback.b<GetShowAnchorCurrentLiveCharmRes> {
        final /* synthetic */ ChannelEndPageController a;

        a(ChannelEndPageController r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(GetShowAnchorCurrentLiveCharmRes r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r2, @Nullable String r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            com.yy.base.logger.m.d("ChannelEndPageController", "getCurrLiveData " + r2 + ", " + r3, new Object[0]);
            EndContext r5 = ChannelEndPageController.CO(this.a);
            if (r5 == null) goto L8;
            EndVM r6 = (EndVM) r5.getViewModel(EndVM.class);
            if (r6 == null) goto L9;
            GetShowAnchorCurrentLiveCharmRes r7 = new GetShowAnchorCurrentLiveCharmRes.Builder().build();
            Intrinsics.checkNotNullExpressionValue(r7, "Builder().build()");
            r6.hf(r7);
            return;
        L9:
            return;
        }

        public void a(@Nullable GetShowAnchorCurrentLiveCharmRes r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            if (r2 == null) goto L9;
            EndContext r4 = ChannelEndPageController.CO(this.a);
            if (r4 == null) goto L9;
            EndVM r5 = (EndVM) r4.getViewModel(EndVM.class);
            if (r5 == null) goto L9;
            r5.hf(r2);
        L9:
            ChannelEndPageWindow r6 = ChannelEndPageController.BO(this.a);
            if (r6 == null) goto L13;
            r6.setCurrLiveData(r2);
            return;
        }
    }

    public static final class b implements com.yy.appbase.callback.b<GetLiveInfoForCloseRes> {
        final /* synthetic */ ChannelEndPageController a;
        final /* synthetic */ String b;

        b(ChannelEndPageController r1, String r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(GetLiveInfoForCloseRes r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
        }

        public void a(@Nullable GetLiveInfoForCloseRes r8, @NotNull Object... r9) {
            Intrinsics.checkNotNullParameter(r9, "ext");
            if (r8 == null) goto L12;
            ChannelEndPageController r1 = this.a;
            String r10 = this.b;
            ChannelEndPageWindow r0 = ChannelEndPageController.BO(r1);
            if (r0 == null) goto L7;
            r0.setAnchorLevel(r8);
        L7:
            Boolean r2 = r8.upgrade_flag;
            Intrinsics.checkNotNullExpressionValue(r2, "it.upgrade_flag");
            if (r2.booleanValue() == false) goto L10;
            v.r().e(com.yy.hiyo.channel.cbase.d.q, r10);
        L10:
            Long r11 = r8.stat_info.radio_total_beans;
            Intrinsics.checkNotNullExpressionValue(r11, "it.stat_info.radio_total_beans");
            long r3 = r11.longValue();
            double r4 = ChannelEndPageController.zO(r1);
            Integer r12 = r8.current_info.level_id;
            Intrinsics.checkNotNullExpressionValue(r12, "it.current_info.level_id");
            ChannelEndPageController.DO(r1, r3, r4, r12.intValue());
            return;
        }
    }

    public static final class c implements com.yy.appbase.callback.b<GetAnchorShowDataRes> {
        final /* synthetic */ ChannelEndPageController a;
        final /* synthetic */ boolean b;
        final /* synthetic */ String c;

        c(ChannelEndPageController r1, boolean r2, String r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(GetAnchorShowDataRes r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r7, @Nullable String r8, @NotNull Object... r9) {
            Intrinsics.checkNotNullParameter(r9, "ext");
            ChannelEndPageController.DO(this.a, 0, 0.0d, -1);
        }

        public void a(@Nullable GetAnchorShowDataRes r9, @NotNull Object... r10) {
            Intrinsics.checkNotNullParameter(r10, "ext");
            if (r9 != null) goto L5;
            ChannelEndPageController.DO(this.a, 0, 0.0d, -1);
        L12:
            if (ChannelEndPageController.AO(this.a) == false) goto L15;
            ChannelEndPageController.vO(this.a).e(this.c);
            return;
        L15:
            return;
        L5:
            com.yy.base.logger.m.l("ChannelEndPageController", "goldBean=%s, ratio=%s", new Object[]{r9.gold_bean, r9.gold_incr_ratio});
            ChannelEndPageWindow r11 = ChannelEndPageController.BO(this.a);
            if (r11 == null) goto L9;
            Long r2 = r9.gold_bean;
            Intrinsics.checkNotNullExpressionValue(r2, "data.gold_bean");
            long r3 = r2.longValue();
            Double r4 = r9.gold_incr_ratio;
            Intrinsics.checkNotNullExpressionValue(r4, "data.gold_incr_ratio");
            r11.xc(r3, r4.doubleValue());
        L9:
            if (this.b == true) goto L12;
            ChannelEndPageController r5 = this.a;
            Long r12 = r9.gold_bean;
            Intrinsics.checkNotNullExpressionValue(r12, "data.gold_bean");
            long r6 = r12.longValue();
            Double r13 = r9.gold_incr_ratio;
            Intrinsics.checkNotNullExpressionValue(r13, "data.gold_incr_ratio");
            ChannelEndPageController.DO(r5, r6, r13.doubleValue(), -1);
            goto L12
        }
    }

    public ChannelEndPageController(@Nullable com.yy.framework.core.m r1) {
        super(r1);
        this.c = 10;
        this.k = -1;
        this.n = new l(this);
    }

    public static final /* synthetic */ boolean AO(ChannelEndPageController r0) {
        return r0.d;
    }

    public static final /* synthetic */ ChannelEndPageWindow BO(ChannelEndPageController r0) {
        return r0.a;
    }

    public static final /* synthetic */ EndContext CO(ChannelEndPageController r0) {
        return r0.m;
    }

    public static final /* synthetic */ void DO(ChannelEndPageController r0, long r1, double r3, int r5) {
        r0.OO(r1, r3, r5);
    }

    public static final /* synthetic */ void EO(ChannelEndPageController r0, String r1, boolean r2) {
        r0.PO(r1, r2);
    }

    public static final /* synthetic */ void FO(ChannelEndPageController r0, com.yy.hiyo.channel.module.endpage.data.b r1) {
        r0.g = r1;
    }

    public static final /* synthetic */ void GO(ChannelEndPageController r0, EndContext r1) {
        r0.m = r1;
    }

    public static final /* synthetic */ void HO(ChannelEndPageController r0, EndContext r1, boolean r2) {
        r0.TO(r1, r2);
    }

    private final EndContext IO(com.yy.hiyo.channel.module.endpage.data.a r4, com.yy.hiyo.channel.module.endpage.data.b r5) {
        FragmentActivity r1 = getEnvironment().getActivity();
        Intrinsics.checkNotNullExpressionValue(r1, "environment.activity");
        return new EndContext(r1, r4, r5);
    }

    private final ChannelEndPageModel JO() {
        if (this.h != null) goto L5;
        this.h = new ChannelEndPageModel();
    L5:
        ChannelEndPageModel r0 = this.h;
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.channel.module.endpage.ChannelEndPageModel");
        return r0;
    }

    private final void KO(String r3) {
        JO().b(r3, new a(this));
    }

    @SuppressLint({"IfUsage"})
    private final void LO(Object r32, boolean r33, int r34) {
        if (r32 != null) goto L5;
        return;
    L5:
        if ((r32 instanceof com.yy.hiyo.channel.module.endpage.data.a) == false) goto L56;
        com.yy.hiyo.channel.module.endpage.data.a r0 = (com.yy.hiyo.channel.module.endpage.data.a) r32;
        this.f = r0;
        com.yy.hiyo.channel.module.endpage.utils.a r1 = com.yy.hiyo.channel.module.endpage.utils.a.a;
        if (r1.d(r0.c(), System.currentTimeMillis() - this.b) == true) goto L10;
        return;
    L10:
        if (r1.h(r0.c()) == false) goto L54;
        boolean r4 = r0.c().isVideoMode();
        String r2 = r0.a();
        String r3 = r0.d();
        String r5 = r0.c().getPluginId();
        if (r34 != 3) goto L15;
        if (r4 == false) goto L41;
    L14:
        Intrinsics.checkNotNullExpressionValue(r5, "pluginId");
        QO(r2, r3, r5, r4, r0.b());
        this.d = r33;
    L41:
        com.yy.hiyo.channel.module.endpage.data.a r6 = this.f;
        if (r6 == null) goto L48;
        ChannelPluginData r7 = r6.c();
        if (r7 == null) goto L48;
        if (r7.mode != 14) goto L48;
        boolean r8 = true;
    L49:
        if (r8 == false) goto L55;
        StarModel.f(StarModel.a, false, 1, null);
        return;
    L55:
        return;
    L48:
        r8 = false;
        goto L49
    L15:
        this.d = r33;
        com.yy.hiyo.channel.module.endpage.data.a r9 = this.f;
        if (r9 == null) goto L24;
        com.yy.hiyo.channel.module.endpage.data.d r10 = r9.b();
        if (r10 == null) goto L24;
        ChannelLeaveResp r11 = r10.b();
        if (r11 == null) goto L24;
        if (r11.isNetErrorLocalCloseData() != true) goto L24;
        boolean r12 = true;
    L25:
        if (r12 == false) goto L14;
        com.yy.hiyo.channel.module.endpage.data.b r13 = new com.yy.hiyo.channel.module.endpage.data.b(0, 0, 0, 0, 0, false, 0, 0, 0, 0, 0, 0, 0, 0, null, 32767, null);
        com.yy.hiyo.channel.module.endpage.data.a r14 = this.f;
        Intrinsics.e(r14);
        EndContext r15 = IO(r14, r13);
        this.m = r15;
        Intrinsics.e(r15);
        TO(r15, true);
        ChannelEndPageWindow r16 = this.a;
        if (r16 == null) goto L29;
        r16.setRoomId(r3);
        r16.setEndPageData(r13);
    L29:
        this.g = r13;
        com.yy.hiyo.channel.module.endpage.data.a r17 = this.f;
        if (r17 == null) goto L38;
        com.yy.hiyo.channel.module.endpage.data.d r18 = r17.b();
        if (r18 == null) goto L38;
        ChannelLeaveResp r19 = r18.b();
        if (r19 == null) goto L38;
        if (r19.isNetErrorLocalCloseData() != true) goto L38;
        boolean r20 = true;
    L39:
        if (r20 == false) goto L41;
        k0 r21 = new k0(x0.k(R.string.tips_network_disconnect_stop_live), null);
        r21.f(false);
        r21.e(x0.k(R.string.btn_ok));
        this.mDialogLinkManager.x(r21);
    L38:
        r20 = false;
    L24:
        r12 = false;
        goto L25
    L54:
        return;
    }

    private final void MO(String r2, boolean r3) {
        com.yy.hiyo.channel.module.anchorlevel.a.a.c(r2, new b(this, r2));
    }

    private static final void NO(ChannelEndPageController r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        int r0 = r2.c - 1;
        r2.c = r0;
        ChannelEndPageWindow r1 = r2.a;
        if (r1 == null) goto L6;
        r1.setCountdown(r0);
    L6:
        if (r2.c != 0) goto L8;
        r2.close();
        return;
    L8:
        r2.RO();
    }

    private final void OO(final long r13, final double r15, final int r17) {
        com.yy.hiyo.channel.module.endpage.data.a r8 = this.f;
        if (r8 == null) goto L6;
        d0.a(this.g, r8, r8.c(), new ChannelEndPageController$reportEndPageShow$1$1(this, r13, r15, r17));
        return;
    }

    private final void PO(String r3, boolean r4) {
        JO().a(r3, new c(this, r4, r3));
    }

    private final void QO(final String r10, final String r11, final String r12, final boolean r13, final com.yy.hiyo.channel.module.endpage.data.d r14) {
        JO().c(r10, new ChannelEndPageController$requestEndPageData$1(this, r12, r14, r10, r13, r11));
    }

    private final void RO() {
        u.Z(this.n);
        u.X(this.n, 1000);
    }

    private final void SO(boolean r9) {
        String r0 = null;
        if (r9 == false) goto L16;
        c0 r10 = getServiceManager();
        if (r10 == null) goto L9;
        g0 r11 = (g0) r10.U(g0.class);
        if (r11 == null) goto L9;
        UserInfoKS r12 = r11.u3(com.yy.appbase.account.b.n());
    L10:
        if (r12 == null) goto L36;
        ChannelEndPageWindow r1 = this.a;
        if (r1 == null) goto L37;
        String r2 = r12.avatar;
        if (r2 != null) goto L33;
    L34:
        r1.setAvatar(r0);
        return;
    L33:
        r0 = CommonExtensionsKt.C(r2, 0, 0, false, 7, null);
        goto L34
    L37:
        return;
    L36:
        return;
    L9:
        r12 = null;
        goto L10
    L16:
        c0 r13 = getServiceManager();
        if (r13 == null) goto L27;
        com.yy.hiyo.game.service.i r14 = (com.yy.hiyo.game.service.i) r13.U(com.yy.hiyo.game.service.i.class);
        if (r14 == null) goto L27;
        com.yy.hiyo.channel.module.endpage.data.a r3 = this.f;
        if (r3 == null) goto L25;
        ChannelPluginData r4 = r3.c();
        if (r4 == null) goto L25;
        String r5 = r4.getId();
    L26:
        GameInfo r15 = r14.getGameInfoByGid(r5);
    L28:
        r1 = this.a;
        if (r1 == null) goto L38;
        if (r15 == null) goto L34;
        r2 = r15.getIconUrl();
        if (r2 == null) goto L34;
    L38:
        return;
    L25:
        r5 = null;
    L27:
        r15 = null;
        goto L28
    }

    private final void TO(EndContext r3, boolean r4) {
        if (this.a != null) goto L5;
        this.a = new ChannelEndPageWindow(r3, this, r4);
    L5:
        this.mWindowMgr.r(this.a, false);
        SO(r4);
        if (this.d == false) goto L13;
        if (r4 == true) goto L14;
        ChannelEndPageWindow r5 = this.a;
        if (r5 == null) goto L11;
        r5.setCountdown(this.c);
    L11:
        u.Z(this.n);
        u.X(this.n, 1000);
        return;
    L14:
        return;
    }

    public static /* synthetic */ void tO(ChannelEndPageController r0) {
        NO(r0);
    }

    public static final /* synthetic */ EndContext uO(ChannelEndPageController r0, com.yy.hiyo.channel.module.endpage.data.a r1, com.yy.hiyo.channel.module.endpage.data.b r2) {
        return r0.IO(r1, r2);
    }

    public static final /* synthetic */ ChannelEndPageModel vO(ChannelEndPageController r0) {
        return r0.JO();
    }

    public static final /* synthetic */ void wO(ChannelEndPageController r0, String r1) {
        r0.KO(r1);
    }

    public static final /* synthetic */ void xO(ChannelEndPageController r0, String r1, boolean r2) {
        r0.MO(r1, r2);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.module.endpage.data.a yO(ChannelEndPageController r0) {
        return r0.f;
    }

    public static final /* synthetic */ double zO(ChannelEndPageController r2) {
        return r2.j;
    }

    @Override // com.yy.hiyo.channel.module.endpage.n
    public void close() {
        ChannelEndPageWindow r0 = this.a;
        if (r0 == null) goto L6;
        this.mWindowMgr.p(false, r0);
        this.a = null;
        return;
    }

    @Override // com.yy.framework.core.b
    @SuppressLint({"IfUsage"})
    public void handleMessage(@Nullable Message r6) {
        super.handleMessage(r6);
        boolean r0 = false;
        if (r6 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == false) goto L85;
        com.yy.appbase.unifyconfig.config.a r3 = UnifyConfig.INSTANCE.getConfigData(BssCode.RADIO_SHOW_END_PAGE_CONFIG);
        if (r3 != null) goto L12;
    L14:
        boolean r4 = false;
    L15:
        if (r4 == true) goto L17;
        return;
    L17:
        int r5 = r6.arg1;
        com.yy.hiyo.channel.module.endpage.data.a r7 = null;
        if (r5 == 1) goto L20;
        int r1 = 2;
        if (r5 != 2) goto L75;
    L74:
        LO(r6.obj, false, r1);
    L78:
        Object r8 = r6.obj;
        if ((r8 instanceof com.yy.hiyo.channel.module.endpage.data.a) == false) goto L81;
        r7 = (com.yy.hiyo.channel.module.endpage.data.a) r8;
    L81:
        if (r7 == null) goto L85;
        String r9 = r7.a();
        if (r9 == null) goto L85;
        z.i().l(y.b(com.yy.appbase.notify.a.M0, r9));
        goto L85
    L75:
        r1 = 3;
        if (r5 != 3) goto L78;
    L20:
        if (p1.E(com.yy.base.env.l.z()) == true) goto L78;
        c0 r10 = getServiceManager();
        if (r10 == null) goto L26;
        com.yy.hiyo.channel.base.l r11 = (com.yy.hiyo.channel.base.l) r10.U(com.yy.hiyo.channel.base.l.class);
        if (r11 == null) goto L26;
        com.yy.hiyo.channel.base.service.j r12 = r11.tm(com.yy.base.env.l.z());
    L27:
        if (r12 == null) goto L37;
        com.yy.hiyo.channel.base.service.y r13 = r12.x();
        if (r13 == null) goto L37;
        ChannelDetailInfo r14 = r13.a1();
        if (r14 == null) goto L37;
        ChannelInfo r15 = r14.baseInfo;
        if (r15 == null) goto L37;
        if (r15.isGroupParty() != true) goto L37;
        boolean r16 = true;
    L38:
        if (r16 == false) goto L46;
        d1 r17 = r12.t3();
        if (r17 != null) goto L42;
    L44:
        if (r0 == false) goto L78;
    L71:
        LO(r6.obj, true, 1);
        goto L78
    L42:
        if (r17.N() != true) goto L44;
        r0 = true;
        goto L44
    L46:
        if (r12 == null) goto L52;
        d1 r18 = r12.t3();
        if (r18 == null) goto L52;
        if (r18.S1() != true) goto L52;
        r0 = true;
    L52:
        if (r0 == true) goto L71;
        if (r12 == null) goto L61;
        com.yy.hiyo.channel.base.service.y r19 = r12.x();
        if (r19 == null) goto L61;
        ChannelDetailInfo r20 = r19.a1();
        if (r20 == null) goto L61;
        ChannelInfo r21 = r20.baseInfo;
        if (r21 == null) goto L61;
        Boolean r22 = Boolean.valueOf(r21.isLoopMicRoom());
    L63:
        if (com.yy.appbase.extension.a.a(r22) == false) goto L78;
        if (r12 == null) goto L68;
        h1 r23 = r12.T2();
        if (r23 == null) goto L68;
        Boolean r24 = Boolean.valueOf(r23.eg());
    L70:
        if (com.yy.appbase.extension.a.a(r24) == false) goto L78;
    L68:
        r24 = null;
    L61:
        r22 = null;
    L37:
        r16 = false;
    L26:
        r12 = null;
        goto L27
    L12:
        if (r3.getBoolValue(s9.b, true) != true) goto L14;
        r4 = true;
    L85:
        this.b = System.currentTimeMillis();
        return;
    L5:
        if (r6.what != com.yy.appbase.a.r) goto L7;
        r2 = true;
        goto L8
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r4) {
        super.onWindowDetach(r4);
        if (Intrinsics.c(this.a, r4) == false) goto L5;
        this.a = null;
    L5:
        u.Z(this.n);
        this.c = 10;
        this.d = false;
        this.f = null;
        this.g = null;
        this.l = false;
        this.i = 0;
        this.j = 0.0d;
        EndContext r5 = this.m;
        if (r5 == null) goto L8;
        r5.onDestroy();
    L8:
        this.m = null;
        com.yy.hiyo.channel.module.main.exit.b.f();
    }
}
