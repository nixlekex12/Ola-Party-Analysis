package com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor;

import android.content.Context;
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
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.channel.component.setting.view.ChannelMemberTopBar;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.uinfo.api.uinfo.ESexType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class SearchUserWindow extends DefaultWindow implements com.yy.appbase.room.b {

    @NotNull
    private final com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor.b a;

    @NotNull
    private final ChannelMemberTopBar b;

    @NotNull
    private final CommonStatusLayout c;

    @NotNull
    private final SmartRefreshLayout d;

    @NotNull
    private final YYRecyclerView f;

    @NotNull
    private final me.drakeet.multitype.f g;

    @NotNull
    private final b h;

    public static final class a extends BaseItemBinder<UserInfoKS, m> {
        final /* synthetic */ SearchUserWindow b;

        a(SearchUserWindow r1) {
            this.b = r1;
        }

        public static /* synthetic */ void q(SearchUserWindow r0, UserInfoKS r1, View r2) {
            s(r0, r1, r2);
        }

        private static final void s(SearchUserWindow r0, UserInfoKS r1, View r2) {
            Intrinsics.checkNotNullParameter(r0, "this$0");
            Intrinsics.checkNotNullParameter(r1, "$item");
            SearchUserWindow.Bc(r0).N8(r1);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
            r((m) r1, (UserInfoKS) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return t(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, UserInfoKS r2) {
            r((m) r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return t(r1, r2);
        }

        protected void r(@NotNull m r4, @NotNull final UserInfoKS r5) {
            Intrinsics.checkNotNullParameter(r4, "holder");
            Intrinsics.checkNotNullParameter(r5, "item");
            super.l(r4, r5);
            com.yy.base.imageloader.g.R(r4.t(), r5.avatar, R.drawable.icon_default_photo);
            r4.x().setText(r5.nick);
            if (r5.sex != ESexType.ESTFemale.getValue()) goto L5;
            YYImageView r0 = r4.w();
            int r1 = R.drawable.icon_round_female;
        L6:
            r0.setImageResource(r1);
            int r2 = com.yy.base.utils.m.e(r5.birthday);
            r4.s().setText(String.valueOf(r2));
            r4.v().setVisibility(0);
            r4.u().setVisibility(8);
            YYTextView r6 = r4.v();
            final SearchUserWindow r3 = this.b;
            r6.setOnClickListener(new k(r3, r5));
            return;
        L5:
            r0 = r4.w();
            r1 = R.drawable.icon_round_male;
            goto L6
        }

        @NotNull
        protected m t(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            View r5 = r3.inflate(R.layout.item_video_anchor, r4, false);
            Intrinsics.checkNotNullExpressionValue(r5, "view");
            return new m(r5);
        }
    }

    public static final class b implements ChannelMemberTopBar.b {
        final /* synthetic */ SearchUserWindow a;

        b(SearchUserWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.setting.view.ChannelMemberTopBar.b
        public void R(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CONTENT);
            SearchUserWindow.Bc(this.a).Hf(r2);
        }

        @Override // com.yy.hiyo.channel.component.setting.view.ChannelMemberTopBar.b
        public void X() {
            SearchUserWindow.Ac(this.a);
        }

        @Override // com.yy.hiyo.channel.component.setting.view.ChannelMemberTopBar.b
        @Nullable
        public DefaultWindow getCurWindow() {
            return this.a;
        }

        @Override // com.yy.hiyo.channel.component.setting.view.ChannelMemberTopBar.b
        public void ma() {
        }

        @Override // com.yy.hiyo.channel.component.setting.view.ChannelMemberTopBar.b
        public void onBack() {
            SearchUserWindow.xc(this.a);
        }
    }

    public SearchUserWindow(@NotNull Context r2, @NotNull com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor.b r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "callback");
        super(r2, r3, "SearchUserWindow");
        this.a = r3;
        this.g = new me.drakeet.multitype.f();
        this.h = new b(this);
        View r4 = LayoutInflater.from(r2).inflate(R.layout.window_search_user, getBaseLayer());
        View r5 = r4.findViewById(R.id.cmtb_top_bar);
        Intrinsics.checkNotNullExpressionValue(r5, "view.findViewById(R.id.cmtb_top_bar)");
        this.b = (ChannelMemberTopBar) r5;
        View r6 = r4.findViewById(R.id.csl_status);
        Intrinsics.checkNotNullExpressionValue(r6, "view.findViewById(R.id.csl_status)");
        this.c = (CommonStatusLayout) r6;
        View r7 = r4.findViewById(R.id.srfl_refresh);
        Intrinsics.checkNotNullExpressionValue(r7, "view.findViewById(R.id.srfl_refresh)");
        this.d = (SmartRefreshLayout) r7;
        View r8 = r4.findViewById(R.id.rv_search_result);
        Intrinsics.checkNotNullExpressionValue(r8, "view.findViewById(R.id.rv_search_result)");
        this.f = (YYRecyclerView) r8;
        initView();
    }

    public static final /* synthetic */ void Ac(SearchUserWindow r0) {
        r0.Ec();
    }

    public static final /* synthetic */ com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor.b Bc(SearchUserWindow r0) {
        return r0.a;
    }

    private final void Cc() {
        if (this.b.getMode() != 1) goto L5;
        this.b.b0(0);
        this.c.showNoDataCenter();
        this.g.y(new ArrayList());
        this.g.notifyDataSetChanged();
        return;
    L5:
        this.a.n();
    }

    private final void Ec() {
        if (this.g.getItemCount() <= 0) goto L5;
        return;
    L5:
        this.c.showNoData();
    }

    private static final void Ic(SearchUserWindow r1, com.scwang.smartrefresh.layout.api.i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        r1.a.Ok();
    }

    private static final void Jc(SearchUserWindow r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.b.o0();
    }

    private final void initView() {
        ChannelMemberTopBar r0 = this.b;
        String r1 = x0.k(R.string.title_search_video_anchor);
        Intrinsics.checkNotNullExpressionValue(r1, "getString(R.string.title_search_video_anchor)");
        r0.setLeftTitle(r1);
        this.b.setRightBtnVisible(false);
        ChannelMemberTopBar r2 = this.b;
        String r3 = x0.k(R.string.tips_video_anchor_search_user);
        Intrinsics.checkNotNullExpressionValue(r3, "getString(R.string.tips_video_anchor_search_user)");
        r2.setSearchTip(r3);
        this.b.setCallback(this.h);
        this.c.showNoDataCenter();
        this.d.L(false);
        this.d.K(true);
        this.d.R(new j(this));
        this.f.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        this.g.w(UserInfoKS.class, new a(this));
        this.f.setAdapter(this.g);
    }

    public static /* synthetic */ void uc(SearchUserWindow r0) {
        Jc(r0);
    }

    public static /* synthetic */ void wc(SearchUserWindow r0, com.scwang.smartrefresh.layout.api.i r1) {
        Ic(r0, r1);
    }

    public static final /* synthetic */ void xc(SearchUserWindow r0) {
        r0.Cc();
    }

    public final void Fc() {
        this.d.r();
    }

    @Override // com.yy.framework.core.ui.r, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public void onWindowRealVisible() {
        super.onWindowRealVisible();
        u.X(new i(this), 300);
    }

    @Override // com.yy.appbase.room.b
    public /* synthetic */ boolean s7() {
        return com.yy.appbase.room.a.a(this);
    }

    public final void setData(@NotNull List<UserInfoKS> r2) {
        Intrinsics.checkNotNullParameter(r2, "list");
        if (com.yy.base.utils.r.f(r2) == true) goto L5;
        this.c.showContent();
    L6:
        this.g.y(r2);
        this.g.notifyDataSetChanged();
        return;
    L5:
        this.c.showNoData();
        goto L6
    }
}
