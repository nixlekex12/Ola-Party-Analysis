package com.yy.hiyo.search.ui.newui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.ua;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.event.kvo.list.KvoPageList;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.search.base.NSearchType;
import com.yy.hiyo.search.base.data.NSearchModuleData;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.TreeMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import net.ihago.base.srv.elastic.SearchUser;
import net.ihago.base.tag.Tag;
import net.ihago.channel.srv.csearch.ChannelResult;
import net.ihago.rec.srv.home.HomeEntranceStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SuppressLint({"NotifyDataSetChanged"})
@SourceDebugExtension
public final class NSearchAllTabPage extends NSearchTabPage {

    @NotNull
    public static final c s = null;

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

    @NotNull
    private final List<Object> j;

    @NotNull
    private final List<Object> k;

    @NotNull
    private final List<Object> l;

    @NotNull
    private final List<Object> m;

    @NotNull
    private final List<Object> n;

    @NotNull
    private final List<Object> o;

    @NotNull
    private final List<Object> p;

    @NotNull
    private final List<List<Object>> q;

    @NotNull
    private final Runnable r;

    @SourceDebugExtension
    public static final class a extends RecyclerView.Adapter<RecyclerView.a0> {
        final /* synthetic */ NSearchAllTabPage i;

        a(NSearchAllTabPage r1) {
            this.i = r1;
        }

