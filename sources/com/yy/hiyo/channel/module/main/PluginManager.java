package com.yy.hiyo.channel.module.main;

import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.thirdreport.ThirdTrackEvent;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.ThemeItemBean;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.cbase.AbsPlugin;
import com.yy.hiyo.channel.service.entered.EnteredChannel;
import com.yy.hiyo.game.base.bean.GameInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class PluginManager {

    @NotNull
    private final a a;

    @NotNull
    private final com.yy.framework.core.m b;

    @NotNull
    private final EnterParam c;

    @NotNull
    private final e0 d;

    @Nullable
    private AbsPlugin<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> e;

    @Nullable
    private com.yy.hiyo.channel.base.service.plugin.a.b f;

    @NotNull
    private final WeakHashMap<AbsPlugin<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>>, Boolean> g;

    public interface a {
        @NotNull
        ChannelWindow a();

        @NotNull
        com.yy.hiyo.channel.cbase.j b();

        void c();

        boolean isDestroyed();
    }

    @SourceDebugExtension
    public static final class b implements com.yy.hiyo.channel.base.service.plugin.a.b {
        final /* synthetic */ PluginManager a;
        final /* synthetic */ com.yy.hiyo.channel.base.service.j b;

        @SourceDebugExtension
        public static final class a implements Runnable {
            final /* synthetic */ ChannelPluginData a;

            public a(ChannelPluginData r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int r0 = this.a.mode;
                if (r0 != 10) goto L7;
                com.yy.appbase.thirdreport.h r1 = com.yy.appbase.thirdreport.h.a;
                ThirdTrackEvent r2 = new ThirdTrackEvent();
                String r3 = "Chatroom";
            L5:
                r1.f(r2.a(r3));
                return;
            L7:
                if (r0 == 1) goto L10;
                r1 = com.yy.appbase.thirdreport.h.a;
                r2 = new ThirdTrackEvent();
                r3 = "Chatroom_" + this.a.getId();
                goto L5
            }
        }

        b(PluginManager r1, com.yy.hiyo.channel.base.service.j r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public /* synthetic */ void JI(boolean r1, ChannelDetailInfo r2, com.yy.hiyo.channel.base.bean.x r3) {
            com.yy.hiyo.channel.base.service.plugin.b.a(this, r1, r2, r3);
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public void fh(@NotNull String r2, @NotNull ChannelPluginData r3) {
            Intrinsics.checkNotNullParameter(r2, "cid");
            Intrinsics.checkNotNullParameter(r3, "pluginData");
            PluginManager.c(this.a).isDestroyed();
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public /* synthetic */ void n9(String r1, boolean r2) {
            com.yy.hiyo.channel.base.service.plugin.b.d(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public void q5(@NotNull String r3, @NotNull ChannelPluginData r4, @NotNull ChannelPluginData r5) {
            Intrinsics.checkNotNullParameter(r3, "cid");
            Intrinsics.checkNotNullParameter(r4, "pluginData");
            Intrinsics.checkNotNullParameter(r5, "beforePlugin");
            if (PluginManager.c(this.a).isDestroyed() == false) goto L5;
            return;
        L5:
            com.yy.base.logger.m.l("CurPluginManager", "onPluginModeChanged " + this.b.e() + ", cid: " + r3 + ", pluginData: " + r4, new Object[0]);
            PluginManager.g(this.a, r4, r5);
            com.yy.base.taskexecutor.u.T(new a(r4), 3500, com.yy.weight.extensions.a.C2724a.b.a());
        }
    }

    public PluginManager(@NotNull a r2, @NotNull com.yy.framework.core.m r3, @NotNull EnterParam r4, @NotNull e0 r5) {
        Intrinsics.checkNotNullParameter(r2, "callBack");
        Intrinsics.checkNotNullParameter(r3, "environment");
        Intrinsics.checkNotNullParameter(r4, "enterParams");
        Intrinsics.checkNotNullParameter(r5, "channel");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.g = new WeakHashMap();
    }

    private final void A() {
        com.yy.base.logger.m.l("CurPluginManager", "preDestroyCurPlugin:%s", new Object[]{this.e});
        AbsPlugin<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> r0 = this.e;
        if (r0 == null) goto L6;
        r0.Q();
        return;
    }

    private final void B(ChannelPluginData r4) {
        AbsPlugin<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> r0 = this.e;
        GameInfo r1 = null;
        if (r0 == null) goto L7;
        ChannelPluginData r2 = r0.Nd();
        if (r2 == null) goto L7;
        String r3 = r2.getId();
    L9:
        if (Intrinsics.c(r3, r4.getId()) == true) goto L19;
        com.yy.hiyo.game.service.i r5 = (com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class);
        if (r5 == null) goto L14;
        r1 = r5.getGameInfoByGid(r4.getId());
    L14:
        if (GameInfo.isSupportRoomGame(r1) == false) goto L20;
        com.yy.base.logger.m.l("CurPluginManager", "preventDestroyMiss plugin: " + r4.getId(), new Object[0]);
        com.yy.hiyo.game.kvomodule.b r6 = (com.yy.hiyo.game.kvomodule.b) com.yy.appbase.kvomodule.e.i(com.yy.hiyo.game.kvomodule.b.class);
        if (r6 == null) goto L21;
        r6.G(r1);
        return;
    L21:
        return;
    L20:
        return;
    L19:
        return;
    L7:
        r3 = null;
        goto L9
    }

    private final void C(AbsPlugin<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> r4, ChannelWindow r5) {
        com.yy.base.logger.m.l("CurPluginManager", "showPage plugin: %s, window: %s", new Object[]{r4, r5});
        this.a.c();
        r4.Y(r5);
    }

    private final void D(AbsPlugin<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> r3, ChannelWindow r4) {
        if (r3.Nd().mode != 19) goto L5;
    L8:
        int r0 = 1;
    L9:
        r3.Z(r0, r4);
        return;
    L5:
        if (ChannelDefine.b(r3.Nd().mode) == true) goto L8;
        r0 = 0;
        goto L9
    }

    private final void E(ChannelPluginData r9) {
        String r2 = d1.p("force_uids", "");
        if (com.yy.base.utils.g.e() == true) goto L5;
        return;
    L5:
        if (p1.G(r2) == false) goto L27;
        ChannelDetailInfo r0 = this.d.x().a1();
        ChannelInfo r1 = null;
        if (r0 == null) goto L11;
        ChannelInfo r3 = r0.baseInfo;
        if (r3 == null) goto L11;
        Long r4 = Long.valueOf(r3.ownerUid);
    L12:
        Intrinsics.checkNotNullExpressionValue(r2, "stringValue");
        List r5 = kotlin.text.h.J0(r2, new String[]{","}, false, 0, 6, null);
        ArrayList r6 = new ArrayList(kotlin.collections.r.w(r5, 10));
        Iterator r7 = r5.iterator();
    L14:
        if (r7.hasNext() == false) goto L17;
        r6.add(Long.valueOf(p1.X((String) r7.next())));
        goto L14
    L17:
        if (kotlin.collections.r.Y(r6, r4) == false) goto L28;
        r9.mode = 18;
        ChannelDetailInfo r10 = this.d.x().a1();
        if (r10 == null) goto L21;
        r1 = r10.baseInfo;
    L21:
        if (r1 == null) goto L29;
        ThemeItemBean r11 = new ThemeItemBean();
        r11.setUrl("https://o-id.ihago.net/ikxd/3668407a9d9f3a012e0b43a08f38f5e1/yiqikan.png");
        r1.theme = r11;
        return;
    L29:
        return;
    L28:
        return;
    L11:
        r4 = null;
        goto L12
    }

    public static /* synthetic */ void a(AbsPlugin r0, Function0 r1) {
        q(r0, r1);
    }

    public static final /* synthetic */ AbsPlugin b(PluginManager r0, int r1, ChannelPluginData r2, int r3) {
        return r0.l(r1, r2, r3);
    }

    public static final /* synthetic */ a c(PluginManager r0) {
        return r0.a;
    }

    public static final /* synthetic */ e0 d(PluginManager r0) {
        return r0.d;
    }

    public static final /* synthetic */ WeakHashMap e(PluginManager r0) {
        return r0.g;
    }

    public static final /* synthetic */ boolean f(PluginManager r0) {
        return r0.u();
    }

    public static final /* synthetic */ void g(PluginManager r0, ChannelPluginData r1, ChannelPluginData r2) {
        r0.y(r1, r2);
    }

    public static final /* synthetic */ void h(PluginManager r0, ChannelPluginData r1) {
        r0.B(r1);
    }

    public static final /* synthetic */ void i(PluginManager r0, AbsPlugin r1) {
        r0.e = r1;
    }

    public static final /* synthetic */ void j(PluginManager r0, AbsPlugin r1, ChannelWindow r2) {
        r0.C(r1, r2);
    }

    public static final /* synthetic */ void k(PluginManager r0, AbsPlugin r1, ChannelWindow r2) {
        r0.D(r1, r2);
    }

    private final AbsPlugin<?, ?> l(int r7, ChannelPluginData r8, int r9) {
        com.yy.base.logger.m.l("CurPluginManager", "createPlugin mode: %d, pluginJson: %s", new Object[]{Integer.valueOf(r7), r8});
        if (r7 != 10) goto L14;
        ChannelInfo r0 = this.d.t().baseInfo;
        if (r0 == null) goto L7;
        String r1 = r0.source;
    L9:
        if (Intrinsics.c(r1, "hago.amongus") == true) goto L15;
        if (Intrinsics.c(r1, "hago.amongus-user") == false) goto L14;
    L15:
        return new com.yy.hiyo.channel.plugins.voiceroom.plugin.amongus.f(this.d, this.c, r8, this.b, this.a.b());
    L7:
        r1 = null;
    L14:
        return m(r7, r8, r9);
    }

    private final AbsPlugin<?, ?> m(int r8, ChannelPluginData r9, int r10) {
        e0 r11 = this.d;
        Intrinsics.f(r11, "null cannot be cast to non-null type com.yy.hiyo.channel.service.entered.EnteredChannel");
        AbsPlugin<?, ?> r12 = ((EnteredChannel) r11).h().i(this.d, this.c, r9, this.b, this.a.b(), r10);
        if (r12 == null) goto L5;
        return r12;
    L5:
        return new com.yy.hiyo.channel.plugins.voiceroom.uncompatible.b(this.d, this.c, r9, this.b, this.a.b());
    }

    private final void o(final AbsPlugin<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> r4, final Function0<Unit> r5) {
        com.yy.base.logger.m.l("CurPluginManager", "destroyCurPlugin: %s", new Object[]{r4});
        if (r4 == null) goto L5;
        r4.C(new a0(r4, r5));
        return;
    L5:
        if (r5 == null) goto L9;
        r5.invoke();
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void p(PluginManager r0, AbsPlugin r1, Function0 r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        r0.o(r1, r2);
    }

    private static final void q(AbsPlugin r1, final Function0 r2) {
        r1.m(new PluginManager$destroyCurPlugin$1$1(r2));
    }

    private final boolean u() {
        return d1.g("enableclearpresenter", true);
    }

    private final void w() {
        boolean r0 = u();
        com.yy.base.logger.m.l("CurPluginManager", "onFinalExit " + r0 + ",plugin size " + this.g.size(), new Object[0]);
        if (r0 == false) goto L6;
        com.yy.base.taskexecutor.u.X(new b0(this.g), 1000);
        return;
    }

    private final void y(final ChannelPluginData r6, final ChannelPluginData r7) {
        E(r6);
        StringBuilder r0 = new StringBuilder();
        r0.append("onPluginChanged mode：");
        r0.append(r6.mode);
        r0.append(", cur: ");
        AbsPlugin<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> r1 = this.e;
        ChannelPluginData r2 = null;
        if (r1 == null) goto L7;
        ChannelPluginData r3 = r1.Nd();
        if (r3 == null) goto L7;
        String r4 = r3.getId();
    L8:
        r0.append(r4);
        r0.append(", before: ");
        r0.append(r7.getId());
        r0.append(", new: ");
        r0.append(r6.getId());
        com.yy.base.logger.m.l("CurPluginManager", r0.toString(), new Object[0]);
        com.yy.hiyo.channel.base.utils.c.c(this.d.e()).a("PluginPage Pre Create", new Object[0]);
        AbsPlugin<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> r5 = this.e;
        if (r5 == null) goto L11;
        Intrinsics.e(r5);
        final HashMap<String, Object> r8 = r5.r().yr();
    L12:
        com.yy.hiyo.channel.module.main.web.c r9 = com.yy.hiyo.channel.module.main.web.c.a;
        e0 r10 = this.d;
        AbsPlugin<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> r11 = this.e;
        if (r11 == null) goto L15;
        r2 = r11.Nd();
    L15:
        r9.j(r10, r2, r6);
        A();
        o(this.e, new PluginManager$onPluginChanged$1(this, r7, r6, r8));
        return;
    L11:
        r8 = null;
    L7:
        r4 = null;
        goto L8
    }

    public final void n() {
        com.yy.base.logger.m.l("CurPluginManager", "destroy %s", new Object[]{this.e});
        p(this, this.e, null, 2, null);
        if (u() == false) goto L6;
        w();
        return;
    }

    @Nullable
    public final AbsPlugin<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> r() {
        return this.e;
    }

    public final void s(@NotNull Message r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.MSG);
        com.yy.base.logger.m.l("CurPluginManager", "curPlugin %s, handleMessage msgId:%d!", new Object[]{this.e, Integer.valueOf(r4.what)});
        AbsPlugin<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> r0 = this.e;
        if (r0 == null) goto L6;
        r0.w(r4);
        return;
    }

    @Nullable
    public final Object t(@NotNull Message r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.MSG);
        com.yy.base.logger.m.l("CurPluginManager", "curPlugin %s, handleMessageSync msgId:%d!", new Object[]{this.e, Integer.valueOf(r4.what)});
        if (r4.what != com.yy.hiyo.channel.b.w) goto L6;
        com.yy.hiyo.channel.ad.b.d(this.d.e());
        return Boolean.valueOf(v());
    L6:
        AbsPlugin<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> r0 = this.e;
        if (r0 != null) goto L11;
        return null;
    L11:
        return r0.A(r4);
    }

    public final boolean v() {
        com.yy.base.logger.m.l("CurPluginManager", "onBackClick! %s", new Object[]{this.e});
        AbsPlugin<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> r0 = this.e;
        if (r0 != null) goto L5;
        return false;
    L5:
        return r0.K();
    }

    public final void x(@NotNull com.yy.hiyo.channel.base.service.j r3) {
        Intrinsics.checkNotNullParameter(r3, "channel");
        if (this.f == null) goto L5;
        r3.R2().k1(this.f);
    L5:
        this.f = new b(this, r3);
        r3.R2().Y2(this.f);
    }

    public final void z() {
        com.yy.base.logger.m.l("CurPluginManager", "preDestroy %s", new Object[]{this.e});
        AbsPlugin<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> r0 = this.e;
        if (r0 == null) goto L6;
        r0.Q();
    L6:
        if (this.f == null) goto L9;
        this.d.R2().k1(this.f);
        return;
    }
}
