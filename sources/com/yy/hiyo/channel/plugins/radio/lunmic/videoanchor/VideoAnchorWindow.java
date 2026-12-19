package com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.e0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.hiyo.channel.component.setting.view.ChannelManagerTopBar;
import com.yy.hiyo.channel.component.setting.view.ChannelMemberTopBar;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.uinfo.api.uinfo.ESexType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class VideoAnchorWindow extends DefaultWindow implements com.yy.appbase.room.b {

    @NotNull
    public static final a p = null;
    private final int a;

    @NotNull
    private final com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor.c b;

    @NotNull
    private final SmartRefreshLayout c;

    @NotNull
    private final YYTextView d;

    @NotNull
    private final RecyclerView f;

    @NotNull
    private final ChannelManagerTopBar g;

    @NotNull
    private final YYImageView h;

    @NotNull
    private final YYRecyclerView i;

    @NotNull
    private final CommonStatusLayout j;

    @NotNull
    private final me.drakeet.multitype.f k;

    @NotNull
    private final me.drakeet.multitype.f l;
    private boolean m;

    @NotNull
    private final c n;

    @NotNull
    private final d o;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends BaseItemBinder<UserInfoKS, com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor.a> {
        final /* synthetic */ VideoAnchorWindow b;

        b(VideoAnchorWindow r1) {
            this.b = r1;
        }

        public static /* synthetic */ void q(VideoAnchorWindow r0, View r1) {
            s(r0, r1);
        }

        private static final void s(VideoAnchorWindow r0, View r1) {
            Intrinsics.checkNotNullParameter(r0, "this$0");
            VideoAnchorWindow.Ic(r0).v0();
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
            r((com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor.a) r1, (UserInfoKS) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return t(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, UserInfoKS r2) {
            r((com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor.a) r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return t(r1, r2);
        }

        protected void r(@NotNull com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor.a r2, @NotNull UserInfoKS r3) {
            Intrinsics.checkNotNullParameter(r2, "holder");
            Intrinsics.checkNotNullParameter(r3, "item");
            super.l(r2, r3);
            r2.t().setText(x0.k(R.string.btn_add_video_anchor));
            if (VideoAnchorWindow.Mc(this.b).getItemCount() < 999) goto L5;
        L7:
            boolean r4 = false;
        L8:
            r2.itemView.setEnabled(r4);
            if (r4 == false) goto L11;
            r2.s().setImageResource(R.drawable.icon_add_new_member_nor);
            YYTextView r5 = r2.t();
            int r0 = R.color.color_0b0505;
        L12:
            r5.setTextColor(x0.b(r0));
            View r6 = r2.itemView;
            final VideoAnchorWindow r7 = this.b;
            r6.setOnClickListener(new r(r7));
            return;
        L11:
            r2.s().setImageResource(R.drawable.icon_add_new_member_dis);
            r5 = r2.t();
            r0 = R.color.color_cccccc;
            goto L12
        L5:
            if (VideoAnchorWindow.Kc(this.b) == true) goto L7;
            r4 = true;
            goto L8
        }

        @NotNull
        protected com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor.a t(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            View r5 = r3.inflate(R.layout.item_channel_add_identify_list_channel, r4, false);
            Intrinsics.checkNotNullExpressionValue(r5, "view");
            return new com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor.a(r5);
        }
    }

    public static final class c implements ChannelMemberTopBar.b {
        final /* synthetic */ VideoAnchorWindow a;

        c(VideoAnchorWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.setting.view.ChannelMemberTopBar.b
        public void R(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CONTENT);
            VideoAnchorWindow.Ic(this.a).U4(r2);
            if (TextUtils.isEmpty(r2) == false) goto L6;
            VideoAnchorWindow.Nc(this.a);
            return;
        }

        @Override // com.yy.hiyo.channel.component.setting.view.ChannelMemberTopBar.b
        public void X() {
            RoomTrack.INSTANCE.anchorListSearchClick();
        }

        @Override // com.yy.hiyo.channel.component.setting.view.ChannelMemberTopBar.b
        @Nullable
        public DefaultWindow getCurWindow() {
            return this.a;
        }

        @Override // com.yy.hiyo.channel.component.setting.view.ChannelMemberTopBar.b
        public void ma() {
            VideoAnchorWindow.Fc(this.a);
            if (VideoAnchorWindow.Kc(this.a) == false) goto L6;
            RoomTrack.INSTANCE.anchorListEditClick();
            return;
        }

        @Override // com.yy.hiyo.channel.component.setting.view.ChannelMemberTopBar.b
        public void onBack() {
            VideoAnchorWindow.Ec(this.a);
        }
    }

    public static final class d extends BaseItemBinder<UserInfoKS, m> {
        final /* synthetic */ VideoAnchorWindow b;

        d(VideoAnchorWindow r1) {
            this.b = r1;
        }

        public static /* synthetic */ void q(VideoAnchorWindow r0, UserInfoKS r1, View r2) {
            t(r0, r1, r2);
        }

        public static /* synthetic */ void r(VideoAnchorWindow r0, UserInfoKS r1, View r2) {
            u(r0, r1, r2);
        }

        private static final void t(VideoAnchorWindow r1, UserInfoKS r2, View r3) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            Intrinsics.checkNotNullParameter(r2, "$item");
            int r4 = VideoAnchorWindow.Jc(r1);
            com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor.c r5 = VideoAnchorWindow.Ic(r1);
            if (r4 != 1) goto L5;
            r5.Sb(r2);
            return;
        L5:
            r5.DH(r2);
        }

        private static final void u(VideoAnchorWindow r0, UserInfoKS r1, View r2) {
            Intrinsics.checkNotNullParameter(r0, "this$0");
            Intrinsics.checkNotNullParameter(r1, "$item");
            VideoAnchorWindow.Ic(r0).nt(r1);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
            s((m) r1, (UserInfoKS) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return v(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, UserInfoKS r2) {
            s((m) r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return v(r1, r2);
        }

        protected void s(@NotNull m r6, @NotNull final UserInfoKS r7) {
            Intrinsics.checkNotNullParameter(r6, "holder");
            Intrinsics.checkNotNullParameter(r7, "item");
            super.l(r6, r7);
            com.yy.base.imageloader.g.R(r6.t(), r7.avatar, R.drawable.icon_default_photo);
            r6.x().setText(r7.nick);
            if (r7.sex != ESexType.ESTFemale.getValue()) goto L5;
            YYImageView r0 = r6.w();
            int r1 = R.drawable.icon_round_female;
        L6:
            r0.setImageResource(r1);
            int r2 = com.yy.base.utils.m.e(r7.birthday);
            if (TextUtils.isEmpty(r7.lastLoginLocation) == true) goto L9;
            String r3 = r7.lastLoginLocation;
        L10:
            YYTextView r4 = r6.s();
            if (e0.f() == false) goto L13;
            StringBuilder r5 = new StringBuilder();
            r5.append(r2);
            r5.append(", ");
            r5.append(r3);
        L14:
            r4.setText(r5.toString());
            int r8 = 8;
            r6.v().setVisibility(8);
            YYImageView r9 = r6.u();
            if (VideoAnchorWindow.Kc(this.b) == false) goto L17;
        L18:
            r8 = 0;
        L19:
            r9.setVisibility(r8);
            if (VideoAnchorWindow.Jc(this.b) != 1) goto L24;
            YYImageView r10 = r6.u();
            int r11 = R.drawable.icon_schedule_add_anchor;
        L22:
            r10.setSrcAsync(r11);
        L26:
            YYImageView r12 = r6.u();
            final VideoAnchorWindow r13 = this.b;
            r12.setOnClickListener(new s(r13, r7));
            View r14 = r6.itemView;
            final VideoAnchorWindow r15 = this.b;
            r14.setOnClickListener(new t(r15, r7));
            return;
        L24:
            if (VideoAnchorWindow.Kc(this.b) == false) goto L26;
            r10 = r6.u();
            r11 = R.drawable.icon_admin_edit;
            goto L22
        L17:
            if (VideoAnchorWindow.Jc(this.b) != 1) goto L19;
        L13:
            r5 = new StringBuilder();
            r5.append(r3);
            r5.append(", ");
            r5.append(r2);
            goto L14
        L9:
            r3 = x0.k(R.string.profile_no_location);
            goto L10
        L5:
            r0 = r6.w();
            r1 = R.drawable.icon_round_male;
            goto L6
        }

        @NotNull
        protected m v(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            View r5 = r3.inflate(R.layout.item_video_anchor, r4, false);
            Intrinsics.checkNotNullExpressionValue(r5, "view");
            return new m(r5);
        }
    }

    static {
        p = new a(null);
    }

    public VideoAnchorWindow(@NotNull Context r3, int r4, @NotNull com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor.c r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r5, "callback");
        super(r3, r5, "VideoAnchorWindow");
        this.a = r4;
        this.b = r5;
        this.k = new me.drakeet.multitype.f();
        this.l = new me.drakeet.multitype.f();
        this.n = new c(this);
        this.o = new d(this);
        View r6 = LayoutInflater.from(r3).inflate(R.layout.window_video_anchor, getBaseLayer());
        View r7 = r6.findViewById(R.id.refresh_layout);
        Intrinsics.checkNotNullExpressionValue(r7, "view.findViewById(R.id.refresh_layout)");
        SmartRefreshLayout r8 = (SmartRefreshLayout) r7;
        this.c = r8;
        View r9 = r6.findViewById(R.id.rv_video_anchors);
        Intrinsics.checkNotNullExpressionValue(r9, "view.findViewById(R.id.rv_video_anchors)");
        this.f = (RecyclerView) r9;
        View r10 = r6.findViewById(R.id.title_bar);
        Intrinsics.checkNotNullExpressionValue(r10, "view.findViewById(R.id.title_bar)");
        this.g = (ChannelManagerTopBar) r10;
        View r11 = r6.findViewById(R.id.iv_permisson);
        Intrinsics.checkNotNullExpressionValue(r11, "view.findViewById(R.id.iv_permisson)");
        YYImageView r12 = (YYImageView) r11;
        this.h = r12;
        View r0 = r6.findViewById(R.id.tv_limit);
        Intrinsics.checkNotNullExpressionValue(r0, "view.findViewById(R.id.tv_limit)");
        this.d = (YYTextView) r0;
        View r1 = r6.findViewById(R.id.csl_status);
        Intrinsics.checkNotNullExpressionValue(r1, "view.findViewById(R.id.csl_status)");
        this.j = (CommonStatusLayout) r1;
        View r13 = r6.findViewById(R.id.rv_search_result);
        Intrinsics.checkNotNullExpressionValue(r13, "view.findViewById(R.id.rv_search_result)");
        this.i = (YYRecyclerView) r13;
        r8.L(false);
        r8.K(true);
        r8.R(new o(this));
        r12.setOnClickListener(new p(this));
        initView();
    }

    public static /* synthetic */ int Ac(int r0, UserInfoKS r1) {
        return ad(r0, r1);
    }

    private static final void Bc(VideoAnchorWindow r1, com.scwang.smartrefresh.layout.api.i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        r1.b.loadMore();
    }

    private static final void Cc(VideoAnchorWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.b.v2();
    }

    public static final /* synthetic */ void Ec(VideoAnchorWindow r0) {
        r0.Oc();
    }

    public static final /* synthetic */ void Fc(VideoAnchorWindow r0) {
        r0.Sc();
    }

    public static final /* synthetic */ com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor.c Ic(VideoAnchorWindow r0) {
        return r0.b;
    }

    public static final /* synthetic */ int Jc(VideoAnchorWindow r0) {
        return r0.a;
    }

    public static final /* synthetic */ boolean Kc(VideoAnchorWindow r0) {
        return r0.m;
    }

    public static final /* synthetic */ me.drakeet.multitype.f Mc(VideoAnchorWindow r0) {
        return r0.k;
    }

    public static final /* synthetic */ void Nc(VideoAnchorWindow r0) {
        r0.Yc();
    }

    private final void Oc() {
        if (this.g.getMode() != 1) goto L5;
        this.j.setVisibility(8);
        this.g.b0(0);
        return;
    L5:
        this.b.n();
    }

    private final void Sc() {
        boolean r0 = !this.m;
        this.m = r0;
        if (r0 == false) goto L5;
        ChannelManagerTopBar r1 = this.g;
        String r2 = x0.k(R.string.cancel);
        String r3 = "getString(com.yy.hiyo.channel.R.string.cancel)";
    L6:
        Intrinsics.checkNotNullExpressionValue(r2, r3);
        r1.setRightBtn(r2);
        this.k.notifyDataSetChanged();
        return;
    L5:
        r1 = this.g;
        r2 = x0.k(R.string.title_group_edit_identify);
        r3 = "getString(com.yy.hiyo.ch…itle_group_edit_identify)";
        goto L6
    }

    private final void Tc() {
        if (this.k.getItemCount() <= 0) goto L5;
        int r0 = this.k.getItemCount() - 1;
    L6:
        YYTextView r1 = this.d;
        if (e0.f() == false) goto L9;
        StringBuilder r2 = new StringBuilder();
        r2.append('(');
        r2.append(r0);
        r2.append("/999)");
    L10:
        r1.setText(r2.toString());
        return;
    L9:
        r2 = new StringBuilder();
        r2.append("(999/");
        r2.append(r0);
        r2.append(')');
        goto L10
    L5:
        r0 = 0;
        goto L6
    }

    private final void Uc() {
        if (this.k.getItemCount() <= 0) goto L6;
        this.k.notifyItemChanged(0);
        return;
    }

    private final void Yc() {
        CommonStatusLayout r0 = this.j;
        if (r0 == null) goto L7;
        r0.setVisibility(8);
        return;
    }

    private static final int ad(int r3, UserInfoKS r4) {
        Intrinsics.checkNotNullParameter(r4, "t");
        if (r4.uid != 0) goto L5;
        return 0;
    L5:
        return 1;
    }

    private final void initView() {
        ChannelManagerTopBar r1 = this.g;
        String r2 = x0.k(R.string.title_video_anchor_list);
        Intrinsics.checkNotNullExpressionValue(r2, "getString(R.string.title_video_anchor_list)");
        r1.setLeftTitle(r2);
        if (this.a != 1) goto L5;
        this.g.setRightBtnVisible(false);
    L6:
        ChannelManagerTopBar r3 = this.g;
        String r4 = x0.k(R.string.tips_search_video_anchor);
        Intrinsics.checkNotNullExpressionValue(r4, "getString(R.string.tips_search_video_anchor)");
        r3.setSearchTip(r4);
        this.g.setCallback(this.n);
        this.k.v(UserInfoKS.class).c(new me.drakeet.multitype.d[]{new b(this), this.o}).a(new q());
        this.l.w(UserInfoKS.class, this.o);
        this.i.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        this.f.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        this.f.setAdapter(this.k);
        this.i.setAdapter(this.l);
        return;
    L5:
        this.g.setRightBtnVisible(true);
        ChannelManagerTopBar r5 = this.g;
        String r6 = x0.k(R.string.title_group_edit_identify);
        Intrinsics.checkNotNullExpressionValue(r6, "getString(com.yy.hiyo.ch…itle_group_edit_identify)");
        r5.setRightBtn(r6);
        goto L6
    }

    private static final void setVideoAnchors$lambda$3(VideoAnchorWindow r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.k.notifyDataSetChanged();
        r1.Uc();
    }

    public static /* synthetic */ void uc(VideoAnchorWindow r0, View r1) {
        Cc(r0, r1);
    }

    public static /* synthetic */ void wc(VideoAnchorWindow r0) {
        setVideoAnchors$lambda$3(r0);
    }

    public static /* synthetic */ void xc(VideoAnchorWindow r0, com.scwang.smartrefresh.layout.api.i r1) {
        Bc(r0, r1);
    }

    public final void Vc() {
        this.c.r();
    }

    @Override // com.yy.appbase.room.b
    public /* synthetic */ boolean s7() {
        return com.yy.appbase.room.a.a(this);
    }

    public final void setHasMore(boolean r2) {
        this.c.K(r2);
    }

    public final void setSearchResult(@NotNull List<UserInfoKS> r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        this.j.setVisibility(0);
        this.l.y(r3);
        if (this.l.getItemCount() <= 0) goto L5;
        this.j.hideAllStatus();
        this.l.notifyDataSetChanged();
        return;
    L5:
        this.j.showNoData();
    }

    public final void setVideoAnchors(@NotNull List<UserInfoKS> r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        this.k.y(r2);
        this.c.post(new n(this));
        Tc();
    }
}
