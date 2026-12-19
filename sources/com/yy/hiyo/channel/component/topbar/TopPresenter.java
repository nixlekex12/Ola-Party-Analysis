package com.yy.hiyo.channel.component.topbar;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.os.Bundle;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.DrawableRes;
import androidx.fragment.app.FragmentActivity;
import biz.UserInfo;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.degrade.DiscardResult;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.g0;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.framework.core.t;
import com.yy.framework.core.ui.StatusBarManager;
import com.yy.framework.core.v;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelDynamicInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.ChannelJoinStatus;
import com.yy.hiyo.channel.base.bean.ChannelUser;
import com.yy.hiyo.channel.base.bean.ThemeItemBean;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.base.service.e1;
import com.yy.hiyo.channel.base.x;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.module.lunmic.ILunMicPresenter;
import com.yy.hiyo.channel.cbase.module.radio.IVideoLinkMicPresenter;
import com.yy.hiyo.channel.component.announcement.NoticePresenter;
import com.yy.hiyo.channel.component.base.ProxyPresenter;
import com.yy.hiyo.channel.component.bottombar.BottomPresenter;
import com.yy.hiyo.channel.component.invite.InvitePanelFrom;
import com.yy.hiyo.channel.component.invite.InvitePresenter;
import com.yy.hiyo.channel.component.lbs.LBSPresenter;
import com.yy.hiyo.channel.component.topact.ChannelTLCornerActPresenter;
import com.yy.hiyo.channel.plugins.family.base.q;
import com.yy.weight.YYPlaceHolderView;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.mgr.JoinApplyRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public class TopPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.hiyo.channel.component.topbar.e, com.yy.hiyo.channel.cbase.context.e, t {

    @NotNull
    public static final a y = null;

    @Nullable
    private com.yy.hiyo.channel.component.topbar.g h;
    private com.yy.hiyo.channel.component.topbar.f i;
    private boolean j;
    private boolean k;
    private boolean l;
    private boolean m;
    private boolean n;

    @NotNull
    private final com.yy.hiyo.channel.base.callback.h o;

    @NotNull
    private final com.yy.hiyo.channel.component.topbar.a p;

    @NotNull
    private com.yy.hiyo.channel.cbase.tools.a q;

    @NotNull
    private final d r;

    @NotNull
    private final f s;

    @NotNull
    private final kotlin.j t;

    @NotNull
    private final e u;

    @NotNull
    private final kotlin.j v;

    @NotNull
    private final kotlin.j w;
    private boolean x;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b implements d1.k {
        final /* synthetic */ TopPresenter a;

        b(TopPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void a(@Nullable String r1, int r2, @Nullable String r3, @Nullable Exception r4) {
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void b(@Nullable String r1, int r2) {
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void c(@Nullable String r1) {
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void k(@Nullable String r2, @Nullable String r3, @Nullable ChannelUser r4) {
            if (this.a.isDestroyed() == false) goto L5;
            return;
        L5:
            TopPresenter.tf(this.a, true);
            ((com.yy.hiyo.channel.base.service.m) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.service.m.class)).vh(this.a.e(), ChannelJoinStatus.VERIFYING);
            com.yy.hiyo.channel.component.topbar.g r5 = this.a.yf();
            if (r5 == null) goto L8;
            r5.j1(false);
        L8:
            ((BottomPresenter) this.a.getPresenter(BottomPresenter.class)).Ki(false);
            ChannelDetailInfo r6 = this.a.getChannel().q().x().a1();
            String r7 = null;
            if (r6 == null) goto L13;
            ChannelInfo r8 = r6.baseInfo;
            if (r8 == null) goto L13;
            Boolean r9 = Boolean.valueOf(r8.isFamily());
        L15:
            if (com.yy.appbase.extension.a.a(r9) == false) goto L17;
            com.yy.hiyo.channel.plugins.family.base.n.a.a((com.yy.hiyo.channel.plugins.family.base.n) ServiceManagerProxy.getService(com.yy.hiyo.channel.plugins.family.base.n.class), true, null, 2, null);
        L17:
            com.yy.hiyo.channel.cbase.channelhiido.a r10 = com.yy.hiyo.channel.cbase.channelhiido.a.a;
            e0 r11 = this.a.getChannel();
            EnterParam r0 = this.a.getChannel().v();
            if (r0 == null) goto L20;
            r7 = r0.joinMemberFrom;
        L20:
            if (r7 != null) goto L22;
            r7 = "0";
        L22:
            r10.B2(r11, r7);
            return;
        L13:
            r9 = null;
            goto L15
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void l(@Nullable String r1) {
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void m(@Nullable String r3) {
            if (this.a.isDestroyed() == false) goto L5;
            return;
        L5:
            TopPresenter.tf(this.a, true);
            com.yy.hiyo.channel.component.topbar.g r4 = this.a.yf();
            if (r4 == null) goto L8;
            r4.j1(false);
        L8:
            ((BottomPresenter) this.a.getPresenter(BottomPresenter.class)).Ki(false);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void n(@Nullable String r1, @Nullable String r2) {
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void o(@Nullable String r1) {
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public /* synthetic */ void p(String r1, JoinApplyRes r2) {
            e1.a(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void q(@Nullable String r1) {
        }
    }

    public static final class c implements com.yy.hiyo.channel.component.topbar.a {
        final /* synthetic */ TopPresenter a;

        c(TopPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.topbar.a
        public void a() {
            this.a.If();
            if (TopPresenter.qf(this.a) == false) goto L6;
            ((InvitePresenter) ((com.yy.hiyo.channel.cbase.context.c) this.a.getMvpContext()).getPresenter(InvitePresenter.class)).cg();
            this.a.sg(false);
            return;
        }

        @Override // com.yy.hiyo.channel.component.topbar.a
        public void b() {
            com.yy.hiyo.channel.component.topbar.a.C1373a.b(this);
        }

        @Override // com.yy.hiyo.channel.component.topbar.a
        public void c() {
            this.a.Lf();
        }

        @Override // com.yy.hiyo.channel.component.topbar.a
        public void clickBack() {
            this.a.Ef();
        }

        @Override // com.yy.hiyo.channel.component.topbar.a
        public void d() {
            this.a.Gf();
        }

        @Override // com.yy.hiyo.channel.component.topbar.a
        public void e() {
            if (TopPresenter.mf(this.a) == false) goto L5;
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "set_new_post_bubble_click"));
        L5:
            TopPresenter.sf(this.a, false);
            this.a.Jf();
        }

        @Override // com.yy.hiyo.channel.component.topbar.a
        public void f() {
            this.a.Ff();
            com.yy.hiyo.channel.cbase.channelhiido.c.a.f();
        }

        @Override // com.yy.hiyo.channel.component.topbar.a
        public void g(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "bannerIds");
            this.a.Hf(r2);
        }

        @Override // com.yy.hiyo.channel.component.topbar.a
        public void h() {
            com.yy.hiyo.channel.component.topbar.a.C1373a.l(this);
        }

        @Override // com.yy.hiyo.channel.component.topbar.a
        public void i() {
            com.yy.hiyo.channel.component.topbar.a.C1373a.k(this);
        }

        @Override // com.yy.hiyo.channel.component.topbar.a
        public void j() {
            com.yy.hiyo.channel.component.topbar.a.C1373a.c(this);
        }

        @Override // com.yy.hiyo.channel.component.topbar.a
        public void k() {
            this.a.Kf();
        }

        @Override // com.yy.hiyo.channel.component.topbar.a
        public void l() {
            com.yy.hiyo.channel.component.topbar.a.C1373a.h(this);
        }
    }

    public static final class d implements com.yy.hiyo.channel.cbase.context.pagelifecycle.b {
        final /* synthetic */ TopPresenter a;

        d(TopPresenter r1) {
            this.a = r1;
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
        public void onHidden() {
            TopPresenter.uf(this.a, false);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public void onShown() {
            TopPresenter.uf(this.a, true);
        }
    }

    public static final class e implements com.yy.appbase.degrade.c<List<UserInfo>> {
        final /* synthetic */ TopPresenter a;

        e(TopPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.degrade.c
        public void a() {
            com.yy.appbase.degrade.c.a.d(this);
        }

        @Override // com.yy.appbase.degrade.c
        public void b() {
            com.yy.appbase.degrade.c.a.e(this);
        }

        @Override // com.yy.appbase.degrade.c
        public /* bridge */ /* synthetic */ DiscardResult c(List<UserInfo> r1, float r2, int r3, int r4) {
            return j(r1, r2, r3, r4);
        }

        @Override // com.yy.appbase.degrade.c
        @Nullable
        public List<List<UserInfo>> d(@NotNull List<? extends List<UserInfo>> r1, float r2, int r3, int r4) {
            return com.yy.appbase.degrade.c.a.b(this, r1, r2, r3, r4);
        }

        @Override // com.yy.appbase.degrade.c
        public boolean e() {
            return true;
        }

        @Override // com.yy.appbase.degrade.c
        public /* bridge */ /* synthetic */ boolean f(List<UserInfo> r1) {
            return h(r1);
        }

        @Override // com.yy.appbase.degrade.c
        public /* bridge */ /* synthetic */ void g(List<UserInfo> r1) {
            i(r1);
        }

        public boolean h(@Nullable List<UserInfo> r1) {
            return false;
        }

        public void i(@Nullable List<UserInfo> r2) {
            if (this.a.Jd() == false) goto L8;
            com.yy.hiyo.channel.component.topbar.g r0 = this.a.yf();
            if (r0 == null) goto L9;
            r0.setOnlinePeopleDisplay(r2);
            return;
        L9:
            return;
        }

        @NotNull
        public DiscardResult j(@Nullable List<UserInfo> r1, float r2, int r3, int r4) {
            return com.yy.appbase.degrade.c.a.c(this, r1, r2, r3, r4);
        }
    }

    public static final class f implements com.yy.appbase.degrade.c<Long> {
        final /* synthetic */ TopPresenter a;

        f(TopPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.degrade.c
        public void a() {
            com.yy.appbase.degrade.c.a.d(this);
        }

        @Override // com.yy.appbase.degrade.c
        public void b() {
            com.yy.appbase.degrade.c.a.e(this);
        }

        @Override // com.yy.appbase.degrade.c
        public /* bridge */ /* synthetic */ DiscardResult c(Long r7, float r8, int r9, int r10) {
            return j(r7.longValue(), r8, r9, r10);
        }

        @Override // com.yy.appbase.degrade.c
        @Nullable
        public List<Long> d(@NotNull List<? extends Long> r1, float r2, int r3, int r4) {
            return com.yy.appbase.degrade.c.a.b(this, r1, r2, r3, r4);
        }

        @Override // com.yy.appbase.degrade.c
        public boolean e() {
            return true;
        }

        @Override // com.yy.appbase.degrade.c
        public /* bridge */ /* synthetic */ boolean f(Long r3) {
            return h(r3.longValue());
        }

        @Override // com.yy.appbase.degrade.c
        public /* bridge */ /* synthetic */ void g(Long r3) {
            i(r3.longValue());
        }

        public boolean h(long r1) {
            return false;
        }

        public void i(long r2) {
            com.yy.hiyo.channel.component.topbar.g r0 = this.a.yf();
            if (r0 == null) goto L6;
            r0.setOnlinePeople(r2);
            return;
        }

        @NotNull
        public DiscardResult j(long r1, float r3, int r4, int r5) {
            return com.yy.appbase.degrade.c.a.c(this, Long.valueOf(r1), r3, r4, r5);
        }
    }

    public static final class g implements com.yy.appbase.callback.b<q> {
        final /* synthetic */ TopPresenter a;

        g(TopPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(q r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            com.yy.hiyo.channel.component.topbar.g r4 = this.a.yf();
            if (r4 == null) goto L6;
            r4.Y9(false);
            return;
        }

        public void a(@Nullable q r4, @NotNull Object... r5) {
            Intrinsics.checkNotNullParameter(r5, "ext");
            com.yy.hiyo.channel.component.topbar.g r6 = this.a.yf();
            if (r6 == null) goto L11;
            boolean r0 = true;
            if (r4 != null) goto L7;
        L9:
            r0 = false;
        L10:
            r6.Y9(r0);
            goto L11
        L7:
            if (r4.f() != true) goto L9;
        L11:
            TopPresenter r7 = this.a;
            if (r4 == null) goto L14;
            Boolean r8 = Boolean.valueOf(r4.f());
        L15:
            TopPresenter.rf(r7, com.yy.appbase.extension.a.a(r8));
            return;
        L14:
            r8 = null;
            goto L15
        }
    }

    static {
        y = new a(null);
    }

    public TopPresenter() {
        this.m = true;
        this.o = new i(this);
        this.p = new c(this);
        this.q = new j(this);
        this.r = new d(this);
        this.s = new f(this);
        this.t = kotlin.k.b(new TopPresenter$sceneOptLimiter$2(this));
        this.u = new e(this);
        this.v = kotlin.k.b(new TopPresenter$onlineDisplayOptLimiter$2(this));
        this.w = kotlin.k.b(TopPresenter$drawerStatusCallback$2.INSTANCE);
    }

    private final com.yy.appbase.degrade.b<List<UserInfo>> Af() {
        return (com.yy.appbase.degrade.b) this.v.getValue();
    }

    private final com.yy.appbase.degrade.b<Long> Bf() {
        return (com.yy.appbase.degrade.b) this.t.getValue();
    }

    private final void Nf() {
        d1 r0 = getChannel().t3();
        if (r0 != null) goto L5;
    L7:
        boolean r1 = false;
    L8:
        if (r1 == false) goto L18;
        d1 r2 = getChannel().t3();
        if (r2 != null) goto L12;
    L14:
        boolean r3 = false;
    L15:
        if (r3 == false) goto L18;
        return;
    L12:
        if (r2.N() == true) goto L14;
        r3 = true;
    L18:
        if (com.yy.base.utils.d1.g("key_channel_show_new_bg_point", true) == false) goto L21;
        mg(false);
        com.yy.base.utils.d1.u("key_channel_show_new_bg_point", false);
        return;
    L21:
        return;
    L5:
        if (r0.S1() == true) goto L7;
        r1 = true;
        goto L8
    }

    private static final Point Pf(TopPresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        com.yy.hiyo.channel.component.topbar.g r2 = r1.h;
        if (r2 == null) goto L6;
        Intrinsics.e(r2);
        return r2.getRoomNumberPoint();
    L6:
        return new Point(-1, -1);
    }

    private final void Qf() {
        ((com.yy.hiyo.channel.plugins.family.base.n) ServiceManagerProxy.getService(com.yy.hiyo.channel.plugins.family.base.n.class)).Jv(new TopPresenter$initFamilyExternalBannerInfo$1(this));
    }

    private final void Rf() {
        d1 r0 = getChannel().t3();
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == false) goto L17;
        d1 r3 = getChannel().t3();
        if (r3 != null) goto L12;
    L14:
        r1 = false;
    L15:
        if (r1 == false) goto L17;
        return;
    L12:
        if (r3.N() == true) goto L14;
    L17:
        u.X(new h(this), 1000);
        return;
    L5:
        if (r0.S1() == true) goto L7;
        r2 = true;
        goto L8
    }

    private static final void Sf(TopPresenter r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (com.yy.base.utils.d1.g("key_channel_show_new_bg_point", false) == false) goto L5;
        r2.mg(true);
    L7:
        if (com.yy.base.utils.d1.g("key_channel_new_background_guide", false) == false) goto L12;
        com.yy.hiyo.channel.component.topbar.g r3 = r2.h;
        if (r3 == null) goto L13;
        r3.y9();
        return;
    L13:
        return;
    L12:
        return;
    L5:
        r2.mg(false);
        goto L7
    }

    private final boolean Vf() {
        if (((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).Eb(IVideoLinkMicPresenter.class) == true) goto L5;
    L7:
        return false;
    L5:
        if (((IVideoLinkMicPresenter) getPresenter(IVideoLinkMicPresenter.class)).mf() == false) goto L7;
        return true;
    }

    private final boolean Wf() {
        if (((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).Eb(ILunMicPresenter.class) == true) goto L5;
    L7:
        return false;
    L5:
        if (((ILunMicPresenter) getPresenter(ILunMicPresenter.class)).lf() == false) goto L7;
        return true;
    }

    private static final void bg(TopPresenter r1, String r2, com.yy.hiyo.channel.base.bean.q r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r3.b != com.yy.hiyo.channel.base.bean.q.b.O) goto L6;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "set_new_post_bubble_show"));
        r1.k = true;
        r1.mg(true);
        return;
    }

    public static /* synthetic */ void jf(TopPresenter r0, String r1, com.yy.hiyo.channel.base.bean.q r2) {
        bg(r0, r1, r2);
    }

    public static /* synthetic */ void kf(TopPresenter r0) {
        Sf(r0);
    }

    public static /* synthetic */ Point lf(TopPresenter r0) {
        return Pf(r0);
    }

    public static final /* synthetic */ boolean mf(TopPresenter r0) {
        return r0.k;
    }

    public static final /* synthetic */ e nf(TopPresenter r0) {
        return r0.u;
    }

    public static final /* synthetic */ f pf(TopPresenter r0) {
        return r0.s;
    }

    public static final /* synthetic */ boolean qf(TopPresenter r0) {
        return r0.x;
    }

    public static final /* synthetic */ void rf(TopPresenter r0, boolean r1) {
        r0.n = r1;
    }

    public static final /* synthetic */ void sf(TopPresenter r0, boolean r1) {
        r0.k = r1;
    }

    public static final /* synthetic */ void tf(TopPresenter r0, boolean r1) {
        r0.j = r1;
    }

    private final void tg() {
        ((com.yy.hiyo.channel.plugins.family.base.n) ServiceManagerProxy.getService(com.yy.hiyo.channel.plugins.family.base.n.class)).Kj(getChannel().getOwnerUid(), new g(this));
    }

    public static final /* synthetic */ void uf(TopPresenter r0, boolean r1) {
        r0.l = r1;
    }

    private final com.yy.base.callback.a<Integer> wf() {
        return (com.yy.base.callback.a) this.w.getValue();
    }

    private final void wg(boolean r2) {
        com.yy.hiyo.channel.component.topbar.g r0 = this.h;
        if (r0 == null) goto L6;
        r0.setLockView(r2 ? 1 : 0);
        return;
    }

    private final void yg(boolean r2) {
        com.yy.hiyo.channel.component.topbar.g r0 = this.h;
        if (r0 == null) goto L6;
        r0.setPrivateView(r2 ? 1 : 0);
        return;
    }

    public boolean C8() {
        if (getChannel().t3().d4() != 15) goto L5;
        return true;
    L5:
        return false;
    }

    @NotNull
    protected com.yy.hiyo.channel.component.topbar.g Cf() {
        FragmentActivity r1 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext.context");
        return new TopView(r1);
    }

    @NotNull
    public com.yy.hiyo.channel.cbase.tools.a Df() {
        return this.q;
    }

    public void Ef() {
        com.yy.hiyo.channel.component.topbar.f r0 = this.i;
        if (r0 == null) goto L8;
        if (r0 != null) goto L6;
        Intrinsics.x("mActionListener");
        r0 = null;
    L6:
        r0.clickBack();
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        com.yy.hiyo.channel.cbase.context.pagelifecycle.c r4 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).E5();
        if (r4 == null) goto L5;
        r4.G4(this.r);
    L5:
        ng(true);
    }

    protected void Ff() {
    }

    protected void Gf() {
        Yf();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.base.service.y.b
    public void Hc(@NotNull String r2, long r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CHANNEL_ID);
        Bf().a(Long.valueOf(r3), 0);
    }

    protected void Hf(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "bannerIds");
        com.yy.hiyo.channel.component.topbar.f r0 = this.i;
        if (r0 == null) goto L7;
        if (r0 != null) goto L6;
        Intrinsics.x("mActionListener");
        r0 = null;
    L6:
        r0.g(r2);
    L7:
        ((com.yy.hiyo.channel.plugins.family.base.n) ServiceManagerProxy.getService(com.yy.hiyo.channel.plugins.family.base.n.class)).A6(r2);
        com.yy.hiyo.channel.component.topbar.g r3 = this.h;
        if (r3 == null) goto L10;
        r3.Qb(R.drawable.icon_family_top);
    L10:
        cg();
    }

    protected void If() {
        rg();
    }

    @Override // com.yy.hiyo.channel.component.topbar.e
    public boolean Jd() {
        if (B() != 10) goto L5;
    L20:
        return true;
    L5:
        if (B() == 11) goto L20;
        if (B() == 12) goto L20;
        if (B() == 13) goto L20;
        if (B() == 21) goto L20;
        if (B() == 22) goto L20;
        if (B() == 101) goto L20;
        if (B() == 400) goto L20;
        return false;
    }

    public void Jf() {
        if (com.yy.appbase.extension.a.a(Boolean.valueOf(bf().t())) == true) goto L5;
        return;
    L5:
        mg(false);
        ag();
        Nf();
        com.yy.hiyo.channel.cbase.channelhiido.a.a.w();
        ((BottomPresenter) getPresenter(BottomPresenter.class)).Jh();
    }

    protected void Kf() {
        ((NoticePresenter) getPresenter(NoticePresenter.class)).vf();
    }

    protected void Lf() {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        Tf();
    }

    public void Mf() {
        com.yy.hiyo.channel.component.topbar.g r0 = this.h;
        if (r0 == null) goto L6;
        r0.hideBackBtn();
        return;
    }

    public boolean N() {
        d1 r0 = getChannel().t3();
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.N() != true) goto L7;
        return true;
    }

    public final void Of() {
        com.yy.hiyo.channel.component.topbar.g r0 = this.h;
        if (r0 == null) goto L6;
        r0.b2();
        return;
    }

    public void Tf() {
        if (Ze().baseInfo.isPrivate == true) goto L5;
    L10:
        ((InvitePresenter) getPresenter(InvitePresenter.class)).Tf(InvitePanelFrom.NONE, null);
        com.yy.hiyo.channel.cbase.channelhiido.a r0 = com.yy.hiyo.channel.cbase.channelhiido.a.a;
        String r2 = "2";
        if (ChannelDefine.b(B()) == false) goto L13;
        String r1 = "2";
    L15:
        if (ChannelDefine.b(B()) == false) goto L17;
        r2 = "1";
    L17:
        r0.Y4(r1, r2);
        return;
    L13:
        r1 = "1";
        goto L15
    L5:
        if (getChannel().t3().d4() > 5) goto L10;
        if (Ze().baseInfo.isAmongUs() == true) goto L10;
        ToastUtils.k(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext(), R.string.tips_channel_share_private, 0);
    }

    protected final boolean Uf(int r3) {
        if (r3 != 1) goto L5;
        return true;
    L5:
        if (r3 == (-1)) goto L10;
        return false;
    L10:
        return true;
    }

    protected final boolean Xf(int r2) {
        boolean r0 = getChannel().x().Nd();
        boolean r3 = Uf(r2);
        if (r0 == true) goto L6;
        if (r3 == false) goto L6;
        return true;
    L6:
        return false;
    }

    public void Yf() {
        Zf("");
    }

    public void Zf(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "reason");
        if (this.j == false) goto L5;
        return;
    L5:
        ChannelInfo r0 = Ze().baseInfo;
        boolean r1 = true;
        if (r0 != null) goto L8;
    L10:
        boolean r2 = false;
    L11:
        if (r2 == false) goto L13;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "member_join_click").p("group_type", "2"));
    L28:
        d1 r3 = getChannel().t3();
        if (r3 == null) goto L32;
        r3.i2(x.a.a(getChannel().v()), "", r5, new b(this));
        return;
    L32:
        return;
    L13:
        EnterParam r4 = getChannel().v();
        if (r4 != null) goto L16;
    L18:
        boolean r6 = false;
    L19:
        if (r6 == true) goto L27;
        EnterParam r7 = getChannel().v();
        if (r7 != null) goto L23;
    L25:
        r1 = false;
    L26:
        if (r1 == false) goto L28;
    L23:
        if (r7.entry != 31) goto L25;
    L27:
        com.yy.hiyo.channel.cbase.channelhiido.a.a.C2("6");
        goto L28
    L16:
        if (r4.entry != 30) goto L18;
        r6 = true;
        goto L19
    L8:
        if (r0.isCrawler() != true) goto L10;
        r2 = true;
        goto L11
    }

    public void ag() {
        int r0 = getChannel().R2().yf().mode;
        boolean r1 = ((LBSPresenter) getPresenter(LBSPresenter.class)).vf();
        Message r2 = Message.obtain();
        r2.what = com.yy.appbase.a.d.m;
        Bundle r3 = new Bundle();
        r3.putString("currentGroupId", getChannel().e());
        ChannelInfo r4 = getChannel().t().baseInfo;
        if (r4 == null) goto L7;
        ThemeItemBean r5 = r4.theme;
        if (r5 == null) goto L7;
        int r6 = r5.getThemeId();
    L8:
        r3.putInt("backgroundId", r6);
        r3.putInt("channelCurMode", r0);
        r3.putInt("channelCurMode", r0);
        r3.putBoolean("isRadioPk", Vf());
        ChannelDetailInfo r7 = getChannel().x().a1();
        if (r7 == null) goto L13;
        ChannelInfo r8 = r7.baseInfo;
        if (r8 == null) goto L13;
        Boolean r9 = Boolean.valueOf(r8.isLoopMicRoom());
    L14:
        r3.putBoolean("isLoopMicRoom", com.yy.appbase.extension.a.a(r9));
        r3.putBoolean("isRadioLunMic", Wf());
        ChannelInfo r10 = getChannel().t().baseInfo;
        if (r10 == null) goto L17;
        int r11 = r10.version;
    L18:
        r3.putInt("channelVersion", r11);
        r3.putBoolean("show_lbs_notice", r1);
        r2.setData(r3);
        v.r().v(r2);
        return;
    L17:
        r11 = 1;
    L13:
        r9 = null;
    L7:
        r6 = 0;
        goto L8
    }

    protected void cg() {
        if (getChannel().x().z0() == false) goto L5;
        int r0 = R.drawable.ico_top_new_more;
    L6:
        dg(r0);
        return;
    L5:
        r0 = R.drawable.ico_top_more;
        goto L6
    }

    @Override // com.yy.hiyo.channel.component.topbar.e
    public void d3(boolean r2) {
        ((ChannelTLCornerActPresenter) getPresenter(ChannelTLCornerActPresenter.class)).zf(r2);
    }

    protected void dg(@DrawableRes int r2) {
        com.yy.hiyo.channel.component.topbar.g r0 = this.h;
        if (r0 == null) goto L6;
        r0.N1(r2);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.base.service.y.b
    public void e4(@Nullable String r2, @Nullable List<UserInfo> r3) {
        if (Jd() == false) goto L6;
        Af().a(r3, 0);
        return;
    }

    public final void eg() {
        EnterParam r0 = getChannel().v();
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == true) goto L18;
        EnterParam r3 = getChannel().v();
        if (r3 != null) goto L12;
    L14:
        r1 = false;
    L15:
        if (r1 == true) goto L18;
        com.yy.hiyo.channel.cbase.channelhiido.a.a.D2(getChannel());
        return;
    L12:
        if (r3.entry != 31) goto L14;
    L18:
        com.yy.hiyo.channel.cbase.channelhiido.a.a.E2("6");
        return;
    L5:
        if (r0.entry != 30) goto L7;
        r2 = true;
        goto L8
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void fg(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "container");
        if ((r2 instanceof TopView) == false) goto L6;
        com.yy.hiyo.channel.cbase.utils.a.a(r2.getClass());
        com.yy.hiyo.channel.component.topbar.g r3 = (com.yy.hiyo.channel.component.topbar.g) r2;
        this.h = r3;
        r3.setViewVisible(true);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.base.service.y.b
    public void g5(@NotNull String r2, @Nullable ChannelDetailInfo r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CHANNEL_ID);
        com.yy.hiyo.channel.component.topbar.g r4 = this.h;
        if (r4 == null) goto L10;
        if (r3 == null) goto L8;
        ChannelInfo r0 = r3.baseInfo;
        if (r0 == null) goto L8;
        String r1 = r0.name;
    L9:
        r4.setRoomName(r1);
    L8:
        r1 = null;
    L10:
        boolean r5 = false;
        if (r3 == null) goto L15;
        ChannelInfo r6 = r3.baseInfo;
        if (r6 == null) goto L15;
        boolean r7 = r6.isLock();
    L16:
        wg(r7);
        if (r3 == null) goto L21;
        ChannelInfo r8 = r3.baseInfo;
        if (r8 == null) goto L21;
        r5 = r8.isPrivate;
    L21:
        yg(r5);
        return;
    L15:
        r7 = false;
        goto L16
    }

    @Override // com.yy.hiyo.channel.component.topbar.e
    public boolean g8() {
        return getChannel().x().z0();
    }

    @Override // com.yy.hiyo.channel.component.topbar.e
    @NotNull
    public String getRoomId() {
        String r0 = getChannel().e();
        Intrinsics.checkNotNullExpressionValue(r0, "channel.channelId");
        return r0;
    }

    public void gg(boolean r1) {
        com.yy.hiyo.channel.component.topbar.e.a.a(this, r1);
    }

    public final void hg(@NotNull com.yy.hiyo.channel.component.topbar.f r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.i = r2;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.mo751if(r2);
        z.i().p(com.yy.appbase.notify.a.N, this);
        c0 r3 = ServiceManagerProxy.d();
        Intrinsics.e(r3);
        com.hgrouter.service.b r4 = r3.U(com.yy.hiyo.channel.base.l.class);
        Intrinsics.e(r4);
        ((com.yy.hiyo.channel.base.l) r4).Cb(this.o);
    }

    public void ig(@Nullable String r2) {
        com.yy.hiyo.channel.component.topbar.g r0 = this.h;
        if (r0 == null) goto L6;
        r0.setBg(r2);
        return;
    }

    protected void initView() {
        com.yy.hiyo.channel.component.topbar.g r0 = this.h;
        ArrayList<UserInfo> r1 = null;
        if (r0 == null) goto L9;
        ChannelInfo r2 = Ze().baseInfo;
        if (r2 == null) goto L7;
        String r3 = r2.name;
    L8:
        r0.setRoomName(r3);
        goto L9
    L7:
        r3 = null;
    L9:
        boolean r4 = false;
        if (Jd() == false) goto L25;
        ChannelDynamicInfo r5 = Ze().dynamicInfo;
        if (r5 == null) goto L18;
        ArrayList<UserInfo> r6 = r5.list;
        if (r6 == null) goto L18;
        if (r6.isEmpty() != true) goto L18;
        boolean r7 = true;
    L19:
        if (r7 == false) goto L22;
        UserInfo r8 = new UserInfo.Builder().avatar(((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n()).avatar).build();
        r1 = new ArrayList();
        Intrinsics.checkNotNullExpressionValue(r8, "meUserInfo");
        r1.add(r8);
        com.yy.appbase.degrade.b<List<UserInfo>> r9 = Af();
    L21:
        r9.a(r1, 0);
        goto L25
    L22:
        r9 = Af();
        ChannelDynamicInfo r10 = Ze().dynamicInfo;
        if (r10 == null) goto L21;
        r1 = r10.list;
    L18:
        r7 = false;
    L25:
        com.yy.appbase.degrade.b<Long> r11 = Bf();
        ChannelDynamicInfo r12 = Ze().dynamicInfo;
        if (r12 == null) goto L28;
        long r13 = r12.onlines;
    L29:
        r11.a(Long.valueOf(r13), 0);
        ChannelInfo r14 = Ze().baseInfo;
        if (r14 == null) goto L32;
        boolean r15 = r14.isLock();
    L33:
        wg(r15);
        ug(getChannel().t3().d4());
        ChannelInfo r16 = Ze().baseInfo;
        if (r16 == null) goto L36;
        r4 = r16.isPrivate;
    L36:
        yg(r4);
        Rf();
        com.yy.hiyo.channel.component.topbar.g r17 = this.h;
        if (r17 == null) goto L39;
        r17.Oa(!getChannel().x().Nd());
    L39:
        xg();
        Qf();
        return;
    L32:
        r15 = false;
        goto L33
    L28:
        r13 = 0;
        goto L29
    }

    public void jg(boolean r2, @Nullable String r3) {
        com.yy.hiyo.channel.component.topbar.g r0 = this.h;
        if (r0 == null) goto L6;
        r0.V4(r2, r3);
        return;
    }

    protected final void kg(@Nullable com.yy.hiyo.channel.component.topbar.g r1) {
        this.h = r1;
    }

    protected void lg(boolean r2) {
        com.yy.hiyo.channel.component.topbar.g r0 = this.h;
        if (r0 == null) goto L6;
        r0.setShowLBSPoint(r2);
        return;
    }

    protected void mg(boolean r2) {
        com.yy.hiyo.channel.component.topbar.g r0 = this.h;
        if (r0 == null) goto L6;
        r0.setShowNewBgPoint(r2);
        return;
    }

    public void ng(boolean r2) {
        com.yy.hiyo.channel.component.topbar.g r0 = this.h;
        if (r0 == null) goto L6;
        r0.setViewVisible(r2);
        return;
    }

    @Override // com.yy.framework.core.t
    public void notify(@NotNull y r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.NOTIFICATION);
        if (r2.a != com.yy.appbase.notify.a.N) goto L6;
        Lf();
        return;
    }

    public void og(@NotNull String r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "svgaUrl");
        com.yy.hiyo.channel.component.topbar.g r0 = this.h;
        if (r0 == null) goto L6;
        r0.jb(r2, r3);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        this.j = false;
        Bf().destroy();
        Af().destroy();
        com.yy.hiyo.channel.component.topbar.g r0 = this.h;
        if (r0 == null) goto L6;
        r0.setOnViewClickListener(null);
    L6:
        if (ff() == false) goto L13;
        com.yy.hiyo.channel.component.topbar.g r1 = this.h;
        if ((r1 instanceof TopView) == false) goto L10;
        TopView r2 = (TopView) r1;
    L11:
        if (r2 == null) goto L13;
        r2.ec();
        goto L13
    L10:
        r2 = null;
    L13:
        c0 r3 = ServiceManagerProxy.d();
        Intrinsics.e(r3);
        com.hgrouter.service.b r4 = r3.U(com.yy.hiyo.channel.base.l.class);
        Intrinsics.e(r4);
        ((com.yy.hiyo.channel.base.l) r4).Fl(this.o);
        z.i().t(com.yy.appbase.notify.a.N, this);
        super.onDestroy();
        com.yy.hiyo.channel.cbase.context.pagelifecycle.c r5 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).E5();
        if (r5 == null) goto L16;
        r5.t6(this.r);
    L16:
        this.h = null;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.base.service.d1.m
    public void onMyRoleChanged(@Nullable String r3, int r4) {
        super.onMyRoleChanged(r3, r4);
        if (Uf(r4) == true) goto L6;
        if (r3 == null) goto L6;
        ((com.yy.hiyo.channel.base.service.m) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.service.m.class)).vh(r3, ChannelJoinStatus.JOINED);
    L6:
        ug(r4);
    }

    public final void pg() {
        d1 r0 = getChannel().t3();
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == false) goto L17;
        d1 r3 = getChannel().t3();
        if (r3 != null) goto L12;
    L14:
        r1 = false;
    L15:
        if (r1 == false) goto L17;
        return;
    L12:
        if (r3.N() == true) goto L14;
    L17:
        com.yy.hiyo.channel.component.topbar.g r4 = this.h;
        if (r4 == null) goto L21;
        r4.y9();
        return;
    L21:
        return;
    L5:
        if (r0.S1() == true) goto L7;
        r2 = true;
        goto L8
    }

    public final void qg() {
        d1 r0 = getChannel().t3();
        boolean r2 = false;
        if (r0 != null) goto L5;
    L7:
        boolean r1 = false;
    L8:
        if (r1 == false) goto L16;
        d1 r3 = getChannel().t3();
        if (r3 != null) goto L12;
    L14:
        if (r2 == false) goto L16;
        return;
    L12:
        if (r3.N() == true) goto L14;
        r2 = true;
    L16:
        mg(true);
        return;
    L5:
        if (r0.S1() == true) goto L7;
        r1 = true;
        goto L8
    }

    public void rg() {
        ((InvitePresenter) ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getPresenter(InvitePresenter.class)).ag();
        if (getChannel().T2().Fa(com.yy.appbase.account.b.n()) == true) goto L5;
        String r0 = "3";
    L9:
        RoomTrack.INSTANCE.onVoiceRoomClickPeoloeNum(getRoomId(), r0);
        return;
    L5:
        if (C8() == false) goto L7;
        r0 = "1";
        goto L9
    L7:
        r0 = "2";
        goto L9
    }

    public final void sg(boolean r2) {
        if (Jd() == true) goto L8;
        this.x = r2;
        com.yy.hiyo.channel.component.topbar.g r0 = this.h;
        if (r0 == null) goto L9;
        r0.k9(r2);
        return;
    L9:
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r4) {
        Intrinsics.checkNotNullParameter(r4, "container");
        if ((r4 instanceof YYPlaceHolderView) == false) goto L6;
        com.yy.hiyo.channel.component.topbar.g r0 = Cf();
        this.h = r0;
        Intrinsics.f(r0, "null cannot be cast to non-null type android.view.ViewGroup");
        ((YYPlaceHolderView) r4).c((ViewGroup) r0);
        Object r5 = this.h;
        Intrinsics.f(r5, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup r6 = (ViewGroup) r5;
        StatusBarManager r1 = StatusBarManager.INSTANCE;
        Context r2 = r6.getContext();
        Intrinsics.f(r2, "null cannot be cast to non-null type android.app.Activity");
        r1.offsetView((Activity) r2, r6, ef());
    L9:
        com.yy.hiyo.channel.component.topbar.g r7 = this.h;
        Intrinsics.e(r7);
        r7.setPresenter(this);
        tg();
        com.yy.hiyo.channel.component.topbar.g r8 = this.h;
        Intrinsics.e(r8);
        r8.setOnViewClickListener(this.p);
        initView();
        ((ProxyPresenter) getPresenter(ProxyPresenter.class)).qf().Te(wf());
        return;
    L6:
        if (ff() == true) goto L8;
        return;
    L8:
        fg(r4);
        goto L9
    }

    protected final void ug(int r2) {
        if (Xf(r2) == true) goto L5;
    L9:
        com.yy.hiyo.channel.component.topbar.g r3 = this.h;
        if (r3 == null) goto L15;
        int r0 = 0;
    L12:
        r3.setJoinView(r0);
        return;
    L15:
        return;
    L5:
        if (this.m == false) goto L9;
        r3 = this.h;
        if (r3 == null) goto L14;
        r0 = 1;
        goto L12
    }

    public final void vf(boolean r2) {
        this.m = r2;
        com.yy.hiyo.channel.component.topbar.g r0 = this.h;
        if (r0 == null) goto L6;
        r0.setJoinView(r2 ? 1 : 0);
        return;
    }

    public void vg(boolean r1) {
        lg(r1);
    }

    @NotNull
    protected final com.yy.hiyo.channel.component.topbar.a xf() {
        return this.p;
    }

    public final void xg() {
        String r1 = ((NoticePresenter) getPresenter(NoticePresenter.class)).sf();
        boolean r2 = ((NoticePresenter) getPresenter(NoticePresenter.class)).xf();
        boolean r3 = getChannel().x().z0();
        com.yy.hiyo.channel.component.topbar.g r4 = this.h;
        View r5 = null;
        if (r4 == null) goto L7;
        View r6 = r4.getNoticeView();
        if (r6 == null) goto L7;
        Integer r7 = Integer.valueOf(r6.getVisibility());
    L8:
        com.yy.hiyo.channel.component.topbar.g r8 = this.h;
        if (r8 == null) goto L17;
        if (r3 == true) goto L12;
    L15:
        boolean r9 = false;
    L16:
        r8.J4(r9);
        goto L17
    L12:
        if (CommonExtensionsKt.k(r1) == true) goto L14;
        if (r2 == false) goto L15;
    L14:
        r9 = true;
    L17:
        com.yy.hiyo.channel.component.topbar.g r10 = this.h;
        if (r10 == null) goto L22;
        View r11 = r10.getNoticeView();
        if (r11 == null) goto L22;
        Integer r12 = Integer.valueOf(r11.getVisibility());
    L24:
        if (Intrinsics.c(r7, r12) == true) goto L30;
        if (r12 == null) goto L30;
        if (r12.intValue() != 0) goto L30;
        com.yy.hiyo.channel.cbase.channelhiido.a.a.X2();
    L30:
        if (r3 == true) goto L32;
        return;
    L32:
        if (((NoticePresenter) getPresenter(NoticePresenter.class)).n != null) goto L39;
        NoticePresenter r0 = (NoticePresenter) getPresenter(NoticePresenter.class);
        com.yy.hiyo.channel.component.topbar.g r13 = this.h;
        if (r13 == null) goto L36;
        r5 = r13.getNoticeView();
    L36:
        r0.n = r5;
        return;
    L39:
        return;
    L22:
        r12 = null;
    L7:
        r7 = null;
        goto L8
    }

    @Nullable
    protected final com.yy.hiyo.channel.component.topbar.g yf() {
        return this.h;
    }

    @Nullable
    public final YYPlaceHolderView zf() {
        com.yy.hiyo.channel.component.topbar.g r0 = this.h;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.getNoticeHolder();
    }
}
