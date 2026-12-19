package com.yy.hiyo.channel.component.topbar.virtual;

import android.content.Context;
import android.graphics.Point;
import android.view.LayoutInflater;
import android.view.View;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.lifecycle.t;
import biz.UserInfo;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.unifyconfig.config.s8;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.hiyo.channel.base.bean.e1;
import com.yy.hiyo.channel.databinding.m2;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.extensions.k;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.family.FamilyLvConf;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public class i extends YYConstraintLayout implements com.yy.hiyo.channel.component.topbar.g {

    @NotNull
    private static final a g = null;

    @NotNull
    private final m2 d;

    @Nullable
    private com.yy.hiyo.channel.component.topbar.a f;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        g = new a(null);
    }

    public i(@NotNull Context r4) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r1 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        m2 r6 = m2.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r6, "bindingInflate(this, Lay…pVirtualBinding::inflate)");
        this.d = r6;
        z3();
        r6.g.setBackgroundResource(R.color.transparent);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r7 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");
        r6 = m2.b(r7, this);
        goto L7
    }

    private static final void B3(i r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.y3();
    }

    private static final void C3(i r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (com.yy.base.utils.xml.a.e(500) == true) goto L8;
        com.yy.hiyo.channel.component.topbar.a r4 = r2.f;
        if (r4 == null) goto L9;
        r4.e();
        return;
    L9:
        return;
    }

    private static final void D3(i r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.hiyo.channel.component.topbar.a r2 = r0.f;
        if (r2 == null) goto L6;
        r2.c();
        return;
    }

    private static final void H3(i r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.hiyo.channel.component.topbar.a r2 = r0.f;
        if (r2 == null) goto L6;
        r2.a();
        return;
    }

    private static final void J3(i r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.hiyo.channel.component.topbar.a r2 = r0.f;
        if (r2 == null) goto L6;
        r2.a();
        return;
    }

    private static final void K3(i r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.hiyo.channel.component.topbar.a r2 = r0.f;
        if (r2 == null) goto L6;
        r2.a();
        return;
    }

    public static /* synthetic */ void r3(i r0, View r1) {
        H3(r0, r1);
    }

    public static /* synthetic */ void s3(i r0, View r1) {
        C3(r0, r1);
    }

    public static /* synthetic */ void t3(i r0, View r1) {
        K3(r0, r1);
    }

    public static /* synthetic */ void u3(i r0, View r1) {
        D3(r0, r1);
    }

    public static /* synthetic */ void v3(i r0, View r1) {
        J3(r0, r1);
    }

    public static /* synthetic */ void w3(i r0, View r1) {
        B3(r0, r1);
    }

    private final void y3() {
        com.yy.hiyo.channel.component.topbar.a r0 = this.f;
        if (r0 == null) goto L6;
        r0.clickBack();
        return;
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void A1() {
        com.yy.hiyo.channel.component.topbar.g.a.j(this);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void A6() {
        com.yy.hiyo.channel.component.topbar.g.a.g(this);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void D4(long r2) {
        this.d.q.setText(String.valueOf(r2));
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void E2(@Nullable String r1, int r2, long r3) {
        com.yy.hiyo.channel.component.topbar.g.a.t(this, r1, r2, r3);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void I5() {
        com.yy.hiyo.channel.component.topbar.g.a.C(this);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void J4(boolean r1) {
        com.yy.hiyo.channel.component.topbar.g.a.G(this, r1);
    }

    public final void L3(@NotNull e1 r7) {
        Intrinsics.checkNotNullParameter(r7, "levelInfo");
        List<Integer[]> r0 = s8.b.d();
        if (r7.b() != 0) goto L6;
        YYView r8 = this.d.h;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.ivLevelProfileBg");
        k.E(r8);
        YYImageView r9 = this.d.d;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.iconLevel");
        k.E(r9);
        YYTextView r10 = this.d.p;
        Intrinsics.checkNotNullExpressionValue(r10, "binding.tvLevel");
        k.E(r10);
        YYImageView r11 = this.d.f;
        Intrinsics.checkNotNullExpressionValue(r11, "binding.iconLevelBg");
        k.E(r11);
        this.d.g.setBackgroundResource(R.color.transparent);
        return;
    L6:
        YYView r1 = this.d.h;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.ivLevelProfileBg");
        k.Y(r1);
        YYImageView r2 = this.d.d;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.iconLevel");
        k.Y(r2);
        YYTextView r3 = this.d.p;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.tvLevel");
        k.Y(r3);
        YYImageView r4 = this.d.f;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.iconLevelBg");
        k.Y(r4);
        m.l("VirtualTopView", "updateLevelInfo roomLevelConfig:" + r0, new Object[0]);
        this.d.p.setText("Lv." + r7.b());
        if (r7.b() < r0.get(0)[0].intValue()) goto L13;
        if (r7.b() > r0.get(0)[1].intValue()) goto L13;
        this.d.h.setBackgroundResource(R.drawable.bg_space_large_profile_level_1);
        this.d.g.setBackgroundResource(R.drawable.border_level_profile_1);
        this.d.f.setImageResource(R.drawable.bg_space_profile_level_1);
        YYImageView r12 = this.d.d;
        int r5 = R.drawable.icon_vsrpl_level_icon_one;
    L11:
        r12.setImageResource(r5);
        return;
    L13:
        if (r7.b() < r0.get(1)[0].intValue()) goto L18;
        if (r7.b() > r0.get(1)[1].intValue()) goto L18;
        this.d.h.setBackgroundResource(R.drawable.bg_space_large_profile_level_2);
        this.d.g.setBackgroundResource(R.drawable.border_level_profile_2);
        this.d.f.setImageResource(R.drawable.bg_space_profile_level_2);
        r12 = this.d.d;
        r5 = R.drawable.icon_vsrpl_level_icon_two;
    L18:
        if (r7.b() >= r0.get(2)[0].intValue()) goto L20;
    L22:
        this.d.h.setBackgroundResource(R.drawable.bg_space_large_profile_level_4);
        this.d.g.setBackgroundResource(R.drawable.border_level_profile_4);
        this.d.f.setImageResource(R.drawable.bg_space_profile_level_3);
        r12 = this.d.d;
        r5 = R.drawable.icon_vsrpl_level_icon_four;
        goto L11
    L20:
        if (r7.b() > r0.get(2)[1].intValue()) goto L22;
        this.d.h.setBackgroundResource(R.drawable.bg_space_large_profile_level_3);
        this.d.g.setBackgroundResource(R.drawable.border_level_profile_3);
        this.d.f.setImageResource(R.drawable.bg_space_profile_level_3);
        r12 = this.d.d;
        r5 = R.drawable.icon_vsrpl_level_icon_three;
        goto L11
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void N1(int r1) {
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void Oa(boolean r1) {
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void Qb(@DrawableRes int r1) {
        com.yy.hiyo.channel.component.topbar.g.a.k(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void T7() {
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void V4(boolean r1, @Nullable String r2) {
        com.yy.hiyo.channel.component.topbar.g.a.s(this, r1, r2);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void Y9(boolean r1) {
        com.yy.hiyo.channel.component.topbar.g.a.E(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void b2() {
        com.yy.hiyo.channel.component.topbar.g.a.i(this);
    }

    @NotNull
    public final m2 getBinding() {
        return this.d;
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    @Nullable
    public YYPlaceHolderView getFamilyOfficialHolder() {
        return com.yy.hiyo.channel.component.topbar.g.a.a(this);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    @Nullable
    public View getJoinView() {
        return com.yy.hiyo.channel.component.topbar.g.a.b(this);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    @Nullable
    public YYPlaceHolderView getNoticeHolder() {
        return com.yy.hiyo.channel.component.topbar.g.a.c(this);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    @Nullable
    public View getNoticeView() {
        return com.yy.hiyo.channel.component.topbar.g.a.d(this);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    @Nullable
    public YYPlaceHolderView getPartyHolder() {
        return com.yy.hiyo.channel.component.topbar.g.a.e(this);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    @NotNull
    public Point getRoomNumberPoint() {
        return new Point(-1, -1);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    @Nullable
    public View getTopContentView() {
        return com.yy.hiyo.channel.component.topbar.g.a.f(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void hideBackBtn() {
        com.yy.hiyo.channel.component.topbar.g.a.h(this);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void j1(boolean r1) {
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void jb(@NotNull String r1, int r2) {
        com.yy.hiyo.channel.component.topbar.g.a.B(this, r1, r2);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void k9(boolean r1) {
        com.yy.hiyo.channel.component.topbar.g.a.D(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void n9(boolean r1) {
        com.yy.hiyo.channel.component.topbar.g.a.H(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void r4() {
        com.yy.hiyo.channel.component.topbar.g.a.r(this);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void setAudienceOnlineText(long r1) {
        com.yy.hiyo.channel.component.topbar.g.a.l(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void setAudienceOnlineVisibly(boolean r1) {
        com.yy.hiyo.channel.component.topbar.g.a.m(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void setBg(@Nullable String r1) {
        com.yy.hiyo.channel.component.topbar.g.a.n(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void setChangeRoomVisibly(boolean r1) {
        com.yy.hiyo.channel.component.topbar.g.a.o(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void setChannelMemberNum(long r1) {
        com.yy.hiyo.channel.component.topbar.g.a.p(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void setContentLayoutStatus(boolean r1) {
        com.yy.hiyo.channel.component.topbar.g.a.q(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void setJoinView(int r1) {
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void setLockView(int r1) {
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void setOnViewClickListener(@Nullable com.yy.hiyo.channel.component.topbar.a r1) {
        this.f = r1;
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void setOnlinePeople(long r1) {
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void setOnlinePeopleDisplay(@Nullable List<UserInfo> r1) {
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setPresenter(@NonNull com.yy.hiyo.mvp.base.e r1) {
        com.yy.hiyo.mvp.base.f.a(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void setPrivateView(int r1) {
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void setRoomName(@Nullable String r2) {
        this.d.l.setText(r2);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void setSettingHighlight(boolean r1) {
        com.yy.hiyo.channel.component.topbar.g.a.u(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void setSettingPageRedPoint(boolean r1) {
        com.yy.hiyo.channel.component.topbar.g.a.v(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void setShowLBSPoint(boolean r1) {
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void setShowNewBgPoint(boolean r1) {
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void setSingleOnlineText(long r1) {
        com.yy.hiyo.channel.component.topbar.g.a.w(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void setSingleOnlineVisibly(boolean r1) {
        com.yy.hiyo.channel.component.topbar.g.a.x(this, r1);
    }

    public void setTopSetting(int r1) {
        com.yy.hiyo.channel.component.topbar.g.a.y(this, r1);
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setViewModel(@NonNull com.yy.hiyo.mvp.base.e r1) {
        com.yy.hiyo.mvp.base.f.b(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void setViewVisible(boolean r1) {
        if (r1 == false) goto L4;
        k.Y(this);
        return;
    L4:
        k.J(this);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void wb(@NotNull String r1) {
        com.yy.hiyo.channel.component.topbar.g.a.A(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void y7(@NotNull t<FamilyLvConf> r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void y9() {
    }

    public void z3() {
        this.d.b.setOnClickListener(new c(this));
        this.d.m.setOnClickListener(new d(this));
        this.d.n.setOnClickListener(new e(this));
        this.d.q.setOnClickListener(new f(this));
        this.d.l.setOnClickListener(new g(this));
        this.d.g.setOnClickListener(new h(this));
    }
}
