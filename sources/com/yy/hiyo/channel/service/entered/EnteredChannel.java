package com.yy.hiyo.channel.service.entered;

import android.app.Activity;
import androidx.annotation.NonNull;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.popmanager.PopupManager;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.bean.s;
import com.yy.hiyo.channel.base.bean.x;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.c;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.base.service.f;
import com.yy.hiyo.channel.base.service.g;
import com.yy.hiyo.channel.base.service.g0;
import com.yy.hiyo.channel.base.service.h1;
import com.yy.hiyo.channel.base.service.i;
import com.yy.hiyo.channel.base.service.i1;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.base.service.j0;
import com.yy.hiyo.channel.base.service.k0;
import com.yy.hiyo.channel.base.service.l1;
import com.yy.hiyo.channel.base.service.o;
import com.yy.hiyo.channel.base.service.o0;
import com.yy.hiyo.channel.base.service.p0;
import com.yy.hiyo.channel.base.service.p1;
import com.yy.hiyo.channel.base.service.pluginservice.b;
import com.yy.hiyo.channel.base.service.q0;
import com.yy.hiyo.channel.base.service.s0;
import com.yy.hiyo.channel.base.service.s1;
import com.yy.hiyo.channel.base.service.t0;
import com.yy.hiyo.channel.base.service.t1;
import com.yy.hiyo.channel.base.service.u;
import com.yy.hiyo.channel.base.service.v0;
import com.yy.hiyo.channel.base.service.w;
import com.yy.hiyo.channel.base.service.y;
import com.yy.hiyo.channel.base.service.y0;
import com.yy.hiyo.channel.cbase.module.ChannelModuleLoader;
import com.yy.hiyo.channel.service.d;
import com.yy.hiyo.channel.service.party3d.Party3dPopupManager;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class EnteredChannel implements e0, j {

    @NotNull
    private final j a;

    @NotNull
    private final s b;

    @NotNull
    private final Party3dPopupManager c;

    @Nullable
    private ChannelDetailInfo d;

    @NotNull
    private final kotlin.j f;

    @NotNull
    private final kotlin.j g;

    @NotNull
    private final kotlin.j h;

    @NotNull
    private final ChannelModuleLoader i;

    public static final class a implements y.c {
        final /* synthetic */ EnteredChannel a;

        a(EnteredChannel r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void a(@Nullable String r2, int r3, @Nullable String r4, @Nullable Exception r5) {
            m.c("EnteredChannel", "fetchChannelDetailInfo onError: code " + r3 + ", tips" + r4, r5, new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void b(@Nullable String r3, @Nullable ChannelDetailInfo r4) {
            if (r4 != null) goto L4;
            return;
        L4:
            if (EnteredChannel.b(this.a) != null) goto L8;
            m.l("EnteredChannel", "fetchChannelDetailInfo onSuccess: " + r4, new Object[0]);
            EnteredChannel.c(this.a, r4);
            return;
        }
    }

    public EnteredChannel(@NotNull j r2) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        this.a = r2;
        this.b = new s();
        this.c = new Party3dPopupManager();
        ChannelDetailInfo r0 = r2.x().a1();
        this.d = r0;
        if (r0 != null) goto L5;
        f("init");
    L5:
        this.f = k.b(new EnteredChannel$ownerUid$2(this));
        this.g = k.b(new EnteredChannel$topChannel$2(this));
        this.h = k.b(new EnteredChannel$topChannelId$2(this));
        Intrinsics.f(r2, "null cannot be cast to non-null type com.yy.hiyo.channel.service.Channel");
        ChannelModuleLoader r3 = ((d) r2).U();
        Intrinsics.checkNotNullExpressionValue(r3, "channel as Channel).moduleLoader");
        this.i = r3;
    }

    public static final /* synthetic */ ChannelDetailInfo b(EnteredChannel r0) {
        return r0.d;
    }

    public static final /* synthetic */ void c(EnteredChannel r0, ChannelDetailInfo r1) {
        r0.d = r1;
    }

    private final void f(String r3) {
        m.d("EnteredChannel", "channelDetail is null, fetchChannelDetailInfo from " + r3, new Object[0]);
        this.a.x().zb(new a(this));
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public i1 A3() {
        return this.a.A3();
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public void B3() {
        this.a.B3();
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public k0 C3() {
        return this.a.C3();
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public t0 D3() {
        return this.a.D3();
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public g0 E3() {
        return this.a.E3();
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public void J0(EnterParam r2, j.c r3) {
        this.a.J0(r2, r3);
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public Object L2() {
        return this.a.L2();
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public s1 M2() {
        return this.a.M2();
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public q0 N2() {
        return this.a.N2();
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public void O2(long r2, j.d r4, int r5) {
        this.a.O2(r2, r4, r5);
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public p0 P2() {
        return this.a.P2();
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public w Q() {
        return this.a.Q();
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public g Q2() {
        return this.a.Q2();
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public com.yy.hiyo.channel.base.service.plugin.a R2() {
        return this.a.R2();
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public void S2(String r2) {
        this.a.S2(r2);
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public h1 T2() {
        return this.a.T2();
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public u U2() {
        return this.a.U2();
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public com.yy.hiyo.channel.base.service.s V2() {
        return this.a.V2();
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public c W2() {
        return this.a.W2();
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public com.yy.hiyo.channel.base.service.channelzone.a X2() {
        return this.a.X2();
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public j0 Y2() {
        return this.a.Y2();
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public void Z2(j.e r2) {
        this.a.Z2(r2);
    }

    @Override // com.yy.hiyo.channel.base.service.e0
    @NotNull
    public s a() {
        return this.b;
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public <T extends com.yy.hiyo.channel.base.service.pluginservice.a> void a3(Class<T> r2, b<T> r3) {
        this.a.a3(r2, r3);
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public void b3(EnterParam r2) {
        this.a.b3(r2);
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public <T extends com.yy.hiyo.channel.base.service.pluginservice.a> T c3(Class<T> r2) {
        return (T) this.a.c3(r2);
    }

    @Override // com.yy.hiyo.channel.base.service.e0
    public /* bridge */ /* synthetic */ PopupManager d() {
        return i();
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public s0 d3() {
        return this.a.d3();
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public String e() {
        return this.a.e();
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public void e3(com.yy.hiyo.mvp.base.j.a r2) {
        this.a.e3(r2);
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public t1 f3() {
        return this.a.f3();
    }

    @NotNull
    public final j g() {
        return this.a;
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public f g3() {
        return this.a.g3();
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public Activity getContext() {
        return this.a.getContext();
    }

    @Override // com.yy.hiyo.channel.base.service.e0
    public long getOwnerUid() {
        return ((Number) this.f.getValue()).longValue();
    }

    @NotNull
    public final ChannelModuleLoader h() {
        return this.i;
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public void h3(String r2, j.b r3) {
        this.a.h3(r2, r3);
    }

    @NotNull
    public Party3dPopupManager i() {
        return this.c;
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public x i3() {
        return this.a.i3();
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public void j3(j.f r2) {
        this.a.j3(r2);
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public void k3(com.yy.hiyo.mvp.base.j.a r2) {
        this.a.k3(r2);
    }

    @Override // com.yy.hiyo.channel.base.service.e0
    @Nullable
    public String l() {
        return (String) this.h.getValue();
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public y0 l3() {
        return this.a.l3();
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public com.yy.hiyo.channel.base.service.certification.a m3() {
        return this.a.m3();
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public void n3(boolean r2, EnterParam r3, ChannelDetailInfo r4, x r5) {
        this.a.n3(r2, r3, r4, r5);
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public void o3(EnterParam r2, j.c r3) {
        this.a.o3(r2, r3);
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public com.yy.hiyo.channel.base.rolepermission.a p3() {
        return this.a.p3();
    }

    @Override // com.yy.hiyo.channel.base.service.e0
    @NotNull
    public j q() {
        Object r0 = this.g.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-topChannel>(...)");
        return (j) r0;
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public long q3(ChannelPluginData r3) {
        return this.a.q3(r3);
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public o r3() {
        return this.a.r3();
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public p1 s3() {
        return this.a.s3();
    }

    @Override // com.yy.hiyo.channel.base.service.e0
    @NotNull
    public ChannelDetailInfo t() {
        if (this.d != null) goto L6;
        this.d = this.a.x().a1();
    L6:
        if (this.d != null) goto L8;
        f("get channelDetail");
        com.yy.hiyo.channel.service.entered.a r0 = com.yy.hiyo.channel.service.entered.a.a;
        String r1 = e();
        Intrinsics.checkNotNullExpressionValue(r1, RemoteMessageConst.Notification.CHANNEL_ID);
        this.d = r0.a(r1);
        m.e("EnteredChannel", new RuntimeException("cid " + e() + ", channelDetail is null, get from ChannelDetailStore: " + this.d));
    L8:
        ChannelDetailInfo r2 = this.d;
        Intrinsics.e(r2);
        return r2;
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public d1 t3() {
        return this.a.t3();
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public com.yy.hiyo.channel.base.service.k u() {
        return this.a.u();
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public v0 u3() {
        return this.a.u3();
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public EnterParam v() {
        return this.a.v();
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public o0 v3() {
        return this.a.v3();
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public l1 w3() {
        return this.a.w3();
    }

    @Override // com.yy.hiyo.channel.base.service.j
    @NonNull
    @NotNull
    public y x() {
        return this.a.x();
    }

    @Override // com.yy.hiyo.channel.base.service.j
    @androidx.annotation.Nullable
    @Nullable
    public String x3() {
        return this.a.x3();
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public boolean y() {
        return this.a.y();
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public /* synthetic */ l y3() {
        return i.a(this);
    }

    @Override // com.yy.hiyo.channel.base.service.j
    public void z3(j.e r2) {
        this.a.z3(r2);
    }
}