        private final Object getItem(int r4) {
            Iterator r0 = NSearchAllTabPage.T(this.i).iterator();
        L4:
            if (r0.hasNext() == false) goto L13;
            List r1 = (List) r0.next();
            if (r4 < 0) goto L11;
            if (r4 >= r1.size()) goto L11;
            return r1.get(r4);
        L11:
            r4 = r4 - r1.size();
            goto L4
        L13:
            return new Object();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            Iterator r0 = NSearchAllTabPage.T(this.i).iterator();
            int r1 = 0;
        L4:
            if (r0.hasNext() == false) goto L6;
            r1 = r1 + ((List) r0.next()).size();
            goto L4
        L6:
            if (r1 > 0) goto L8;
            return r1;
        L8:
            return r1 + 1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemViewType(int r2) {
            Object r3 = getItem(r2);
            if ((r3 instanceof ChannelResult) == false) goto L7;
            return 4;
        L7:
            if ((r3 instanceof SearchUser) == false) goto L11;
            return 0;
        L11:
            if ((r3 instanceof HomeEntranceStatic) == false) goto L15;
            return 1;
        L15:
            if ((r3 instanceof Pair) == false) goto L23;
            if ((((Pair) r3).second instanceof HomeEntranceStatic) == false) goto L20;
            return 6;
        L20:
            return 2;
        L23:
            if ((r3 instanceof Tag) == false) goto L27;
            return 3;
        L27:
            if ((r3 instanceof Integer) == false) goto L30;
            return 5;
        L30:
            return 7;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(@NotNull RecyclerView.a0 r4, int r5) {
            Intrinsics.checkNotNullParameter(r4, "holder");
            if ((r4 instanceof NSearchUserTabPage.e) == false) goto L6;
            Object r0 = getItem(r5);
            Intrinsics.f(r0, "null cannot be cast to non-null type net.ihago.base.srv.elastic.SearchUser");
            ((NSearchUserTabPage.e) r4).B(r5, (SearchUser) r0, NSearchAllTabPage.U(this.i), true);
            return;
        L6:
            if ((r4 instanceof NSearchGameTabPage.e) == false) goto L9;
            Object r1 = getItem(r5);
            Intrinsics.f(r1, "null cannot be cast to non-null type net.ihago.rec.srv.home.HomeEntranceStatic");
            ((NSearchGameTabPage.e) r4).v(r5, (HomeEntranceStatic) r1, NSearchAllTabPage.U(this.i), true);
            return;
        L9:
            if ((r4 instanceof NSearchJiayuanTabPage.e) == false) goto L12;
            Object r2 = getItem(r5);
            Intrinsics.f(r2, "null cannot be cast to non-null type android.util.Pair<kotlin.String, net.ihago.channel.srv.csearch.ChannelResult>");
            Object r3 = ((Pair) r2).second;
            Intrinsics.checkNotNullExpressionValue(r3, "getItem(position)\n      …g, ChannelResult>).second");
            ((NSearchJiayuanTabPage.e) r4).x(r5, (ChannelResult) r3, NSearchAllTabPage.U(this.i), true);
            return;
        L12:
            if ((r4 instanceof NSearchRoomTabPage.f) == false) goto L15;
            Object r6 = getItem(r5);
            Intrinsics.f(r6, "null cannot be cast to non-null type net.ihago.channel.srv.csearch.ChannelResult");
            ((NSearchRoomTabPage.f) r4).t(r5, (ChannelResult) r6, NSearchAllTabPage.U(this.i), true);
            return;
        L15:
            if ((r4 instanceof NSearchRoomTabPage.g) == false) goto L18;
            Object r7 = getItem(r5);
            Intrinsics.f(r7, "null cannot be cast to non-null type android.util.Pair<kotlin.String, net.ihago.rec.srv.home.HomeEntranceStatic>");
            Object r8 = ((Pair) r7).second;
            Intrinsics.checkNotNullExpressionValue(r8, "getItem(position)\n      …meEntranceStatic>).second");
            ((NSearchRoomTabPage.g) r4).v(r5, (HomeEntranceStatic) r8, NSearchAllTabPage.U(this.i), true);
            return;
        L18:
            if ((r4 instanceof NSearchTopicTabPage.d) == false) goto L21;
            Object r9 = getItem(r5);
            Intrinsics.f(r9, "null cannot be cast to non-null type net.ihago.base.tag.Tag");
            ((NSearchTopicTabPage.d) r4).y(r5, (Tag) r9, NSearchAllTabPage.U(this.i), true);
            return;
        L21:
            if ((r4 instanceof e) == false) goto L30;
            Object r10 = getItem(r5);
            Intrinsics.f(r10, "null cannot be cast to non-null type kotlin.Int");
            ((e) r4).u(r5, ((Integer) r10).intValue());
            return;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NotNull
        public RecyclerView.a0 onCreateViewHolder(@NotNull ViewGroup r5, int r6) {
            Intrinsics.checkNotNullParameter(r5, "parent");
            switch(r6) {
                case 0: goto L18;
                case 1: goto L16;
                case 2: goto L14;
                case 3: goto L12;
                case 4: goto L11;
                case 5: goto L8;
                case 6: goto L6;
                default: goto L4;
            };
        L4:
            com.yy.hiyo.aab.b r2 = com.yy.hiyo.aab.b.a;
            Context r3 = r5.getContext();
            Intrinsics.checkNotNullExpressionValue(r3, "parent.context");
            return new d(r2.b(r3, R.layout.n_search_all_empty_item, r5, false));
        L6:
            com.yy.hiyo.aab.b r4 = com.yy.hiyo.aab.b.a;
            Context r7 = r5.getContext();
            Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
            return new NSearchRoomTabPage.g(r4.b(r7, R.layout.n_search_room_type_item, r5, false));
        L8:
            com.yy.hiyo.aab.b r8 = com.yy.hiyo.aab.b.a;
            Context r9 = r5.getContext();
            Intrinsics.checkNotNullExpressionValue(r9, "parent.context");
            return new e(r8.b(r9, R.layout.n_search_all_title_item, r5, false));
        L12:
            com.yy.hiyo.aab.b r10 = com.yy.hiyo.aab.b.a;
            Context r11 = r5.getContext();
            Intrinsics.checkNotNullExpressionValue(r11, "parent.context");
            return new NSearchTopicTabPage.d(r10.b(r11, R.layout.n_search_topic_item, r5, false));
        L14:
            com.yy.hiyo.aab.b r12 = com.yy.hiyo.aab.b.a;
            Context r13 = r5.getContext();
            Intrinsics.checkNotNullExpressionValue(r13, "parent.context");
            return new NSearchJiayuanTabPage.e(r12.b(r13, R.layout.n_search_jiayuan_item, r5, false));
        L16:
            com.yy.hiyo.aab.b r14 = com.yy.hiyo.aab.b.a;
            Context r15 = r5.getContext();
            Intrinsics.checkNotNullExpressionValue(r15, "parent.context");
            return new NSearchGameTabPage.e(r14.b(r15, R.layout.n_search_game_item, r5, false));
        L18:
            com.yy.hiyo.aab.b r16 = com.yy.hiyo.aab.b.a;
            Context r17 = r5.getContext();
            Intrinsics.checkNotNullExpressionValue(r17, "parent.context");
            return new NSearchUserTabPage.e(r16.b(r17, R.layout.n_search_user_item, r5, false));
        L11:
            return new NSearchRoomTabPage.f(new NSearchRoomItemView(r5.getContext()));
        }
    }

    public static final class b extends RecyclerView.q {
        final /* synthetic */ NSearchAllTabPage a;

        b(NSearchAllTabPage r1) {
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
        public d(@NotNull View r2) {
            Intrinsics.checkNotNullParameter(r2, "itemView");
            super(r2);
        }
    }

    public static final class e extends RecyclerView.a0 {
        private final YYTextView b;
        private final View c;
        private final View d;
        private final View f;

        @Nullable
        private Integer g;

        public e(@NotNull View r2) {
            Intrinsics.checkNotNullParameter(r2, "itemView");
            super(r2);
            this.b = (YYTextView) r2.findViewById(R.id.nsati_name);
            this.c = r2.findViewById(R.id.nsati_blank);
            this.d = r2.findViewById(R.id.nsati_more_image);
            this.f = r2.findViewById(R.id.nsati_more_text);
            r2.setOnClickListener(new n(this));
        }

        public static /* synthetic */ void s(e r0, View r1) {
            t(r0, r1);
        }

        private static final void t(e r10, View r11) {
            Intrinsics.checkNotNullParameter(r10, "this$0");
            Integer r12 = r10.g;
            if (r12 == null) goto L21;
            int r13 = r12.intValue();
            NSearchType r14 = NSearchType.ROOM;
            if (r13 != r14.ordinal()) goto L9;
            com.yy.framework.core.z.i().l(new com.yy.framework.core.y(com.yy.appbase.notify.a.R0, r14));
            com.yy.yylite.commonbase.hiido.a r15 = com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "active_search_all_more_click");
            String r16 = "4";
        L7:
            com.yy.yylite.commonbase.hiido.i.O(r15.p("all_business_type", r16));
            com.yy.yylite.commonbase.hiido.a r17 = com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "active_search_tab_show").p("tab_show_source", "2").p("business_type", r16);
        L8:
            com.yy.yylite.commonbase.hiido.i.O(r17);
            return;
        L9:
            NSearchType r18 = NSearchType.USER;
            if (r13 != r18.ordinal()) goto L12;
            com.yy.framework.core.z.i().l(new com.yy.framework.core.y(com.yy.appbase.notify.a.R0, r18));
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "active_search_all_more_click").p("all_business_type", "2"));
            r17 = com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "active_search_tab_show").p("tab_show_source", "2").p("business_type", "2");
            goto L8
        L12:
            NSearchType r19 = NSearchType.GAME;
            if (r13 != r19.ordinal()) goto L15;
            com.yy.framework.core.z.i().l(new com.yy.framework.core.y(com.yy.appbase.notify.a.R0, r19));
            r15 = com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "active_search_all_more_click");
            r16 = "6";
            goto L7
        L15:
            NSearchType r110 = NSearchType.JIAYUAN;
            if (r13 != r110.ordinal()) goto L18;
            com.yy.framework.core.z.i().l(new com.yy.framework.core.y(com.yy.appbase.notify.a.R0, r110));
            r15 = com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "active_search_all_more_click");
            r16 = "5";
            goto L7
        L18:
            NSearchType r111 = NSearchType.TOPIC;
            if (r13 != r111.ordinal()) goto L23;
            com.yy.framework.core.z.i().l(new com.yy.framework.core.y(com.yy.appbase.notify.a.R0, r111));
            r15 = com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "active_search_all_more_click");
            r16 = "7";
            goto L7
        L23:
            return;
        }

        public final void u(int r5, int r6) {
            this.g = Integer.valueOf(r6);
            View r0 = this.c;
            boolean r1 = false;
            if (r5 != 0) goto L5;
            int r7 = 8;
        L6:
            r0.setVisibility(r7);
            if (r6 < 10) goto L9;
        L12:
            this.d.setVisibility(4);
            this.f.setVisibility(4);
        L13:
            NSearchType r2 = NSearchType.ROOM;
            if (r6 != (r2.ordinal() + 10)) goto L17;
        L15:
            boolean r3 = true;
        L20:
            if (r3 == false) goto L23;
            YYTextView r8 = this.b;
            int r9 = R.string.title_search_tab_room;
        L22:
            r8.setText(com.yy.base.utils.x0.k(r9));
            return;
        L23:
            NSearchType r4 = NSearchType.USER;
            if (r6 != (r4.ordinal() + 10)) goto L27;
        L25:
            boolean r10 = true;
        L30:
            if (r10 == false) goto L32;
            r8 = this.b;
            r9 = R.string.title_search_tab_user;
            goto L22
        L32:
            NSearchType r11 = NSearchType.GAME;
            if (r6 != (r11.ordinal() + 10)) goto L36;
        L34:
            boolean r12 = true;
        L39:
            if (r12 == false) goto L41;
            r8 = this.b;
            r9 = R.string.title_game_tab_list;
            goto L22
        L41:
            NSearchType r13 = NSearchType.JIAYUAN;
            if (r6 != (r13.ordinal() + 10)) goto L45;
        L43:
            boolean r14 = true;
        L48:
            if (r14 == false) goto L50;
            r8 = this.b;
            r9 = R.string.title_search_tab_party;
            goto L22
        L50:
            NSearchType r15 = NSearchType.TOPIC;
            if (r6 != (r15.ordinal() + 10)) goto L54;
        L52:
            r1 = true;
        L56:
            r8 = this.b;
            if (r1 == false) goto L59;
            r9 = R.string.title_topic;
            goto L22
        L59:
            r9 = R.string.title_search_recommend;
            goto L22
        L54:
            if (r6 != r15.ordinal()) goto L56;
        L45:
            if (r6 == r13.ordinal()) goto L43;
            r14 = false;
            goto L48
        L36:
            if (r6 == r11.ordinal()) goto L34;
            r12 = false;
            goto L39
        L27:
            if (r6 == r4.ordinal()) goto L25;
            r10 = false;
            goto L30
        L17:
            if (r6 == r2.ordinal()) goto L15;
            r3 = false;
            goto L20
        L9:
            if (r6 == 5) goto L12;
            this.d.setVisibility(0);
            this.f.setVisibility(0);
            goto L13
        L5:
            r7 = 0;
            goto L6
        }
    }

    static {
        s = new c(null);
    }

    public NSearchAllTabPage(@Nullable Context r13) {
        super(r13);
        this.g = "";
        this.h = new com.yy.base.event.kvo.helper.a(this);
        this.i = kotlin.k.b(NSearchAllTabPage$mSearchService$2.INSTANCE);
        ArrayList r14 = new ArrayList();
        this.j = r14;
        ArrayList r0 = new ArrayList();
        this.k = r0;
        ArrayList r1 = new ArrayList();
        this.l = r1;
        ArrayList r2 = new ArrayList();
        this.m = r2;
        ArrayList r3 = new ArrayList();
        this.n = r3;
        ArrayList r4 = new ArrayList();
        this.o = r4;
        ArrayList r5 = new ArrayList();
        this.p = r5;
        ArrayList r6 = new ArrayList();
        this.q = r6;
        com.yy.hiyo.aab.b r7 = com.yy.hiyo.aab.b.a;
        Context r8 = getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "context");
        r7.a(r8, R.layout.layout_n_common_search_tab_page, this);
        View r9 = findViewById(R.id.lncstp_list);
        Intrinsics.checkNotNullExpressionValue(r9, "findViewById(R.id.lncstp_list)");
        YYRecyclerView r10 = (YYRecyclerView) r9;
        this.b = r10;
        View r11 = findViewById(R.id.lncstp_status);
        Intrinsics.checkNotNullExpressionValue(r11, "findViewById(R.id.lncstp_status)");
        CommonStatusLayout r12 = (CommonStatusLayout) r11;
        this.c = r12;
        View r15 = findViewById(R.id.lncstp_refresh);
        Intrinsics.checkNotNullExpressionValue(r15, "findViewById(R.id.lncstp_refresh)");
        SmartRefreshLayout r16 = (SmartRefreshLayout) r15;
        this.d = r16;
        a r17 = new a(this);
        this.f = r17;
        r10.setAdapter(r17);
        r16.L(true);
        r16.K(false);
        r16.T(new f(this));
        r12.setNoDataCallback(new g(this));
        ua r18 = (ua) UnifyConfig.INSTANCE.getConfigData(BssCode.SEARCH_TAB_ORDER);
        if (r18 == null) goto L5;
        String[] r19 = r18.a();
    L6:
        r6.add(r14);
        if (r19 != null) goto L9;
        r6.add(r0);
        r6.add(r1);
        r6.add(r3);
        r6.add(r2);
        r6.add(r4);
        r6.add(r5);
    L36:
        this.b.addOnScrollListener(new b(this));
        this.h.f(getMSearchService().a().getNUserResultList(), 0);
        this.h.f(getMSearchService().a().getNGameResultList(), 1);
        this.h.f(getMSearchService().a().getNJiayuanResultList(), 2);
        this.h.f(getMSearchService().a().getNRoomResultList(), 3);
        this.h.d(getMSearchService().a());
        this.r = new h(this);
        return;
    L9:
        int r110 = r19.length;
        int r20 = 0;
    L10:
        if (r20 >= r110) goto L36;
        String r21 = r19[r20];
        switch(r21.hashCode()) {
            case 3165170: goto L31;
            case 3506395: goto L27;
            case 3599307: goto L23;
            case 106437350: goto L19;
            case 110546223: goto L15;
            default: goto L35;
        };
    L15:
        if (r21.equals("topic") == false) goto L35;
        List<List<Object>> r22 = this.q;
        List<Object> r23 = this.p;
    L34:
        r22.add(r23);
        goto L35
    L19:
        if (r21.equals("party") == false) goto L35;
        r22 = this.q;
        r23 = this.o;
        goto L34
    L23:
        if (r21.equals("user") == false) goto L35;
        r22 = this.q;
        r23 = this.k;
        goto L34
    L27:
        if (r21.equals("room") == false) goto L35;
        this.q.add(this.n);
        r22 = this.q;
        r23 = this.m;
        goto L34
    L31:
        if (r21.equals("game") == false) goto L35;
        r22 = this.q;
        r23 = this.l;
    L35:
        r20 = r20 + 1;
        goto L10
    L5:
        r19 = null;
        goto L6
    }

    public NSearchAllTabPage(@Nullable Context r12, @Nullable AttributeSet r13) {
        super(r12, r13);
        this.g = "";
        this.h = new com.yy.base.event.kvo.helper.a(this);
        this.i = kotlin.k.b(NSearchAllTabPage$mSearchService$2.INSTANCE);
        ArrayList r14 = new ArrayList();
        this.j = r14;
        ArrayList r15 = new ArrayList();
        this.k = r15;
        ArrayList r0 = new ArrayList();
        this.l = r0;
        ArrayList r1 = new ArrayList();
        this.m = r1;
        ArrayList r2 = new ArrayList();
        this.n = r2;
        ArrayList r3 = new ArrayList();
        this.o = r3;
        ArrayList r4 = new ArrayList();
        this.p = r4;
        ArrayList r5 = new ArrayList();
        this.q = r5;
        com.yy.hiyo.aab.b r6 = com.yy.hiyo.aab.b.a;
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        r6.a(r7, R.layout.layout_n_common_search_tab_page, this);
        View r8 = findViewById(R.id.lncstp_list);
        Intrinsics.checkNotNullExpressionValue(r8, "findViewById(R.id.lncstp_list)");
        YYRecyclerView r9 = (YYRecyclerView) r8;
        this.b = r9;
        View r10 = findViewById(R.id.lncstp_status);
        Intrinsics.checkNotNullExpressionValue(r10, "findViewById(R.id.lncstp_status)");
        CommonStatusLayout r11 = (CommonStatusLayout) r10;
        this.c = r11;
        View r16 = findViewById(R.id.lncstp_refresh);
        Intrinsics.checkNotNullExpressionValue(r16, "findViewById(R.id.lncstp_refresh)");
        SmartRefreshLayout r17 = (SmartRefreshLayout) r16;
        this.d = r17;
        a r18 = new a(this);
        this.f = r18;
        r9.setAdapter(r18);
        r17.L(true);
        r17.K(false);
        r17.T(new f(this));
        r11.setNoDataCallback(new g(this));
        ua r19 = (ua) UnifyConfig.INSTANCE.getConfigData(BssCode.SEARCH_TAB_ORDER);
        if (r19 == null) goto L5;
        String[] r20 = r19.a();
    L6:
        r5.add(r14);
        if (r20 != null) goto L9;
        r5.add(r15);
        r5.add(r0);
        r5.add(r2);
        r5.add(r1);
        r5.add(r3);
        r5.add(r4);
    L36:
        this.b.addOnScrollListener(new b(this));
        this.h.f(getMSearchService().a().getNUserResultList(), 0);
        this.h.f(getMSearchService().a().getNGameResultList(), 1);
        this.h.f(getMSearchService().a().getNJiayuanResultList(), 2);
        this.h.f(getMSearchService().a().getNRoomResultList(), 3);
        this.h.d(getMSearchService().a());
        this.r = new h(this);
        return;
    L9:
        int r110 = r20.length;
        int r111 = 0;
    L10:
        if (r111 >= r110) goto L36;
        String r21 = r20[r111];
        switch(r21.hashCode()) {
            case 3165170: goto L31;
            case 3506395: goto L27;
            case 3599307: goto L23;
            case 106437350: goto L19;
            case 110546223: goto L15;
            default: goto L35;
        };
    L15:
        if (r21.equals("topic") == false) goto L35;
        List<List<Object>> r22 = this.q;
        List<Object> r23 = this.p;
    L34:
        r22.add(r23);
        goto L35
    L19:
        if (r21.equals("party") == false) goto L35;
        r22 = this.q;
        r23 = this.o;
        goto L34
    L23:
        if (r21.equals("user") == false) goto L35;
        r22 = this.q;
        r23 = this.k;
        goto L34
    L27:
        if (r21.equals("room") == false) goto L35;
        this.q.add(this.n);
        r22 = this.q;
        r23 = this.m;
        goto L34
    L31:
        if (r21.equals("game") == false) goto L35;
        r22 = this.q;
        r23 = this.l;
    L35:
        r111 = r111 + 1;
        goto L10
    L5:
        r20 = null;
        goto L6
    }

    public NSearchAllTabPage(@Nullable Context r11, @Nullable AttributeSet r12, int r13) {
        super(r11, r12, r13);
        this.g = "";
        this.h = new com.yy.base.event.kvo.helper.a(this);
        this.i = kotlin.k.b(NSearchAllTabPage$mSearchService$2.INSTANCE);
        ArrayList r14 = new ArrayList();
        this.j = r14;
        ArrayList r15 = new ArrayList();
        this.k = r15;
        ArrayList r16 = new ArrayList();
        this.l = r16;
        ArrayList r0 = new ArrayList();
        this.m = r0;
        ArrayList r1 = new ArrayList();
        this.n = r1;
        ArrayList r2 = new ArrayList();
        this.o = r2;
        ArrayList r3 = new ArrayList();
        this.p = r3;
        ArrayList r4 = new ArrayList();
        this.q = r4;
        com.yy.hiyo.aab.b r5 = com.yy.hiyo.aab.b.a;
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        r5.a(r6, R.layout.layout_n_common_search_tab_page, this);
        View r7 = findViewById(R.id.lncstp_list);
        Intrinsics.checkNotNullExpressionValue(r7, "findViewById(R.id.lncstp_list)");
        YYRecyclerView r8 = (YYRecyclerView) r7;
        this.b = r8;
        View r9 = findViewById(R.id.lncstp_status);
        Intrinsics.checkNotNullExpressionValue(r9, "findViewById(R.id.lncstp_status)");
        CommonStatusLayout r10 = (CommonStatusLayout) r9;
        this.c = r10;
        View r17 = findViewById(R.id.lncstp_refresh);
        Intrinsics.checkNotNullExpressionValue(r17, "findViewById(R.id.lncstp_refresh)");
        SmartRefreshLayout r18 = (SmartRefreshLayout) r17;
        this.d = r18;
        a r19 = new a(this);
        this.f = r19;
        r8.setAdapter(r19);
        r18.L(true);
        r18.K(false);
        r18.T(new f(this));
        r10.setNoDataCallback(new g(this));
        ua r20 = (ua) UnifyConfig.INSTANCE.getConfigData(BssCode.SEARCH_TAB_ORDER);
        if (r20 == null) goto L5;
        String[] r21 = r20.a();
    L6:
        r4.add(r14);
        if (r21 != null) goto L9;
        r4.add(r15);
        r4.add(r16);
        r4.add(r1);
        r4.add(r0);
        r4.add(r2);
        r4.add(r3);
    L36:
        this.b.addOnScrollListener(new b(this));
        this.h.f(getMSearchService().a().getNUserResultList(), 0);
        this.h.f(getMSearchService().a().getNGameResultList(), 1);
        this.h.f(getMSearchService().a().getNJiayuanResultList(), 2);
        this.h.f(getMSearchService().a().getNRoomResultList(), 3);
        this.h.d(getMSearchService().a());
        this.r = new h(this);
        return;
    L9:
        int r110 = r21.length;
        int r111 = 0;
    L10:
        if (r111 >= r110) goto L36;
        String r112 = r21[r111];
        switch(r112.hashCode()) {
            case 3165170: goto L31;
            case 3506395: goto L27;
            case 3599307: goto L23;
            case 106437350: goto L19;
            case 110546223: goto L15;
            default: goto L35;
        };
    L15:
        if (r112.equals("topic") == false) goto L35;
        List<List<Object>> r113 = this.q;
        List<Object> r22 = this.p;
    L34:
        r113.add(r22);
        goto L35
    L19:
        if (r112.equals("party") == false) goto L35;
        r113 = this.q;
        r22 = this.o;
        goto L34
    L23:
        if (r112.equals("user") == false) goto L35;
        r113 = this.q;
        r22 = this.k;
        goto L34
    L27:
        if (r112.equals("room") == false) goto L35;
        this.q.add(this.n);
        r113 = this.q;
        r22 = this.m;
        goto L34
    L31:
        if (r112.equals("game") == false) goto L35;
        r113 = this.q;
        r22 = this.l;
    L35:
        r111 = r111 + 1;
        goto L10
    L5:
        r21 = null;
        goto L6
    }

    public static /* synthetic */ void A(NSearchAllTabPage r0) {
        j0(r0);
    }

    public static /* synthetic */ void B(NSearchAllTabPage r0) {
        k0(r0);
    }

    public static /* synthetic */ void C(NSearchAllTabPage r0) {
        e0(r0);
    }

    public static /* synthetic */ void D(NSearchAllTabPage r0) {
        g0(r0);
    }

    public static /* synthetic */ void E(NSearchAllTabPage r0) {
        o0(r0);
    }

    public static /* synthetic */ void F(NSearchAllTabPage r0) {
        m0(r0);
    }

    public static /* synthetic */ void H(NSearchAllTabPage r0) {
        P(r0);
    }

    public static /* synthetic */ void J(NSearchAllTabPage r0) {
        h0(r0);
    }

    public static /* synthetic */ void K(NSearchAllTabPage r0) {
        s0(r0);
    }

    public static /* synthetic */ void L(NSearchAllTabPage r0) {
        c0(r0);
    }

    public static /* synthetic */ void M(NSearchAllTabPage r0) {
        l0(r0);
    }

    public static /* synthetic */ void N(NSearchAllTabPage r0) {
        r0(r0);
    }

    private static final void O(NSearchAllTabPage r1, com.scwang.smartrefresh.layout.api.i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        r1.d0();
    }

    private static final void P(NSearchAllTabPage r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.f0();
    }

    public static final /* synthetic */ List T(NSearchAllTabPage r0) {
        return r0.q;
    }

    public static final /* synthetic */ String U(NSearchAllTabPage r0) {
        return r0.g;
    }

    private final void V() {
        com.yy.base.thread.c.g(1, this.r, null);
        com.yy.base.thread.c.f(1, this.r, 250);
    }

    private final IntRange X(RecyclerView r6, IntRange r7) {
        int r0 = r7.d();
        int r1 = r7.e();
        int r3 = -1;
        if (r0 > r1) goto L14;
    L4:
        RecyclerView.a0 r4 = r6.findViewHolderForAdapterPosition(r0);
        if (r4 == null) goto L12;
        View r5 = r4.itemView;
        if (r5 == null) goto L12;
        if (b0(r5) < 0.6f) goto L12;
    L15:
        int r2 = r7.d();
        int r8 = r7.e();
        if (r2 > r8) goto L27;
    L17:
        RecyclerView.a0 r9 = r6.findViewHolderForAdapterPosition(r8);
        if (r9 == null) goto L25;
        View r10 = r9.itemView;
        if (r10 == null) goto L25;
        if (b0(r10) < 0.6f) goto L25;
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

    private final IntRange Y(RecyclerView r4) {
        RecyclerView.m r0 = r4.getLayoutManager();
        Intrinsics.f(r0, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        int r1 = ((LinearLayoutManager) r0).findFirstVisibleItemPosition();
        RecyclerView.m r2 = r4.getLayoutManager();
        Intrinsics.f(r2, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        return X(r4, new IntRange(r1, ((LinearLayoutManager) r2).findLastVisibleItemPosition()));
    }

    private final float b0(View r3) {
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

    private static final void c0(NSearchAllTabPage r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.r() == false) goto L6;
        r1.s();
        return;
    }

    private final void d0() {
        getMSearchService().rg(NSearchType.USER, null);
        getMSearchService().rg(NSearchType.ROOM, null);
        getMSearchService().rg(NSearchType.JIAYUAN, null);
        getMSearchService().rg(NSearchType.GAME, null);
        getMSearchService().rg(NSearchType.TOPIC, null);
        getMSearchService().QE(null);
        com.yy.base.taskexecutor.u.X(new com.yy.hiyo.search.ui.newui.c(this), 2500);
    }

    private static final void e0(NSearchAllTabPage r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.d.w();
        int r0 = r2.f.getItemCount();
        CommonStatusLayout r3 = r2.c;
        if (r0 > 0) goto L5;
        r3.showNoData(R.string.tips_new_search_no_data);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "no_result_show").p("business_type", "1"));
        return;
    L5:
        r3.hideAllStatus();
    }

    private final void f0() {
        this.c.showLoading();
        getMSearchService().rg(NSearchType.USER, null);
        getMSearchService().rg(NSearchType.ROOM, null);
        getMSearchService().rg(NSearchType.JIAYUAN, null);
        getMSearchService().rg(NSearchType.GAME, null);
        getMSearchService().rg(NSearchType.TOPIC, null);
        getMSearchService().QE(null);
        com.yy.base.taskexecutor.u.X(new com.yy.hiyo.search.ui.newui.b(this), 5000);
    }

    private static final void g0(NSearchAllTabPage r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.c.hideLoading();
        int r0 = r2.f.getItemCount();
        CommonStatusLayout r3 = r2.c;
        if (r0 > 0) goto L5;
        r3.showNoData(R.string.tips_new_search_no_data);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "no_result_show").p("business_type", "1"));
        return;
    L5:
        r3.hideAllStatus();
    }

    private final com.yy.hiyo.search.base.b getMSearchService() {
        return (com.yy.hiyo.search.base.b) this.i.getValue();
    }

    private static final void h0(NSearchAllTabPage r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.c.hideLoading();
        int r0 = r2.f.getItemCount();
        CommonStatusLayout r3 = r2.c;
        if (r0 > 0) goto L5;
        r3.showNoData(R.string.tips_new_search_no_data);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "no_result_show").p("business_type", "1"));
        return;
    L5:
        r3.hideAllStatus();
    }

    private static final void j0(NSearchAllTabPage r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.f.getItemCount() <= 0) goto L6;
        r1.c.hideAllStatus();
        return;
    }

    private static final void k0(NSearchAllTabPage r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.f.getItemCount() <= 0) goto L6;
        r1.c.hideAllStatus();
        return;
    }

    private static final void l0(NSearchAllTabPage r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.f.getItemCount() <= 0) goto L6;
        r1.c.hideAllStatus();
        return;
    }

    private static final void m0(NSearchAllTabPage r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.f.getItemCount() <= 0) goto L6;
        r1.c.hideAllStatus();
        return;
    }

    private static final void o0(NSearchAllTabPage r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.f.getItemCount() <= 0) goto L6;
        r1.c.hideAllStatus();
        return;
    }

    private static final void r0(NSearchAllTabPage r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.f.getItemCount() <= 0) goto L6;
        r1.c.hideAllStatus();
        return;
    }

    private static final void s0(NSearchAllTabPage r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.f.getItemCount() <= 0) goto L6;
        r1.c.hideAllStatus();
        return;
    }

    public static /* synthetic */ void z(NSearchAllTabPage r0, com.scwang.smartrefresh.layout.api.i r1) {
        O(r0, r1);
    }

    @Override // com.yy.hiyo.search.ui.newui.NSearchTabPage
    @NotNull
    public String getTabName() {
        String r0 = com.yy.base.utils.x0.k(R.string.title_search_tab_name_all);
        Intrinsics.checkNotNullExpressionValue(r0, "getString(string.title_search_tab_name_all)");
        return r0;
    }

    @Override // com.yy.hiyo.search.ui.newui.NSearchTabPage, com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.search.ui.newui.NSearchTabPage
    public void s() {
        IntRange r0 = Y(this.b);
        com.yy.base.logger.m.l("DiscoverPeopleScrollHelper", "reportCurrentShowingUidList visiblePositions: " + r0, new Object[0]);
        if (r0.isEmpty() == false) goto L5;
        return;
    L5:
        int r1 = r0.d();
        int r2 = r0.e();
        if (r1 > r2) goto L52;
    L7:
        if (r1 >= 0) goto L10;
    L50:
        if (r1 == r2) goto L54;
        r1 = r1 + 1;
        goto L7
    L54:
        return;
    L10:
        if (r1 >= this.j.size()) goto L12;
        boolean r3 = true;
    L13:
        RecyclerView.a0 r4 = this.b.findViewHolderForAdapterPosition(r1);
        String r12 = "1";
        if ((r4 instanceof NSearchGameTabPage.e) == false) goto L21;
        com.yy.yylite.commonbase.hiido.a r5 = com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "active_search_module_show").p("row_num", String.valueOf(((NSearchGameTabPage.e) r4).u())).p("business_type", "1");
        if (r3 == true) goto L19;
        r12 = "6";
    L19:
        com.yy.yylite.commonbase.hiido.i.O(r5.p("all_business_type", r12));
        goto L50
    L21:
        if ((r4 instanceof NSearchUserTabPage.e) == false) goto L27;
        r5 = com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "active_search_module_show").p("row_num", String.valueOf(((NSearchUserTabPage.e) r4).A())).p("business_type", "1");
        if (r3 == true) goto L19;
        r12 = "2";
        goto L19
    L27:
        if ((r4 instanceof NSearchJiayuanTabPage.e) == false) goto L33;
        r5 = com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "active_search_module_show").p("row_num", String.valueOf(((NSearchJiayuanTabPage.e) r4).w())).p("business_type", "1");
        if (r3 == true) goto L19;
        r12 = "5";
        goto L19
    L33:
        if ((r4 instanceof NSearchTopicTabPage.d) == false) goto L39;
        r5 = com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "active_search_module_show").p("row_num", String.valueOf(((NSearchTopicTabPage.d) r4).x())).p("business_type", "1");
        if (r3 == true) goto L19;
        r12 = "7";
        goto L19
    L39:
        if ((r4 instanceof NSearchRoomTabPage.f) == false) goto L45;
        r5 = com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "active_search_module_show").p("row_num", String.valueOf(((NSearchRoomTabPage.f) r4).s())).p("business_type", "1");
        if (r3 == true) goto L19;
        r12 = "4";
        goto L19
    L45:
        if ((r4 instanceof NSearchRoomTabPage.g) == false) goto L50;
        r5 = com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "active_search_module_show").p("row_num", String.valueOf(((NSearchRoomTabPage.g) r4).u())).p("business_type", "1");
        if (r3 == true) goto L19;
        r12 = "3";
        goto L19
    L12:
        r3 = false;
        goto L13
    }

    @Override // com.yy.hiyo.search.ui.newui.NSearchTabPage
    public void u(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.CONTENT);
        this.g = kotlin.text.h.f1(r3).toString();
        this.d.w();
        this.d.r();
        this.c.hideAllStatus();
        this.c.showLoading();
        com.yy.base.taskexecutor.u.X(new com.yy.hiyo.search.ui.newui.d(this), 5000);
    }

    @KvoMethodAnnotation(flag = 1, name = "datas", sourceClass = KvoPageList.class)
    public final void updateSearchGameResult(@NotNull com.yy.base.event.kvo.b r6) {
        Intrinsics.checkNotNullParameter(r6, "eventIntent");
        com.yy.base.event.kvo.list.a r7 = (com.yy.base.event.kvo.list.a) r6.o();
        if (r7 != null) goto L5;
        return;
    L5:
        if (r7.isEmpty() == false) goto L7;
        this.l.clear();
    L12:
        this.f.notifyDataSetChanged();
        com.yy.base.thread.c.f(1, new com.yy.hiyo.search.ui.newui.e(this), 500);
        V();
        return;
    L7:
        this.l.clear();
        List<Object> r0 = this.l;
        int r1 = NSearchType.GAME.ordinal();
        if (r7.size() < 4) goto L10;
        int r2 = 0;
    L11:
        r0.add(Integer.valueOf(r1 + r2));
        List<Object> r3 = this.l;
        List r8 = r7.subList(0, Math.min(3, r7.size()));
        Intrinsics.checkNotNullExpressionValue(r8, "it.subList(0, Math.min(3, it.size))");
        r3.addAll(r8);
        goto L12
    L10:
        r2 = 10;
        goto L11
    }

    @KvoMethodAnnotation(flag = 2, name = "datas", sourceClass = KvoPageList.class)
    public final void updateSearchJiayuanResult(@NotNull com.yy.base.event.kvo.b r7) {
        Intrinsics.checkNotNullParameter(r7, "eventIntent");
        com.yy.base.event.kvo.list.a r8 = (com.yy.base.event.kvo.list.a) r7.o();
        if (r8 != null) goto L5;
        return;
    L5:
        if (r8.isEmpty() == false) goto L7;
        this.o.clear();
    L16:
        this.f.notifyDataSetChanged();
        com.yy.base.thread.c.f(1, new com.yy.hiyo.search.ui.newui.a(this), 500);
        V();
        return;
    L7:
        this.o.clear();
        List<Object> r0 = this.o;
        int r1 = NSearchType.JIAYUAN.ordinal();
        if (r8.size() < 4) goto L10;
        int r2 = 0;
    L11:
        r0.add(Integer.valueOf(r1 + r2));
        List<Object> r3 = this.o;
        List r9 = r8.subList(0, Math.min(3, r8.size()));
        Intrinsics.checkNotNullExpressionValue(r9, "it.subList(0, Math.min(3, it.size))");
        ArrayList r4 = new ArrayList(kotlin.collections.r.w(r9, 10));
        Iterator r10 = r9.iterator();
    L13:
        if (r10.hasNext() == false) goto L15;
        ChannelResult r5 = (ChannelResult) r10.next();
        r4.add(new Pair(r5.top_cid, r5));
        goto L13
    L15:
        r3.addAll(r4);
        goto L16
    L10:
        r2 = 10;
        goto L11
    }

    @KvoMethodAnnotation(name = "nRecommendMap", sourceClass = NSearchModuleData.class)
    public final void updateSearchRecommendResult(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "eventIntent");
        TreeMap r5 = (TreeMap) r4.o();
        if (r5 != null) goto L5;
        return;
    L5:
        if (r5.isEmpty() == false) goto L7;
        this.j.clear();
    L8:
        this.f.notifyDataSetChanged();
        com.yy.base.thread.c.f(1, new m(this), 500);
        V();
        return;
    L7:
        this.j.clear();
        this.j.add(5);
        List<Object> r0 = this.j;
        Collection<? extends Object> r6 = r5.values();
        Intrinsics.checkNotNullExpressionValue(r6, "it.values");
        r0.addAll(r6);
        goto L8
    }

    @KvoMethodAnnotation(flag = 3, name = "datas", sourceClass = KvoPageList.class)
    public final void updateSearchRoomResult(@NotNull com.yy.base.event.kvo.b r7) {
        Intrinsics.checkNotNullParameter(r7, "eventIntent");
        com.yy.base.event.kvo.list.a r8 = (com.yy.base.event.kvo.list.a) r7.o();
        if (r8 != null) goto L5;
        return;
    L5:
        if (r8.isEmpty() == false) goto L7;
        this.m.clear();
    L16:
        this.f.notifyDataSetChanged();
        com.yy.base.thread.c.f(1, new l(this), 500);
        V();
        return;
    L7:
        this.m.clear();
        if (this.n.isEmpty() == false) goto L14;
        List<Object> r0 = this.m;
        int r3 = NSearchType.ROOM.ordinal();
        if ((r8.size() + getMSearchService().a().getNRoomTypeResultList().size()) < 4) goto L12;
        int r4 = 0;
    L13:
        r0.add(Integer.valueOf(r3 + r4));
        List<Object> r1 = this.m;
        List r9 = r8.subList(0, Math.min(3, r8.size()));
        String r2 = "it.subList(0, Math.min(3, it.size))";
    L15:
        Intrinsics.checkNotNullExpressionValue(r9, r2);
        r1.addAll(r9);
        goto L16
    L12:
        r4 = 10;
        goto L13
    L14:
        r1 = this.m;
        r9 = r8.subList(0, Math.min(Math.max(0, 3 - this.n.size()), r8.size()));
        r2 = "it.subList(0, Math.min(M…TypeList.size), it.size))";
        goto L15
    }

    @KvoMethodAnnotation(name = "nRoomTypeResultList", sourceClass = NSearchModuleData.class)
    public final void updateSearchRoomTypeResult(@NotNull com.yy.base.event.kvo.b r9) {
        Intrinsics.checkNotNullParameter(r9, "eventIntent");
        com.yy.base.event.kvo.list.a r10 = (com.yy.base.event.kvo.list.a) r9.o();
        if (r10 != null) goto L5;
        return;
    L5:
        if (r10.isEmpty() == false) goto L7;
        this.n.clear();
    L18:
        this.f.notifyDataSetChanged();
        com.yy.base.thread.c.f(1, new i(this), 500);
        V();
        return;
    L7:
        this.n.clear();
        List<Object> r0 = this.n;
        int r1 = NSearchType.ROOM.ordinal();
        if ((r10.size() + getMSearchService().a().getNRoomResultList().datas.size()) < 4) goto L10;
        int r2 = 0;
    L11:
        r0.add(Integer.valueOf(r1 + r2));
        List<Object> r3 = this.n;
        List r4 = r10.subList(0, Math.min(3, r10.size()));
        Intrinsics.checkNotNullExpressionValue(r4, "it.subList(0, Math.min(3, it.size))");
        ArrayList r5 = new ArrayList(kotlin.collections.r.w(r4, 10));
        Iterator r6 = r4.iterator();
    L13:
        if (r6.hasNext() == false) goto L15;
        HomeEntranceStatic r7 = (HomeEntranceStatic) r6.next();
        r5.add(new Pair(r7.GID, r7));
        goto L13
    L15:
        r3.addAll(r5);
        if (this.m.isEmpty() == true) goto L18;
        ArrayList r8 = new ArrayList(this.m.subList(0, Math.min(Math.max(0, 3 - this.n.size()), r10.size())));
        this.m.clear();
        this.m.addAll(r8);
        goto L18
    L10:
        r2 = 10;
        goto L11
    }

    @KvoMethodAnnotation(name = "nTopicResultList", sourceClass = NSearchModuleData.class)
    public final void updateSearchTopicResult(@NotNull com.yy.base.event.kvo.b r6) {
        Intrinsics.checkNotNullParameter(r6, "eventIntent");
        com.yy.base.event.kvo.list.a r7 = (com.yy.base.event.kvo.list.a) r6.o();
        if (r7 != null) goto L5;
        return;
    L5:
        if (r7.isEmpty() == false) goto L7;
        this.p.clear();
    L12:
        this.f.notifyDataSetChanged();
        com.yy.base.thread.c.f(1, new k(this), 500);
        V();
        return;
    L7:
        this.p.clear();
        List<Object> r0 = this.p;
        int r1 = NSearchType.TOPIC.ordinal();
        if (r7.size() < 4) goto L10;
        int r2 = 0;
    L11:
        r0.add(Integer.valueOf(r1 + r2));
        List<Object> r3 = this.p;
        List r8 = r7.subList(0, Math.min(3, r7.size()));
        Intrinsics.checkNotNullExpressionValue(r8, "it.subList(0, Math.min(3, it.size))");
        r3.addAll(r8);
        goto L12
    L10:
        r2 = 10;
        goto L11
    }

    @KvoMethodAnnotation(flag = 0, name = "datas", sourceClass = KvoPageList.class)
    public final void updateSearchUserResult(@NotNull com.yy.base.event.kvo.b r6) {
        Intrinsics.checkNotNullParameter(r6, "eventIntent");
        com.yy.base.event.kvo.list.a r7 = (com.yy.base.event.kvo.list.a) r6.o();
        if (r7 != null) goto L5;
        return;
    L5:
        if (r7.isEmpty() == false) goto L7;
        this.k.clear();
    L12:
        this.f.notifyDataSetChanged();
        com.yy.base.thread.c.f(1, new j(this), 500);
        V();
        return;
    L7:
        this.k.clear();
        List<Object> r0 = this.k;
        int r1 = NSearchType.USER.ordinal();
        if (r7.size() < 4) goto L10;
        int r2 = 0;
    L11:
        r0.add(Integer.valueOf(r1 + r2));
        List<Object> r3 = this.k;
        List r8 = r7.subList(0, Math.min(3, r7.size()));
        Intrinsics.checkNotNullExpressionValue(r8, "it.subList(0, Math.min(3, it.size))");
        r3.addAll(r8);
        goto L12
    L10:
        r2 = 10;
        goto L11
    }
}
