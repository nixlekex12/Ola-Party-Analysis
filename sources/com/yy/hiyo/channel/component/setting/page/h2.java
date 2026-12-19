package com.yy.hiyo.channel.component.setting.page;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.channel.base.bean.ChannelUser;
import com.yy.hiyo.channel.component.setting.adapter.GroupItemListAdapter;
import com.yy.hiyo.channel.component.setting.callback.IGroupItem;
import com.yy.hiyo.channel.component.setting.view.ChannelManagerTopBar;
import com.yy.hiyo.channel.component.setting.view.ChannelMemberTopBar;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.uinfo.api.uinfo.ESexType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class h2 extends YYFrameLayout implements com.yy.hiyo.channel.component.setting.callback.r, View.OnClickListener {

    @NotNull
    private final com.yy.hiyo.channel.component.setting.callback.s a;

    @NotNull
    private final com.yy.hiyo.channel.databinding.z1 b;

    @NotNull
    private final String c;

    @NotNull
    private final GroupItemListAdapter<IGroupItem<?>> d;
    private boolean f;
    private boolean g;
    private int h;
    private long i;

    @NotNull
    private final a j;

    public static final class a implements ChannelMemberTopBar.b {
        final /* synthetic */ h2 a;

        a(h2 r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.setting.view.ChannelMemberTopBar.b
        public void R(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CONTENT);
            h2.lc(this.a).R(r2);
        }

        @Override // com.yy.hiyo.channel.component.setting.view.ChannelMemberTopBar.b
        public void X() {
            h2.lc(this.a).X();
        }

        @Override // com.yy.hiyo.channel.component.setting.view.ChannelMemberTopBar.b
        @Nullable
        public DefaultWindow getCurWindow() {
            return h2.lc(this.a).getCurWindow();
        }

        @Override // com.yy.hiyo.channel.component.setting.view.ChannelMemberTopBar.b
        public void ma() {
            h2.lc(this.a).qo(!h2.mc(this.a));
        }

        @Override // com.yy.hiyo.channel.component.setting.view.ChannelMemberTopBar.b
        public void onBack() {
            h2.lc(this.a).onBack();
        }
    }

    public h2(@NotNull Context r5, @NotNull com.yy.hiyo.channel.component.setting.callback.s r6) {
        Intrinsics.checkNotNullParameter(r5, "context");
        Intrinsics.checkNotNullParameter(r6, "callback");
        super(r5);
        this.a = r6;
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.databinding.z1 r8 = com.yy.hiyo.channel.databinding.z1.c(r2, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …inding::inflate\n        )");
        this.b = r8;
        this.c = "ManageIdentifyPage";
        this.g = true;
        this.i = 1;
        this.j = new a(this);
        r8.h.setOnClickListener(this);
        xc();
        r8.i.c.L(false);
        r8.i.c.K(true);
        r8.i.b.setLayoutManager(new LinearLayoutManager(r5));
        GroupItemListAdapter<IGroupItem<?>> r9 = new GroupItemListAdapter(this);
        this.d = r9;
        r8.i.b.setAdapter(r9);
        r8.i.c.R(new g2(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r10 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r8 = com.yy.hiyo.channel.databinding.z1.c(r10, this, true);
        goto L7
    }

    private final void Ec(List<? extends IGroupItem<?>> r7, boolean r8) {
        this.g = r8;
        Iterator<T> r9 = r7.iterator();
    L3:
        boolean r1 = true;
        com.yy.hiyo.channel.component.setting.data.b r3 = null;
        if (r9.hasNext() == false) goto L11;
        Object r0 = r9.next();
        if (((IGroupItem) r0).type() != 2) goto L8;
        boolean r4 = true;
    L9:
        if (r4 == false) goto L3;
    L13:
        if ((r0 instanceof com.yy.hiyo.channel.component.setting.data.b) == false) goto L15;
        r3 = (com.yy.hiyo.channel.component.setting.data.b) r0;
    L15:
        if (r3 != null) goto L18;
        return;
    L18:
        if (this.f == true) goto L21;
        if (r8 == false) goto L21;
    L22:
        r3.d(r1);
        return;
    L21:
        r1 = false;
        goto L22
    L8:
        r4 = false;
        goto L9
    L11:
        r0 = null;
        goto L13
    }

    private static final void Kc(h2 r0, com.yy.hiyo.channel.component.setting.data.i r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$memberItem");
        r0.a.h8(-1, r1);
    }

    private final List<IGroupItem<?>> Sc(List<? extends IGroupItem<?>> r4) {
        ArrayList r0 = new ArrayList();
        r0.addAll(r4);
        Iterator<? extends IGroupItem<?>> r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L10;
        IGroupItem<?> r1 = r5.next();
        if ((r1 instanceof com.yy.hiyo.channel.component.setting.data.i) == false) goto L4;
        if (this.d.r().contains(r1) == false) goto L4;
        r0.remove(r1);
        goto L4
    L10:
        return r0;
    }

    public static /* synthetic */ void gc(h2 r0, com.scwang.smartrefresh.layout.api.i r1) {
        jc(r0, r1);
    }

    public static /* synthetic */ void hc(h2 r0, com.yy.hiyo.channel.component.setting.data.i r1, View r2) {
        Kc(r0, r1, r2);
    }

    private static final void jc(h2 r1, com.scwang.smartrefresh.layout.api.i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        r1.a.t1();
    }

    public static final /* synthetic */ com.yy.hiyo.channel.component.setting.callback.s lc(h2 r0) {
        return r0.a;
    }

    public static final /* synthetic */ boolean mc(h2 r0) {
        return r0.f;
    }

    private final void xc() {
        ChannelManagerTopBar r0 = this.b.p;
        String r1 = com.yy.base.utils.x0.k(R.string.title_group_edit_identify);
        Intrinsics.checkNotNullExpressionValue(r1, "getString(R.string.title_group_edit_identify)");
        r0.setRightBtn(r1);
        this.b.p.setCallback(this.j);
    }

    public final void Ac(@NotNull com.yy.hiyo.channel.component.setting.data.i r2) {
        Intrinsics.checkNotNullParameter(r2, "item");
        if (this.d.r().contains(r2) == true) goto L6;
        this.d.t(r2);
        return;
    }

    public final void Bc(@NotNull List<? extends IGroupItem<?>> r3) {
        Intrinsics.checkNotNullParameter(r3, "datas");
        this.b.j.setVisibility(8);
        List<IGroupItem<?>> r4 = Sc(r3);
        this.b.i.c.r();
        this.d.u(r4);
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.r
    public void C5(int r1) {
        com.yy.hiyo.channel.component.setting.callback.r.a.g(this, r1);
    }

    public final void Cc(int r2) {
        this.d.x(r2);
    }

    public final void Fc(int r6, long r7) {
        boolean r3 = false;
        this.b.d.setText(com.yy.base.utils.x0.l(R.string.hint_channel_current_master_count, new Object[]{Integer.valueOf(r6), Long.valueOf(r7)}));
        this.h = r6;
        this.i = r7;
        List<? extends IGroupItem<?>> r0 = this.d.r();
        if (r6 >= r7) goto L5;
        r3 = true;
    L5:
        Ec(r0, r3);
        this.d.notifyDataSetChanged();
    }

    public final void Ic(@Nullable String r1, int r2) {
        if (r1 == null) goto L5;
        this.b.j.setVisibility(0);
        return;
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.r
    public boolean J() {
        return this.a.J();
    }

    public final void Jc(@NotNull final com.yy.hiyo.channel.component.setting.data.i r7) {
        Intrinsics.checkNotNullParameter(r7, "memberItem");
        this.b.c.b().setVisibility(0);
        this.b.c.b().setOnClickListener(new f2(this, r7));
        UserInfoKS r0 = r7.c().c();
        if (r0 == null) goto L32;
        String r2 = r0.nick;
        Intrinsics.checkNotNullExpressionValue(r2, "it.nick");
        ChannelUser r3 = r7.c().a();
        boolean r4 = true;
        if (r3 != null) goto L7;
    L9:
        r4 = false;
    L10:
        if (r4 == false) goto L23;
        ChannelUser r5 = r7.c().a();
        String r6 = null;
        if (r5 == null) goto L14;
        String r8 = r5.remark;
    L16:
        if (com.yy.base.utils.r.e(r8) == true) goto L23;
        ChannelUser r9 = r7.c().a();
        if (r9 == null) goto L20;
        r6 = r9.remark;
    L20:
        if (r6 != null) goto L22;
        r2 = "";
        goto L23
    L22:
        Intrinsics.checkNotNullExpressionValue(r6, "memberItem.data().groupUser?.remark ?: \"\"");
        r2 = r6;
        goto L23
    L14:
        r8 = null;
    L23:
        this.b.c.o.setText(r2);
        com.yy.base.imageloader.g.K(this.b.c.c, r0.avatar, R.drawable.icon_avatar_default_female);
        if (TextUtils.isEmpty(r0.lastLoginLocation) == true) goto L26;
        String r10 = r0.lastLoginLocation;
        String r11 = "it.lastLoginLocation";
    L27:
        Intrinsics.checkNotNullExpressionValue(r10, r11);
        this.b.c.b.setText(com.yy.base.utils.m.e(r0.birthday) + ',' + r10);
        if (r0.sex != ESexType.ESTFemale.getValue()) goto L30;
        YYImageView r1 = this.b.c.h;
        int r12 = R.drawable.icon_round_female;
    L31:
        r1.setImageResource(r12);
        goto L32
    L30:
        r1 = this.b.c.h;
        r12 = R.drawable.icon_round_male;
        goto L31
    L26:
        r10 = com.yy.base.utils.x0.k(R.string.profile_no_location);
        r11 = "getString(R.string.profile_no_location)";
        goto L27
    L7:
        if (r3.isShowChannelNick != true) goto L9;
    L32:
        ChannelUser r13 = r7.c().a();
        if (r13 == null) goto L54;
        int r14 = r13.roleType;
        if (r14 != 5) goto L37;
        YYImageView r15 = this.b.c.j;
        int r16 = R.drawable.icon_group_member;
    L44:
        r15.setImageDrawable(com.yy.base.utils.x0.e(r16));
    L46:
        if (r7.c().a() == null) goto L52;
        ChannelUser r17 = r7.c().a();
        Intrinsics.e(r17);
        if (r17.isShowChannelTitle == false) goto L52;
        ChannelUser r18 = r7.c().a();
        Intrinsics.e(r18);
        if (com.yy.base.utils.r.e(r18.channelTitleName) == true) goto L52;
        this.b.c.g.setVisibility(0);
        YYTextView r19 = this.b.c.n;
        ChannelUser r20 = r7.c().a();
        Intrinsics.e(r20);
        r19.setText(r20.channelTitleName);
        int r21 = com.yy.base.utils.w0.d(2.0f);
        YYTextView r22 = this.b.c.n;
        ChannelUser r23 = r7.c().a();
        Intrinsics.e(r23);
        r22.setBackground(com.yy.base.utils.p.c(r21, com.yy.base.utils.i.e(r23.channelTitleBg)));
        return;
    L52:
        this.b.c.g.setVisibility(8);
        return;
    L37:
        if (r14 != 10) goto L39;
        r15 = this.b.c.j;
        r16 = R.drawable.icon_group_administrator;
        goto L44
    L39:
        if (r14 == 15) goto L41;
        this.b.c.j.setVisibility(8);
        goto L46
    L41:
        r15 = this.b.c.j;
        r16 = R.drawable.icon_group_host;
        goto L44
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.r
    public void K3(int r2, int r3) {
        com.yy.hiyo.channel.component.setting.callback.r.a.i(this, r2, r3);
        if (r2 < 0) goto L5;
    L7:
        if (r2 == 0) goto L9;
    L13:
        List<T> r4 = this.d.r();
        if (r4 != 0) goto L17;
        return;
    L17:
        if (r2 < r4.size()) goto L19;
        return;
    L19:
        this.a.h8(r2, (IGroupItem) r4.get(r2));
        return;
    L9:
        if (this.g == true) goto L13;
        if (getMyRole() != 15) goto L13;
        return;
    L5:
        if (r2 < this.d.getItemCount()) goto L7;
    }

    public final void Mc(@Nullable Boolean r3) {
        if (r3 == null) goto L8;
        r3.booleanValue();
        this.b.c.b().setVisibility(0);
        if (r3.booleanValue() == false) goto L6;
        this.b.c.m.setVisibility(0);
        return;
    L6:
        this.b.c.m.setVisibility(8);
        return;
    }

    public final void Nc(boolean r2) {
        this.b.p.setRightBtnVisible(r2);
    }

    public final void Oc(@NotNull HashMap<Long, Boolean> r11) {
        Intrinsics.checkNotNullParameter(r11, "onlineData");
        List<T> r0 = this.d.r();
        Iterator<Map.Entry<Long, Boolean>> r12 = r11.entrySet().iterator();
    L4:
        if (r12.hasNext() == false) goto L31;
        Map.Entry<Long, Boolean> r1 = r12.next();
        Iterator r2 = r0.iterator();
    L6:
        Object r4 = null;
        com.yy.hiyo.channel.component.setting.data.i r5 = null;
        if (r2.hasNext() == false) goto L22;
        Object r3 = r2.next();
        IGroupItem r6 = (IGroupItem) r3;
        if ((r6 instanceof com.yy.hiyo.channel.component.setting.data.i) == false) goto L11;
        r5 = (com.yy.hiyo.channel.component.setting.data.i) r6;
    L11:
        boolean r7 = false;
        if (r5 == null) goto L20;
        com.yy.hiyo.channel.component.setting.data.g r8 = r5.c();
        if (r8 == null) goto L20;
        UserInfoKS r9 = r8.c();
        if (r9 == null) goto L20;
        if (r9.uid != r1.getKey().longValue()) goto L20;
        r7 = true;
    L20:
        if (r7 == false) goto L6;
        r4 = r3;
    L22:
        IGroupItem r10 = (IGroupItem) r4;
        if (r10 == null) goto L4;
        if ((r10 instanceof com.yy.hiyo.channel.component.setting.data.i) == false) goto L4;
        com.yy.hiyo.channel.component.setting.data.g r13 = ((com.yy.hiyo.channel.component.setting.data.i) r10).c();
        if (r1.getValue().booleanValue() == false) goto L29;
        long r14 = 1;
    L30:
        r13.d(r14);
        goto L4
    L29:
        r14 = 0;
        goto L30
    L31:
        this.d.notifyDataSetChanged();
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.r
    public void Z2(int r1, int r2, boolean r3, @Nullable com.yy.hiyo.channel.component.setting.data.i r4) {
        com.yy.hiyo.channel.component.setting.callback.r.a.h(this, r1, r2, r3, r4);
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.r
    public void Za(int r4) {
        Object r0 = this.d.r().get(r4);
        if ((r0 instanceof com.yy.hiyo.channel.component.setting.data.i) == false) goto L5;
        com.yy.hiyo.channel.component.setting.data.i r1 = (com.yy.hiyo.channel.component.setting.data.i) r0;
    L6:
        if (r1 == null) goto L9;
        this.a.mo758do(r4, r1, r1.e());
        return;
    L9:
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.r
    public boolean d1(@Nullable Long r2) {
        return this.a.d1(r2);
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.r
    public void ea(int r1, @NotNull View r2) {
        com.yy.hiyo.channel.component.setting.callback.r.a.j(this, r1, r2);
    }

    @NotNull
    public final GroupItemListAdapter<IGroupItem<?>> getAdapter() {
        return this.d;
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.r
    @NotNull
    public String getCurrentSearchKey() {
        return this.b.p.getQuery();
    }

    public final boolean getEditState() {
        return this.f;
    }

    public final int getMode() {
        return this.b.p.getMode();
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.r
    public int getMyRole() {
        return this.a.getMyRole();
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View r3) {
        boolean r0 = false;
        if (r3 != null) goto L5;
    L7:
        if (r0 == false) goto L10;
        this.a.B9();
        return;
    L10:
        return;
    L5:
        if (r3.getId() != R.id.help_img) goto L7;
        r0 = true;
        goto L7
    }

    public final void pc() {
        boolean r0 = !this.f;
        this.f = r0;
        if (r0 == false) goto L5;
        ChannelManagerTopBar r1 = this.b.p;
        String r2 = com.yy.base.utils.x0.k(R.string.cancel);
        String r3 = "getString(R.string.cancel)";
    L6:
        Intrinsics.checkNotNullExpressionValue(r2, r3);
        r1.setRightBtn(r2);
        Ec(this.d.r(), this.g);
        this.d.notifyDataSetChanged();
        return;
    L5:
        r1 = this.b.p;
        r2 = com.yy.base.utils.x0.k(R.string.title_group_edit_identify);
        r3 = "getString(R.string.title_group_edit_identify)";
        goto L6
    }

    public final void qc(int r2) {
        this.b.p.b0(r2);
    }

    public final void setChannelHostViewVisible(boolean r2) {
        Group r0 = this.b.f;
        if (r2 == false) goto L5;
        int r3 = 0;
    L6:
        r0.setVisibility(r3);
        return;
    L5:
        r3 = 8;
        goto L6
    }

    public final void setChannelStaticViewVisible(int r2) {
        this.b.g.setVisibility(r2);
    }

    public final void setData(@NotNull List<? extends IGroupItem<?>> r6) {
        Intrinsics.checkNotNullParameter(r6, "datas");
        this.b.j.setVisibility(8);
        this.b.i.c.r();
        if (this.h >= this.i) goto L5;
        boolean r0 = true;
    L6:
        Ec(r6, r0);
        this.d.setData(r6);
        return;
    L5:
        r0 = false;
        goto L6
    }

    public final void setIsGroupParty(boolean r3) {
        if (r3 == false) goto L4;
        ChannelManagerTopBar r4 = this.b.p;
        String r0 = com.yy.base.utils.x0.k(R.string.tip_search_member);
        String r1 = "getString(R.string.tip_search_member)";
    L5:
        Intrinsics.checkNotNullExpressionValue(r0, r1);
        r4.setSearchTip(r0);
        return;
    L4:
        r4 = this.b.p;
        r0 = com.yy.base.utils.x0.k(R.string.tips_tip_search_online_member);
        r1 = "getString(R.string.tips_tip_search_online_member)";
        goto L5
    }

    public final void setPageTitle(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "title");
        this.b.p.setLeftTitle(r2);
        this.b.n.setText(r2);
    }

    public final void setPermissionVisibility(int r2) {
        this.b.k.setVisibility(r2);
        this.b.h.setVisibility(r2);
    }

    public final void uc() {
        this.d.r().clear();
        this.d.notifyDataSetChanged();
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.r
    public boolean v3() {
        return this.f;
    }

    public final void wc() {
        this.b.i.c.v();
    }
}
