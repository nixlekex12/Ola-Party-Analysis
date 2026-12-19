package com.yy.hiyo.search.ui.newui;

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
import com.yy.base.event.kvo.list.KvoListHelper;
import com.yy.base.event.kvo.list.KvoPageList;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.game.base.widget.GameDownloadingView;
import com.yy.hiyo.search.base.NSearchType;
import com.yy.weight.image.RoundImageView;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import net.ihago.rec.srv.home.HomeEntranceStatic;
import net.ihago.rec.srv.home.SearchGamesRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class NSearchGameTabPage extends NSearchTabPage {

    @NotNull
    public static final d j = null;

    @NotNull
    private final YYRecyclerView b;

    @NotNull
    private final CommonStatusLayout c;

    @NotNull
    private final SmartRefreshLayout d;

    @NotNull
    private RecyclerView.Adapter<e> f;

    @NotNull
    private String g;

    @NotNull
    private final com.yy.base.event.kvo.helper.a h;

    @NotNull
    private final kotlin.j i;

    public static final class a extends RecyclerView.Adapter<e> {
        final /* synthetic */ KvoPageList<HomeEntranceStatic> i;
        final /* synthetic */ NSearchGameTabPage j;

        a(KvoPageList<HomeEntranceStatic> r1, NSearchGameTabPage r2) {
            this.i = r1;
            this.j = r2;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.i.datas.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public long getItemId(int r3) {
            return this.i.datas.get(r3).GID.hashCode();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.a0 r1, int r2) {
            r((e) r1, r2);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(ViewGroup r1, int r2) {
            return s(r1, r2);
        }

        public void r(@NotNull e r4, int r5) {
            Intrinsics.checkNotNullParameter(r4, "holder");
            HomeEntranceStatic r0 = this.i.datas.get(r5);
            Intrinsics.checkNotNullExpressionValue(r0, "listData.datas[position]");
            r4.v(r5, r0, NSearchGameTabPage.L(this.j), false);
        }

        @NotNull
        public e s(@NotNull ViewGroup r4, int r5) {
            Intrinsics.checkNotNullParameter(r4, "parent");
            View r6 = LayoutInflater.from(r4.getContext()).inflate(R.layout.n_search_game_item, r4, false);
            Intrinsics.checkNotNullExpressionValue(r6, "from(parent.context)\n   …game_item, parent, false)");
            return new e(r6);
        }
    }

    public static final class b extends com.yy.hiyo.proto.callback.k<SearchGamesRes> {
        final /* synthetic */ NSearchGameTabPage g;

        b(NSearchGameTabPage r1) {
            this.g = r1;
        }

        private static final void B(NSearchGameTabPage r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            NSearchGameTabPage.K(r1).r();
        }

        public static /* synthetic */ void x(NSearchGameTabPage r0) {
            z(r0);
        }

        public static /* synthetic */ void y(NSearchGameTabPage r0) {
            B(r0);
        }

        private static final void z(NSearchGameTabPage r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            NSearchGameTabPage.K(r1).r();
        }

        public void A(@NotNull SearchGamesRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, "res");
            super.w(r2, r3, r5);
            final NSearchGameTabPage r4 = this.g;
            com.yy.base.thread.c.b(1, new u(r4));
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            A((SearchGamesRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r1, int r2) {
            super.u(r1, r2);
            final NSearchGameTabPage r3 = this.g;
            com.yy.base.thread.c.b(1, new v(r3));
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            A((SearchGamesRes) r1, r2, r4);
        }
    }

    public static final class c extends RecyclerView.q {
        final /* synthetic */ NSearchGameTabPage a;

        c(NSearchGameTabPage r1) {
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

    @SourceDebugExtension
    public static final class e extends RecyclerView.a0 {
        private final YYTextView b;
        private final YYTextView c;
        private final RoundImageView d;
        private final GameDownloadingView f;

        @Nullable
        private HomeEntranceStatic g;
        private int h;
        private boolean i;

        public e(@NotNull View r6) {
            Intrinsics.checkNotNullParameter(r6, "itemView");
            super(r6);
            this.b = (YYTextView) r6.findViewById(R.id.nsgi_name);
            this.c = (YYTextView) r6.findViewById(R.id.nsgi_type);
            this.d = (RoundImageView) r6.findViewById(R.id.nsgi_logo);
            GameDownloadingView r0 = (GameDownloadingView) r6.findViewById(R.id.nsgi_download);
            this.f = r0;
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
            r6.setOnClickListener(new w(this));
        }

        public static /* synthetic */ void s(e r0, View r1) {
            t(r0, r1);
        }

        private static final void t(e r6, View r7) {
            Intrinsics.checkNotNullParameter(r6, "this$0");
            HomeEntranceStatic r8 = r6.g;
            if (r8 == null) goto L5;
            LinkedHashMap r0 = new LinkedHashMap();
            String r1 = r8.GID;
            Intrinsics.checkNotNullExpressionValue(r1, "it.GID");
            r0.put("gid", r1);
            com.yy.hiyo.search.base.d.b("search_result_game_click", r0);
            com.yy.framework.core.v.r().e(com.yy.framework.core.d.PLAY_SEARCH_RESULT_GAME, ((com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r8.GID));
        L5:
            String r2 = "business_type";
            if (r6.i == false) goto L8;
            com.yy.yylite.commonbase.hiido.a r9 = com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "active_search_module_click").p("business_type", "1");
            r2 = "all_business_type";
        L9:
            com.yy.yylite.commonbase.hiido.i.O(r9.p(r2, "6").p("row_num", String.valueOf(r6.h)));
            return;
        L8:
            r9 = com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "active_search_module_click");
            goto L9
        }

        public final int u() {
            return this.h;
        }

        public final void v(int r4, @NotNull HomeEntranceStatic r5, @NotNull String r6, boolean r7) {
            Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
            Intrinsics.checkNotNullParameter(r6, "searchKeyWords");
            this.g = r5;
            this.h = r4;
            this.i = r7;
            com.yy.base.imageloader.g.R(this.d, r5.SURL + com.yy.base.utils.x1.s(75), R.drawable.icon_avatar_default_female);
            YYTextView r8 = this.b;
            com.yy.hiyo.search.base.d r9 = com.yy.hiyo.search.base.d.a;
            String r0 = r5.Name;
            Intrinsics.checkNotNullExpressionValue(r0, "data.Name");
            r8.setText(r9.d(r0, r6, -16055035, com.yy.base.utils.x0.b(R.color.color_ffc102)));
            if (r5.tagMaps.isEmpty() == false) goto L5;
            this.c.setText("");
            this.c.setVisibility(8);
        L9:
            this.f.setGameInfo(((com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r5.GID));
            return;
        L5:
            this.c.setVisibility(0);
            Map<String, String> r10 = r5.tagMaps;
            Intrinsics.checkNotNullExpressionValue(r10, "data.tagMaps");
            Iterator<Map.Entry<String, String>> r11 = r10.entrySet().iterator();
        L7:
            if (r11.hasNext() == false) goto L9;
            this.c.setText(r11.next().getValue());
            goto L7
        }
    }

    public /* synthetic */ class f {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[KvoListHelper.KvoListChangeType.values().length];
            r0[KvoListHelper.KvoListChangeType.KvoEventArg_Type_Insert.ordinal()] = 1;     // Catch: NoSuchFieldError -> L10
        L15:
            r0[KvoListHelper.KvoListChangeType.KvoEventArg_Type_Replace.ordinal()] = 2;     // Catch: NoSuchFieldError -> L11
        L23:
            r0[KvoListHelper.KvoListChangeType.KvoEventArg_Type_Remove.ordinal()] = 3;     // Catch: NoSuchFieldError -> L12
        L17:
            r0[KvoListHelper.KvoListChangeType.KvoEventArg_Type_Reload.ordinal()] = 4;     // Catch: NoSuchFieldError -> L13
        L19:
            r0[KvoListHelper.KvoListChangeType.KvoEventArg_Type_Move.ordinal()] = 5;     // Catch: NoSuchFieldError -> L14
        L8:
            a = r0;
        }
    }

    public static final class g extends com.yy.hiyo.proto.callback.k<SearchGamesRes> {
        final /* synthetic */ NSearchGameTabPage g;

        g(NSearchGameTabPage r1) {
            this.g = r1;
        }

        private static final void B(NSearchGameTabPage r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            NSearchGameTabPage.K(r1).w();
        }

        public static /* synthetic */ void x(NSearchGameTabPage r0) {
            B(r0);
        }

        public static /* synthetic */ void y(NSearchGameTabPage r0) {
            z(r0);
        }

        private static final void z(NSearchGameTabPage r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            NSearchGameTabPage.K(r1).w();
        }

        public void A(@NotNull SearchGamesRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, "res");
            super.w(r2, r3, r5);
            final NSearchGameTabPage r4 = this.g;
            com.yy.base.thread.c.b(1, new y(r4));
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            A((SearchGamesRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r1, int r2) {
            super.u(r1, r2);
            final NSearchGameTabPage r3 = this.g;
            com.yy.base.thread.c.b(1, new x(r3));
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            A((SearchGamesRes) r1, r2, r4);
        }
    }

    public static final class h extends com.yy.hiyo.proto.callback.k<SearchGamesRes> {
        final /* synthetic */ NSearchGameTabPage g;

        h(NSearchGameTabPage r1) {
            this.g = r1;
        }

        private static final void B(NSearchGameTabPage r1, SearchGamesRes r2) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            Intrinsics.checkNotNullParameter(r2, "$res");
            NSearchGameTabPage.M(r1).hideLoading();
            int r3 = r2.HEStatic.size();
            CommonStatusLayout r4 = NSearchGameTabPage.M(r1);
            if (r3 != 0) goto L5;
            r4.showNoData(R.string.tips_new_search_no_data);
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "no_result_show").p("business_type", "6"));
            return;
        L5:
            r4.hideNoData();
        }

        public static /* synthetic */ void x(NSearchGameTabPage r0) {
            z(r0);
        }

        public static /* synthetic */ void y(NSearchGameTabPage r0, SearchGamesRes r1) {
            B(r0, r1);
        }

        private static final void z(NSearchGameTabPage r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            NSearchGameTabPage.M(r1).showError();
        }

        public void A(@NotNull final SearchGamesRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, "res");
            super.w(r2, r3, r5);
            final NSearchGameTabPage r4 = this.g;
            com.yy.base.thread.c.b(1, new z(r4, r2));
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            A((SearchGamesRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r1, int r2) {
            super.u(r1, r2);
            final NSearchGameTabPage r3 = this.g;
            com.yy.base.thread.c.b(1, new a0(r3));
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            A((SearchGamesRes) r1, r2, r4);
        }
    }

    public static final class i extends com.yy.hiyo.proto.callback.k<SearchGamesRes> {
        final /* synthetic */ NSearchGameTabPage g;

        i(NSearchGameTabPage r1) {
            this.g = r1;
        }

        private static final void B(NSearchGameTabPage r1, SearchGamesRes r2) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            Intrinsics.checkNotNullParameter(r2, "$res");
            NSearchGameTabPage.M(r1).hideLoading();
            int r3 = r2.HEStatic.size();
            CommonStatusLayout r4 = NSearchGameTabPage.M(r1);
            if (r3 != 0) goto L5;
            r4.showNoData(R.string.tips_new_search_no_data);
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "no_result_show").p("business_type", "6"));
            return;
        L5:
            r4.hideNoData();
        }

        public static /* synthetic */ void x(NSearchGameTabPage r0) {
            z(r0);
        }

        public static /* synthetic */ void y(NSearchGameTabPage r0, SearchGamesRes r1) {
            B(r0, r1);
        }

        private static final void z(NSearchGameTabPage r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            NSearchGameTabPage.M(r1).showError();
        }

        public void A(@NotNull final SearchGamesRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, "res");
            super.w(r2, r3, r5);
            final NSearchGameTabPage r4 = this.g;
            com.yy.base.thread.c.b(1, new c0(r4, r2));
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            A((SearchGamesRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r1, int r2) {
            super.u(r1, r2);
            final NSearchGameTabPage r3 = this.g;
            com.yy.base.thread.c.b(1, new b0(r3));
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            A((SearchGamesRes) r1, r2, r4);
        }
    }

    static {
        j = new d(null);
    }

    public NSearchGameTabPage(@Nullable Context r7) {
        super(r7);
        this.g = "";
        com.yy.base.event.kvo.helper.a r8 = new com.yy.base.event.kvo.helper.a(this);
        this.h = r8;
        this.i = kotlin.k.b(NSearchGameTabPage$mSearchService$2.INSTANCE);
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
        KvoPageList<HomeEntranceStatic> r10 = getMSearchService().a().getNGameResultList();
        a r11 = new a(r10, this);
        r11.setHasStableIds(true);
        this.f = r11;
        r3.setAdapter(r11);
        r9.L(true);
        r9.K(true);
        r9.R(new p(this));
        r9.T(new q(this));
        r5.setNoDataCallback(new r(this));
        r5.setRequestCallback(new s(this));
        r3.addOnScrollListener(new c(this));
        r8.d(r10);
    }

    public NSearchGameTabPage(@Nullable Context r6, @Nullable AttributeSet r7) {
        super(r6, r7);
        this.g = "";
        com.yy.base.event.kvo.helper.a r8 = new com.yy.base.event.kvo.helper.a(this);
        this.h = r8;
        this.i = kotlin.k.b(NSearchGameTabPage$mSearchService$2.INSTANCE);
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
        KvoPageList<HomeEntranceStatic> r5 = getMSearchService().a().getNGameResultList();
        a r12 = new a(r5, this);
        r12.setHasStableIds(true);
        this.f = r12;
        r11.setAdapter(r12);
        r4.L(true);
        r4.K(true);
        r4.R(new p(this));
        r4.T(new q(this));
        r2.setNoDataCallback(new r(this));
        r2.setRequestCallback(new s(this));
        r11.addOnScrollListener(new c(this));
        r8.d(r5);
    }

    public NSearchGameTabPage(@Nullable Context r5, @Nullable AttributeSet r6, int r7) {
        super(r5, r6, r7);
        this.g = "";
        com.yy.base.event.kvo.helper.a r8 = new com.yy.base.event.kvo.helper.a(this);
        this.h = r8;
        this.i = kotlin.k.b(NSearchGameTabPage$mSearchService$2.INSTANCE);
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
        KvoPageList<HomeEntranceStatic> r2 = getMSearchService().a().getNGameResultList();
        a r3 = new a(r2, this);
        r3.setHasStableIds(true);
        this.f = r3;
        r12.setAdapter(r3);
        r1.L(true);
        r1.K(true);
        r1.R(new p(this));
        r1.T(new q(this));
        r14.setNoDataCallback(new r(this));
        r14.setRequestCallback(new s(this));
        r12.addOnScrollListener(new c(this));
        r8.d(r2);
    }

    public static /* synthetic */ void A(NSearchGameTabPage r0) {
        V(r0);
    }

    public static /* synthetic */ void B(NSearchGameTabPage r0, com.scwang.smartrefresh.layout.api.i r1) {
        F(r0, r1);
    }

    public static /* synthetic */ void C(NSearchGameTabPage r0, com.scwang.smartrefresh.layout.api.i r1) {
        E(r0, r1);
    }

    public static /* synthetic */ void D(NSearchGameTabPage r0, int r1) {
        J(r0, r1);
    }

    private static final void E(NSearchGameTabPage r2, com.scwang.smartrefresh.layout.api.i r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "it");
        r2.getMSearchService().P5(NSearchType.GAME, new b(r2));
    }

    private static final void F(NSearchGameTabPage r1, com.scwang.smartrefresh.layout.api.i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        r1.T();
    }

    private static final void H(NSearchGameTabPage r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.U();
    }

    private static final void J(NSearchGameTabPage r0, int r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.U();
    }

    public static final /* synthetic */ SmartRefreshLayout K(NSearchGameTabPage r0) {
        return r0.d;
    }

    public static final /* synthetic */ String L(NSearchGameTabPage r0) {
        return r0.g;
    }

    public static final /* synthetic */ CommonStatusLayout M(NSearchGameTabPage r0) {
        return r0.c;
    }

    private final IntRange N(RecyclerView r6, IntRange r7) {
        int r0 = r7.d();
        int r1 = r7.e();
        int r3 = -1;
        if (r0 > r1) goto L14;
    L4:
        RecyclerView.a0 r4 = r6.findViewHolderForAdapterPosition(r0);
        if (r4 == null) goto L12;
        View r5 = r4.itemView;
        if (r5 == null) goto L12;
        if (P(r5) < 0.6f) goto L12;
    L15:
        int r2 = r7.d();
        int r8 = r7.e();
        if (r2 > r8) goto L27;
    L17:
        RecyclerView.a0 r9 = r6.findViewHolderForAdapterPosition(r8);
        if (r9 == null) goto L25;
        View r10 = r9.itemView;
        if (r10 == null) goto L25;
        if (P(r10) < 0.6f) goto L25;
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

    private final IntRange O(RecyclerView r4) {
        RecyclerView.m r0 = r4.getLayoutManager();
        Intrinsics.f(r0, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        int r1 = ((LinearLayoutManager) r0).findFirstVisibleItemPosition();
        RecyclerView.m r2 = r4.getLayoutManager();
        Intrinsics.f(r2, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        return N(r4, new IntRange(r1, ((LinearLayoutManager) r2).findLastVisibleItemPosition()));
    }

    private final float P(View r3) {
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

    private final void T() {
        getMSearchService().rg(NSearchType.GAME, new g(this));
    }

    private final void U() {
        this.c.showLoading();
        getMSearchService().rg(NSearchType.GAME, new h(this));
    }

    private static final void V(NSearchGameTabPage r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.s();
    }

    private final com.yy.hiyo.search.base.b getMSearchService() {
        return (com.yy.hiyo.search.base.b) this.i.getValue();
    }

    public static /* synthetic */ void z(NSearchGameTabPage r0) {
        H(r0);
    }

    @Override // com.yy.hiyo.search.ui.newui.NSearchTabPage
    @NotNull
    public String getTabName() {
        String r0 = com.yy.base.utils.x0.k(R.string.title_game_tab_list);
        Intrinsics.checkNotNullExpressionValue(r0, "getString(R.string.title_game_tab_list)");
        return r0;
    }

    @Override // com.yy.hiyo.search.ui.newui.NSearchTabPage, com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.search.ui.newui.NSearchTabPage
    public void s() {
        IntRange r0 = O(this.b);
        com.yy.base.logger.m.l("DiscoverPeopleScrollHelper", "reportCurrentShowingUidList visiblePositions: " + r0, new Object[0]);
        if (r0.isEmpty() == false) goto L5;
        return;
    L5:
        int r1 = r0.d();
        int r2 = r0.e();
        if (r1 > r2) goto L18;
    L7:
        if (r1 < 0) goto L16;
        RecyclerView.a0 r3 = this.b.findViewHolderForAdapterPosition(r1);
        if ((r3 instanceof e) == false) goto L12;
        e r4 = (e) r3;
    L13:
        if (r4 == null) goto L16;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "active_search_module_show").p("row_num", String.valueOf(r4.u())).p("business_type", "6"));
        goto L16
    L12:
        r4 = null;
    L16:
        if (r1 == r2) goto L20;
        r1 = r1 + 1;
        goto L7
    L20:
        return;
    }

    @Override // com.yy.hiyo.search.ui.newui.NSearchTabPage
    public void u(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.CONTENT);
        String r5 = kotlin.text.h.f1(r4).toString();
        this.g = r5;
        this.d.w();
        this.d.r();
        this.c.hideAllStatus();
        this.c.showLoading();
        getMSearchService().jC(NSearchType.GAME, r5, new i(this));
    }

    @KvoMethodAnnotation(name = "hasMore", sourceClass = KvoPageList.class)
    public final void updateHasMore(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "eventIntent");
        this.d.Q(!((Boolean) r3.n(Boolean.FALSE)).booleanValue());
    }

    @KvoMethodAnnotation(name = "datas", sourceClass = KvoPageList.class)
    public final void updateSearchUserResult(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "eventIntent");
        if (((com.yy.base.event.kvo.list.a) r3.o()) == null) goto L24;
        KvoListHelper.a r0 = KvoListHelper.a(r3);
        KvoListHelper.KvoListChangeType r4 = KvoListHelper.b(r3);
        int r5 = f.a[r4.ordinal()];
        if (r5 != 1) goto L7;
        this.f.notifyItemRangeInserted(r0.a, r0.b);
    L21:
        if (r() == false) goto L25;
        com.yy.base.taskexecutor.u.X(new t(this), 100);
        return;
    L25:
        return;
    L7:
        if (r5 != 2) goto L9;
        this.f.notifyItemRangeChanged(r0.a, r0.b);
        goto L21
    L9:
        if (r5 != 3) goto L11;
        this.f.notifyItemRangeRemoved(r0.a, r0.b);
        goto L21
    L11:
        if (r5 != 4) goto L13;
        this.f.notifyDataSetChanged();
        goto L21
    L13:
        if (r5 != 5) goto L21;
        RecyclerView.Adapter<e> r6 = this.f;
        int r1 = r0.a;
        r6.notifyItemMoved(r1, r0.b + r1);
        goto L21
    }
}
