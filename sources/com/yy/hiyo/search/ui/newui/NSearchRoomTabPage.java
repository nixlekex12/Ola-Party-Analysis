package com.yy.hiyo.search.ui.newui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.event.kvo.list.KvoPageList;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.game.base.widget.GameDownloadingView;
import com.yy.hiyo.search.base.NSearchType;
import com.yy.hiyo.search.base.data.NSearchModuleData;
import com.yy.weight.image.RoundImageView;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import net.ihago.channel.srv.csearch.ChannelResult;
import net.ihago.channel.srv.csearch.SearchChannelRes;
import net.ihago.rec.srv.home.HomeEntranceStatic;
import net.ihago.rec.srv.home.SearchGamesRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SuppressLint({"NotifyDataSetChanged"})
public final class NSearchRoomTabPage extends NSearchTabPage {

    @NotNull
    public static final d j = null;

    @NotNull
    private final YYRecyclerView b;

    @NotNull
    private final CommonStatusLayout c;

    @NotNull
    private final SmartRefreshLayout d;

    @NotNull
    private RecyclerView.Adapter<RecyclerView.a0> f;

    @NotNull
    private String g;

    @NotNull
    private final com.yy.base.event.kvo.helper.a h;

    @NotNull
    private final kotlin.j i;

    public static final class a extends RecyclerView.Adapter<RecyclerView.a0> {
        final /* synthetic */ NSearchRoomTabPage i;
        final /* synthetic */ com.yy.base.event.kvo.list.a<HomeEntranceStatic> j;
        final /* synthetic */ KvoPageList<ChannelResult> k;

        a(NSearchRoomTabPage r1, com.yy.base.event.kvo.list.a<HomeEntranceStatic> r2, KvoPageList<ChannelResult> r3) {
            this.i = r1;
            this.j = r2;
            this.k = r3;
        }

