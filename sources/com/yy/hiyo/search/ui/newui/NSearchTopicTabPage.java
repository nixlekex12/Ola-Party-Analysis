package com.yy.hiyo.search.ui.newui;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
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
import com.yy.hiyo.search.base.NSearchType;
import com.yy.hiyo.search.base.data.NSearchModuleData;
import com.yy.weight.image.RoundImageView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import net.ihago.base.tag.Tag;
import net.ihago.bbs.srv.mgr.FollowTagReq;
import net.ihago.bbs.srv.mgr.FollowTagRes;
import net.ihago.bbs.srv.mgr.SearchTagRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class NSearchTopicTabPage extends NSearchTabPage {

    @NotNull
    public static final c j = null;

    @NotNull
    private final YYRecyclerView b;

    @NotNull
    private final CommonStatusLayout c;

    @NotNull
    private final SmartRefreshLayout d;

    @NotNull
    private RecyclerView.Adapter<d> f;

    @NotNull
    private String g;

    @NotNull
    private final com.yy.base.event.kvo.helper.a h;

    @NotNull
    private final kotlin.j i;

    public static final class a extends RecyclerView.Adapter<d> {
        final /* synthetic */ com.yy.base.event.kvo.list.a<Tag> i;
        final /* synthetic */ NSearchTopicTabPage j;

        a(com.yy.base.event.kvo.list.a<Tag> r1, NSearchTopicTabPage r2) {
            this.i = r1;
            this.j = r2;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.i.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public long getItemId(int r3) {
            return this.i.get(r3).tid.hashCode();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.a0 r1, int r2) {
            r((d) r1, r2);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(ViewGroup r1, int r2) {
            return s(r1, r2);
        }

        public void r(@NotNull d r4, int r5) {
            Intrinsics.checkNotNullParameter(r4, "holder");
            Tag r0 = this.i.get(r5);
            Intrinsics.checkNotNullExpressionValue(r0, "listData[position]");
            r4.y(r5, r0, NSearchTopicTabPage.J(this.j), false);
        }

        @NotNull
        public d s(@NotNull ViewGroup r4, int r5) {
            Intrinsics.checkNotNullParameter(r4, "parent");
            View r6 = LayoutInflater.from(r4.getContext()).inflate(R.layout.n_search_topic_item, r4, false);
            Intrinsics.checkNotNullExpressionValue(r6, "from(parent.context)\n   …opic_item, parent, false)");
            return new d(r6);
        }
    }

    public static final class b extends RecyclerView.q {
        final /* synthetic */ NSearchTopicTabPage a;

        b(NSearchTopicTabPage r1) {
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

    public static final class c {
        private c() {
        }

        public /* synthetic */ c(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class d extends RecyclerView.a0 {
        private final YYTextView b;
        private final YYTextView c;
        private final View d;
        private final View f;
        private final YYTextView g;
        private final RoundImageView h;

        @Nullable
        private Tag i;
        private int j;
        private boolean k;

        public static final class a extends com.yy.hiyo.proto.callback.d<FollowTagRes> {
            final /* synthetic */ d d;

            a(d r1) {
                this.d = r1;
            }

            public static /* synthetic */ void m(d r0, long r1) {
                o(r0, r1);
            }

            private static final void o(d r2, long r3) {
                Intrinsics.checkNotNullParameter(r2, "this$0");
                Tag r4 = r2.w();
                if (r4 != null) goto L5;
                return;
            L5:
                if (com.yy.hiyo.proto.r.u(r3) == false) goto L9;
                int r5 = ((com.yy.hiyo.search.base.b) ServiceManagerProxy.getService(com.yy.hiyo.search.base.b.class)).a().getNTopicResultList().indexOf(r4);
                ((com.yy.hiyo.search.base.b) ServiceManagerProxy.getService(com.yy.hiyo.search.base.b.class)).a().getNTopicResultList().set(r5, new Tag.Builder().tid(r4.tid).topic_id(r4.topic_id).total_post(r4.total_post).fans_num(r4.fans_num).is_followed(Boolean.TRUE).image(r4.image).text(r4.text).build());
                return;
            }

            @Override // com.yy.hiyo.proto.callback.b
            public boolean f(boolean r1, @Nullable String r2, int r3) {
                return false;
            }

            @Override // com.yy.hiyo.proto.callback.b
            public boolean g(boolean r1) {
                return false;
            }

            @Override // com.yy.hiyo.proto.callback.d
            public /* bridge */ /* synthetic */ void l(FollowTagRes r1, long r2, String r4) {
                n(r1, r2, r4);
            }

            public void n(@NotNull FollowTagRes r2, final long r3, @Nullable String r5) {
                Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
                super.l(r2, r3, r5);
                final d r4 = this.d;
                com.yy.base.thread.c.b(1, new j2(r4, r3));
            }
        }

        public d(@NotNull View r3) {
            Intrinsics.checkNotNullParameter(r3, "itemView");
            super(r3);
            this.b = (YYTextView) r3.findViewById(R.id.nsti_name);
            this.c = (YYTextView) r3.findViewById(R.id.nsti_post_count);
            View r0 = r3.findViewById(R.id.nsti_follow);
            this.d = r0;
            this.f = r3.findViewById(R.id.nsti_followed);
            this.g = (YYTextView) r3.findViewById(R.id.nsti_follow_count);
            this.h = (RoundImageView) r3.findViewById(R.id.nsti_logo);
            r3.setOnClickListener(new h2(this));
            r0.setOnClickListener(new i2(this));
        }

        public static /* synthetic */ void s(d r0, View r1) {
            v(r0, r1);
        }

        public static /* synthetic */ void t(d r0, View r1) {
            u(r0, r1);
        }

        private static final void u(d r9, View r10) {
            Intrinsics.checkNotNullParameter(r9, "this$0");
            Tag r11 = r9.i;
            if (r11 == null) goto L5;
            com.yy.framework.core.v r0 = com.yy.framework.core.v.r();
            int r1 = com.yy.appbase.a.s.a;
            String r3 = r11.tid;
            Intrinsics.checkNotNullExpressionValue(r3, "it.tid");
            r0.d(r1, -1, -1, new com.yy.hiyo.bbs.base.bean.w0(r3, 3, false, 4, null));
        L5:
            String r2 = "business_type";
            if (r9.k == false) goto L8;
            com.yy.yylite.commonbase.hiido.a r12 = com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "active_search_module_click").p("business_type", "1");
            r2 = "all_business_type";
        L9:
            com.yy.yylite.commonbase.hiido.i.O(r12.p(r2, "7").p("row_num", String.valueOf(r9.j)));
            return;
        L8:
            r12 = com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "active_search_module_click");
            goto L9
        }

        private static final void v(d r8, View r9) {
            Intrinsics.checkNotNullParameter(r8, "this$0");
            Tag r10 = r8.i;
            if (r10 == null) goto L10;
            com.yy.hiyo.proto.r.o().M(new FollowTagReq(r10.tid, Boolean.FALSE), new a(r8));
            String r3 = "business_type";
            if (r8.k == false) goto L7;
            com.yy.yylite.commonbase.hiido.a r11 = com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "active_search_module_button_click").p("business_type", "1");
            r3 = "all_business_type";
        L8:
            com.yy.yylite.commonbase.hiido.i.O(r11.p(r3, "7").p("button_type", "1").p("row_num", String.valueOf(r8.j)));
            return;
        L7:
            r11 = com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "active_search_module_button_click");
            goto L8
        }

        @Nullable
        public final Tag w() {
            return this.i;
        }

        public final int x() {
            return this.j;
        }

        public final void y(int r5, @NotNull Tag r6, @NotNull String r7, boolean r8) {
            Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
            Intrinsics.checkNotNullParameter(r7, "searchKeyWords");
            this.i = r6;
            this.j = r5;
            this.k = r8;
            com.yy.base.imageloader.g.R(this.h, r6.image + com.yy.base.utils.x1.s(75), R.drawable.icon_search_topic_default);
            YYTextView r9 = this.b;
            com.yy.hiyo.search.base.d r10 = com.yy.hiyo.search.base.d.a;
            String r0 = r6.text;
            Intrinsics.checkNotNullExpressionValue(r0, "data.text");
            r9.setText(r10.d(r0, r7, -16055035, com.yy.base.utils.x0.b(R.color.color_ffc102)));
            YYTextView r11 = this.c;
            Long r1 = r6.total_post;
            Intrinsics.checkNotNullExpressionValue(r1, "data.total_post");
            r11.setText(com.yy.base.utils.x0.l(R.string.text_search_topic_post_count_format, new Object[]{String.valueOf(Math.max(0, r1.longValue()))}));
            this.g.setText(com.yy.base.utils.x0.l(R.string.text_search_topic_follow_count_fomat, new Object[]{String.valueOf(r6.fans_num)}));
            Boolean r12 = r6.is_followed;
            Intrinsics.checkNotNullExpressionValue(r12, "data.is_followed");
            if (r12.booleanValue() == false) goto L5;
            this.d.setVisibility(8);
            this.f.setVisibility(0);
            return;
        L5:
            this.d.setVisibility(0);
            this.f.setVisibility(8);
        }
    }

    public /* synthetic */ class e {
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

    public static final class f extends com.yy.hiyo.proto.callback.k<SearchTagRes> {
        final /* synthetic */ NSearchTopicTabPage g;

        f(NSearchTopicTabPage r1) {
            this.g = r1;
        }

        private static final void B(NSearchTopicTabPage r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            NSearchTopicTabPage.H(r1).w();
        }

        public static /* synthetic */ void x(NSearchTopicTabPage r0) {
            z(r0);
        }

        public static /* synthetic */ void y(NSearchTopicTabPage r0) {
            B(r0);
        }

        private static final void z(NSearchTopicTabPage r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            NSearchTopicTabPage.H(r1).w();
        }

        public void A(@NotNull SearchTagRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, "res");
            super.w(r2, r3, r5);
            final NSearchTopicTabPage r4 = this.g;
            com.yy.base.thread.c.b(1, new l2(r4));
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            A((SearchTagRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r1, int r2) {
            super.u(r1, r2);
            final NSearchTopicTabPage r3 = this.g;
            com.yy.base.thread.c.b(1, new k2(r3));
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            A((SearchTagRes) r1, r2, r4);
        }
    }

    public static final class g extends com.yy.hiyo.proto.callback.k<SearchTagRes> {
        final /* synthetic */ NSearchTopicTabPage g;

        g(NSearchTopicTabPage r1) {
            this.g = r1;
        }

        private static final void B(NSearchTopicTabPage r1, SearchTagRes r2) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            Intrinsics.checkNotNullParameter(r2, "$res");
            NSearchTopicTabPage.K(r1).hideLoading();
            int r3 = r2.list.size();
            CommonStatusLayout r4 = NSearchTopicTabPage.K(r1);
            if (r3 != 0) goto L5;
            r4.showNoData(R.string.tips_new_search_no_data);
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "no_result_show").p("business_type", "7"));
            return;
        L5:
            r4.hideNoData();
        }

        public static /* synthetic */ void x(NSearchTopicTabPage r0) {
            z(r0);
        }

        public static /* synthetic */ void y(NSearchTopicTabPage r0, SearchTagRes r1) {
            B(r0, r1);
        }

        private static final void z(NSearchTopicTabPage r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            NSearchTopicTabPage.K(r1).showError();
        }

        public void A(@NotNull final SearchTagRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, "res");
            super.w(r2, r3, r5);
            final NSearchTopicTabPage r4 = this.g;
            com.yy.base.thread.c.b(1, new m2(r4, r2));
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            A((SearchTagRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r1, int r2) {
            super.u(r1, r2);
            final NSearchTopicTabPage r3 = this.g;
            com.yy.base.thread.c.b(1, new n2(r3));
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            A((SearchTagRes) r1, r2, r4);
        }
    }

    public static final class h extends com.yy.hiyo.proto.callback.k<SearchTagRes> {
        final /* synthetic */ NSearchTopicTabPage g;

        h(NSearchTopicTabPage r1) {
            this.g = r1;
        }

        private static final void B(NSearchTopicTabPage r1, SearchTagRes r2) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            Intrinsics.checkNotNullParameter(r2, "$res");
            NSearchTopicTabPage.K(r1).hideLoading();
            int r3 = r2.list.size();
            CommonStatusLayout r4 = NSearchTopicTabPage.K(r1);
            if (r3 != 0) goto L5;
            r4.showNoData(R.string.tips_new_search_no_data);
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "no_result_show").p("business_type", "7"));
            return;
        L5:
            r4.hideNoData();
        }

        public static /* synthetic */ void x(NSearchTopicTabPage r0, SearchTagRes r1) {
            B(r0, r1);
        }

        public static /* synthetic */ void y(NSearchTopicTabPage r0) {
            z(r0);
        }

        private static final void z(NSearchTopicTabPage r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            NSearchTopicTabPage.K(r1).showError();
        }

        public void A(@NotNull final SearchTagRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, "res");
            super.w(r2, r3, r5);
            final NSearchTopicTabPage r4 = this.g;
            com.yy.base.thread.c.b(1, new p2(r4, r2));
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            A((SearchTagRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r1, int r2) {
            super.u(r1, r2);
            final NSearchTopicTabPage r3 = this.g;
            com.yy.base.thread.c.b(1, new o2(r3));
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            A((SearchTagRes) r1, r2, r4);
        }
    }

    static {
        j = new c(null);
    }

    public NSearchTopicTabPage(@Nullable Context r6) {
        super(r6);
        this.g = "";
        com.yy.base.event.kvo.helper.a r7 = new com.yy.base.event.kvo.helper.a(this);
        this.h = r7;
        this.i = kotlin.k.b(NSearchTopicTabPage$mSearchService$2.INSTANCE);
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
        View r8 = findViewById(R.id.lncstp_refresh);
        Intrinsics.checkNotNullExpressionValue(r8, "findViewById(R.id.lncstp_refresh)");
        SmartRefreshLayout r9 = (SmartRefreshLayout) r8;
        this.d = r9;
        a r10 = new a(getMSearchService().a().getNTopicResultList(), this);
        r10.setHasStableIds(true);
        this.f = r10;
        r3.setAdapter(r10);
        r9.L(true);
        r9.K(false);
        r9.T(new d2(this));
        r5.setNoDataCallback(new e2(this));
        r5.setRequestCallback(new f2(this));
        r3.addOnScrollListener(new b(this));
        r7.d(getMSearchService().a());
    }

    public NSearchTopicTabPage(@Nullable Context r5, @Nullable AttributeSet r6) {
        super(r5, r6);
        this.g = "";
        com.yy.base.event.kvo.helper.a r7 = new com.yy.base.event.kvo.helper.a(this);
        this.h = r7;
        this.i = kotlin.k.b(NSearchTopicTabPage$mSearchService$2.INSTANCE);
        com.yy.hiyo.aab.b r8 = com.yy.hiyo.aab.b.a;
        Context r0 = getContext();
        Intrinsics.checkNotNullExpressionValue(r0, "context");
        r8.a(r0, R.layout.layout_n_common_search_tab_page, this);
        View r9 = findViewById(R.id.lncstp_list);
        Intrinsics.checkNotNullExpressionValue(r9, "findViewById(R.id.lncstp_list)");
        YYRecyclerView r10 = (YYRecyclerView) r9;
        this.b = r10;
        View r1 = findViewById(R.id.lncstp_status);
        Intrinsics.checkNotNullExpressionValue(r1, "findViewById(R.id.lncstp_status)");
        CommonStatusLayout r2 = (CommonStatusLayout) r1;
        this.c = r2;
        View r3 = findViewById(R.id.lncstp_refresh);
        Intrinsics.checkNotNullExpressionValue(r3, "findViewById(R.id.lncstp_refresh)");
        SmartRefreshLayout r4 = (SmartRefreshLayout) r3;
        this.d = r4;
        a r11 = new a(getMSearchService().a().getNTopicResultList(), this);
        r11.setHasStableIds(true);
        this.f = r11;
        r10.setAdapter(r11);
        r4.L(true);
        r4.K(false);
        r4.T(new d2(this));
        r2.setNoDataCallback(new e2(this));
        r2.setRequestCallback(new f2(this));
        r10.addOnScrollListener(new b(this));
        r7.d(getMSearchService().a());
    }

    public NSearchTopicTabPage(@Nullable Context r4, @Nullable AttributeSet r5, int r6) {
        super(r4, r5, r6);
        this.g = "";
        com.yy.base.event.kvo.helper.a r7 = new com.yy.base.event.kvo.helper.a(this);
        this.h = r7;
        this.i = kotlin.k.b(NSearchTopicTabPage$mSearchService$2.INSTANCE);
        com.yy.hiyo.aab.b r8 = com.yy.hiyo.aab.b.a;
        Context r9 = getContext();
        Intrinsics.checkNotNullExpressionValue(r9, "context");
        r8.a(r9, R.layout.layout_n_common_search_tab_page, this);
        View r10 = findViewById(R.id.lncstp_list);
        Intrinsics.checkNotNullExpressionValue(r10, "findViewById(R.id.lncstp_list)");
        YYRecyclerView r11 = (YYRecyclerView) r10;
        this.b = r11;
        View r12 = findViewById(R.id.lncstp_status);
        Intrinsics.checkNotNullExpressionValue(r12, "findViewById(R.id.lncstp_status)");
        CommonStatusLayout r13 = (CommonStatusLayout) r12;
        this.c = r13;
        View r0 = findViewById(R.id.lncstp_refresh);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById(R.id.lncstp_refresh)");
        SmartRefreshLayout r1 = (SmartRefreshLayout) r0;
        this.d = r1;
        a r2 = new a(getMSearchService().a().getNTopicResultList(), this);
        r2.setHasStableIds(true);
        this.f = r2;
        r11.setAdapter(r2);
        r1.L(true);
        r1.K(false);
        r1.T(new d2(this));
        r13.setNoDataCallback(new e2(this));
        r13.setRequestCallback(new f2(this));
        r11.addOnScrollListener(new b(this));
        r7.d(getMSearchService().a());
    }

    public static /* synthetic */ void A(NSearchTopicTabPage r0) {
        E(r0);
    }

    public static /* synthetic */ void B(NSearchTopicTabPage r0, com.scwang.smartrefresh.layout.api.i r1) {
        D(r0, r1);
    }

    public static /* synthetic */ void C(NSearchTopicTabPage r0) {
        T(r0);
    }

    private static final void D(NSearchTopicTabPage r1, com.scwang.smartrefresh.layout.api.i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        r1.O();
    }

    private static final void E(NSearchTopicTabPage r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.P();
    }

    private static final void F(NSearchTopicTabPage r0, int r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.P();
    }

    public static final /* synthetic */ SmartRefreshLayout H(NSearchTopicTabPage r0) {
        return r0.d;
    }

    public static final /* synthetic */ String J(NSearchTopicTabPage r0) {
        return r0.g;
    }

    public static final /* synthetic */ CommonStatusLayout K(NSearchTopicTabPage r0) {
        return r0.c;
    }

    private final IntRange L(RecyclerView r6, IntRange r7) {
        int r0 = r7.d();
        int r1 = r7.e();
        int r3 = -1;
        if (r0 > r1) goto L14;
    L4:
        RecyclerView.a0 r4 = r6.findViewHolderForAdapterPosition(r0);
        if (r4 == null) goto L12;
        View r5 = r4.itemView;
        if (r5 == null) goto L12;
        if (N(r5) < 0.6f) goto L12;
    L15:
        int r2 = r7.d();
        int r8 = r7.e();
        if (r2 > r8) goto L27;
    L17:
        RecyclerView.a0 r9 = r6.findViewHolderForAdapterPosition(r8);
        if (r9 == null) goto L25;
        View r10 = r9.itemView;
        if (r10 == null) goto L25;
        if (N(r10) < 0.6f) goto L25;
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

    private final IntRange M(RecyclerView r4) {
        RecyclerView.m r0 = r4.getLayoutManager();
        Intrinsics.f(r0, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        int r1 = ((LinearLayoutManager) r0).findFirstVisibleItemPosition();
        RecyclerView.m r2 = r4.getLayoutManager();
        Intrinsics.f(r2, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        return L(r4, new IntRange(r1, ((LinearLayoutManager) r2).findLastVisibleItemPosition()));
    }

    private final float N(View r3) {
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

    private final void O() {
        getMSearchService().rg(NSearchType.TOPIC, new f(this));
    }

    private final void P() {
        this.c.showLoading();
        getMSearchService().rg(NSearchType.TOPIC, new g(this));
    }

    private static final void T(NSearchTopicTabPage r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.s();
    }

    private final com.yy.hiyo.search.base.b getMSearchService() {
        return (com.yy.hiyo.search.base.b) this.i.getValue();
    }

    public static /* synthetic */ void z(NSearchTopicTabPage r0, int r1) {
        F(r0, r1);
    }

    @Override // com.yy.hiyo.search.ui.newui.NSearchTabPage
    @NotNull
    public String getTabName() {
        String r0 = com.yy.base.utils.x0.k(R.string.title_topic);
        Intrinsics.checkNotNullExpressionValue(r0, "getString(R.string.title_topic)");
        return r0;
    }

    @Override // com.yy.hiyo.search.ui.newui.NSearchTabPage, com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.search.ui.newui.NSearchTabPage
    public void s() {
        IntRange r0 = M(this.b);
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
        if ((r3 instanceof d) == false) goto L12;
        d r4 = (d) r3;
    L13:
        if (r4 == null) goto L16;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "active_search_module_show").p("row_num", String.valueOf(r4.x())).p("business_type", "7"));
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
        getMSearchService().jC(NSearchType.TOPIC, r5, new h(this));
    }

    @KvoMethodAnnotation(name = "hasMore", sourceClass = KvoPageList.class)
    public final void updateHasMore(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "eventIntent");
        this.d.Q(!((Boolean) r3.n(Boolean.FALSE)).booleanValue());
    }

    @KvoMethodAnnotation(name = "nTopicResultList", sourceClass = NSearchModuleData.class)
    public final void updateSearchTopicResult(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "eventIntent");
        if (((com.yy.base.event.kvo.list.a) r3.o()) == null) goto L24;
        KvoListHelper.a r0 = KvoListHelper.a(r3);
        KvoListHelper.KvoListChangeType r4 = KvoListHelper.b(r3);
        int r5 = e.a[r4.ordinal()];
        if (r5 != 1) goto L7;
        this.f.notifyItemRangeInserted(r0.a, r0.b);
    L21:
        if (r() == false) goto L25;
        com.yy.base.taskexecutor.u.X(new g2(this), 100);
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
        RecyclerView.Adapter<d> r6 = this.f;
        int r1 = r0.a;
        r6.notifyItemMoved(r1, r0.b + r1);
        goto L21
    }
}
