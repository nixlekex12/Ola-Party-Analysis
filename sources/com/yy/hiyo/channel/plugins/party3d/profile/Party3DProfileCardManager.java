package com.yy.hiyo.channel.plugins.party3d.profile;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.data.relation.Relation;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.callback.t;
import com.yy.appbase.service.g0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.r;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.bean.q;
import com.yy.hiyo.channel.base.bean.x;
import com.yy.hiyo.channel.base.rolepermission.RolePermission;
import com.yy.hiyo.channel.base.rolepermission.RoleSession;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.component.profile.profilecard.base.ProfileCardStyle;
import com.yy.hiyo.channel.component.profile.profilecard.base.j0;
import com.yy.hiyo.channel.component.profile.profilecard.base.v;
import com.yy.hiyo.channel.component.profile.profilecard.widget.HorFunctionListView;
import com.yy.hiyo.channel.component.profile.profilecard.widget.ProfileCardOperationView;
import com.yy.hiyo.user.base.profilecard.OpenProfileFrom;
import commodity.CommodityType;
import common.Page;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.mgr.GetOnlinesReq;
import net.ihago.channel.srv.mgr.GetOnlinesRes;
import net.ihago.growth.srv.influence.CAchieveInfo;
import net.ihago.growth.srv.influence.MedalID;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class Party3DProfileCardManager extends com.yy.hiyo.channel.component.profile.profilecard.base.l {

    @Nullable
    private com.yy.hiyo.channel.plugins.party3d.profile.b A;

    @Nullable
    private View B;

    @NotNull
    private final com.yy.hiyo.channel.cbase.context.c<?> t;

    @NotNull
    private final n u;

    @Nullable
    private com.yy.hiyo.channel.component.profile.virtual.b v;

    @NotNull
    private final com.yy.base.event.kvo.helper.a w;

    @NotNull
    private final com.yy.hiyo.mvp.base.j.a<q> x;

    @NotNull
    private String y;

    @NotNull
    private final c z;

    public static final class a extends com.yy.hiyo.proto.callback.k<GetOnlinesRes> {
        final /* synthetic */ Party3DProfileCardManager g;

        a(Party3DProfileCardManager r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetOnlinesRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@NotNull String r3, int r4) {
            Intrinsics.checkNotNullParameter(r3, "reason");
            super.u(r3, r4);
            com.yy.base.logger.m.d("Party3DProfileCardManag", "refreshAudience error " + r4 + ", " + r3, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetOnlinesRes) r1, r2, r4);
        }

        public void x(@NotNull GetOnlinesRes r4, long r5, @NotNull String r7) {
            Intrinsics.checkNotNullParameter(r4, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r7, "msgTip");
            super.w(r4, r5, r7);
            if (q(r5) == false) goto L7;
            com.yy.base.logger.m.l("Party3DProfileCardManag", "refreshAudience size: " + r4.uids.size(), new Object[0]);
            Party3DProfileCardManager.V0(this.g).g = r4.uids.contains(Long.valueOf(Party3DProfileCardManager.V0(this.g).b));
            j0 r6 = Party3DProfileCardManager.U0(this.g);
            if (r6 == null) goto L9;
            r6.H();
            return;
        L9:
            return;
        L7:
            com.yy.base.logger.m.d("Party3DProfileCardManag", "refreshAudience rpc error: " + r5 + ", " + r7, new Object[0]);
        }
    }

    public static final class b implements t {
        final /* synthetic */ Party3DProfileCardManager a;

        b(Party3DProfileCardManager r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@NotNull String r1, long r2) {
            Intrinsics.checkNotNullParameter(r1, "reason");
            com.yy.base.logger.m.d("Party3DProfileCardManag", "fetchData getUserInfo error", new Object[0]);
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<? extends UserInfoKS> r3) {
            Intrinsics.checkNotNullParameter(r3, "userInfo");
            if (r.f(r3) == false) goto L6;
            com.yy.base.logger.m.d("Party3DProfileCardManag", "fetchUserInfo getUserInfo error, null data", new Object[0]);
            return;
        L6:
            this.a.F0(r3.get(0));
        }
    }

    public static final class c implements com.yy.hiyo.channel.base.service.plugin.a.b {
        final /* synthetic */ Party3DProfileCardManager a;

        c(Party3DProfileCardManager r1) {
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
            if (TextUtils.isEmpty(Party3DProfileCardManager.S0(this.a)) == false) goto L5;
            return;
        L5:
            if (Intrinsics.c(Party3DProfileCardManager.S0(this.a), r3.getPluginId()) == true) goto L9;
            this.a.H();
            return;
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
            if (TextUtils.isEmpty(Party3DProfileCardManager.S0(this.a)) == false) goto L5;
            return;
        L5:
            if (Intrinsics.c(Party3DProfileCardManager.S0(this.a), r3.getPluginId()) == true) goto L9;
            this.a.H();
            return;
        }
    }

    public static final class d implements com.yy.hiyo.channel.component.profile.virtual.a {
        final /* synthetic */ Party3DProfileCardManager a;
        final /* synthetic */ HorFunctionListView.b b;

        d(Party3DProfileCardManager r1, HorFunctionListView.b r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.component.profile.virtual.a
        public void a(boolean r6, long r7) {
            boolean r1 = false;
            com.yy.base.logger.m.l("Party3DProfileCardManag", "bandResult result:" + r6 + " bandTime:" + r7, new Object[0]);
            if (r6 == false) goto L9;
            Party3DProfileCardManager r8 = this.a;
            HorFunctionListView.b r0 = this.b;
            if (r7 <= 0) goto L7;
            r1 = true;
        L7:
            r8.p1(r0, r1);
            return;
        }
    }

    public Party3DProfileCardManager(@NotNull com.yy.hiyo.channel.cbase.context.c<?> r2, @NotNull n r3) {
        Intrinsics.checkNotNullParameter(r2, "channelPageContext");
        Intrinsics.checkNotNullParameter(r3, "party3dProfileData");
        super(r2.getContext(), r3);
        this.t = r2;
        this.u = r3;
        this.w = new com.yy.base.event.kvo.helper.a(this);
        this.x = new com.yy.hiyo.channel.plugins.party3d.profile.c(this);
        this.y = "";
        this.z = new c(this);
    }

    public static /* synthetic */ void I0(boolean r0, Party3DProfileCardManager r1, HorFunctionListView.b r2, View r3) {
        q1(r0, r1, r2, r3);
    }

    public static /* synthetic */ void J0(Party3DProfileCardManager r0) {
        o1(r0);
    }

    public static /* synthetic */ void K0(Party3DProfileCardManager r0, HorFunctionListView.b r1, String r2, long r3, long r5) {
        j1(r0, r1, r2, r3, r5);
    }

    public static /* synthetic */ void L0(Party3DProfileCardManager r0, View r1) {
        Z0(r0, r1);
    }

    public static /* synthetic */ void M0(Party3DProfileCardManager r0, List r1) {
        f1(r0, r1);
    }

    public static /* synthetic */ void N0(Party3DProfileCardManager r0, View r1) {
        n1(r0, r1);
    }

    public static /* synthetic */ void O0(Party3DProfileCardManager r0, View r1) {
        Y0(r0, r1);
    }

    public static /* synthetic */ void P0(Party3DProfileCardManager r0, View r1) {
        c1(r0, r1);
    }

    public static /* synthetic */ void Q0(Party3DProfileCardManager r0, q r1) {
        k1(r0, r1);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.component.profile.virtual.b R0(Party3DProfileCardManager r0) {
        return r0.v;
    }

    public static final /* synthetic */ String S0(Party3DProfileCardManager r0) {
        return r0.y;
    }

    public static final /* synthetic */ v T0(Party3DProfileCardManager r0) {
        return r0.b;
    }

    public static final /* synthetic */ j0 U0(Party3DProfileCardManager r0) {
        return r0.c;
    }

    public static final /* synthetic */ n V0(Party3DProfileCardManager r0) {
        return r0.u;
    }

    public static final /* synthetic */ void W0(Party3DProfileCardManager r0) {
        r0.m1();
    }

    private final List<HorFunctionListView.b> X0(int r6) {
        ArrayList r0 = new ArrayList(4);
        if (com.yy.hiyo.channel.component.profile.profilecard.voiceroom.b.a(r6, 4) == false) goto L6;
        HorFunctionListView.b r1 = K(R.drawable.icon_profile_card_virtual_leave_seat, R.string.btn_profile_card_bottom_leave_seat, new f(this));
        Intrinsics.checkNotNullExpressionValue(r1, "createOperationViewItem(…          }\n            }");
        r0.add(r1);
    L6:
        if (com.yy.hiyo.channel.component.profile.profilecard.voiceroom.b.a(r6, 8) == false) goto L9;
        HorFunctionListView.b r2 = K(R.drawable.icon_profile_card_virtual_tick_out, R.string.btn_profile_card_bottom_tick_out, new g(this));
        Intrinsics.checkNotNullExpressionValue(r2, "createOperationViewItem(…          }\n            }");
        r0.add(r2);
    L9:
        if (this.u.j.getRole() < 10) goto L16;
        if (this.u.j.getRole() <= this.u.h.getRole()) goto L16;
        if (this.u.g == false) goto L16;
        HorFunctionListView.b r3 = K(R.drawable.icon_profile_card_prohibit, R.string.btn_profile_card_bottom_prohibit, null);
        Intrinsics.checkNotNullExpressionValue(r3, "prohibitView");
        i1(r3);
        r0.add(r3);
    L16:
        if (com.yy.hiyo.channel.component.profile.profilecard.voiceroom.b.a(r6, TJ.FLAG_FORCESSE3) == false) goto L18;
        HorFunctionListView.b r7 = J();
        Intrinsics.checkNotNullExpressionValue(r7, "createMicOperationViewItem()");
        r0.add(r7);
    L18:
        return r0;
    }

    private static final void Y0(Party3DProfileCardManager r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r2.v == null) goto L8;
        r2.H();
        com.yy.hiyo.channel.component.profile.virtual.b r4 = r2.v;
        if (r4 == null) goto L9;
        r4.Y(r2.u.b);
        return;
    L9:
        return;
    }

    private static final void Z0(Party3DProfileCardManager r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r2.v == null) goto L13;
        r2.H();
        com.yy.hiyo.channel.component.profile.virtual.b r4 = r2.v;
        if (r4 == null) goto L7;
        r4.F3(r2.u.b);
    L7:
        com.yy.yylite.commonbase.hiido.a r5 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "kick_out_click").p("game_id", r2.S().R2().yf().getId()).p("gid", r2.S().R2().yf().getPluginId());
        d1 r0 = r2.S().t3();
        if (r0 == null) goto L10;
        Integer r1 = Integer.valueOf(r0.d4());
    L11:
        com.yy.yylite.commonbase.hiido.a r6 = r5.p("user_role", String.valueOf(r1)).p("room_id", r2.S().e());
        Intrinsics.checkNotNullExpressionValue(r6, "obtain()\n               …m_id\", channel.channelId)");
        com.yy.appbase.extensions.e.b(r6);
        return;
    L10:
        r1 = null;
        goto L11
    }

    private final void a1() {
        if (com.yy.appbase.account.a.a().getBoolean("key_showed_party_3d_dress_guide", false) == false) goto L5;
        return;
    L5:
        ((com.duowan.hiyo.dress.base.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.b.class)).c2(new com.duowan.hiyo.dress.base.bean.b(com.yy.appbase.account.b.n(), true, false, false, false, 28, null), new Party3DProfileCardManager$checkShowSendDressGuide$1(this));
    }

    private final HorFunctionListView.b b1(int r9, int r10, int r11, final Function0<Unit> r12) {
        HorFunctionListView.b.a r0 = HorFunctionListView.b.b(this.a);
        YYLinearLayout r7 = new YYLinearLayout(this.a);
        r7.setOrientation(0);
        r7.setGravity(17);
        r7.setBackgroundResource(r9);
        com.yy.weight.extensions.k.k(r7, 0, new Party3DProfileCardManager$createButtonView$1$1(this, r12), 1, null);
        YYImageView r13 = new YYImageView(this.a);
        float r1 = 24;
        r13.setLayoutParams(new LinearLayout.LayoutParams(w0.d(r1), w0.d(r1)));
        r13.setImageResource(r10);
        r7.addView(r13);
        YYTextView r14 = new YYTextView(this.a);
        LinearLayout.LayoutParams r15 = new LinearLayout.LayoutParams(-2, -2);
        r15.setMarginStart(w0.d(2));
        r14.setLayoutParams(r15);
        r14.setText(x0.k(r11));
        r14.setTextSize(16.0f);
        r14.setTextColor(-16777216);
        r14.setTypeface(Typeface.DEFAULT_BOLD);
        r7.addView(r14);
        HorFunctionListView.b r16 = r0.c(r7, new FrameLayout.LayoutParams(-1, w0.d(42))).a();
        Intrinsics.checkNotNullExpressionValue(r16, "builder(mContext).conten…      )\n        ).build()");
        return r16;
    }

    private static final void c1(Party3DProfileCardManager r6, View r7) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        com.yy.hiyo.channel.component.profile.virtual.b r0 = r6.v;
        if (r0 == null) goto L5;
        v r8 = r6.b;
        r0.A1(r8.b, r8.e, r8.f);
    L5:
        r6.H();
    }

    private final void d1() {
        GetOnlinesReq r0 = new GetOnlinesReq.Builder().cid(S().e()).page(new Page.Builder().limit(100L).build()).only_potential(Boolean.FALSE).build();
        com.yy.hiyo.proto.r.o().H(r0, new a(this));
    }

    private final void e1() {
        if (k().b > 0) goto L5;
        return;
    L5:
        ((com.yy.hiyo.user.base.service.c) ServiceManagerProxy.getService(com.yy.hiyo.user.base.service.c.class)).ur(k().b, new j(this));
    }

    private static final void f1(Party3DProfileCardManager r5, List r6) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        j0 r7 = r5.c;
        if (r7 == null) goto L34;
        Intrinsics.checkNotNullExpressionValue(r6, "achievements");
        ArrayList r0 = new ArrayList();
        Iterator r8 = r6.iterator();
    L6:
        if (r8.hasNext() == false) goto L27;
        Object r1 = r8.next();
        CAchieveInfo r2 = (CAchieveInfo) r1;
        Integer r3 = r2.medal_id;
        int r4 = MedalID.MedalID_Talk.getValue();
        if (r3 != null) goto L11;
    L12:
        Integer r9 = r2.medal_id;
        int r10 = MedalID.MedalID_3D.getValue();
        if (r9 != null) goto L16;
    L17:
        Integer r11 = r2.medal_id;
        int r12 = MedalID.MedalID_ACTIVITY_STAR.getValue();
        if (r11 != null) goto L21;
    L23:
        boolean r13 = false;
    L25:
        if (r13 == false) goto L6;
        r0.add(r1);
        goto L6
    L21:
        if (r11.intValue() != r12) goto L23;
    L24:
        r13 = true;
        goto L25
    L16:
        if (r9.intValue() == r10) goto L24;
    L11:
        if (r3.intValue() == r4) goto L24;
    L27:
        r7.i0(r0);
        return;
    }

    private final void g1() {
        if (k().b != com.yy.appbase.account.b.n()) goto L5;
        return;
    L5:
        com.yy.hiyo.relation.base.a r0 = (com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class);
        if (r0 != null) goto L8;
        return;
    L8:
        this.w.d(r0.zE(this.u.b));
    }

    private final void h1() {
        ArrayList r0 = new ArrayList();
        r0.add(Integer.valueOf(CommodityType.CommodityTypeMakeUp.getValue()));
        r0.add(Integer.valueOf(CommodityType.CommodityTypePersonalDecorate.getValue()));
        r0.add(Integer.valueOf(CommodityType.CommodityTypeMount.getValue()));
        final long r1 = this.b.b;
        ((com.duowan.hiyo.dress.base.c) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.c.class)).ws(r1, new Party3DProfileCardManager$fetchWishList$1(this, r1));
    }

    private final void i1(final HorFunctionListView.b r5) {
        com.yy.hiyo.channel.base.service.j r0 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(this.u.c);
        if (r0 == null) goto L8;
        d1 r1 = r0.t3();
        if (r1 == null) goto L9;
        r1.E5(this.u.b, new i(this, r5));
        return;
    L9:
        return;
    }

    private static final void j1(Party3DProfileCardManager r0, HorFunctionListView.b r1, String r2, long r3, long r5) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$item");
        if (r5 <= 0) goto L5;
        boolean r4 = true;
    L6:
        r0.p1(r1, r4);
        return;
    L5:
        r4 = false;
        goto L6
    }

    private static final void k1(Party3DProfileCardManager r7, q r8) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        if (r8 != null) goto L7;
        com.yy.base.logger.m.l("Party3DProfileCardManag", "onHandleNotify notify null", new Object[0]);
        return;
    L7:
        if (r8.b != q.b.e) goto L14;
        long r1 = r8.c.a.user;
        n r3 = r7.u;
        if (r1 != r3.b) goto L14;
        r3.g = true;
        j0 r2 = r7.c;
        if (r2 == null) goto L14;
        r2.H();
    L14:
        if (r8.b != q.b.f) goto L21;
        long r4 = r8.c.b.user;
        n r9 = r7.u;
        if (r4 != r9.b) goto L22;
        r9.g = false;
        j0 r10 = r7.c;
        if (r10 == null) goto L23;
        r10.H();
        return;
    L23:
        return;
    L22:
        return;
    }

    private final void m1() {
        if (this.h.m() == true) goto L5;
        return;
    L5:
        if (this.A == null) goto L7;
        return;
    L7:
        if (this.B == null) goto L23;
        boolean r2 = true;
        com.yy.appbase.account.a.a().putBoolean("key_showed_party_3d_dress_guide", true);
        Context r1 = this.a;
        Intrinsics.checkNotNullExpressionValue(r1, "mContext");
        j0 r3 = this.c;
        if (r3 == null) goto L18;
        View r4 = r3.v;
        if (r4 == null) goto L18;
        if (r4.getVisibility() == 0) goto L17;
        r2 = false;
    L17:
        Boolean r5 = Boolean.valueOf(r2);
    L19:
        com.yy.hiyo.channel.plugins.party3d.profile.b r0 = new com.yy.hiyo.channel.plugins.party3d.profile.b(r1, com.yy.appbase.extension.a.a(r5), new com.yy.hiyo.channel.plugins.party3d.profile.d(this));
        this.A = r0;
        Intrinsics.e(r0);
        r0.show();
        u.X(new e(this), 5000);
        return;
    L18:
        r5 = null;
        goto L19
    }

    private static final void n1(Party3DProfileCardManager r6, View r7) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        ((com.duowan.hiyo.dress.base.d) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.d.class)).B0(r6.u.b, r6.S().T2().Fa(r6.u.b), 1, "");
        com.yy.hiyo.channel.plugins.party3d.profile.b r8 = r6.A;
        if (r8 == null) goto L6;
        r8.dismiss();
        return;
    }

    private static final void o1(Party3DProfileCardManager r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        com.yy.hiyo.channel.plugins.party3d.profile.b r2 = r1.A;
        if (r2 == null) goto L6;
        r2.dismiss();
        return;
    }

    @KvoMethodAnnotation(name = "relation", sourceClass = RelationInfo.class)
    private final Relation onRelationShipChanged(com.yy.base.event.kvo.b r2) {
        Relation r3 = (Relation) r2.o();
        if (r3 == null) goto L7;
        j0 r0 = this.c;
        if (r0 == null) goto L9;
        r0.q0(r3);
        return r3;
    L9:
        return r3;
    L7:
        return null;
    }

    private static final void q1(boolean r3, Party3DProfileCardManager r4, HorFunctionListView.b r5, View r6) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        Intrinsics.checkNotNullParameter(r5, "$item");
        if (r3 == true) goto L5;
        r4.H();
    L5:
        com.yy.hiyo.channel.component.profile.virtual.b r7 = r4.v;
        if (r7 == null) goto L9;
        r7.t4(r4.u.b, !r3, new d(r4, r5));
        return;
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.l
    protected void D0(boolean r2) {
        if (r2 == false) goto L9;
        ProfileCardOperationView r3 = this.n;
        if (r3 == null) goto L6;
        r3.s(R.drawable.icon_profile_card_virtual_turn_on_mic);
    L6:
        ProfileCardOperationView r4 = this.n;
        if (r4 == null) goto L17;
        int r0 = R.string.btn_profile_card_bottom_mic_open;
    L15:
        r4.u(r0);
        return;
    L17:
        return;
    L9:
        ProfileCardOperationView r5 = this.n;
        if (r5 == null) goto L12;
        r5.s(R.drawable.icon_profile_card_virtual_turn_off_mic);
    L12:
        r4 = this.n;
        if (r4 == null) goto L18;
        r0 = R.string.btn_profile_card_bottom_mic_close;
        goto L15
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.l
    protected void F0(@Nullable UserInfoKS r3) {
        super.F0(r3);
        j0 r0 = this.c;
        if (r0 == null) goto L6;
        r0.A0(r3, ProfileCardStyle.THREE_DIMEN_ROOM);
        return;
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.l
    protected void O() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "information_card_expose").p("game_id", S().R2().yf().getId()).p("room_id", S().e()).p("other_uid", String.valueOf(this.b.b));
        Intrinsics.checkNotNullExpressionValue(r0, "obtain()\n            .ev…mBaseData.uid.toString())");
        com.yy.appbase.extensions.e.b(r0);
        R();
        g1();
        e1();
        d1();
        P();
        h1();
        this.t.L2().a(this.x);
        String r1 = S().R2().yf().getPluginId();
        Intrinsics.checkNotNullExpressionValue(r1, "channel.pluginService.curPluginData.pluginId");
        this.y = r1;
        S().R2().Y2(this.z);
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.l
    public void R() {
        ((g0) ServiceManagerProxy.getService(g0.class)).Sn(this.b.b, new b(this));
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.l
    @NotNull
    protected com.yy.hiyo.channel.base.service.j S() {
        e0 r0 = this.t.getChannel();
        Intrinsics.checkNotNullExpressionValue(r0, "channelPageContext.channel");
        return r0;
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.l
    protected int T() {
        return 15;
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.l, com.yy.hiyo.channel.component.profile.profilecard.base.p0
    public void a() {
        super.a();
        this.w.a();
        this.t.L2().b(this.x);
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.p0
    public boolean b() {
        return false;
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.p0
    @NotNull
    public List<HorFunctionListView.b> e() {
        ArrayList r0 = new ArrayList();
        this.B = null;
        if (this.u.b == com.yy.appbase.account.b.n()) goto L5;
        r0.add(b1(R.drawable.bg_party_3d_profile_chat, R.drawable.btn_profile_send_msg_said_hi, R.string.profile_chat, new Party3DProfileCardManager$createBtnViews$1(this)));
        HorFunctionListView.b r1 = b1(R.drawable.bg_party_3d_profile_send, R.drawable.btn_profile_send_msg_dress, R.string.dress_send_btn_text, new Party3DProfileCardManager$createBtnViews$sendView$1(this));
        this.B = r1.c();
        r0.add(r1);
    L5:
        j0 r2 = this.c;
        if (r2 == null) goto L8;
        r2.l0(ProfileCardStyle.THREE_DIMEN_ROOM);
    L8:
        return r0;
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.p0
    @NotNull
    public List<HorFunctionListView.b> f() {
        int r2 = 0;
        if (this.u.j.getRole() > this.u.h.getRole()) goto L7;
        if (this.u.h.getRole() < 10) goto L7;
    L37:
        return X0(r2);
    L7:
        if (S().T2().Fa(this.u.b) == false) goto L27;
        n r0 = this.u;
        if (r0.g == false) goto L27;
        RoleSession r1 = r0.j;
        RolePermission r3 = RolePermission.MANAGE_SEAT;
        if (r1.hasPermission(r3) == false) goto L16;
        if (this.u.j.getRole() <= this.u.h.getRole()) goto L16;
        r2 = 4;
    L16:
        if (this.u.j.hasPermission(RolePermission.KICK_OUT_CHANNEL) == false) goto L23;
        if (this.u.h.getRole() != 1) goto L23;
        if (this.u.j.getRole() <= this.u.h.getRole()) goto L23;
        r2 = r2 | 8;
    L23:
        if (this.u.j.hasPermission(r3) == false) goto L37;
        if (this.u.j.getRole() <= this.u.h.getRole()) goto L37;
        r2 = r2 | TJ.FLAG_FORCESSE3;
    L27:
        n r4 = this.u;
        if (r4.g == false) goto L37;
        if (r4.j.hasPermission(RolePermission.KICK_OUT_CHANNEL) == false) goto L37;
        if (this.u.h.getRole() != 1) goto L37;
        if (this.u.j.getRole() <= this.u.h.getRole()) goto L37;
        r2 = 8;
        goto L37
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.p0
    @NotNull
    public List<HorFunctionListView.b> g() {
        return new ArrayList();
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.p0
    public boolean h() {
        return false;
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.l, com.yy.hiyo.channel.component.profile.profilecard.base.p0
    @NotNull
    public com.yy.hiyo.channel.component.profile.profilecard.base.t i() {
        com.yy.hiyo.channel.component.profile.profilecard.base.t r0 = new com.yy.hiyo.channel.component.profile.profilecard.base.t();
        if (this.b.b != com.yy.appbase.account.b.n()) goto L5;
        r0.a = false;
    L6:
        return r0;
    L5:
        r0.a = true;
        r0.b = R.drawable.ic_report;
        float r1 = 28;
        r0.c = w0.d(r1);
        r0.d = w0.d(r1);
        r0.f = new h(this);
        goto L6
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.p0
    public boolean j() {
        return false;
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.l
    protected void l0() {
        super.l0();
        com.yy.hiyo.channel.plugins.party3d.profile.b r0 = this.A;
        if (r0 == null) goto L5;
        r0.dismiss();
    L5:
        S().R2().k1(this.z);
    }

    public final void l1(@NotNull com.yy.hiyo.channel.component.profile.virtual.b r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.v = r2;
        w0(r2);
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.l
    public void m0() {
        if (this.u.a != OpenProfileFrom.FROM_ONLINE) goto L5;
        super.m0();
        return;
    L5:
        this.h.A(this.c);
    }

    public final void p1(@NotNull final HorFunctionListView.b r4, final boolean r5) {
        Intrinsics.checkNotNullParameter(r4, "item");
        if ((r4.c() instanceof ProfileCardOperationView) == false) goto L14;
        View r0 = r4.c();
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.channel.component.profile.profilecard.widget.ProfileCardOperationView");
        ProfileCardOperationView r1 = (ProfileCardOperationView) r0;
        View r2 = r4.c();
        Intrinsics.f(r2, "null cannot be cast to non-null type com.yy.hiyo.channel.component.profile.profilecard.widget.ProfileCardOperationView");
        ProfileCardOperationView r3 = (ProfileCardOperationView) r2;
        if (r5 == false) goto L7;
        int r6 = R.drawable.icon_profile_card_un_prohibit;
    L8:
        r3.s(r6);
        View r7 = r4.c();
        Intrinsics.f(r7, "null cannot be cast to non-null type com.yy.hiyo.channel.component.profile.profilecard.widget.ProfileCardOperationView");
        ProfileCardOperationView r8 = (ProfileCardOperationView) r7;
        if (r5 == false) goto L11;
        int r9 = R.string.btn_profile_card_bottom_unprohibit;
    L12:
        r8.u(r9);
        r4.d().setOnClickListener(new k(r5, this, r4));
        return;
    L11:
        r9 = R.string.btn_profile_card_bottom_prohibit;
        goto L12
    L7:
        r6 = R.drawable.icon_profile_card_prohibit;
        goto L8
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.l
    public void z0() {
        super.z0();
        if (this.B == null) goto L6;
        a1();
        return;
    }
}