        private final Object getItem(int r2) {
            if (r2 >= 0) goto L4;
        L7:
            int r3 = r2 - this.j.size();
            if (this.j.size() > 0) goto L10;
        L15:
            if (r3 < 0) goto L21;
            if (r3 >= this.k.datas.size()) goto L21;
            ChannelResult r4 = this.k.datas.get(r3);
            Intrinsics.checkNotNullExpressionValue(r4, "listData.datas[index]");
            return r4;
        L21:
            return new Object();
        L10:
            if (this.k.datas.size() <= 0) goto L15;
            if (r3 == 0) goto L13;
            r3 = r3 - 1;
            goto L15
        L13:
            return new Object();
        L4:
            if (r2 >= this.j.size()) goto L7;
            HomeEntranceStatic r5 = this.j.get(r2);
            Intrinsics.checkNotNullExpressionValue(r5, "listDataTwo[index]");
            return r5;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            int r0 = this.j.size() + this.k.datas.size();
            if (this.j.size() > 0) goto L5;
            return r0;
        L5:
            if (this.k.datas.size() > 0) goto L7;
            return r0;
        L7:
            return r0 + 1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemViewType(int r2) {
            Object r3 = getItem(r2);
            if ((r3 instanceof ChannelResult) == false) goto L7;
            return 1;
        L7:
            if ((r3 instanceof HomeEntranceStatic) == false) goto L10;
            return 0;
        L10:
            return 2;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(@NotNull RecyclerView.a0 r4, int r5) {
            Intrinsics.checkNotNullParameter(r4, "holder");
            if ((r4 instanceof f) == false) goto L6;
            Object r0 = getItem(r5);
            Intrinsics.f(r0, "null cannot be cast to non-null type net.ihago.channel.srv.csearch.ChannelResult");
            ((f) r4).t(r5, (ChannelResult) r0, NSearchRoomTabPage.N(this.i), false);
            return;
        L6:
            if ((r4 instanceof g) == false) goto L10;
            Object r1 = getItem(r5);
            Intrinsics.f(r1, "null cannot be cast to non-null type net.ihago.rec.srv.home.HomeEntranceStatic");
            ((g) r4).v(r5, (HomeEntranceStatic) r1, NSearchRoomTabPage.N(this.i), false);
            return;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NotNull
        public RecyclerView.a0 onCreateViewHolder(@NotNull ViewGroup r4, int r5) {
            Intrinsics.checkNotNullParameter(r4, "parent");
            if (r5 != 0) goto L5;
            View r6 = LayoutInflater.from(r4.getContext()).inflate(R.layout.n_search_room_type_item, r4, false);
            Intrinsics.checkNotNullExpressionValue(r6, "from(parent.context)\n   …type_item, parent, false)");
            return new g(r6);
        L5:
            if (r5 == 1) goto L9;
            View r7 = LayoutInflater.from(r4.getContext()).inflate(R.layout.n_search_room_blank_item, r4, false);
            Intrinsics.checkNotNullExpressionValue(r7, "from(parent.context)\n   …lank_item, parent, false)");
            return new e(r7);
        L9:
            return new f(new NSearchRoomItemView(r4.getContext()));
        }
    }

    public static final class b extends com.yy.hiyo.proto.callback.k<SearchChannelRes> {
        final /* synthetic */ NSearchRoomTabPage g;

        b(NSearchRoomTabPage r1) {
            this.g = r1;
        }

        private static final void B(NSearchRoomTabPage r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            NSearchRoomTabPage.M(r1).r();
        }

        public static /* synthetic */ void x(NSearchRoomTabPage r0) {
            z(r0);
        }

        public static /* synthetic */ void y(NSearchRoomTabPage r0) {
            B(r0);
        }

        private static final void z(NSearchRoomTabPage r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            NSearchRoomTabPage.M(r1).r();
        }

        public void A(@NotNull SearchChannelRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, "res");
            super.w(r2, r3, r5);
            final NSearchRoomTabPage r4 = this.g;
            com.yy.base.thread.c.b(1, new p1(r4));
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            A((SearchChannelRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r1, int r2) {
            super.u(r1, r2);
            final NSearchRoomTabPage r3 = this.g;
            com.yy.base.thread.c.b(1, new o1(r3));
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            A((SearchChannelRes) r1, r2, r4);
        }
    }

    public static final class c extends RecyclerView.q {
        final /* synthetic */ NSearchRoomTabPage a;

        c(NSearchRoomTabPage r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrollStateChanged(@NotNull RecyclerView r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "recyclerView");
            if (r3 != 0) goto L6;
            this.a.s();
            return;
        }
    }

    public static final class d {
        private d() {
        }

        public /* synthetic */ d(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class e extends RecyclerView.a0 {
        public e(@NotNull View r2) {
            Intrinsics.checkNotNullParameter(r2, "itemView");
            super(r2);
        }
    }

    public static final class f extends RecyclerView.a0 {

        @Nullable
        private ChannelResult b;
        private int c;
        private boolean d;

        public f(@NotNull View r2) {
            Intrinsics.checkNotNullParameter(r2, "itemView");
            super(r2);
        }

        public final int s() {
            return this.c;
        }

        public final void t(int r3, @NotNull ChannelResult r4, @NotNull String r5, boolean r6) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
            Intrinsics.checkNotNullParameter(r5, "searchKeyWords");
            this.b = r4;
            this.c = r3;
            this.d = r6;
            View r0 = this.itemView;
            Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.search.ui.newui.NSearchRoomItemView");
            ((NSearchRoomItemView) r0).U(r3, r4, r5, r6);
        }
    }

    public static final class g extends RecyclerView.a0 {
        private final YYTextView b;
        private final RoundImageView c;
        private final GameDownloadingView d;

        @Nullable
        private HomeEntranceStatic f;
        private int g;
        private boolean h;

        public g(@NotNull View r6) {
            Intrinsics.checkNotNullParameter(r6, "itemView");
            super(r6);
            this.b = (YYTextView) r6.findViewById(R.id.nsrti_name);
            this.c = (RoundImageView) r6.findViewById(R.id.nsrti_logo);
            GameDownloadingView r0 = (GameDownloadingView) r6.findViewById(R.id.nsrti_download);
            this.d = r0;
            r0.setMarkBackground(-2631721);
            r0.setBgSrc(null);
            r0.setType(2);
            r0.setProgressBarWidth(com.scwang.smartrefresh.layout.util.b.b(30.0f));
            r0.setProgressBarHeight(com.scwang.smartrefresh.layout.util.b.b(5.0f));
            r0.setBorderRadius(5);
            r0.setDefaultProgressBarWidth(com.scwang.smartrefresh.layout.util.b.b(30.0f));
            r0.setPauseImgSize(com.scwang.smartrefresh.layout.util.b.b(5.0f));
            r0.setPauseTextVisibility(8);
            r0.setProgressShow(true);
            r0.setDownloadViewType(2);
            r6.setOnClickListener(new q1(this));
        }

        public static /* synthetic */ void s(g r0, View r1) {
            t(r0, r1);
        }

        private static final void t(g r6, View r7) {
            Intrinsics.checkNotNullParameter(r6, "this$0");
            HomeEntranceStatic r8 = r6.f;
            if (r8 == null) goto L5;
            LinkedHashMap r0 = new LinkedHashMap();
            String r1 = r8.GID;
            Intrinsics.checkNotNullExpressionValue(r1, "it.GID");
            r0.put("gid", r1);
            com.yy.hiyo.search.base.d.b("search_result_game_click", r0);
            com.yy.framework.core.v.r().e(com.yy.framework.core.d.PLAY_SEARCH_RESULT_GAME, ((com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r8.GID));
        L5:
            String r2 = "business_type";
            if (r6.h == false) goto L8;
            com.yy.yylite.commonbase.hiido.a r9 = com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "active_search_module_click").p("business_type", "1");
            r2 = "all_business_type";
        L9:
            com.yy.yylite.commonbase.hiido.i.O(r9.p(r2, "3").p("row_num", String.valueOf(r6.g)));
            return;
        L8:
            r9 = com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "active_search_module_click");
            goto L9
        }

        public final int u() {
            return this.g;
        }

        public final void v(int r4, @NotNull HomeEntranceStatic r5, @NotNull String r6, boolean r7) {
            Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
            Intrinsics.checkNotNullParameter(r6, "searchKeyWords");
            this.f = r5;
            this.g = r4;
            this.h = r7;
            com.yy.base.imageloader.g.R(this.c, r5.SURL + com.yy.base.utils.x1.s(75), R.drawable.icon_avatar_default_female);
            YYTextView r8 = this.b;
            com.yy.hiyo.search.base.d r9 = com.yy.hiyo.search.base.d.a;
            String r0 = r5.Name;
            Intrinsics.checkNotNullExpressionValue(r0, "data.Name");
            r8.setText(r9.d(r0, r6, -16055035, com.yy.base.utils.x0.b(R.color.color_ffc102)));
            this.d.setGameInfo(((com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r5.GID));
        }
    }

    public static final class h extends com.yy.hiyo.proto.callback.k<SearchChannelRes> {
        final /* synthetic */ NSearchRoomTabPage g;

        h(NSearchRoomTabPage r1) {
            this.g = r1;
        }

        private static final void B(NSearchRoomTabPage r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            NSearchRoomTabPage.M(r1).w();
        }

        public static /* synthetic */ void x(NSearchRoomTabPage r0) {
            B(r0);
        }

        public static /* synthetic */ void y(NSearchRoomTabPage r0) {
            z(r0);
        }

        private static final void z(NSearchRoomTabPage r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            NSearchRoomTabPage.M(r1).w();
        }

        public void A(@NotNull SearchChannelRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, "res");
            super.w(r2, r3, r5);
            final NSearchRoomTabPage r4 = this.g;
            com.yy.base.thread.c.b(1, new r1(r4));
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            A((SearchChannelRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r1, int r2) {
            super.u(r1, r2);
            final NSearchRoomTabPage r3 = this.g;
            com.yy.base.thread.c.b(1, new s1(r3));
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            A((SearchChannelRes) r1, r2, r4);
        }
    }

    public static final class i extends com.yy.hiyo.proto.callback.k<SearchGamesRes> {
        final /* synthetic */ NSearchRoomTabPage g;

        i(NSearchRoomTabPage r1) {
            this.g = r1;
        }

        private static final void B(NSearchRoomTabPage r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            NSearchRoomTabPage.M(r1).w();
        }

        public static /* synthetic */ void x(NSearchRoomTabPage r0) {
            z(r0);
        }

        public static /* synthetic */ void y(NSearchRoomTabPage r0) {
            B(r0);
        }

        private static final void z(NSearchRoomTabPage r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            NSearchRoomTabPage.M(r1).w();
        }

        public void A(@NotNull SearchGamesRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, "res");
            super.w(r2, r3, r5);
            final NSearchRoomTabPage r4 = this.g;
            com.yy.base.thread.c.b(1, new t1(r4));
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            A((SearchGamesRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r1, int r2) {
            super.u(r1, r2);
            final NSearchRoomTabPage r3 = this.g;
            com.yy.base.thread.c.b(1, new u1(r3));
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            A((SearchGamesRes) r1, r2, r4);
        }
    }

    public static final class j extends com.yy.hiyo.proto.callback.k<SearchChannelRes> {
        final /* synthetic */ AtomicInteger g;
        final /* synthetic */ NSearchRoomTabPage h;

        j(AtomicInteger r1, NSearchRoomTabPage r2) {
            this.g = r1;
            this.h = r2;
        }

        private static final void B(AtomicInteger r1, NSearchRoomTabPage r2) {
            Intrinsics.checkNotNullParameter(r1, "$step");
            Intrinsics.checkNotNullParameter(r2, "this$0");
            if (r1.get() != 0) goto L5;
            r1.addAndGet(1);
            return;
        L5:
            NSearchRoomTabPage.O(r2).hideLoading();
            if (NSearchRoomTabPage.L(r2).getItemCount() != 0) goto L8;
            NSearchRoomTabPage.O(r2).showNoData(R.string.tips_new_search_no_data);
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "no_result_show").p("business_type", "4"));
            return;
        L8:
            NSearchRoomTabPage.O(r2).hideNoData();
        }

        public static /* synthetic */ void x(AtomicInteger r0, NSearchRoomTabPage r1) {
            B(r0, r1);
        }

        public static /* synthetic */ void y(AtomicInteger r0, NSearchRoomTabPage r1) {
            z(r0, r1);
        }

        private static final void z(AtomicInteger r1, NSearchRoomTabPage r2) {
            Intrinsics.checkNotNullParameter(r1, "$step");
            Intrinsics.checkNotNullParameter(r2, "this$0");
            if (r1.get() != 0) goto L5;
            r1.addAndGet(1);
            return;
        L5:
            NSearchRoomTabPage.O(r2).hideLoading();
            if (NSearchRoomTabPage.L(r2).getItemCount() != 0) goto L8;
            NSearchRoomTabPage.O(r2).showError();
            return;
        L8:
            NSearchRoomTabPage.O(r2).hideError();
        }

        public void A(@NotNull SearchChannelRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, "res");
            super.w(r2, r3, r5);
            final AtomicInteger r4 = this.g;
            final NSearchRoomTabPage r6 = this.h;
            com.yy.base.thread.c.b(1, new w1(r4, r6));
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            A((SearchChannelRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r2, int r3) {
            super.u(r2, r3);
            final AtomicInteger r4 = this.g;
            final NSearchRoomTabPage r5 = this.h;
            com.yy.base.thread.c.b(1, new v1(r4, r5));
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            A((SearchChannelRes) r1, r2, r4);
        }
    }

    public static final class k extends com.yy.hiyo.proto.callback.k<SearchGamesRes> {
        final /* synthetic */ AtomicInteger g;
        final /* synthetic */ NSearchRoomTabPage h;

        k(AtomicInteger r1, NSearchRoomTabPage r2) {
            this.g = r1;
            this.h = r2;
        }

        private static final void B(AtomicInteger r1, NSearchRoomTabPage r2) {
            Intrinsics.checkNotNullParameter(r1, "$step");
            Intrinsics.checkNotNullParameter(r2, "this$0");
            if (r1.get() != 0) goto L5;
            r1.addAndGet(1);
            return;
        L5:
            NSearchRoomTabPage.O(r2).hideLoading();
            if (NSearchRoomTabPage.L(r2).getItemCount() != 0) goto L8;
            NSearchRoomTabPage.O(r2).showNoData(R.string.tips_new_search_no_data);
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "no_result_show").p("business_type", "4"));
            return;
        L8:
            NSearchRoomTabPage.O(r2).hideNoData();
        }

        public static /* synthetic */ void x(AtomicInteger r0, NSearchRoomTabPage r1) {
            z(r0, r1);
        }

        public static /* synthetic */ void y(AtomicInteger r0, NSearchRoomTabPage r1) {
            B(r0, r1);
        }

        private static final void z(AtomicInteger r1, NSearchRoomTabPage r2) {
            Intrinsics.checkNotNullParameter(r1, "$step");
            Intrinsics.checkNotNullParameter(r2, "this$0");
            if (r1.get() != 0) goto L5;
            r1.addAndGet(1);
            return;
        L5:
            NSearchRoomTabPage.O(r2).hideLoading();
            if (NSearchRoomTabPage.L(r2).getItemCount() != 0) goto L8;
            NSearchRoomTabPage.O(r2).showError();
            return;
        L8:
            NSearchRoomTabPage.O(r2).hideError();
        }

        public void A(@NotNull SearchGamesRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, "res");
            super.w(r2, r3, r5);
            final AtomicInteger r4 = this.g;
            final NSearchRoomTabPage r6 = this.h;
            com.yy.base.thread.c.b(1, new x1(r4, r6));
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            A((SearchGamesRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r2, int r3) {
            super.u(r2, r3);
            final AtomicInteger r4 = this.g;
            final NSearchRoomTabPage r5 = this.h;
            com.yy.base.thread.c.b(1, new y1(r4, r5));
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            A((SearchGamesRes) r1, r2, r4);
        }
    }

    public static final class l extends com.yy.hiyo.proto.callback.k<SearchChannelRes> {
        final /* synthetic */ AtomicInteger g;
        final /* synthetic */ NSearchRoomTabPage h;

        l(AtomicInteger r1, NSearchRoomTabPage r2) {
            this.g = r1;
            this.h = r2;
        }

        private static final void B(AtomicInteger r1, NSearchRoomTabPage r2) {
            Intrinsics.checkNotNullParameter(r1, "$step");
            Intrinsics.checkNotNullParameter(r2, "this$0");
            if (r1.get() != 0) goto L5;
            r1.addAndGet(1);
            return;
        L5:
            NSearchRoomTabPage.O(r2).hideLoading();
            if (NSearchRoomTabPage.L(r2).getItemCount() != 0) goto L8;
            NSearchRoomTabPage.O(r2).showNoData(R.string.tips_new_search_no_data);
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "no_result_show").p("business_type", "4"));
            return;
        L8:
            NSearchRoomTabPage.O(r2).hideNoData();
        }

        public static /* synthetic */ void x(AtomicInteger r0, NSearchRoomTabPage r1) {
            B(r0, r1);
        }

        public static /* synthetic */ void y(AtomicInteger r0, NSearchRoomTabPage r1) {
            z(r0, r1);
        }

        private static final void z(AtomicInteger r1, NSearchRoomTabPage r2) {
            Intrinsics.checkNotNullParameter(r1, "$step");
            Intrinsics.checkNotNullParameter(r2, "this$0");
            if (r1.get() != 0) goto L5;
            r1.addAndGet(1);
            return;
        L5:
            NSearchRoomTabPage.O(r2).hideLoading();
            if (NSearchRoomTabPage.L(r2).getItemCount() != 0) goto L8;
            NSearchRoomTabPage.O(r2).showError();
            return;
        L8:
            NSearchRoomTabPage.O(r2).hideError();
        }

        public void A(@NotNull SearchChannelRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, "res");
            super.w(r2, r3, r5);
            final AtomicInteger r4 = this.g;
            final NSearchRoomTabPage r6 = this.h;
            com.yy.base.thread.c.b(1, new a2(r4, r6));
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            A((SearchChannelRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r2, int r3) {
            super.u(r2, r3);
            final AtomicInteger r4 = this.g;
            final NSearchRoomTabPage r5 = this.h;
            com.yy.base.thread.c.b(1, new z1(r4, r5));
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            A((SearchChannelRes) r1, r2, r4);
        }
    }

    public static final class m extends com.yy.hiyo.proto.callback.k<SearchGamesRes> {
        final /* synthetic */ AtomicInteger g;
        final /* synthetic */ NSearchRoomTabPage h;

        m(AtomicInteger r1, NSearchRoomTabPage r2) {
            this.g = r1;
            this.h = r2;
        }

        private static final void B(AtomicInteger r1, NSearchRoomTabPage r2) {
            Intrinsics.checkNotNullParameter(r1, "$step");
            Intrinsics.checkNotNullParameter(r2, "this$0");
            if (r1.get() != 0) goto L5;
            r1.addAndGet(1);
            return;
        L5:
            NSearchRoomTabPage.O(r2).hideLoading();
            if (NSearchRoomTabPage.L(r2).getItemCount() != 0) goto L8;
            NSearchRoomTabPage.O(r2).showNoData(R.string.tips_new_search_no_data);
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "no_result_show").p("business_type", "4"));
            return;
        L8:
            NSearchRoomTabPage.O(r2).hideNoData();
        }

        public static /* synthetic */ void x(AtomicInteger r0, NSearchRoomTabPage r1) {
            B(r0, r1);
        }

        public static /* synthetic */ void y(AtomicInteger r0, NSearchRoomTabPage r1) {
            z(r0, r1);
        }

        private static final void z(AtomicInteger r1, NSearchRoomTabPage r2) {
            Intrinsics.checkNotNullParameter(r1, "$step");
            Intrinsics.checkNotNullParameter(r2, "this$0");
            if (r1.get() != 0) goto L5;
            r1.addAndGet(1);
            return;
        L5:
            NSearchRoomTabPage.O(r2).hideLoading();
            if (NSearchRoomTabPage.L(r2).getItemCount() != 0) goto L8;
            NSearchRoomTabPage.O(r2).showError();
            return;
        L8:
            NSearchRoomTabPage.O(r2).hideError();
        }

        public void A(@NotNull SearchGamesRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, "res");
            super.w(r2, r3, r5);
            final AtomicInteger r4 = this.g;
            final NSearchRoomTabPage r6 = this.h;
            com.yy.base.thread.c.b(1, new b2(r4, r6));
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            A((SearchGamesRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r2, int r3) {
            super.u(r2, r3);
            final AtomicInteger r4 = this.g;
            final NSearchRoomTabPage r5 = this.h;
            com.yy.base.thread.c.b(1, new c2(r4, r5));
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            A((SearchGamesRes) r1, r2, r4);
        }
    }

    static {
        j = new d(null);
    }

    public NSearchRoomTabPage(@Nullable Context r7) {
        super(r7);
        this.g = "";
        com.yy.base.event.kvo.helper.a r8 = new com.yy.base.event.kvo.helper.a(this);
        this.h = r8;
        this.i = kotlin.k.b(NSearchRoomTabPage$mSearchService$2.INSTANCE);
        com.yy.hiyo.aab.b r0 = com.yy.hiyo.aab.b.a;
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        r0.a(r1, R.layout.layout_n_common_search_tab_page, this);
        View r2 = findViewById(R.id.lncstp_list);
        Intrinsics.checkNotNullExpressionValue(r2, "findViewById(R.id.lncstp_list)");
        YYRecyclerView r3 = (YYRecyclerView) r2;
        this.b = r3;
        View r4 = findViewById(R.id.lncstp_status);
        Intrinsics.checkNotNullExpressionValue(r4, "findViewById(R.id.lncstp_status)");
        CommonStatusLayout r5 = (CommonStatusLayout) r4;
        this.c = r5;
        View r6 = findViewById(R.id.lncstp_refresh);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById(R.id.lncstp_refresh)");
        SmartRefreshLayout r9 = (SmartRefreshLayout) r6;
        this.d = r9;
        KvoPageList<ChannelResult> r10 = getMSearchService().a().getNRoomResultList();
        a r11 = new a(this, getMSearchService().a().getNRoomTypeResultList(), r10);
        this.f = r11;
        r3.setAdapter(r11);
        r9.L(true);
        r9.K(true);
        r9.R(new j1(this));
        r9.T(new k1(this));
        r5.setNoDataCallback(new l1(this));
        r5.setRequestCallback(new m1(this));
        r3.addOnScrollListener(new c(this));
        r8.d(r10);
        r8.d(getMSearchService().a());
    }

    public NSearchRoomTabPage(@Nullable Context r6, @Nullable AttributeSet r7) {
        super(r6, r7);
        this.g = "";
        com.yy.base.event.kvo.helper.a r8 = new com.yy.base.event.kvo.helper.a(this);
        this.h = r8;
        this.i = kotlin.k.b(NSearchRoomTabPage$mSearchService$2.INSTANCE);
        com.yy.hiyo.aab.b r9 = com.yy.hiyo.aab.b.a;
        Context r0 = getContext();
        Intrinsics.checkNotNullExpressionValue(r0, "context");
        r9.a(r0, R.layout.layout_n_common_search_tab_page, this);
        View r10 = findViewById(R.id.lncstp_list);
        Intrinsics.checkNotNullExpressionValue(r10, "findViewById(R.id.lncstp_list)");
        YYRecyclerView r11 = (YYRecyclerView) r10;
        this.b = r11;
        View r1 = findViewById(R.id.lncstp_status);
        Intrinsics.checkNotNullExpressionValue(r1, "findViewById(R.id.lncstp_status)");
        CommonStatusLayout r2 = (CommonStatusLayout) r1;
        this.c = r2;
        View r3 = findViewById(R.id.lncstp_refresh);
        Intrinsics.checkNotNullExpressionValue(r3, "findViewById(R.id.lncstp_refresh)");
        SmartRefreshLayout r4 = (SmartRefreshLayout) r3;
        this.d = r4;
        KvoPageList<ChannelResult> r5 = getMSearchService().a().getNRoomResultList();
        a r12 = new a(this, getMSearchService().a().getNRoomTypeResultList(), r5);
        this.f = r12;
        r11.setAdapter(r12);
        r4.L(true);
        r4.K(true);
        r4.R(new j1(this));
        r4.T(new k1(this));
        r2.setNoDataCallback(new l1(this));
        r2.setRequestCallback(new m1(this));
        r11.addOnScrollListener(new c(this));
        r8.d(r5);
        r8.d(getMSearchService().a());
    }

    public NSearchRoomTabPage(@Nullable Context r5, @Nullable AttributeSet r6, int r7) {
        super(r5, r6, r7);
        this.g = "";
        com.yy.base.event.kvo.helper.a r8 = new com.yy.base.event.kvo.helper.a(this);
        this.h = r8;
        this.i = kotlin.k.b(NSearchRoomTabPage$mSearchService$2.INSTANCE);
        com.yy.hiyo.aab.b r9 = com.yy.hiyo.aab.b.a;
        Context r10 = getContext();
        Intrinsics.checkNotNullExpressionValue(r10, "context");
        r9.a(r10, R.layout.layout_n_common_search_tab_page, this);
        View r11 = findViewById(R.id.lncstp_list);
        Intrinsics.checkNotNullExpressionValue(r11, "findViewById(R.id.lncstp_list)");
        YYRecyclerView r12 = (YYRecyclerView) r11;
        this.b = r12;
        View r13 = findViewById(R.id.lncstp_status);
        Intrinsics.checkNotNullExpressionValue(r13, "findViewById(R.id.lncstp_status)");
        CommonStatusLayout r14 = (CommonStatusLayout) r13;
        this.c = r14;
        View r0 = findViewById(R.id.lncstp_refresh);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById(R.id.lncstp_refresh)");
        SmartRefreshLayout r1 = (SmartRefreshLayout) r0;
        this.d = r1;
        KvoPageList<ChannelResult> r2 = getMSearchService().a().getNRoomResultList();
        a r3 = new a(this, getMSearchService().a().getNRoomTypeResultList(), r2);
        this.f = r3;
        r12.setAdapter(r3);
        r1.L(true);
        r1.K(true);
        r1.R(new j1(this));
        r1.T(new k1(this));
        r14.setNoDataCallback(new l1(this));
        r14.setRequestCallback(new m1(this));
        r12.addOnScrollListener(new c(this));
        r8.d(r2);
        r8.d(getMSearchService().a());
    }

    public static /* synthetic */ void A(NSearchRoomTabPage r0) {
        Y(r0);
    }

    public static /* synthetic */ void B(NSearchRoomTabPage r0, int r1) {
        K(r0, r1);
    }

    public static /* synthetic */ void C(NSearchRoomTabPage r0) {
        b0(r0);
    }

    public static /* synthetic */ void D(NSearchRoomTabPage r0) {
        J(r0);
    }

    public static /* synthetic */ void E(NSearchRoomTabPage r0, com.scwang.smartrefresh.layout.api.i r1) {
        H(r0, r1);
    }

    private static final void F(NSearchRoomTabPage r2, com.scwang.smartrefresh.layout.api.i r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "it");
        r2.getMSearchService().P5(NSearchType.ROOM, new b(r2));
    }

    private static final void H(NSearchRoomTabPage r1, com.scwang.smartrefresh.layout.api.i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        r1.V();
    }

    private static final void J(NSearchRoomTabPage r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.X();
    }

    private static final void K(NSearchRoomTabPage r0, int r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.X();
    }

    public static final /* synthetic */ RecyclerView.Adapter L(NSearchRoomTabPage r0) {
        return r0.f;
    }

    public static final /* synthetic */ SmartRefreshLayout M(NSearchRoomTabPage r0) {
        return r0.d;
    }

    public static final /* synthetic */ String N(NSearchRoomTabPage r0) {
        return r0.g;
    }

    public static final /* synthetic */ CommonStatusLayout O(NSearchRoomTabPage r0) {
        return r0.c;
    }

    private final IntRange P(RecyclerView r6, IntRange r7) {
        int r0 = r7.d();
        int r1 = r7.e();
        int r3 = -1;
        if (r0 > r1) goto L14;
    L4:
        RecyclerView.a0 r4 = r6.findViewHolderForAdapterPosition(r0);
        if (r4 == null) goto L12;
        View r5 = r4.itemView;
        if (r5 == null) goto L12;
        if (U(r5) < 0.6f) goto L12;
    L15:
        int r2 = r7.d();
        int r8 = r7.e();
        if (r2 > r8) goto L27;
    L17:
        RecyclerView.a0 r9 = r6.findViewHolderForAdapterPosition(r8);
        if (r9 == null) goto L25;
        View r10 = r9.itemView;
        if (r10 == null) goto L25;
        if (U(r10) < 0.6f) goto L25;
        r3 = r8;
    L25:
        if (r8 == r2) goto L27;
        r8 = r8 - 1;
    L27:
        com.yy.base.logger.m.l("DiscoverPeopleScrollHelper", "filterInvalidRange startPosition: " + r0 + ", endPosition : " + r3, new Object[0]);
        return new IntRange(r0, r3);
    L12:
        if (r0 == r1) goto L14;
        r0 = r0 + 1;
    L14:
        r0 = -1;
        goto L15
    }

    private final IntRange T(RecyclerView r4) {
        RecyclerView.m r0 = r4.getLayoutManager();
        Intrinsics.f(r0, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        int r1 = ((LinearLayoutManager) r0).findFirstVisibleItemPosition();
        RecyclerView.m r2 = r4.getLayoutManager();
        Intrinsics.f(r2, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        return P(r4, new IntRange(r1, ((LinearLayoutManager) r2).findLastVisibleItemPosition()));
    }

    private final float U(View r3) {
        Rect r0 = new Rect();
        r3.getGlobalVisibleRect(r0);
        if (r3.getWidth() > 0) goto L5;
        return 0.0f;
    L5:
        if (r3.getHeight() > 0) goto L7;
        return 0.0f;
    L7:
        return (r0.width() * r0.height()) / (r3.getWidth() * r3.getHeight());
    }

    private final void V() {
        getMSearchService().rg(NSearchType.ROOM, new h(this));
        getMSearchService().QE(new i(this));
    }

    private final void X() {
        this.c.showLoading();
        AtomicInteger r0 = new AtomicInteger(0);
        getMSearchService().rg(NSearchType.ROOM, new j(r0, this));
        getMSearchService().QE(new k(r0, this));
    }

    private static final void Y(NSearchRoomTabPage r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.s();
    }

    private static final void b0(NSearchRoomTabPage r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.s();
    }

    private final com.yy.hiyo.search.base.b getMSearchService() {
        return (com.yy.hiyo.search.base.b) this.i.getValue();
    }

    public static /* synthetic */ void z(NSearchRoomTabPage r0, com.scwang.smartrefresh.layout.api.i r1) {
        F(r0, r1);
    }

    @Override // com.yy.hiyo.search.ui.newui.NSearchTabPage
    @NotNull
    public String getTabName() {
        String r0 = com.yy.base.utils.x0.k(R.string.title_search_tab_room);
        Intrinsics.checkNotNullExpressionValue(r0, "getString(string.title_search_tab_room)");
        return r0;
    }

    @Override // com.yy.hiyo.search.ui.newui.NSearchTabPage, com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.search.ui.newui.NSearchTabPage
    public void s() {
        IntRange r0 = T(this.b);
        com.yy.base.logger.m.l("DiscoverPeopleScrollHelper", "reportCurrentShowingUidList visiblePositions: " + r0, new Object[0]);
        if (r0.isEmpty() == false) goto L5;
        return;
    L5:
        int r1 = r0.d();
        int r2 = r0.e();
        if (r1 > r2) goto L17;
    L7:
        if (r1 < 0) goto L15;
        RecyclerView.a0 r3 = this.b.findViewHolderForAdapterPosition(r1);
        if ((r3 instanceof f) == false) goto L13;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "active_search_module_show").p("row_num", String.valueOf(((f) r3).s())).p("business_type", "4"));
    L13:
        if ((r3 instanceof g) == false) goto L15;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "active_search_module_show").p("row_num", String.valueOf(((g) r3).u())).p("business_type", "3"));
    L15:
        if (r1 == r2) goto L19;
        r1 = r1 + 1;
        goto L7
    L19:
        return;
    }

