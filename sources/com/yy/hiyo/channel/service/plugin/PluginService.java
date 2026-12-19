package com.yy.hiyo.channel.service.plugin;

import biz.PluginInfo;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.config.r1;
import com.yy.appbase.util.h0;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.NotifyDataDefine;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.bean.x;
import com.yy.hiyo.proto.p0;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.mgr.LoadPluginReq;
import net.ihago.channel.srv.mgr.ReadyReq;
import net.ihago.channel.srv.mgr.StartGameReq;
import net.ihago.game.srv.result.GetGameStatusFromChannelReq;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class PluginService extends com.yy.hiyo.channel.service.a implements com.yy.hiyo.channel.base.service.plugin.a {

    @NotNull
    private final ChannelPluginData d;

    @NotNull
    private final ChannelPluginData f;

    @Nullable
    private CopyOnWriteArrayList<com.yy.hiyo.channel.base.service.plugin.a.b> g;

    @Nullable
    private Runnable h;
    private boolean i;

    @NotNull
    private final net.ihago.channel.srv.mgr.a j;

    @NotNull
    private final r k;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ PluginService a;

        public a(PluginService r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.yy.appbase.ui.toast.h.c(x0.k(R.string.short_tips_game_not_compat), 0);
            com.yy.hiyo.channel.base.t r0 = (com.yy.hiyo.channel.base.t) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.t.class);
            String r1 = PluginService.Wh(this.a).e();
            Intrinsics.checkNotNullExpressionValue(r1, "channel.channelId");
            r0.JG(r1);
        }
    }

    public PluginService(@NotNull com.yy.hiyo.channel.base.service.j r4) {
        Intrinsics.checkNotNullParameter(r4, "channel");
        super(r4);
        this.d = new ChannelPluginData(1, "base");
        this.f = new ChannelPluginData(1, "base");
        p0.a r0 = p0.a;
        Object r1 = net.ihago.channel.srv.mgr.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r1, "T::class.java.newInstance()");
        this.j = (net.ihago.channel.srv.mgr.a) ((com.yy.hiyo.proto.l) r1);
        r r2 = new r();
        r2.a(new d(r4));
        r2.a(new g(r4));
        r2.a(new n(r4));
        r2.a(new p(r4));
        r2.a(new q(r4));
        r2.a(new e(r4));
        r2.a(new u(r4));
        r2.a(new o(r4));
        r2.a(new b(r4));
        r2.a(new f(r4));
        r2.a(new c(r4));
        r2.a(new v(r4));
        r2.a(new m(r4));
        r2.a(new h(r4));
        r2.a(new w(r4));
        this.k = r2;
    }

    public static /* synthetic */ void Nh(PluginService r0) {
        hi(r0);
    }

    public static final /* synthetic */ void Th(PluginService r0, long r1) {
        r0.gi(r1);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.base.service.j Wh(PluginService r0) {
        return r0.a;
    }

    public static final /* synthetic */ ChannelPluginData Zh(PluginService r0) {
        return r0.d;
    }

    public static final /* synthetic */ void bi(PluginService r0) {
        r0.ki();
    }

    public static final /* synthetic */ void ci(PluginService r0, boolean r1) {
        r0.i = r1;
    }

    public static final /* synthetic */ void fi(PluginService r0, ChannelPluginData r1) {
        r0.oi(r1);
    }

    private final void gi(long r2) {
        if (this.h != null) goto L5;
        this.h = new s(this);
    L5:
        com.yy.base.taskexecutor.u.X(this.h, r2);
    }

    private static final void hi(PluginService r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (r3.d.isStarted() == true) goto L5;
        com.yy.base.logger.m.l("PluginService", "delayStartGame, start", new Object[0]);
        r3.v0(null);
        return;
    L5:
        r3.ki();
    }

    private final void ki() {
        Runnable r0 = this.h;
        if (r0 == null) goto L6;
        com.yy.base.taskexecutor.u.Z(r0);
        this.h = null;
        return;
    }

    private final void oi(ChannelPluginData r8) {
        h0.a();
        boolean r1 = false;
        com.yy.base.logger.m.l("PluginService", "update isJoined: " + jh() + ", from " + this.d + ", to " + r8, new Object[0]);
        if (r8 != null) goto L5;
        return;
    L5:
        if (jh() == false) goto L64;
        String r0 = r8.getPluginId();
        Intrinsics.checkNotNullExpressionValue(r0, "pluginData.pluginId");
        if (com.yy.hiyo.channel.service.request.join.h.a(r0) == false) goto L11;
        com.yy.base.logger.m.l("PluginService", "update plugin is disabled, exit channel", new Object[0]);
        com.yy.base.taskexecutor.u.X(new a(this), 0);
        return;
    L11:
        int r2 = r8.mode;
        int r3 = this.d.mode;
        if (r2 == r3) goto L16;
        if (r3 == 19) goto L15;
        if (r2 != 19) goto L16;
    L15:
        boolean r4 = r1.b.a();
    L34:
        com.yy.base.logger.m.l("PluginService", "curVideo:" + this.d.isVideoMode() + ", updateVideo:" + r8.isVideoMode(), new Object[0]);
        if (r8.isVideoMode() == this.d.isVideoMode()) goto L37;
        r1 = true;
    L37:
        this.f.update(this.d);
        if (r4 == false) goto L40;
        this.k.c(this.d);
    L40:
        this.d.update(this.k.e(r8));
        CopyOnWriteArrayList<com.yy.hiyo.channel.base.service.plugin.a.b> r5 = this.g;
        if (r5 == null) goto L62;
        Intrinsics.e(r5);
        if (r5.size() <= 0) goto L63;
        CopyOnWriteArrayList<com.yy.hiyo.channel.base.service.plugin.a.b> r6 = this.g;
        Intrinsics.e(r6);
        Iterator<com.yy.hiyo.channel.base.service.plugin.a.b> r7 = r6.iterator();
    L46:
        if (r7.hasNext() == false) goto L65;
        com.yy.hiyo.channel.base.service.plugin.a.b r9 = r7.next();
        if (r1 == false) goto L51;
        if (r4 == true) goto L51;
        r9.n9(Eg(), r8.isVideoMode());
    L51:
        String r10 = Eg();
        ChannelPluginData r11 = this.d;
        if (r4 == true) goto L53;
        r9.fh(r10, r11);
        goto L46
    L53:
        r9.q5(r10, r11, this.f);
        goto L46
    L65:
        return;
    L63:
        return;
    L62:
        return;
    L16:
        if (r2 != r3) goto L28;
        if (r3 != 19) goto L28;
        if (p1.k(r8.getId(), this.d.getId()) == true) goto L28;
        if (r8.isKtv3D() == this.d.isKtv3D()) goto L24;
    L29:
        r4 = true;
        goto L34
    L24:
        if (r8.isCamp() != this.d.isCamp()) goto L29;
        r4 = r1.b.b();
    L28:
        if (r8.mode != this.d.mode) goto L29;
        if (p1.k(r8.getId(), this.d.getId()) == false) goto L29;
        r4 = false;
        goto L34
    }

    @Override // com.yy.hiyo.channel.base.service.plugin.a
    public void Dc(@Nullable com.yy.hiyo.channel.base.service.plugin.a.InterfaceC1217a r3) {
        com.yy.hiyo.channel.base.bean.plugins.c r0 = new com.yy.hiyo.channel.base.bean.plugins.c();
        r0.a = 10;
        r0.b = "chat";
        s6(r0, r3);
    }

    @Override // com.yy.hiyo.channel.base.service.plugin.a
    public void Oc(@Nullable final com.yy.base.callback.a<com.yy.hiyo.channel.base.bean.plugins.b> r4) {
        GetGameStatusFromChannelReq r0 = new GetGameStatusFromChannelReq.Builder().cRoomId(this.a.e()).build();
        p0.a r1 = p0.a;
        Object r2 = net.ihago.game.srv.result.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r2, "T::class.java.newInstance()");
        Intrinsics.checkNotNullExpressionValue(r0, HiAnalyticsConstant.Direction.REQUEST);
        ((net.ihago.game.srv.result.a) ((com.yy.hiyo.proto.l) r2)).a(r0).d(this.a.e()).a().a(new PluginService$getGameInnerData$1(r4)).a(new PluginService$getGameInnerData$2(r4));
    }

    @Override // com.yy.hiyo.channel.base.service.plugin.a
    public void Y2(@Nullable com.yy.hiyo.channel.base.service.plugin.a.b r4) {
        if (this.g != null) goto L5;
        this.g = new CopyOnWriteArrayList();
    L5:
        if (r4 == null) goto L10;
        CopyOnWriteArrayList<com.yy.hiyo.channel.base.service.plugin.a.b> r0 = this.g;
        Intrinsics.e(r0);
        if (r0.contains(r4) == true) goto L11;
        CopyOnWriteArrayList<com.yy.hiyo.channel.base.service.plugin.a.b> r1 = this.g;
        Intrinsics.e(r1);
        r1.add(r4);
        r4.q5(Eg(), this.d, this.f);
        return;
    L11:
        return;
    }

    @Override // com.yy.hiyo.channel.base.service.plugin.a
    public void k1(@Nullable com.yy.hiyo.channel.base.service.plugin.a.b r2) {
        CopyOnWriteArrayList<com.yy.hiyo.channel.base.service.plugin.a.b> r0 = this.g;
        if (r0 == null) goto L6;
        r0.remove(r2);
        return;
    }

    @Override // com.yy.hiyo.channel.base.service.plugin.a
    public void kf(boolean r4, @Nullable final com.yy.base.callback.a<Boolean> r5) {
        com.yy.base.logger.m.l("PluginService", "request ready " + r4, new Object[0]);
        ReadyReq r6 = new ReadyReq.Builder().cid(Eg()).ready(Boolean.valueOf(r4)).build();
        net.ihago.channel.srv.mgr.a r0 = this.j;
        Intrinsics.checkNotNullExpressionValue(r6, HiAnalyticsConstant.Direction.REQUEST);
        r0.m(r6).d(Eg()).a().a(new PluginService$ready$1(r5)).a(new PluginService$ready$2(r5));
    }

    @Override // com.yy.hiyo.channel.service.a, com.yy.hiyo.channel.base.service.pluginservice.a, com.yy.hiyo.channel.base.service.f
    public void onDestroy() {
        super.onDestroy();
        ki();
        CopyOnWriteArrayList<com.yy.hiyo.channel.base.service.plugin.a.b> r0 = this.g;
        if (r0 == null) goto L5;
        r0.clear();
    L5:
        this.g = null;
    }

    @Override // com.yy.hiyo.channel.base.service.plugin.a
    public void s6(@NotNull com.yy.hiyo.channel.base.bean.plugins.c r8, @Nullable final com.yy.hiyo.channel.base.service.plugin.a.InterfaceC1217a r9) {
        Intrinsics.checkNotNullParameter(r8, "params");
        com.yy.base.logger.m.l("PluginService", "loadPlugin %s", new Object[]{r8});
        ChannelPluginData r1 = new ChannelPluginData(1, "base");
        r1.update(this.d);
        if (p1.E(r8.b) == true) goto L5;
    L9:
        ChannelPluginData r0 = this.d;
        if (r0.mode == r8.a) goto L12;
    L16:
        JSONObject r2 = com.yy.base.utils.json.a.e();
        r2.put("plugin_launcher", "" + com.yy.appbase.account.b.n());
        LoadPluginReq r3 = new LoadPluginReq.Builder().cid(Eg()).plugin_info(new PluginInfo.Builder().type(Integer.valueOf(r8.a)).pid(r8.b).ver(Long.valueOf(r8.d)).ext(r2.toString()).templ(Long.valueOf(r8.c)).build()).build();
        net.ihago.channel.srv.mgr.a r4 = this.j;
        Intrinsics.checkNotNullExpressionValue(r3, HiAnalyticsConstant.Direction.REQUEST);
        r4.l(r3).d(Eg()).a().a(new PluginService$loadPlugin$1(this, r8, r9, r1)).a(new PluginService$loadPlugin$2(r9));
        return;
    L12:
        if (p1.k(r0.getId(), r8.b) == false) goto L16;
        com.yy.base.logger.m.c("PluginService", "loadPlugin 没变化", new IllegalStateException("current: " + this.d + ", param: " + r8), new Object[0]);
        if (r9 == null) goto L18;
        r9.onError(-1, "");
        return;
    L18:
        return;
    L5:
        if (com.yy.base.g.f == true) goto L8;
        StatisContent r5 = new StatisContent();
        r5.h("act", "hagoperf");
        r5.h("sfield", Eg());
        r5.h("sfieldtwo", "loadbyUser");
        r5.f("ifield", r8.a);
        r5.h("perftype", "switchPlugin");
        com.yy.yylite.commonbase.hiido.i.M(r5);
        goto L9
    L8:
        throw new RuntimeException("plugin id is empty:" + r8);
    }

    @Override // com.yy.hiyo.channel.service.a
    public void sh(boolean r4, @NotNull ChannelDetailInfo r5, @NotNull x r6) {
        Intrinsics.checkNotNullParameter(r5, "info");
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        super.sh(r4, r5, r6);
        com.yy.base.logger.m.l("PluginService", "onJoined " + r4 + ", " + r5.baseInfo.getChannelId(), new Object[0]);
        oi(r6.b);
        CopyOnWriteArrayList<com.yy.hiyo.channel.base.service.plugin.a.b> r0 = this.g;
        if (r0 != null) goto L5;
        return;
    L5:
        if ((!r0.isEmpty()) == true) goto L8;
        r0 = null;
    L8:
        if (r0 == null) goto L15;
        Iterator<T> r1 = r0.iterator();
    L11:
        if (r1.hasNext() == false) goto L16;
        ((com.yy.hiyo.channel.base.service.plugin.a.b) r1.next()).JI(r4, r5, r6);
        goto L11
    L16:
        return;
    }

    @Override // com.yy.hiyo.channel.base.service.plugin.a
    public void v0(@Nullable final com.yy.base.callback.a<Boolean> r5) {
        com.yy.base.logger.m.l("PluginService", "startGame callingStartGame " + this.i, new Object[0]);
        if (this.i == false) goto L6;
        com.yy.base.logger.m.l("PluginService", "startGame already calling", new Object[0]);
        return;
    L6:
        this.i = true;
        StartGameReq r0 = new StartGameReq.Builder().cid(Eg()).build();
        net.ihago.channel.srv.mgr.a r1 = this.j;
        Intrinsics.checkNotNullExpressionValue(r0, HiAnalyticsConstant.Direction.REQUEST);
        r1.n(r0).d(Eg()).a().a(new PluginService$startGame$1(r5, this)).a(new PluginService$startGame$2(this));
    }

    @Override // com.yy.hiyo.channel.base.service.plugin.a
    @NotNull
    public ChannelPluginData yf() {
        return this.d;
    }

    @Override // com.yy.hiyo.channel.service.a
    public void yh(@NotNull com.yy.hiyo.channel.base.bean.q r8) {
        Intrinsics.checkNotNullParameter(r8, "notify");
        boolean r3 = false;
        if (com.yy.base.env.l.E() == false) goto L5;
        com.yy.base.logger.m.l("PluginService", "onNotify channelId: " + this.a.e() + ",  notify: cid: " + r8.a + ", uri: " + r8.b, new Object[0]);
    L5:
        int r1 = r8.b;
        if (r1 != com.yy.hiyo.channel.base.bean.q.b.v) goto L27;
        ChannelPluginData r9 = r8.c.s.a;
        String r2 = (String) r9.getExt("extString", "");
        com.yy.base.logger.m.l("PluginService", "onNotify SwitchPluginNotify extJson: " + r2, new Object[0]);
        if (com.yy.base.utils.r.e(r2) == false) goto L70;
    L13:
        ChannelDetailInfo r0 = this.a.x().a1();
        if (r0 == null) goto L20;
        ChannelInfo r4 = r0.baseInfo;
        if (r4 == null) goto L20;
        if (r4.version != 0) goto L20;
        r3 = true;
    L20:
        if (r3 == false) goto L31;
        int r5 = this.d.mode;
        int r6 = r9.mode;
        if (r5 == r6) goto L31;
        if (r5 == 1) goto L25;
        if (r6 != 1) goto L31;
    L25:
        ToastUtils.l(com.yy.base.g.b, R.string.tips_old_channel_switch_plugin);
    L31:
        oi(r9);
        return;
    L70:
        r9.putExt("plugin_launcher", com.yy.base.utils.json.a.f(r2).optString("plugin_launcher", "0"));     // Catch: Exception -> L11
    L11:
        e = move-exception;
        com.yy.base.logger.m.e("PluginService", e);
        goto L13
    L27:
        if (r1 != com.yy.hiyo.channel.base.bean.q.b.x) goto L34;
        com.yy.base.logger.m.l("PluginService", "onNotify PluginStartNotify: " + r8.c.u, new Object[0]);
        r r7 = this.k;
        NotifyDataDefine.o r10 = r8.c.u;
        Intrinsics.checkNotNullExpressionValue(r10, "notify.notify.start");
        if (r7.d(r10) == false) goto L32;
        r9 = r8.c.u.a;
        goto L31
    L32:
        com.yy.base.logger.m.w("PluginService", "无效的开始游戏notify，%s", new Object[]{r8.c.u});
        return;
    L34:
        if (r1 != com.yy.hiyo.channel.base.bean.q.b.y) goto L37;
        this.d.update(false, "", "");
        return;
    L37:
        if (r1 != com.yy.hiyo.channel.base.bean.q.b.i0) goto L44;
        com.yy.hiyo.channel.base.bean.q.a r11 = r8.c;
        if (r11 == null) goto L75;
        NotifyDataDefine.d0 r12 = r11.F;
        if (r12 == null) goto L76;
        com.yy.hiyo.channel.cbase.module.common.a.a.i().put(Long.valueOf(r12.a), Boolean.valueOf(r12.b));
        return;
    L76:
        return;
    L75:
        return;
    L44:
        if (r1 != com.yy.hiyo.channel.base.bean.q.b.A) goto L63;
        com.yy.hiyo.channel.base.bean.q.a r13 = r8.c;
        if (r13 == null) goto L78;
        NotifyDataDefine.f0 r14 = r13.x;
        if (r14 != null) goto L50;
        return;
    L50:
        if (r14.a == this.d.isVideoMode()) goto L52;
        r3 = true;
    L52:
        this.d.putExt("is_paid_show", Boolean.valueOf(r14.b));
        this.d.putExt("is_video_open", Boolean.valueOf(r14.a));
        this.d.putExt("round_id", r14.d);
        com.yy.base.env.l.W(this.a.e(), r14.a);
        oi(this.d);
        if (r3 == false) goto L80;
        CopyOnWriteArrayList<com.yy.hiyo.channel.base.service.plugin.a.b> r15 = this.g;
        if (r15 == null) goto L81;
        Intrinsics.e(r15);
        if (r15.size() <= 0) goto L82;
        CopyOnWriteArrayList<com.yy.hiyo.channel.base.service.plugin.a.b> r16 = this.g;
        Intrinsics.e(r16);
        Iterator<com.yy.hiyo.channel.base.service.plugin.a.b> r17 = r16.iterator();
    L60:
        if (r17.hasNext() == false) goto L86;
        r17.next().n9(Eg(), r14.a);
        goto L60
    L86:
        return;
    L82:
        return;
    L81:
        return;
    L80:
        return;
    L78:
        return;
    L63:
        if (r1 != com.yy.hiyo.channel.base.bean.q.b.B) goto L83;
        com.yy.hiyo.channel.base.bean.q.a r18 = r8.c;
        if (r18 == null) goto L84;
        NotifyDataDefine.f r19 = r18.y;
        if (r19 == null) goto L85;
        this.d.putExt("is_ktv_open", Boolean.valueOf(r19.a));
        r9 = this.d;
        goto L31
    L85:
        return;
    L84:
        return;
    }
}
