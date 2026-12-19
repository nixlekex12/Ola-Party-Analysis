package com.yy.hiyo.channel.plugins.general.topbar;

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
import com.yy.appbase.widget.MarqueeTextView;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.i;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.component.topbar.g;
import com.yy.hiyo.mvp.base.x;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.extensions.k;
import com.yy.weight.image.CircleImageView;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.family.FamilyLvConf;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class f extends YYConstraintLayout implements g, View.OnClickListener {

    @NotNull
    private final com.yy.hiyo.channel.plugins.general.databinding.g d;

    @Nullable
    private com.yy.hiyo.channel.component.topbar.a f;

    @Nullable
    private GeneralTopPresenter g;

    @NotNull
    private x h;
    private int i;

    public f(@NotNull Context r4) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r1 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.plugins.general.databinding.g r6 = com.yy.hiyo.channel.plugins.general.databinding.g.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r6, "bindingInflate(this, Lay…pGeneralBinding::inflate)");
        this.d = r6;
        this.h = x.c.a(this);
        this.i = R.drawable.ico_channel_top_roomname_arrow_white;
        s3();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r7 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");
        r6 = com.yy.hiyo.channel.plugins.general.databinding.g.b(r7, this);
        goto L7
    }

    public static /* synthetic */ void r3(f r0, FamilyLvConf r1) {
        t3(r0, r1);
    }

    private static final void t3(f r2, FamilyLvConf r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        RecycleImageView r0 = r2.d.i;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.ivBottomRight");
        k.Y(r0);
        com.yy.base.imageloader.g.C(r2.d.i, r3.icon, 30, 30);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void A1() {
        g.a.j(this);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void A6() {
        g.a.g(this);
        RecycleImageView r0 = this.d.r;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.spaceIv");
        k.E(r0);
        YYTextView r1 = this.d.s;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.spaceIvRedPoint");
        k.E(r1);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void D4(long r1) {
        g.a.F(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void E2(@Nullable String r7, int r8, long r9) {
        com.yy.hiyo.channel.base.utils.a.a.b(r8, r7, r9, this.d.d);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void I5() {
        g.a.C(this);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void J4(boolean r1) {
        g.a.G(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void N1(int r1) {
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void Oa(boolean r1) {
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void Qb(@DrawableRes int r1) {
        g.a.k(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void T7() {
        this.d.l.setVisibility(8);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void V4(boolean r1, @Nullable String r2) {
        g.a.s(this, r1, r2);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void Y9(boolean r1) {
        g.a.E(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void b2() {
        RecycleImageView r0 = this.d.k;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.ivMember");
        k.Y(r0);
        YYTextView r1 = this.d.w;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.tvMemberNum");
        k.Y(r1);
        MarqueeTextView r2 = this.d.u;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.tipNewPost");
        k.E(r2);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    @Nullable
    public YYPlaceHolderView getFamilyOfficialHolder() {
        return k.m(this, R.id.familyOfficialHolder);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    @Nullable
    public View getJoinView() {
        return this.d.l;
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    @Nullable
    public YYPlaceHolderView getNoticeHolder() {
        return g.a.c(this);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    @Nullable
    public View getNoticeView() {
        return g.a.d(this);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    @Nullable
    public YYPlaceHolderView getPartyHolder() {
        return k.m(this, R.id.partyHolder);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    @NotNull
    public Point getRoomNumberPoint() {
        return new Point(-1, -1);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    @Nullable
    public View getTopContentView() {
        return this.d.v;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void hideBackBtn() {
        g.a.h(this);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void j1(boolean r4) {
        GeneralTopPresenter r0 = this.g;
        boolean r1 = false;
        if (r0 == null) goto L11;
        e0 r2 = r0.getChannel();
        if (r2 == null) goto L11;
        EnterParam r3 = r2.v();
        if (r3 == null) goto L11;
        HashMap<String, Object> r5 = r3.extra;
        if (r5 == null) goto L11;
        boolean r6 = Intrinsics.c(r5.get("imApplyJoinBase"), Boolean.TRUE);
    L12:
        YYTextView r7 = this.d.l;
        if (r4 == false) goto L16;
        if (r6 == true) goto L16;
        r1 = true;
    L16:
        r7.setEnabled(r1);
        if (r4 == false) goto L20;
        if (r6 == true) goto L20;
        this.d.l.setBackground(x0.e(R.drawable.bg_general_top_join));
        this.d.l.setTextColor(-1);
        YYTextView r8 = this.d.l;
        int r9 = R.string.title_top_join;
    L21:
        r8.setText(x0.k(r9));
        return;
    L20:
        this.d.l.setBackground(x0.e(R.drawable.bg_disable_top_join));
        this.d.l.setTextColor(i.e("#ffffff"));
        r8 = this.d.l;
        r9 = R.string.btn_bottom_guest_join_approving;
    L11:
        r6 = false;
        goto L12
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void jb(@NotNull String r1, int r2) {
        g.a.B(this, r1, r2);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void k9(boolean r1) {
        g.a.D(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void n9(boolean r2) {
        RecycleImageView r0 = this.d.q;
        if (r2 == false) goto L5;
        int r3 = 0;
    L6:
        r0.setVisibility(r3);
        return;
    L5:
        r3 = 8;
        goto L6
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View r6) {
        if (r6 == null) goto L4;
        Integer r7 = Integer.valueOf(r6.getId());
    L6:
        if (r7 == null) goto L14;
        if (r7.intValue() != R.id.joinTv) goto L14;
        com.yy.hiyo.channel.component.topbar.a r8 = this.f;
        if (r8 == null) goto L93;
        r8.d();
        return;
    L93:
        return;
    L14:
        if (r7 == null) goto L22;
        if (r7.intValue() != R.id.backIv) goto L22;
        com.yy.hiyo.channel.component.topbar.a r9 = this.f;
        if (r9 == null) goto L95;
        r9.clickBack();
        return;
    L95:
        return;
    L22:
        if (r7 == null) goto L30;
        if (r7.intValue() != R.id.shareIv) goto L30;
        com.yy.hiyo.channel.component.topbar.a r10 = this.f;
        if (r10 == null) goto L97;
        r10.c();
        return;
    L97:
        return;
    L30:
        if (r7 == null) goto L38;
        if (r7.intValue() != R.id.coverIv) goto L38;
        com.yy.hiyo.channel.component.topbar.a r11 = this.f;
        if (r11 == null) goto L99;
    L36:
        r11.b();
        return;
    L99:
        return;
    L38:
        if (r7 == null) goto L46;
        if (r7.intValue() != R.id.roomNameTv) goto L46;
        com.yy.hiyo.channel.component.topbar.a r12 = this.f;
        if (r12 == null) goto L101;
        r12.l();
        return;
    L101:
        return;
    L46:
        if (r7 == null) goto L54;
        if (r7.intValue() != R.id.spaceIv) goto L54;
        com.yy.hiyo.channel.component.topbar.a r13 = this.f;
        if (r13 == null) goto L103;
    L52:
        r13.i();
        return;
    L103:
        return;
    L54:
        if (r7 != null) goto L57;
    L61:
        boolean r2 = false;
        if (r7 == null) goto L68;
        if (r7.intValue() != R.id.iv_member) goto L68;
    L66:
        boolean r1 = true;
    L74:
        if (r1 == false) goto L76;
    L75:
        r2 = true;
    L81:
        if (r2 == false) goto L86;
        r11 = this.f;
        if (r11 != null) goto L36;
        return;
    L86:
        if (r7 != null) goto L89;
        return;
    L89:
        if (r7.intValue() != R.id.tipNewPost) goto L108;
        r13 = this.f;
        if (r13 != null) goto L52;
        return;
    L108:
        return;
    L76:
        if (r7 == null) goto L81;
        if (r7.intValue() != R.id.roomNameTv) goto L81;
    L68:
        if (r7 != null) goto L71;
    L73:
        r1 = false;
        goto L74
    L71:
        if (r7.intValue() != R.id.tv_member_num) goto L73;
    L57:
        if (r7.intValue() != R.id.crawlerMoreTv) goto L61;
        com.yy.hiyo.channel.component.topbar.a r14 = this.f;
        if (r14 == null) goto L105;
        r14.j();
        return;
    L105:
        return;
    L4:
        r7 = null;
        goto L6
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void r4() {
        setBackgroundColor(i.e("#4dffc7cc"));
        this.d.b.setImageResource(R.drawable.nav_back_white);
        this.d.f.setVisibility(8);
        this.d.o.setTextColor(-1);
        this.d.l.setVisibility(8);
        this.d.t.setVisibility(8);
        this.d.q.setVisibility(8);
        this.d.g.setVisibility(0);
        this.d.g.setOnClickListener(this);
    }

    public void s3() {
        setClipChildren(false);
        setClipToPadding(false);
        this.d.l.setOnClickListener(this);
        this.d.b.setOnClickListener(this);
        this.d.q.setOnClickListener(this);
        this.d.d.setOnClickListener(this);
        this.d.o.setOnClickListener(this);
        this.d.r.setOnClickListener(this);
        this.d.k.setOnClickListener(this);
        this.d.w.setOnClickListener(this);
        this.d.o.setOnClickListener(this);
        this.d.u.setOnClickListener(this);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void setAudienceOnlineText(long r1) {
        g.a.l(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void setAudienceOnlineVisibly(boolean r1) {
        g.a.m(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void setBg(@Nullable String r2) {
        if (r.e(r2) == true) goto L6;
        setBackgroundColor(i.e(r2));
        return;
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void setChangeRoomVisibly(boolean r1) {
        g.a.o(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void setChannelMemberNum(long r2) {
        this.d.w.setText(String.valueOf(r2));
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void setContentLayoutStatus(boolean r1) {
        g.a.q(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void setJoinView(int r5) {
        GeneralTopPresenter r0 = this.g;
        if (r0 != null) goto L5;
    L7:
        boolean r1 = false;
    L9:
        if (r1 == false) goto L12;
        this.d.l.setVisibility(8);
        return;
    L12:
        if (r5 == 0) goto L18;
        if (r5 != 1) goto L20;
        this.d.l.setVisibility(0);
        com.yy.hiyo.channel.component.topbar.a r6 = this.f;
        if (r6 == null) goto L20;
        r6.h();
    L20:
        if (this.d.l.getVisibility() != 0) goto L23;
        j1(true);
        return;
    L23:
        return;
    L18:
        this.d.l.setVisibility(8);
        goto L20
    L5:
        if (r0.Qg() != true) goto L7;
        r1 = true;
        goto L9
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void setLockView(int r1) {
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void setOnViewClickListener(@Nullable com.yy.hiyo.channel.component.topbar.a r1) {
        this.f = r1;
        if (r1 == null) goto L6;
        r1.h();
        return;
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void setOnlinePeople(long r1) {
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void setOnlinePeopleDisplay(@Nullable List<UserInfo> r1) {
    }

    public void setPresenter(@NotNull com.yy.hiyo.channel.component.topbar.e r2) {
        Intrinsics.checkNotNullParameter(r2, "presenter");
        if ((r2 instanceof GeneralTopPresenter) == false) goto L6;
        this.g = (GeneralTopPresenter) r2;
        return;
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setPresenter(com.yy.hiyo.mvp.base.e r1) {
        setPresenter((com.yy.hiyo.channel.component.topbar.e) r1);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void setPrivateView(int r1) {
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void setRoomName(@Nullable String r2) {
        this.d.o.setText(r2);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void setSettingHighlight(boolean r1) {
        g.a.u(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void setSettingPageRedPoint(boolean r2) {
        CircleImageView r0 = this.d.p;
        if (r2 == false) goto L5;
        int r3 = 0;
    L6:
        r0.setVisibility(r3);
        return;
    L5:
        r3 = 8;
        goto L6
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void setShowLBSPoint(boolean r1) {
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void setShowNewBgPoint(boolean r1) {
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void setSingleOnlineText(long r1) {
        g.a.w(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void setSingleOnlineVisibly(boolean r1) {
        g.a.x(this, r1);
    }

    public final void setTagIcon(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.URL);
        RecycleImageView r0 = this.d.c;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.channelTag");
        k.Y(r0);
        com.yy.base.imageloader.g.C(this.d.c, r3, 16, 16);
    }

    public void setTopSetting(int r1) {
        g.a.y(this, r1);
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setViewModel(@NonNull com.yy.hiyo.mvp.base.e r1) {
        com.yy.hiyo.mvp.base.f.b(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void setViewVisible(boolean r1) {
        g.a.z(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void wb(@NotNull String r1) {
        g.a.A(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void y7(@NotNull t<FamilyLvConf> r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        r3.j(this.h, new e(this));
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void y9() {
    }
}