    @Override // com.yy.hiyo.search.ui.newui.NSearchTabPage
    public void u(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.CONTENT);
        String r6 = kotlin.text.h.f1(r5).toString();
        this.g = r6;
        this.d.w();
        this.d.r();
        this.c.hideAllStatus();
        this.c.showLoading();
        AtomicInteger r0 = new AtomicInteger(0);
        getMSearchService().jC(NSearchType.ROOM, r6, new l(r0, this));
        getMSearchService().De(r6, new m(r0, this));
    }

    @KvoMethodAnnotation(name = "hasMore", sourceClass = KvoPageList.class)
    public final void updateHasMore(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "eventIntent");
        this.d.Q(!((Boolean) r3.n(Boolean.FALSE)).booleanValue());
    }

    @KvoMethodAnnotation(name = "nRoomTypeResultList", sourceClass = NSearchModuleData.class)
    public final void updateSearchRoomTypeResult(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "eventIntent");
        if (((com.yy.base.event.kvo.list.a) r3.o()) == null) goto L8;
        this.f.notifyDataSetChanged();
        if (r() == false) goto L9;
        com.yy.base.taskexecutor.u.X(new n1(this), 100);
        return;
    L9:
        return;
    }

    @KvoMethodAnnotation(name = "datas", sourceClass = KvoPageList.class)
    public final void updateSearchUserResult(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "eventIntent");
        if (((com.yy.base.event.kvo.list.a) r3.o()) == null) goto L8;
        this.f.notifyDataSetChanged();
        if (r() == false) goto L9;
        com.yy.base.taskexecutor.u.X(new i1(this), 100);
        return;
    L9:
        return;
    }
}
