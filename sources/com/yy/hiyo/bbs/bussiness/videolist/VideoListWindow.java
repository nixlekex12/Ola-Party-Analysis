package com.yy.hiyo.bbs.bussiness.videolist;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.bbs.base.bean.w;
import com.yy.hiyo.bbs.databinding.g0;
import com.yy.hiyo.bbs.databinding.t3;
import java.util.Arrays;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.d0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class VideoListWindow extends DefaultWindow {

    @NotNull
    private final com.yy.hiyo.bbs.bussiness.videolist.b a;

    @NotNull
    private final t3 b;

    @NotNull
    private final me.drakeet.multitype.f c;

    @Nullable
    private g d;

    @SourceDebugExtension
    public static final class a extends BaseItemBinder<g.b, c> {
        final /* synthetic */ VideoListWindow b;

        a(VideoListWindow r1) {
            this.b = r1;
        }

        public static /* synthetic */ void q(VideoListWindow r0, g.b r1, View r2) {
            s(r0, r1, r2);
        }

        private static final void s(VideoListWindow r0, g.b r1, View r2) {
            Intrinsics.checkNotNullParameter(r0, "this$0");
            Intrinsics.checkNotNullParameter(r1, "$item");
            VideoListWindow.Tc(r0).dI(r1);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
            r((c) r1, (g.b) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return t(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, g.b r2) {
            r((c) r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return t(r1, r2);
        }

        protected void r(@NotNull c r6, @NotNull final g.b r7) {
            Intrinsics.checkNotNullParameter(r6, "holder");
            Intrinsics.checkNotNullParameter(r7, "item");
            super.l(r6, r7);
            if (VideoListWindow.Tc(this.b).ta() != 2) goto L5;
            StringBuilder r0 = new StringBuilder();
            r0.append(r7.a());
            String r1 = x1.k(0, 240, 272, 480);
        L6:
            r0.append(r1);
            String r2 = r0.toString();
            com.yy.base.imageloader.g.Q(r6.s().b, r2);
            View r8 = r6.itemView;
            final VideoListWindow r3 = this.b;
            r8.setOnClickListener(new r(r3, r7));
            return;
        L5:
            r0 = new StringBuilder();
            r0.append(r7.a());
            r1 = x1.v(w0.d(118.0f), w0.d(210.0f), true);
            goto L6
        }

        @NotNull
        protected c t(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
            Intrinsics.checkNotNullParameter(r5, "inflater");
            Intrinsics.checkNotNullParameter(r6, "parent");
            Context r7 = r6.getContext();
            Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
            LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
            Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
            g0 r8 = g0.c(r2, r6, false);     // Catch: Exception -> L5
        L7:
            Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …inflate\n                )");
            return new c(this.b, r8);
        L5:
            e = move-exception;
            com.yy.framework.extension.c.b.a(r7, e);
            LayoutInflater r9 = LayoutInflater.from(r7);
            Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
            r8 = g0.c(r9, r6, false);
            goto L7
        }
    }

    public final class b extends RecyclerView.l {
        final /* synthetic */ VideoListWindow a;

        public b(VideoListWindow r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            super.getItemOffsets(r2, r3, r4, r5);
            r2.right = w0.d(2.0f);
            r2.bottom = w0.d(2.0f);
        }
    }

    public final class c extends BaseItemBinder.ViewHolder<g.b> {

        @NotNull
        private final g0 b;
        final /* synthetic */ VideoListWindow c;

        public c(@NotNull VideoListWindow r2, g0 r3) {
            Intrinsics.checkNotNullParameter(r3, "itemBinding");
            this.c = r2;
            super(r3.b());
            this.b = r3;
        }

        @NotNull
        public final g0 s() {
            return this.b;
        }
    }

    public VideoListWindow(@NotNull Context r4, @NotNull com.yy.hiyo.bbs.bussiness.videolist.b r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "mCallback");
        Intrinsics.checkNotNullParameter(r6, "name");
        super(r4, r5, r6);
        this.a = r5;
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r8 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");     // Catch: Exception -> L5
        t3 r9 = t3.c(r8);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(WindowVideoListBinding::inflate)");
        this.b = r9;
        me.drakeet.multitype.f r10 = new me.drakeet.multitype.f();
        this.c = r10;
        YYConstraintLayout r0 = r9.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        getBaseLayer().addView(r0);
        r10.w(g.b.class, new a(this));
        GridLayoutManager r1 = new GridLayoutManager(r4, 3);
        r9.p.setLayoutManager(r1);
        r9.p.addItemDecoration(new b(this));
        r9.p.setAdapter(r10);
        r9.i.setOnClickListener(new l(this));
        r9.q.R(new m(this));
        r9.q.T(new n(this));
        r9.t.setOnClickListener(new o(this));
        r9.k.setOnClickListener(new p(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r11 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r11, "from(context)");
        r9 = t3.c(r11);
        goto L7
    }

    public static /* synthetic */ void Ac(VideoListWindow r0, View r1) {
        Yc(r0, r1);
    }

    public static /* synthetic */ void Bc(VideoListWindow r0, g r1, com.yy.hiyo.bbs.base.bean.b r2) {
        dd(r0, r1, r2);
    }

    public static /* synthetic */ void Cc(VideoListWindow r0, View r1) {
        Kc(r0, r1);
    }

    public static /* synthetic */ void Ec(VideoListWindow r0, com.scwang.smartrefresh.layout.api.i r1) {
        Nc(r0, r1);
    }

    public static /* synthetic */ void Fc(VideoListWindow r0, com.scwang.smartrefresh.layout.api.i r1) {
        Mc(r0, r1);
    }

    public static /* synthetic */ void Ic(VideoListWindow r0, View r1) {
        Oc(r0, r1);
    }

    public static /* synthetic */ void Jc(VideoListWindow r0, View r1) {
        hd(r0, r1);
    }

    private static final void Kc(VideoListWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.f();
    }

    private static final void Mc(VideoListWindow r1, com.scwang.smartrefresh.layout.api.i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        r1.a.zh(false);
    }

    private static final void Nc(VideoListWindow r1, com.scwang.smartrefresh.layout.api.i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        r1.a.zh(true);
    }

    private static final void Oc(VideoListWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.rw();
    }

    private static final void Sc(VideoListWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.vi();
    }

    public static final /* synthetic */ com.yy.hiyo.bbs.bussiness.videolist.b Tc(VideoListWindow r0) {
        return r0.a;
    }

    private static final void Yc(VideoListWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.hiyo.bbs.bussiness.videolist.b r2 = r0.a;
        if (r2 == null) goto L6;
        r2.Lr();
        return;
    }

    private static final void ad(VideoListWindow r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        r3.a.vi();
        com.yy.yylite.commonbase.hiido.a r5 = com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "video_aggregation_flow_but_click");
        com.yy.hiyo.bbs.bussiness.videolist.b r0 = r3.a;
        String r1 = null;
        if (r0 == null) goto L5;
        String r2 = r0.ey();
    L6:
        com.yy.yylite.commonbase.hiido.a r6 = r5.p("originators_uid", r2);
        com.yy.hiyo.bbs.bussiness.videolist.b r7 = r3.a;
        if (r7 == null) goto L9;
        r1 = r7.iE();
    L9:
        com.yy.yylite.commonbase.hiido.i.O(r6.p("view_mode", r1));
        return;
    L5:
        r2 = null;
        goto L6
    }

    private static final void cd(VideoListWindow r1, g r2, com.yy.hiyo.bbs.base.bean.b r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$pageInfo");
        RecycleImageView r4 = r1.b.j;
        String r0 = null;
        if (r3 == null) goto L13;
        Map<String, w> r5 = r3.f();
        if (r5 == null) goto L13;
        TagBean r6 = r2.g();
        if (r6 == null) goto L9;
        String r7 = r6.getMGid();
    L10:
        w r8 = r5.get(r7);
        if (r8 == null) goto L13;
        r0 = r8.a();
        goto L13
    L9:
        r7 = null;
    L13:
        com.yy.base.imageloader.g.R(r4, r0, R.drawable.tag_detail_default_bg);
    }

    private static final void dd(VideoListWindow r1, g r2, com.yy.hiyo.bbs.base.bean.b r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$pageInfo");
        RecycleImageView r4 = r1.b.n;
        String r0 = null;
        if (r3 == null) goto L13;
        Map<String, w> r5 = r3.f();
        if (r5 == null) goto L13;
        TagBean r6 = r2.g();
        if (r6 == null) goto L9;
        String r7 = r6.getMGid();
    L10:
        w r8 = r5.get(r7);
        if (r8 == null) goto L13;
        r0 = r8.f();
        goto L13
    L9:
        r7 = null;
    L13:
        com.yy.base.imageloader.g.Q(r4, r0);
    }

    private static final void hd(VideoListWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.dF();
    }

    public static /* synthetic */ void uc(VideoListWindow r0, g r1, com.yy.hiyo.bbs.base.bean.b r2) {
        cd(r0, r1, r2);
    }

    public static /* synthetic */ void wc(VideoListWindow r0, View r1) {
        ad(r0, r1);
    }

    public static /* synthetic */ void xc(VideoListWindow r0, View r1) {
        Sc(r0, r1);
    }

    public final void Uc() {
        this.b.g.b().setVisibility(8);
    }

    public final void Vc(@NotNull g r9) {
        Intrinsics.checkNotNullParameter(r9, "pageInfo");
        if (this.a.ta() != 2) goto L5;
    L8:
        this.b.r.setBackgroundResource(R.drawable.icon_video_list_bottom_btn_colorful);
        Drawable r10 = x0.e(R.drawable.icon_video_list_challenge_btn_left);
        r10.setBounds(0, 0, w0.d(30.0f), w0.d(30.0f));
        this.b.r.setCompoundDrawables(r10, null, null, null);
        this.b.r.setText(x0.k(R.string.btn_bbs_banner_challenge));
        YYTextView r11 = this.b.r;
        View.OnClickListener r0 = new h(this);
    L9:
        r11.setOnClickListener(r0);
        return;
    L5:
        if (r9.h() != com.yy.appbase.account.b.n()) goto L8;
        this.b.r.setBackgroundResource(R.drawable.icon_video_list_bottom_btn_blue);
        Drawable r12 = x0.e(R.drawable.icon_video_list_share);
        r12.setBounds(0, 0, w0.d(30.0f), w0.d(30.0f));
        this.b.r.setCompoundDrawables(r12, null, null, null);
        this.b.r.setText(x0.k(R.string.btn_ar_game_share));
        r11 = this.b.r;
        r0 = new i(this);
        goto L9
    }

    public final void bd(@NotNull final g r10) {
        Intrinsics.checkNotNullParameter(r10, "pageInfo");
        this.d = r10;
        YYTextView r1 = this.b.u;
        d0 r2 = d0.a;
        String r3 = x0.k(R.string.title_challenge_someone);
        Intrinsics.checkNotNullExpressionValue(r3, "getString(R.string.title_challenge_someone)");
        String r4 = String.format(r3, Arrays.copyOf(new Object[]{r10.d()}, 1));
        Intrinsics.checkNotNullExpressionValue(r4, "format(format, *args)");
        r1.setText(r4);
        YYTextView r5 = this.b.s;
        String r6 = x0.k(R.string.desc_challenge_number);
        Intrinsics.checkNotNullExpressionValue(r6, "getString(R.string.desc_challenge_number)");
        String r7 = String.format(r6, Arrays.copyOf(new Object[]{Long.valueOf(r10.e())}, 1));
        Intrinsics.checkNotNullExpressionValue(r7, "format(format, *args)");
        r5.setText(r7);
        ((com.yy.hiyo.bbs.base.service.g) ServiceManagerProxy.getService(com.yy.hiyo.bbs.base.service.g.class)).mc(new j(this, r10), true);
        if (this.a.ta() != 2) goto L5;
        this.b.h.setVisibility(0);
        this.b.d.setVisibility(8);
        com.yy.base.imageloader.g.R(this.b.m, r10.a(), R.drawable.icon_default_photo);
        ((com.yy.hiyo.bbs.base.service.g) ServiceManagerProxy.getService(com.yy.hiyo.bbs.base.service.g.class)).mc(new k(this, r10), true);
        return;
    L5:
        this.b.h.setVisibility(8);
        this.b.d.setVisibility(0);
        com.yy.base.imageloader.g.R(this.b.d, r10.a(), R.drawable.icon_default_photo);
    }

    public final void ed(int r3) {
        this.b.g.b().setVisibility(0);
        this.b.g.c.setText(r3 + " %");
    }

    public final void gd(@NotNull g r6) {
        Intrinsics.checkNotNullParameter(r6, "pageInfo");
        if (this.a.ta() != 2) goto L5;
    L8:
        this.b.o.setVisibility(0);
        this.b.o.setData(r6.f());
        this.b.o.setOnClickListener(new q(this));
        return;
    L5:
        if (r6.h() == com.yy.appbase.account.b.n()) goto L8;
        this.b.o.setVisibility(8);
    }

    @Nullable
    public final g getCurrentPageInfo() {
        return this.d;
    }

    public final void hideLoading() {
        this.b.q.w();
        this.b.q.r();
        if (this.b.f.isShowLoading() == false) goto L6;
        this.b.f.hideLoading();
        return;
    }

    public final void id(@NotNull TagBean r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.TAG);
        this.b.t.setText(r3.getMText() + " >");
    }

    public final void kd(@NotNull g r3) {
        Intrinsics.checkNotNullParameter(r3, "pageInfo");
        this.b.q.K(r3.b());
        this.c.y(r3.i());
        this.c.notifyDataSetChanged();
    }

    public final void showLoading() {
        if (this.b.f.isShowLoading() == true) goto L6;
        this.b.f.showLoading();
        return;
    }
}
