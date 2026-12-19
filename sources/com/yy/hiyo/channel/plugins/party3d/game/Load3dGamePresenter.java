package com.yy.hiyo.channel.plugins.party3d.game;

import android.text.TextUtils;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.unifyconfig.config.fd;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.Party3dData;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.bean.x;
import com.yy.hiyo.channel.base.service.s1;
import com.yy.hiyo.channel.plugins.party3d.Party3dPresenter;
import com.yy.hiyo.channel.plugins.party3d.setting.Party3dSettingPresenter;
import com.yy.hiyo.channel.plugins.party3d.virtualaction.MateBoltPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.common.virtualgame.loadgame.LoadVirtualGamePresenter;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.bean.GameInfoSource;
import com.yy.hiyo.game.framework.download.version.GameVersion;
import com.yy.hiyo.game.framework.download.version.g;
import com.yy.hiyo.game.service.i;
import com.yy.hiyo.mvp.base.h;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class Load3dGamePresenter extends LoadVirtualGamePresenter {

    @NotNull
    public static final a w = null;

    @NotNull
    private String q;
    private boolean r;
    private boolean s;

    @NotNull
    private b t;

    @NotNull
    private final d u;

    @NotNull
    private final c v;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b implements com.yy.hiyo.channel.cbase.context.pagelifecycle.b {
        final /* synthetic */ Load3dGamePresenter a;

        b(Load3dGamePresenter r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(Load3dGamePresenter r0) {
            d(r0);
        }

        public static /* synthetic */ void b(Load3dGamePresenter r0) {
            c(r0);
        }

        private static final void c(Load3dGamePresenter r2) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            r2.Ff(1, "");
        }

        private static final void d(Load3dGamePresenter r2) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            if (r2.isDestroyed() == false) goto L5;
            return;
        L5:
            r2.Ff(1, "");
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void I4() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.b(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void T7() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.g(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void g6() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.a(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void i3() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.f(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void l() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.c(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void onDetach() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.d(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void onHidden() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.e(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public void onShown() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.h(this);
            m.l("Party3dGameContainerPresenter", "onShown", new Object[0]);
            GameInfo r1 = ((com.duowan.hago.virtualscenelist.base.c) ServiceManagerProxy.getService(com.duowan.hago.virtualscenelist.base.c.class)).em(this.a.cf());
            com.yy.hiyo.virtualmetaboltbase.d r3 = (com.yy.hiyo.virtualmetaboltbase.d) ServiceManagerProxy.getService(com.yy.hiyo.virtualmetaboltbase.d.class);
            StringBuilder r4 = new StringBuilder();
            r4.append(this.a.e());
            if (r1 == null) goto L5;
            String r2 = r1.gid;
        L6:
            if (r2 != null) goto L8;
            r2 = "";
        L8:
            r4.append(r2);
            r3.setSessionId(r4.toString());
            if (Load3dGamePresenter.Mf(this.a) == false) goto L13;
            m.l("Party3dGameContainerPresenter", "restart 3d game", new Object[0]);
            Load3dGamePresenter.Pf(this.a, false);
            final Load3dGamePresenter r0 = this.a;
            Runnable r5 = new com.yy.hiyo.channel.plugins.party3d.game.d(r0);
        L11:
            u.W(r5);
            return;
        L13:
            if (Load3dGamePresenter.Lf(this.a) == false) goto L16;
            Load3dGamePresenter.Of(this.a, false);
            m.l("Party3dGameContainerPresenter", "最小化过程切换场景 回来再启动游戏", new Object[0]);
            final Load3dGamePresenter r6 = this.a;
            r5 = new e(r6);
            goto L11
        L16:
            return;
        L5:
            r2 = null;
            goto L6
        }
    }

    public static final class c implements com.yy.hiyo.channel.base.service.plugin.a.b {
        final /* synthetic */ Load3dGamePresenter a;

        c(Load3dGamePresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public /* synthetic */ void JI(boolean r1, ChannelDetailInfo r2, x r3) {
            com.yy.hiyo.channel.base.service.plugin.b.a(this, r1, r2, r3);
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public void fh(@NotNull String r2, @NotNull ChannelPluginData r3) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CHANNEL_ID);
            Intrinsics.checkNotNullParameter(r3, "pluginData");
            Load3dGamePresenter.Nf(this.a, r3, false);
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public /* synthetic */ void n9(String r1, boolean r2) {
            com.yy.hiyo.channel.base.service.plugin.b.d(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public void q5(@NotNull String r2, @NotNull ChannelPluginData r3, @NotNull ChannelPluginData r4) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CHANNEL_ID);
            Intrinsics.checkNotNullParameter(r3, "pluginData");
            Intrinsics.checkNotNullParameter(r4, "beforePlugin");
            Load3dGamePresenter.Nf(this.a, r3, true);
        }
    }

    public static final class d implements com.duowan.hiyo.soloshow.base.f {
        final /* synthetic */ Load3dGamePresenter a;

        d(Load3dGamePresenter r1) {
            this.a = r1;
        }

        public static /* synthetic */ void b(Boolean r0) {
            c(r0);
        }

        private static final void c(Boolean r0) {
        }

        @Override // com.duowan.hiyo.soloshow.base.f
        public void a() {
            m.l("Party3dGameContainerPresenter", "start solo show and exit 3d game", new Object[0]);
            this.a.uf(new f(), 1);
            Load3dGamePresenter.Pf(this.a, true);
            this.a.Ef(true);
            this.a.Cf();
        }
    }

    static {
        w = new a(null);
    }

    public Load3dGamePresenter() {
        this.q = "";
        this.t = new b(this);
        this.u = new d(this);
        this.v = new c(this);
    }

    public static /* synthetic */ void If(Boolean r0) {
        Sf(r0);
    }

    public static /* synthetic */ void Jf(Load3dGamePresenter r0, ChannelPluginData r1, Boolean r2) {
        Rf(r0, r1, r2);
    }

    public static /* synthetic */ void Kf(Load3dGamePresenter r0, ChannelPluginData r1) {
        Uf(r0, r1);
    }

    public static final /* synthetic */ boolean Lf(Load3dGamePresenter r0) {
        return r0.s;
    }

    public static final /* synthetic */ boolean Mf(Load3dGamePresenter r0) {
        return r0.r;
    }

    public static final /* synthetic */ void Nf(Load3dGamePresenter r0, ChannelPluginData r1, boolean r2) {
        r0.Qf(r1, r2);
    }

    public static final /* synthetic */ void Of(Load3dGamePresenter r0, boolean r1) {
        r0.s = r1;
    }

    public static final /* synthetic */ void Pf(Load3dGamePresenter r0, boolean r1) {
        r0.r = r1;
    }

    private final void Qf(final ChannelPluginData r3, boolean r4) {
        if (TextUtils.isEmpty(this.q) == false) goto L5;
        return;
    L5:
        if (Intrinsics.c(this.q, r3.getPluginId()) == false) goto L7;
        return;
    L7:
        if (ef().getPanelLayer().hc() == false) goto L10;
        ef().getPanelLayer().lc();
    L10:
        if (((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).isDestroy() == true) goto L13;
        ((Party3dSettingPresenter) getPresenter(Party3dSettingPresenter.class)).Gf();
    L13:
        if (r3.isAutoSwitch() == false) goto L15;
        Party3dData.SwitchType r0 = Party3dData.SwitchType.AUTO;
    L16:
        getChannel().M2().Z2(r0);
        getChannel().M2().a().setLoadGameCompleted(false);
        if (r4 == true) goto L19;
        uf(new com.yy.hiyo.channel.plugins.party3d.game.a(this, r3), 0);
    L19:
        getChannel().M2().a().setBeforeGid(this.q);
        String r5 = r3.getPluginId();
        Intrinsics.checkNotNullExpressionValue(r5, "pluginData.pluginId");
        this.q = r5;
        return;
    L15:
        r0 = Party3dData.SwitchType.MANUAL;
        goto L16
    }

    private static final void Rf(Load3dGamePresenter r0, ChannelPluginData r1, Boolean r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$pluginData");
        r0.Tf(r1);
    }

    private static final void Sf(Boolean r0) {
    }

    private final void Tf(final ChannelPluginData r4) {
        u.X(new com.yy.hiyo.channel.plugins.party3d.game.c(this, r4), 500);
    }

    private static final void Uf(Load3dGamePresenter r1, ChannelPluginData r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$pluginData");
        if (r1.hf() == false) goto L6;
        r1.Ff(0, r1.Vf(r2.isAutoSwitch()));
        return;
    }

    private final String Vf(boolean r7) {
        if (r7 == true) goto L7;
        String r8 = x0.k(R.string.party3d_scene_switch_loading);
        String r0 = "getString(R.string.party3d_scene_switch_loading)";
    L5:
        Intrinsics.checkNotNullExpressionValue(r8, r0);
        return r8;
    L7:
        c0 r9 = ServiceManagerProxy.d();
        String r1 = null;
        if (r9 == null) goto L12;
        i r10 = (i) r9.U(i.class);
        if (r10 == null) goto L12;
        GameInfo r11 = r10.getGameInfoByIdWithType(this.q, GameInfoSource.IN_VOICE_ROOM);
    L13:
        c0 r2 = ServiceManagerProxy.d();
        if (r2 == null) goto L18;
        i r3 = (i) r2.U(i.class);
        if (r3 == null) goto L18;
        GameInfo r4 = r3.getGameInfoByIdWithType(cf(), GameInfoSource.IN_VOICE_ROOM);
    L19:
        Object[] r5 = new Object[2];
        if (r11 == null) goto L22;
        String r12 = r11.getGname();
    L23:
        String r6 = "";
        if (r12 != null) goto L26;
        r12 = "";
    L26:
        r5[0] = r12;
        if (r4 == null) goto L29;
        r1 = r4.getGname();
    L29:
        if (r1 == null) goto L32;
        r6 = r1;
    L32:
        r5[1] = r6;
        r8 = x0.l(R.string.party3d_scene_auto_switch_loading, r5);
        r0 = "getString(\n             …gname ?: \"\"\n            )";
        goto L5
    L22:
        r12 = null;
    L18:
        r4 = null;
    L12:
        r11 = null;
        goto L13
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        if (r3 == true) goto L5;
        return;
    L5:
        if (((Party3dPresenter) getPresenter(Party3dPresenter.class)).cg() == false) goto L7;
        String r4 = x0.k(R.string.party3d_open_dress_toast);
    L8:
        Intrinsics.checkNotNullExpressionValue(r4, "toast");
        Ff(1, r4);
        return;
    L7:
        r4 = "";
        goto L8
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.common.virtualgame.loadgame.LoadVirtualGamePresenter
    public void Ff(int r7, @NotNull String r8) {
        Intrinsics.checkNotNullParameter(r8, "loadingToast");
        Object r1 = v.r().i(com.yy.hiyo.channel.b.t);
        String r3 = null;
        if ((r1 instanceof Boolean) == false) goto L5;
        Boolean r2 = (Boolean) r1;
    L7:
        if (Intrinsics.c(r2, Boolean.TRUE) == false) goto L10;
        this.s = true;
        m.l("LoadVirtualGamePresenter", "startGame 最小化中 不启动游戏", new Object[0]);
        return;
    L10:
        this.s = false;
        g r4 = GameVersion.a.E(cf());
        Party3dData r5 = getChannel().M2().a();
        if (r4 == null) goto L14;
        String r6 = r4.o();
        if (r6 == null) goto L14;
    L15:
        r5.setBeforeLocalGameVer(r6);
        GameInfo r9 = ((com.duowan.hago.virtualscenelist.base.c) ServiceManagerProxy.getService(com.duowan.hago.virtualscenelist.base.c.class)).em(cf());
        s1 r10 = getChannel().M2();
        if (r9 == null) goto L19;
        r3 = r9.gid;
    L19:
        if (r10.yb(r3) == true) goto L21;
        ((Party3dPresenter) ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getPresenter(Party3dPresenter.class)).vf(true);
        ((Party3dPresenter) ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getPresenter(Party3dPresenter.class)).Mf(true);
    L22:
        super.Ff(r7, r8);
        return;
    L21:
        ((Party3dPresenter) ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getPresenter(Party3dPresenter.class)).vf(false);
    L14:
        r6 = "";
        goto L15
    L5:
        r2 = null;
        goto L7
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.common.virtualgame.loadgame.LoadVirtualGamePresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r5) {
        Intrinsics.checkNotNullParameter(r5, "mvpContext");
        super.mo751if(r5);
        boolean r2 = d1.g("key_no_use_metabolt", false);
        if (fd.b.f() == false) goto L6;
        if (r2 == true) goto L6;
        ((MateBoltPresenter) r5.getPresenter(MateBoltPresenter.class)).qf();
        ((MateBoltPresenter) r5.getPresenter(MateBoltPresenter.class)).sf();
    L6:
        String r0 = getChannel().R2().yf().getPluginId();
        Intrinsics.checkNotNullExpressionValue(r0, "channel.pluginService.curPluginData.pluginId");
        this.q = r0;
        getChannel().R2().Y2(this.v);
        if (com.yy.hiyo.game.framework.engine.d.h(((com.duowan.hiyo.soloshow.base.e) ServiceManagerProxy.getService(com.duowan.hiyo.soloshow.base.e.class)).kO()) != 1) goto L9;
        ((com.duowan.hiyo.soloshow.base.e) ServiceManagerProxy.getService(com.duowan.hiyo.soloshow.base.e.class)).bh(this.u);
    L9:
        com.yy.hiyo.channel.cbase.context.pagelifecycle.c r6 = r5.E5();
        if (r6 == null) goto L13;
        r6.G4(this.t);
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.common.virtualgame.loadgame.LoadVirtualGamePresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        getChannel().R2().k1(this.v);
        uf(new com.yy.hiyo.channel.plugins.party3d.game.b(), 0);
        ((com.duowan.hiyo.soloshow.base.e) ServiceManagerProxy.getService(com.duowan.hiyo.soloshow.base.e.class)).EJ(this.u);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.common.virtualgame.loadgame.LoadVirtualGamePresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.common.virtualgame.loadgame.LoadVirtualGamePresenter
    public void qf(@Nullable com.yy.hiyo.channel.cbase.c r2) {
        if (wf() != null) goto L11;
        if (r2 == null) goto L8;
        View r3 = r2.o();
        if (r3 == null) goto L8;
        YYImageView r4 = (YYImageView) r3.findViewById(R.id.bg_image_view);
    L9:
        Df(r4);
        return;
    L8:
        r4 = null;
        goto L9
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.common.virtualgame.loadgame.LoadVirtualGamePresenter
    public void rf(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "sessionId");
        ((MateBoltPresenter) getPresenter(MateBoltPresenter.class)).nf(r2);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.common.virtualgame.loadgame.LoadVirtualGamePresenter
    @NotNull
    public String xf() {
        return ((com.duowan.hago.virtualscenelist.base.c) ServiceManagerProxy.getService(com.duowan.hago.virtualscenelist.base.c.class)).rF(this.q);
    }
}
