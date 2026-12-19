package com.yy.hiyo.channel.component.setting.page;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.widget.Group;
import biz.ChannelCarouselType;
import com.duowan.hiyo.soloshow.base.SoloSceneType;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.appbase.unifyconfig.config.lb;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.ThemeItemBean;
import com.yy.hiyo.channel.base.widget.LoopMicLabelView;
import com.yy.hiyo.channel.databinding.b5;
import com.yy.weight.YYPlaceHolderView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class s3 extends CommonStatusLayout {

    @NotNull
    private final com.yy.hiyo.channel.component.setting.callback.u a;

    @NotNull
    private final b5 b;

    @Nullable
    private ChannelInfo c;
    private int d;

    public s3(@NotNull Context r4, @NotNull com.yy.hiyo.channel.component.setting.callback.u r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "uiCallback");
        super(r4);
        this.a = r5;
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        b5 r7 = b5.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…mProfileBinding::inflate)");
        this.b = r7;
        dd();
        initView();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = b5.c(r8, this, true);
        goto L7
    }

    public static /* synthetic */ void Ac(s3 r0, View r1) {
        zd(r0, r1);
    }

    public static /* synthetic */ void Bc(s3 r0, View r1) {
        id(r0, r1);
    }

    private static final void Bd(s3 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.OG();
    }

    public static /* synthetic */ void Cc(s3 r0, View r1) {
        qd(r0, r1);
    }

    private static final void Cd(s3 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.Hc();
    }

    private static final void Dd(s3 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.s6();
    }

    public static /* synthetic */ void Ec(s3 r0, View r1) {
        yd(r0, r1);
    }

    public static /* synthetic */ void Fc(s3 r0, View r1) {
        Ld(r0, r1);
    }

    private static final void Fd(s3 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.Z();
    }

    private static final void Gd(s3 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.Df();
    }

    public static /* synthetic */ void Ic(s3 r0, View r1) {
        Cd(r0, r1);
    }

    public static /* synthetic */ void Jc(s3 r0, View r1) {
        xd(r0, r1);
    }

    public static /* synthetic */ void Kc(s3 r0, ChannelInfo r1, View r2) {
        cd(r0, r1, r2);
    }

    private static final void Kd(s3 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.bE();
    }

    private static final void Ld(s3 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.Wy();
    }

    public static /* synthetic */ void Mc(s3 r0, View r1) {
        pd(r0, r1);
    }

    private static final void Md(s3 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.w0();
    }

    public static /* synthetic */ void Nc(s3 r0, View r1) {
        gd(r0, r1);
    }

    public static /* synthetic */ void Oc(s3 r0, View r1) {
        Gd(r0, r1);
    }

    public static /* synthetic */ void Sc(s3 r0, View r1) {
        hd(r0, r1);
    }

    public static /* synthetic */ void Tc(s3 r0, View r1) {
        sd(r0, r1);
    }

    public static /* synthetic */ void Uc(s3 r0, View r1) {
        od(r0, r1);
    }

    private final void Ud() {
        if (this.c != null) goto L5;
        return;
    L5:
        if (this.a.getMyRole() == (-1)) goto L26;
        ChannelInfo r0 = this.c;
        Intrinsics.e(r0);
        int r2 = 0;
        if (r0.carouselType == ChannelCarouselType.CCT_NONE.getValue()) goto L10;
        boolean r1 = true;
    L11:
        YYRelativeLayout r3 = this.b.X;
        if (r1 == true) goto L14;
    L18:
        r2 = 8;
    L19:
        r3.setVisibility(r2);
        LoopMicLabelView r4 = this.b.l0;
        ChannelInfo r5 = this.c;
        Intrinsics.e(r5);
        r4.setCarouselFlag(r5.carouselType);
        this.b.d.setEnabled(!r1);
        YYTextView r6 = this.b.f;
        if (r1 == false) goto L22;
        int r7 = R.color.color_c8c8c8;
    L23:
        r6.setTextColor(com.yy.base.utils.x0.b(r7));
        return;
    L22:
        r7 = R.color.color_1b1b1b;
        goto L23
    L14:
        if (this.a.getMyRole() == 10) goto L19;
        if (this.a.getMyRole() != 15) goto L18;
    L10:
        r1 = false;
        goto L11
    }

    public static /* synthetic */ void Vc(s3 r0, View r1) {
        wd(r0, r1);
    }

    public static /* synthetic */ void Xd(s3 r0, boolean r1, boolean r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = true;
    L5:
        r0.Wd(r1, r2);
    }

    private final void Yc() {
        com.yy.appbase.service.c0 r0 = ServiceManagerProxy.d();
        final com.yy.hiyo.channel.base.service.j r1 = null;
        String r2 = null;
        r1 = null;
        if (r0 == null) goto L10;
        com.yy.hiyo.channel.base.l r3 = (com.yy.hiyo.channel.base.l) r0.U(com.yy.hiyo.channel.base.l.class);
        if (r3 == null) goto L10;
        ChannelInfo r4 = this.c;
        if (r4 == null) goto L9;
        r2 = r4.getChannelId();
    L9:
        r1 = r3.tm(r2);
    L10:
        if (r1 == null) goto L15;
        com.yy.hiyo.channel.base.service.w r5 = r1.Q();
        if (r5 == null) goto L16;
        r5.K3(new j3(this, r1));
        return;
    L16:
        return;
    }

    private static final void ad(s3 r4, com.yy.hiyo.channel.base.service.j r5, com.yy.hiyo.channel.base.bean.k r6) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        YYLinearLayout r7 = r4.b.D;
        boolean r0 = true;
        int r1 = 0;
        if (r6 != null) goto L5;
    L7:
        r0 = false;
    L9:
        if (r0 == true) goto L11;
    L15:
        r1 = 8;
    L16:
        r7.setVisibility(r1);
        return;
    L11:
        if (r5.t3().O(com.yy.appbase.account.b.n()) == true) goto L16;
        if (r5.t3().J() == false) goto L15;
    L5:
        if (r6.a() != 1) goto L7;
        goto L7
    }

    private static final void cd(s3 r0, ChannelInfo r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$info");
        com.yy.hiyo.channel.component.setting.callback.u r3 = r0.a;
        String r4 = r1.cvid;
        Intrinsics.checkNotNullExpressionValue(r4, "info.cvid");
        r3.Ws(r4);
    }

    private final void dd() {
        this.b.k0.C3(R.drawable.icon_nav_back, new g3(this));
        this.b.k0.D3(R.drawable.tittle_icon_share, new h3(this));
    }

    private static final void ed(s3 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.onBack();
    }

    public static /* synthetic */ void gc(s3 r0, View r1) {
        Dd(r0, r1);
    }

    private static final void gd(s3 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.aH();
    }

    public static /* synthetic */ void hc(s3 r0, com.yy.hiyo.channel.base.service.j r1, com.yy.hiyo.channel.base.bean.k r2) {
        ad(r0, r1, r2);
    }

    private static final void hd(s3 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.A2();
    }

    private static final void id(s3 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.b6();
    }

    private final void initView() {
        this.b.p.setOnClickListener(new t2(this));
        this.b.P.setOnClickListener(new v2(this));
        this.b.d.setOnClickListener(new x2(this));
        this.b.M.setOnClickListener(new y2(this));
        this.b.X.setOnClickListener(new z2(this));
        this.b.T.setOnClickListener(new a3(this));
        this.b.g.setOnClickListener(new b3(this));
        this.b.U.setOnClickListener(new c3(this));
        this.b.n.setOnClickListener(new d3(this));
        this.b.i.setOnClickListener(new f3(this));
        this.b.c0.setOnClickListener(new e3(this));
        this.b.l.setOnClickListener(new k3(this));
        this.b.f945J.setOnClickListener(new l3(this));
        this.b.O.setOnClickListener(new m3(this));
        this.b.b.setOnClickListener(new n3(this));
        this.b.g0.setOnClickListener(new o3(this));
        this.b.i0.setOnClickListener(new p3(this));
        this.b.h0.setOnClickListener(new q3(this));
        this.b.j0.setOnClickListener(new r3(this));
        this.b.A.setOnClickListener(new u2(this));
        this.b.f0.setOnClickListener(new w2(this));
    }

    public static /* synthetic */ void jc(s3 r0, View r1) {
        kd(r0, r1);
    }

    private static final void kd(s3 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.dd();
    }

    public static /* synthetic */ void lc(s3 r0, View r1) {
        vd(r0, r1);
    }

    public static /* synthetic */ void mc(s3 r0, View r1) {
        Fd(r0, r1);
    }

    private static final void od(s3 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.nf();
    }

    private final void oe() {
        lb.a r0 = lb.b;
        if (r0.g() == false) goto L5;
    L8:
        YYLinearLayout r1 = this.b.F;
        int r2 = 8;
    L9:
        r1.setVisibility(r2);
        if (((com.duowan.hiyo.soloshow.base.e) ServiceManagerProxy.getService(com.duowan.hiyo.soloshow.base.e.class)).QL(SoloSceneType.PARTY_2D) == true) goto L12;
        YYImageView r3 = this.b.g0;
        int r4 = R.drawable.icon_on;
    L13:
        r3.setImageResource(r4);
        re();
        pe();
        return;
    L12:
        r3 = this.b.g0;
        r4 = R.drawable.icon_off;
        goto L13
    L5:
        if (r0.f() == true) goto L8;
        r1 = this.b.F;
        r2 = 0;
        goto L9
    }

    public static /* synthetic */ void pc(s3 r0, View r1) {
        rd(r0, r1);
    }

    private static final void pd(s3 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.Np();
    }

    private final void pe() {
        lb.a r1 = lb.b;
        if (r1.g() == false) goto L5;
    L8:
        YYLinearLayout r2 = this.b.G;
        int r3 = 8;
    L9:
        r2.setVisibility(r3);
        boolean r4 = ((com.duowan.hiyo.soloshow.base.e) ServiceManagerProxy.getService(com.duowan.hiyo.soloshow.base.e.class)).QL(SoloSceneType.PARTY_2D);
        boolean r0 = ((com.duowan.hiyo.soloshow.base.e) ServiceManagerProxy.getService(com.duowan.hiyo.soloshow.base.e.class)).QL(SoloSceneType.PARTY_2D_VIBRATE);
        if (r4 == false) goto L14;
        if (r0 == false) goto L14;
        YYImageView r5 = this.b.h0;
        int r6 = R.drawable.icon_off;
    L15:
        r5.setImageResource(r6);
        return;
    L14:
        r5 = this.b.h0;
        r6 = R.drawable.icon_on;
        goto L15
    L5:
        if (r1.f() == true) goto L8;
        r2 = this.b.G;
        r3 = 0;
        goto L9
    }

    public static /* synthetic */ void qc(s3 r0, View r1) {
        ed(r0, r1);
    }

    private static final void qd(s3 r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        com.yy.hiyo.channel.component.setting.callback.u r3 = r1.a;
        ChannelInfo r4 = r1.c;
        boolean r0 = false;
        if (r4 != null) goto L5;
    L7:
        r3.Zj(r0);
        return;
    L5:
        if (r4.noShowInPublic == true) goto L7;
        r0 = true;
        goto L7
    }

    private static final void rd(s3 r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.hiyo.channel.component.setting.callback.u r4 = r2.a;
        ChannelInfo r5 = r2.c;
        boolean r0 = true;
        if (r5 != null) goto L5;
    L7:
        r0 = false;
    L8:
        r4.Mo(r0);
        return;
    L5:
        if (r5.notAutoInviteMicro != true) goto L7;
        goto L7
    }

    private final void re() {
        lb.a r1 = lb.b;
        if (r1.g() == false) goto L5;
    L8:
        YYLinearLayout r2 = this.b.H;
        int r3 = 8;
    L9:
        r2.setVisibility(r3);
        boolean r4 = ((com.duowan.hiyo.soloshow.base.e) ServiceManagerProxy.getService(com.duowan.hiyo.soloshow.base.e.class)).QL(SoloSceneType.PARTY_2D);
        boolean r0 = ((com.duowan.hiyo.soloshow.base.e) ServiceManagerProxy.getService(com.duowan.hiyo.soloshow.base.e.class)).QL(SoloSceneType.PARTY_2D_VOICE);
        if (r4 == false) goto L14;
        if (r0 == false) goto L14;
        YYImageView r5 = this.b.i0;
        int r6 = R.drawable.icon_off;
    L15:
        r5.setImageResource(r6);
        return;
    L14:
        r5 = this.b.i0;
        r6 = R.drawable.icon_on;
        goto L15
    L5:
        if (r1.f() == true) goto L8;
        r2 = this.b.H;
        r3 = 0;
        goto L9
    }

    private static final void sd(s3 r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.duowan.hiyo.soloshow.base.e r0 = (com.duowan.hiyo.soloshow.base.e) ServiceManagerProxy.getService(com.duowan.hiyo.soloshow.base.e.class);
        SoloSceneType r1 = SoloSceneType.PARTY_2D;
        ((com.duowan.hiyo.soloshow.base.e) ServiceManagerProxy.getService(com.duowan.hiyo.soloshow.base.e.class)).vd(r1, !r0.QL(r1));
        r2.oe();
    }

    private final void setBackgroundDisabledByMode(int r2) {
        switch(r2) {
            case 12: goto L4;
            case 13: goto L4;
            case 14: goto L4;
            default: goto L6;
        };
    L4:
        this.b.f.setTextColor(com.yy.base.utils.x0.b(R.color.color_909090));
        return;
    }

    public static /* synthetic */ void uc(s3 r0, View r1) {
        Md(r0, r1);
    }

    private static final void vd(s3 r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.duowan.hiyo.soloshow.base.e r0 = (com.duowan.hiyo.soloshow.base.e) ServiceManagerProxy.getService(com.duowan.hiyo.soloshow.base.e.class);
        SoloSceneType r1 = SoloSceneType.PARTY_2D_VOICE;
        ((com.duowan.hiyo.soloshow.base.e) ServiceManagerProxy.getService(com.duowan.hiyo.soloshow.base.e.class)).vd(r1, !r0.QL(r1));
        r2.re();
    }

    public static /* synthetic */ void wc(s3 r0, View r1) {
        Kd(r0, r1);
    }

    private static final void wd(s3 r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.duowan.hiyo.soloshow.base.e r0 = (com.duowan.hiyo.soloshow.base.e) ServiceManagerProxy.getService(com.duowan.hiyo.soloshow.base.e.class);
        SoloSceneType r1 = SoloSceneType.PARTY_2D_VIBRATE;
        ((com.duowan.hiyo.soloshow.base.e) ServiceManagerProxy.getService(com.duowan.hiyo.soloshow.base.e.class)).vd(r1, !r0.QL(r1));
        r2.pe();
    }

    public static /* synthetic */ void xc(s3 r0, View r1) {
        Bd(r0, r1);
    }

    private static final void xd(s3 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.yD();
    }

    private static final void yd(s3 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.v3();
    }

    private static final void zd(s3 r5, View r6) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        ChannelInfo r7 = r5.c;
        boolean r0 = false;
        if (r7 != null) goto L5;
    L7:
        if (r0 == true) goto L9;
        return;
    L9:
        ChannelInfo r8 = r5.c;
        if (r8 == null) goto L12;
        String r9 = r8.getChannelId();
    L13:
        String r10 = CommonExtensionsKt.h(r9);
        if (r10 == null) goto L17;
        r5.a.a1(r10);
        return;
    L17:
        return;
    L12:
        r9 = null;
        goto L13
    L5:
        if (r7.ownerUid != com.yy.appbase.account.b.n()) goto L7;
        r0 = true;
        goto L7
    }

    public final void Od(boolean r2) {
        ChannelInfo r0 = this.c;
        if (r0 == null) goto L6;
        r0.notAutoInviteMicro = r2;
    L6:
        if (r2 == false) goto L8;
        YYImageView r3 = this.b.b;
        int r1 = R.drawable.icon_off;
    L9:
        r3.setImageResource(r1);
        return;
    L8:
        r3 = this.b.b;
        r1 = R.drawable.icon_on;
        goto L9
    }

    public final void Pd(@Nullable ThemeItemBean r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3.getThemeId() == (-1)) goto L8;
        com.yy.base.imageloader.g.R(this.b.c, r3.getPreUrl(), R.drawable.icon_default_photo);
        return;
    }

    public final void Qd() {
        if (com.yy.base.utils.g.e() == false) goto L5;
        YYLinearLayout r0 = this.b.E;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.llShowDebug");
        com.yy.weight.extensions.k.Y(r0);
        ie();
        return;
    L5:
        YYLinearLayout r1 = this.b.E;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.llShowDebug");
        com.yy.weight.extensions.k.E(r1);
    }

    public final void Sd() {
        Group r0 = this.b.s;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.groupSelectFinishStatus");
        com.yy.weight.extensions.k.E(r0);
        Group r1 = this.b.r;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.groupSelectCoverStatus");
        com.yy.weight.extensions.k.Y(r1);
    }

    public final void Vd(int r2) {
        if (r2 != 2) goto L5;
        YYTextView r3 = this.b.q;
        int r0 = R.string.summary_group_password_join;
    L12:
        r3.setText(com.yy.base.utils.x0.k(r0));
        return;
    L5:
        if (r2 != 3) goto L7;
        r3 = this.b.q;
        r0 = R.string.group_permission_only_group_member;
        goto L12
    L7:
        if (r2 == 4) goto L9;
        r3 = this.b.q;
        r0 = R.string.summary_group_free_join;
        goto L12
    L9:
        r3 = this.b.q;
        r0 = R.string.group_permission_only_fans_followew;
        goto L12
    }

    public final void Wd(boolean r6, boolean r7) {
        String r0 = null;
        if (r6 == true) goto L9;
        this.b.O.setImageResource(R.drawable.icon_off);
        if (r7 == false) goto L16;
        com.yy.yylite.commonbase.hiido.a r8 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "noshow_off");
        ChannelInfo r9 = this.c;
        if (r9 != null) goto L13;
    L14:
        com.yy.yylite.commonbase.hiido.i.O(r8.p("room_id", r0));
        return;
    L13:
        r0 = r9.getChannelId();
        goto L14
    L16:
        return;
    L9:
        this.b.O.setImageResource(R.drawable.icon_on);
        if (r7 == false) goto L17;
        r8 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "noshow_on");
        r9 = this.c;
        if (r9 == null) goto L14;
    }

    public final void Zd(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "notice");
        boolean r1 = false;
        if (r5.length() <= 40) goto L7;
        YYTextView r0 = this.b.S;
        StringBuilder r3 = new StringBuilder();
        String r6 = r5.substring(0, 40);
        Intrinsics.checkNotNullExpressionValue(r6, "this as java.lang.String…ing(startIndex, endIndex)");
        r3.append(r6);
        r3.append("...");
        r5 = r3.toString();
    L5:
        r0.setText(r5);
        return;
    L7:
        if (r5.length() <= 0) goto L9;
        r1 = true;
    L9:
        if (r1 == false) goto L11;
        r0 = this.b.S;
        goto L5
    L11:
        this.b.S.setVisibility(8);
    }

    public final void bd(@NotNull final ChannelInfo r6, int r7) {
        Intrinsics.checkNotNullParameter(r6, "info");
        this.c = r6;
        this.d = r7;
        String r0 = r6.name;
        Intrinsics.checkNotNullExpressionValue(r0, "info.name");
        ee(r0);
        String r1 = r6.announcement;
        Intrinsics.checkNotNullExpressionValue(r1, "info.announcement");
        Zd(r1);
        String r2 = r6.cvid;
        Intrinsics.checkNotNullExpressionValue(r2, "info.cvid");
        if (r2.length() != 0) goto L5;
        boolean r3 = true;
    L6:
        if (r3 == false) goto L8;
        this.b.Y.setVisibility(8);
    L9:
        ThemeItemBean r4 = r6.theme;
        if (r4 == null) goto L12;
        Pd(r4);
    L12:
        setBackgroundDisabledByMode(r7);
        Vd(r6.enterMode);
        fe(r6.isPrivate);
        Od(r6.notAutoInviteMicro);
        Yc();
        Wd(r6.noShowInPublic, false);
        oe();
        he(r6.sendPicSwitch);
        Ud();
        Qd();
        return;
    L8:
        this.b.k.setOnClickListener(new i3(this, r6));
        this.b.Z.setText(com.yy.base.utils.x0.l(R.string.title_channel_id_pre, new Object[]{r6.cvid}));
        goto L9
    L5:
        r3 = false;
        goto L6
    }

    public final void be(int r7, boolean r8, @Nullable Boolean r9) {
        YYLinearLayout r0 = this.b.C;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.llAutoInviteMic");
        com.yy.weight.extensions.k.E(r0);
        YYLinearLayout r1 = this.b.I;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.llTeamupSendPic");
        com.yy.weight.extensions.k.E(r1);
        boolean r4 = false;
        if (r8 == false) goto L12;
        this.b.g.setVisibility(8);
        this.b.U.setVisibility(8);
        this.b.d.setVisibility(0);
        if (ChannelDefine.o(this.d) == false) goto L8;
        YYLinearLayout r10 = this.b.C;
        Intrinsics.checkNotNullExpressionValue(r10, "binding.llAutoInviteMic");
        com.yy.weight.extensions.k.Y(r10);
    L8:
        if (this.d != 400) goto L10;
        YYLinearLayout r11 = this.b.I;
        Intrinsics.checkNotNullExpressionValue(r11, "binding.llTeamupSendPic");
        com.yy.weight.extensions.k.Y(r11);
        this.a.Vo();
    L10:
        this.b.f945J.setVisibility(0);
    L12:
        if (r7 != 5) goto L14;
        this.b.l.setVisibility(0);
        this.b.m.setText(com.yy.base.utils.x0.k(R.string.title_delete_member_role));
    L36:
        if (Intrinsics.c(r9, Boolean.TRUE) == false) goto L42;
        this.b.i.setVisibility(0);
        this.b.p.setVisibility(0);
        this.b.d.setVisibility(0);
        if (ChannelDefine.o(this.d) == false) goto L40;
        YYLinearLayout r12 = this.b.C;
        Intrinsics.checkNotNullExpressionValue(r12, "binding.llAutoInviteMic");
        com.yy.weight.extensions.k.Y(r12);
    L40:
        this.b.f945J.setVisibility(0);
        this.b.T.setVisibility(0);
    L42:
        if (this.d != 15) goto L44;
        this.b.d.setVisibility(8);
        this.b.f945J.setVisibility(8);
    L44:
        ChannelInfo r13 = this.c;
        if (r13 != null) goto L47;
    L49:
        if (r4 == false) goto L51;
        this.b.T.setVisibility(8);
    L51:
        Ud();
        return;
    L47:
        if (r13.isAmongUsUser() != true) goto L49;
        r4 = true;
        goto L49
    L14:
        if (r7 == 10) goto L24;
        if (r7 != 15) goto L36;
        this.b.g.setVisibility(8);
        this.b.U.setVisibility(8);
        this.b.d.setVisibility(0);
        if (ChannelDefine.o(this.d) == false) goto L21;
        YYLinearLayout r14 = this.b.C;
        Intrinsics.checkNotNullExpressionValue(r14, "binding.llAutoInviteMic");
        com.yy.weight.extensions.k.Y(r14);
    L21:
        if (this.d != 400) goto L23;
        YYLinearLayout r15 = this.b.I;
        Intrinsics.checkNotNullExpressionValue(r15, "binding.llTeamupSendPic");
        com.yy.weight.extensions.k.Y(r15);
        this.a.Vo();
    L23:
        this.b.f945J.setVisibility(0);
        goto L36
    L24:
        this.b.p.setVisibility(0);
        this.b.l.setVisibility(0);
        this.b.m.setText(com.yy.base.utils.x0.k(R.string.title_delete_master_role));
        if (this.d != 15) goto L27;
        this.b.T.setVisibility(8);
    L28:
        this.b.f945J.setVisibility(0);
        this.b.d.setVisibility(0);
        if (ChannelDefine.o(this.d) == false) goto L32;
        YYLinearLayout r16 = this.b.C;
        Intrinsics.checkNotNullExpressionValue(r16, "binding.llAutoInviteMic");
        com.yy.weight.extensions.k.Y(r16);
    L32:
        if (this.d != 400) goto L36;
        YYLinearLayout r17 = this.b.I;
        Intrinsics.checkNotNullExpressionValue(r17, "binding.llTeamupSendPic");
        com.yy.weight.extensions.k.Y(r17);
        goto L36
    L27:
        this.b.T.setVisibility(0);
        goto L28
    }

    public final void ce(@Nullable String r4) {
        if (r4 != null) goto L5;
    L8:
        boolean r1 = true;
    L10:
        if (r1 == false) goto L12;
        YYLinearLayout r5 = this.b.W;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.riskTipsLayout");
        com.yy.weight.extensions.k.E(r5);
        return;
    L12:
        YYLinearLayout r2 = this.b.W;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.riskTipsLayout");
        com.yy.weight.extensions.k.Y(r2);
        YYTextView r3 = this.b.V;
        r3.setMarqueeRepeatLimit(-1);
        r3.setSingleLine(true);
        r3.setEllipsize(TextUtils.TruncateAt.MARQUEE);
        r3.setText(r4);
        r3.setSelected(true);
        return;
    L5:
        if (r4.length() == 0) goto L8;
        r1 = false;
        goto L10
    }

    public final void de(@NotNull String r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.Notification.URL);
        com.yy.base.imageloader.g.K(this.b.A, r6, R.drawable.icon_avatar_default_female);
        ChannelInfo r7 = this.c;
        boolean r0 = false;
        if (r7 == null) goto L8;
        if (r7.ownerUid != com.yy.appbase.account.b.n()) goto L8;
        r0 = true;
    L8:
        if (r0 == false) goto L10;
        Group r1 = this.b.s;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.groupSelectFinishStatus");
        com.yy.weight.extensions.k.Y(r1);
    L11:
        Group r2 = this.b.r;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.groupSelectCoverStatus");
        com.yy.weight.extensions.k.E(r2);
        return;
    L10:
        Group r3 = this.b.s;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.groupSelectFinishStatus");
        com.yy.weight.extensions.k.E(r3);
        goto L11
    }

    public final void ee(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "name");
        this.b.b0.setText(r2);
    }

    public final void fe(boolean r2) {
        if (r2 == false) goto L4;
        YYTextView r3 = this.b.d0;
        int r0 = R.string.title_channel_type_private;
    L5:
        r3.setText(com.yy.base.utils.x0.k(r0));
        return;
    L4:
        r3 = this.b.d0;
        r0 = R.string.title_channel_type_public;
        goto L5
    }

    public final void ge(int r4, boolean r5, boolean r6) {
        YYRelativeLayout r0 = this.b.c0;
        int r1 = 0;
        if (r4 == 15) goto L5;
        if (r6 == true) goto L5;
    L14:
        r1 = 8;
    L15:
        r0.setVisibility(r1);
        return;
    L5:
        if (r5 == false) goto L14;
        ChannelInfo r7 = this.c;
        if (r7 != null) goto L9;
    L11:
        boolean r8 = false;
    L12:
        if (r8 == false) goto L14;
    L9:
        if (r7.isAmongUsUser() == true) goto L11;
        r8 = true;
        goto L12
    }

    @Override // com.yy.appbase.ui.widget.status.CommonStatusLayout, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void he(boolean r2) {
        if (r2 == false) goto L4;
        YYImageView r3 = this.b.j0;
        int r0 = R.drawable.icon_on;
    L5:
        r3.setImageResource(r0);
        return;
    L4:
        r3 = this.b.j0;
        r0 = R.drawable.icon_off;
        goto L5
    }

    public final void ie() {
        if (com.yy.base.utils.d1.g("key_channel_show_debug_info_view", false) == false) goto L5;
        YYImageView r0 = this.b.f0;
        int r1 = R.drawable.icon_on;
    L6:
        r0.setImageResource(r1);
        return;
    L5:
        r0 = this.b.f0;
        r1 = R.drawable.icon_off;
        goto L6
    }

    public final void setManagementPointVisibility(int r2) {
        this.b.K.setVisibility(r2);
    }

    public final void setMasterVisible(boolean r2) {
        YYRelativeLayout r0 = this.b.M;
        if (r2 == false) goto L5;
        int r3 = 0;
    L6:
        r0.setVisibility(r3);
        return;
    L5:
        r3 = 8;
        goto L6
    }

    public final void setNewBgPointVisibility(int r2) {
        this.b.N.setVisibility(r2);
    }

    public final void setParentChannelVisible(boolean r2) {
        YYPlaceHolderView r0 = this.b.h;
        if (r2 == false) goto L5;
        int r3 = 0;
    L6:
        r0.setVisibility(r3);
        return;
    L5:
        r3 = 8;
        goto L6
    }

    public final void setPluginMode(int r2) {
        this.d = r2;
        if (r2 != 15) goto L6;
        this.b.P.setVisibility(8);
        return;
    }
}
