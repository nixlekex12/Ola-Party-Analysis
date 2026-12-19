package com.yy.hiyo.search.ui.newui;

import android.content.Context;
import android.graphics.Rect;
import android.os.Message;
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
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.base.bean.ChannelUser;
import com.yy.hiyo.search.base.NSearchType;
import com.yy.weight.image.RoundImageView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import net.ihago.channel.srv.csearch.ChannelResult;
import net.ihago.channel.srv.csearch.SearchChannelRes;
import net.ihago.channel.srv.mgr.JoinApplyRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class NSearchJiayuanTabPage extends NSearchTabPage {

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
        final /* synthetic */ KvoPageList<ChannelResult> i;
        final /* synthetic */ NSearchJiayuanTabPage j;

        a(KvoPageList<ChannelResult> r1, NSearchJiayuanTabPage r2) {
            this.i = r1;
            this.j = r2;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.i.datas.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public long getItemId(int r3) {
            return this.i.datas.get(r3).cid.hashCode();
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
            ChannelResult r0 = this.i.datas.get(r5);
            Intrinsics.checkNotNullExpressionValue(r0, "listData.datas[position]");
            r4.x(r5, r0, NSearchJiayuanTabPage.L(this.j), false);
        }

        @NotNull
        public e s(@NotNull ViewGroup r4, int r5) {
            Intrinsics.checkNotNullParameter(r4, "parent");
            View r6 = LayoutInflater.from(r4.getContext()).inflate(R.layout.n_search_jiayuan_item, r4, false);
            Intrinsics.checkNotNullExpressionValue(r6, "from(parent.context)\n   …yuan_item, parent, false)");
            return new e(r6);
        }
    }

    public static final class b extends com.yy.hiyo.proto.callback.k<SearchChannelRes> {
        final /* synthetic */ NSearchJiayuanTabPage g;

        b(NSearchJiayuanTabPage r1) {
            this.g = r1;
        }

        private static final void B(NSearchJiayuanTabPage r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            NSearchJiayuanTabPage.K(r1).r();
        }

        public static /* synthetic */ void x(NSearchJiayuanTabPage r0) {
            B(r0);
        }

        public static /* synthetic */ void y(NSearchJiayuanTabPage r0) {
            z(r0);
        }

        private static final void z(NSearchJiayuanTabPage r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            NSearchJiayuanTabPage.K(r1).r();
        }

        public void A(@NotNull SearchChannelRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, "res");
            super.w(r2, r3, r5);
            final NSearchJiayuanTabPage r4 = this.g;
            com.yy.base.thread.c.b(1, new r0(r4));
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            A((SearchChannelRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r1, int r2) {
            super.u(r1, r2);
            final NSearchJiayuanTabPage r3 = this.g;
            com.yy.base.thread.c.b(1, new q0(r3));
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            A((SearchChannelRes) r1, r2, r4);
        }
    }

    public static final class c extends RecyclerView.q {
        final /* synthetic */ NSearchJiayuanTabPage a;

        c(NSearchJiayuanTabPage r1) {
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
        private final RoundImageView c;
        private final YYTextView d;
        private final YYTextView f;
        private final YYTextView g;
        private final YYTextView h;
        private final YYTextView i;
        private final YYTextView j;

        @Nullable
        private ChannelResult k;
        private int l;
        private boolean m;

        public static final class a implements com.yy.hiyo.channel.base.service.d1.k {
            a() {
            }

            @Override // com.yy.hiyo.channel.base.service.d1.k
            public void a(@Nullable String r1, int r2, @Nullable String r3, @Nullable Exception r4) {
            }

            @Override // com.yy.hiyo.channel.base.service.d1.k
            public void b(@Nullable String r1, int r2) {
            }

            @Override // com.yy.hiyo.channel.base.service.d1.k
            public void c(@Nullable String r1) {
            }

            @Override // com.yy.hiyo.channel.base.service.d1.k
            public void k(@NotNull String r1, @NotNull String r2, @Nullable ChannelUser r3) {
                Intrinsics.checkNotNullParameter(r1, "cId");
                Intrinsics.checkNotNullParameter(r2, "applyId");
            }

            @Override // com.yy.hiyo.channel.base.service.d1.k
            public void l(@Nullable String r1) {
            }

            @Override // com.yy.hiyo.channel.base.service.d1.k
            public void m(@Nullable String r1) {
            }

            @Override // com.yy.hiyo.channel.base.service.d1.k
            public void n(@Nullable String r1, @Nullable String r2) {
            }

            @Override // com.yy.hiyo.channel.base.service.d1.k
            public void o(@Nullable String r1) {
            }

            @Override // com.yy.hiyo.channel.base.service.d1.k
            public /* synthetic */ void p(String r1, JoinApplyRes r2) {
                com.yy.hiyo.channel.base.service.e1.a(this, r1, r2);
            }

            @Override // com.yy.hiyo.channel.base.service.d1.k
            public void q(@Nullable String r1) {
            }
        }

        public e(@NotNull View r3) {
            Intrinsics.checkNotNullParameter(r3, "itemView");
            super(r3);
            this.b = (YYTextView) r3.findViewById(R.id.nsji_name);
            this.c = (RoundImageView) r3.findViewById(R.id.nsji_logo);
            this.d = (YYTextView) r3.findViewById(R.id.nsji_member_count);
            this.f = (YYTextView) r3.findViewById(R.id.nsji_id);
            this.g = (YYTextView) r3.findViewById(R.id.nsji_party_count);
            YYTextView r0 = (YYTextView) r3.findViewById(R.id.nsji_join);
            this.h = r0;
            this.i = (YYTextView) r3.findViewById(R.id.nsji_joined);
            this.j = (YYTextView) r3.findViewById(R.id.nsji_applying);
            r3.setOnClickListener(new s0(this));
            r0.setOnClickListener(new t0(this));
        }

        public static /* synthetic */ void s(e r0, View r1) {
            v(r0, r1);
        }

        public static /* synthetic */ void t(e r0, View r1) {
            u(r0, r1);
        }

        private static final void u(e r7, View r8) {
            Intrinsics.checkNotNullParameter(r7, "this$0");
            ChannelResult r9 = r7.k;
            if (r9 == null) goto L6;
            EntryInfo r1 = new EntryInfo(FirstEntType.FRIENDS, "4", "1");
            Message r2 = Message.obtain();
            r2.what = com.yy.appbase.a.d.f;
            EnterParam r10 = EnterParam.obtain(r9.top_cid, 59);
            r10.joinChannel = false;
            r10.joinMemberFrom = "74";
            r10.entryInfo = r1;
            r2.obj = r10;
            com.yy.framework.core.v.r().v(r2);
        L6:
            if (r7.m == false) goto L8;
            com.yy.yylite.commonbase.hiido.a r11 = com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "active_search_module_click").p("business_type", "1").p("all_business_type", "5");
        L9:
            com.yy.yylite.commonbase.hiido.i.O(r11.p("row_num", String.valueOf(r7.l)));
            return;
        L8:
            r11 = com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "active_search_module_click").p("business_type", "5");
            goto L9
        }

        private static final void v(e r8, View r9) {
            Intrinsics.checkNotNullParameter(r8, "this$0");
            ChannelResult r10 = r8.k;
            if (r10 == null) goto L5;
            ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(r10.top_cid).t3().kg("74", new a());
        L5:
            String r4 = "business_type";
            if (r8.m == false) goto L8;
            com.yy.yylite.commonbase.hiido.a r11 = com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "active_search_module_button_click").p("business_type", "1");
            r4 = "all_business_type";
        L9:
            com.yy.yylite.commonbase.hiido.i.O(r11.p(r4, "5").p("button_type", "2").p("row_num", String.valueOf(r8.l)));
            return;
        L8:
            r11 = com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "active_search_module_button_click");
            goto L9
        }

        public final int w() {
            return this.l;
        }

        public final void x(int r5, @NotNull ChannelResult r6, @NotNull String r7, boolean r8) {
            Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
            Intrinsics.checkNotNullParameter(r7, "searchKeyWords");
            this.k = r6;
            this.l = r5;
            this.m = r8;
            YYTextView r9 = this.b;
            com.yy.hiyo.search.base.d r10 = com.yy.hiyo.search.base.d.a;
            String r0 = r6.top_name;
            Intrinsics.checkNotNullExpressionValue(r0, "data.top_name");
            r9.setText(r10.d(r0, r7, -16055035, com.yy.base.utils.x0.b(R.color.color_ffc102)));
            YYTextView r11 = this.f;
            String r1 = r6.vcid;
            Intrinsics.checkNotNullExpressionValue(r1, "data.vcid");
            r11.setText(r10.d(r1, r7, -6710887, com.yy.base.utils.x0.b(R.color.color_ffc102)));
            Integer r12 = r6.party_count;
            Intrinsics.checkNotNullExpressionValue(r12, "data.party_count");
            if (r12.intValue() > 0) goto L5;
            this.g.setText("");
            this.g.setVisibility(8);
        L6:
            this.d.setText(String.valueOf(r6.role_count));
            com.yy.base.imageloader.g.R(this.c, r6.channel_avatar + com.yy.base.utils.x1.s(75), R.drawable.icon_avatar_default_female);
            Boolean r13 = r6.joined;
            Intrinsics.checkNotNullExpressionValue(r13, "data.joined");
            if (r13.booleanValue() == false) goto L10;
            this.i.setVisibility(0);
            this.h.setVisibility(8);
        L9:
            this.j.setVisibility(8);
            return;
        L10:
            Boolean r14 = r6.join_apply_status;
            Intrinsics.checkNotNullExpressionValue(r14, "data.join_apply_status");
            if (r14.booleanValue() == false) goto L13;
            this.i.setVisibility(8);
            this.h.setVisibility(8);
            this.j.setVisibility(0);
            return;
        L13:
            this.i.setVisibility(8);
            this.h.setVisibility(0);
            goto L9
        L5:
            this.g.setText(com.yy.base.utils.x0.l(R.string.text_search_party_channel_count_format, new Object[]{String.valueOf(r6.party_count)}));
            this.g.setVisibility(0);
            goto L6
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

    public static final class g extends com.yy.hiyo.proto.callback.k<SearchChannelRes> {
        final /* synthetic */ NSearchJiayuanTabPage g;

        g(NSearchJiayuanTabPage r1) {
            this.g = r1;
        }

        private static final void B(NSearchJiayuanTabPage r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            NSearchJiayuanTabPage.K(r1).w();
        }

        public static /* synthetic */ void x(NSearchJiayuanTabPage r0) {
            z(r0);
        }

        public static /* synthetic */ void y(NSearchJiayuanTabPage r0) {
            B(r0);
        }

        private static final void z(NSearchJiayuanTabPage r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            NSearchJiayuanTabPage.K(r1).w();
        }

        public void A(@NotNull SearchChannelRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, "res");
            super.w(r2, r3, r5);
            final NSearchJiayuanTabPage r4 = this.g;
            com.yy.base.thread.c.b(1, new u0(r4));
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            A((SearchChannelRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r1, int r2) {
            super.u(r1, r2);
            final NSearchJiayuanTabPage r3 = this.g;
            com.yy.base.thread.c.b(1, new v0(r3));
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            A((SearchChannelRes) r1, r2, r4);
        }
    }

    public static final class h extends com.yy.hiyo.proto.callback.k<SearchChannelRes> {
        final /* synthetic */ NSearchJiayuanTabPage g;

        h(NSearchJiayuanTabPage r1) {
            this.g = r1;
        }

        private static final void B(NSearchJiayuanTabPage r1, SearchChannelRes r2) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            Intrinsics.checkNotNullParameter(r2, "$res");
            NSearchJiayuanTabPage.M(r1).hideLoading();
            int r3 = r2.channels.size();
            CommonStatusLayout r4 = NSearchJiayuanTabPage.M(r1);
            if (r3 != 0) goto L5;
            r4.showNoData(R.string.tips_new_search_no_data);
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "no_result_show").p("business_type", "5"));
            return;
        L5:
            r4.hideNoData();
        }

        public static /* synthetic */ void x(NSearchJiayuanTabPage r0, SearchChannelRes r1) {
            B(r0, r1);
        }

        public static /* synthetic */ void y(NSearchJiayuanTabPage r0) {
            z(r0);
        }

        private static final void z(NSearchJiayuanTabPage r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            NSearchJiayuanTabPage.M(r1).showError();
        }

        public void A(@NotNull final SearchChannelRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, "res");
            super.w(r2, r3, r5);
            final NSearchJiayuanTabPage r4 = this.g;
            com.yy.base.thread.c.b(1, new x0(r4, r2));
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            A((SearchChannelRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r1, int r2) {
            super.u(r1, r2);
            final NSearchJiayuanTabPage r3 = this.g;
            com.yy.base.thread.c.b(1, new w0(r3));
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            A((SearchChannelRes) r1, r2, r4);
        }
    }

    public static final class i extends com.yy.hiyo.proto.callback.k<SearchChannelRes> {
        final /* synthetic */ NSearchJiayuanTabPage g;

        i(NSearchJiayuanTabPage r1) {
            this.g = r1;
        }

        private static final void B(NSearchJiayuanTabPage r1, SearchChannelRes r2) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            Intrinsics.checkNotNullParameter(r2, "$res");
            NSearchJiayuanTabPage.M(r1).hideLoading();
            int r3 = r2.channels.size();
            CommonStatusLayout r4 = NSearchJiayuanTabPage.M(r1);
            if (r3 != 0) goto L5;
            r4.showNoData(R.string.tips_new_search_no_data);
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "no_result_show").p("business_type", "5"));
            return;
        L5:
            r4.hideNoData();
        }

        public static /* synthetic */ void x(NSearchJiayuanTabPage r0, SearchChannelRes r1) {
            B(r0, r1);
        }

        public static /* synthetic */ void y(NSearchJiayuanTabPage r0) {
            z(r0);
        }

        private static final void z(NSearchJiayuanTabPage r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            NSearchJiayuanTabPage.M(r1).showError();
        }

        public void A(@NotNull final SearchChannelRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, "res");
            super.w(r2, r3, r5);
            final NSearchJiayuanTabPage r4 = this.g;
            com.yy.base.thread.c.b(1, new y0(r4, r2));
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            A((SearchChannelRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r1, int r2) {
            super.u(r1, r2);
            final NSearchJiayuanTabPage r3 = this.g;
            com.yy.base.thread.c.b(1, new z0(r3));
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            A((SearchChannelRes) r1, r2, r4);
        }
    }

    static {
        j = new d(null);
    }

    public NSearchJiayuanTabPage(@Nullable Context r7) {
        super(r7);
        this.g = "";
        com.yy.base.event.kvo.helper.a r8 = new com.yy.base.event.kvo.helper.a(this);
        this.h = r8;
        this.i = kotlin.k.b(NSearchJiayuanTabPage$mSearchService$2.INSTANCE);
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
        KvoPageList<ChannelResult> r10 = getMSearchService().a().getNJiayuanResultList();
        a r11 = new a(r10, this);
        r11.setHasStableIds(true);
        this.f = r11;
        r3.setAdapter(r11);
        r9.L(true);
        r9.K(true);
        r9.R(new l0(this));
        r9.T(new m0(this));
        r5.setNoDataCallback(new n0(this));
        r5.setRequestCallback(new o0(this));
        r3.addOnScrollListener(new c(this));
        r8.d(r10);
    }

    public NSearchJiayuanTabPage(@Nullable Context r6, @Nullable AttributeSet r7) {
        super(r6, r7);
        this.g = "";
        com.yy.base.event.kvo.helper.a r8 = new com.yy.base.event.kvo.helper.a(this);
        this.h = r8;
        this.i = kotlin.k.b(NSearchJiayuanTabPage$mSearchService$2.INSTANCE);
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
        KvoPageList<ChannelResult> r5 = getMSearchService().a().getNJiayuanResultList();
        a r12 = new a(r5, this);
        r12.setHasStableIds(true);
        this.f = r12;
        r11.setAdapter(r12);
        r4.L(true);
        r4.K(true);
        r4.R(new l0(this));
        r4.T(new m0(this));
        r2.setNoDataCallback(new n0(this));
        r2.setRequestCallback(new o0(this));
        r11.addOnScrollListener(new c(this));
        r8.d(r5);
    }

    public NSearchJiayuanTabPage(@Nullable Context r5, @Nullable AttributeSet r6, int r7) {
        super(r5, r6, r7);
        this.g = "";
        com.yy.base.event.kvo.helper.a r8 = new com.yy.base.event.kvo.helper.a(this);
        this.h = r8;
        this.i = kotlin.k.b(NSearchJiayuanTabPage$mSearchService$2.INSTANCE);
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
        KvoPageList<ChannelResult> r2 = getMSearchService().a().getNJiayuanResultList();
        a r3 = new a(r2, this);
        r3.setHasStableIds(true);
        this.f = r3;
        r12.setAdapter(r3);
        r1.L(true);
        r1.K(true);
        r1.R(new l0(this));
        r1.T(new m0(this));
        r14.setNoDataCallback(new n0(this));
        r14.setRequestCallback(new o0(this));
        r12.addOnScrollListener(new c(this));
        r8.d(r2);
    }

    public static /* synthetic */ void A(NSearchJiayuanTabPage r0) {
        V(r0);
    }

    public static /* synthetic */ void B(NSearchJiayuanTabPage r0) {
        H(r0);
    }

    public static /* synthetic */ void C(NSearchJiayuanTabPage r0, com.scwang.smartrefresh.layout.api.i r1) {
        F(r0, r1);
    }

    public static /* synthetic */ void D(NSearchJiayuanTabPage r0, int r1) {
        J(r0, r1);
    }

    private static final void E(NSearchJiayuanTabPage r2, com.scwang.smartrefresh.layout.api.i r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "it");
        r2.getMSearchService().P5(NSearchType.JIAYUAN, new b(r2));
    }

    private static final void F(NSearchJiayuanTabPage r1, com.scwang.smartrefresh.layout.api.i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        r1.T();
    }

    private static final void H(NSearchJiayuanTabPage r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.U();
    }

    private static final void J(NSearchJiayuanTabPage r0, int r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.U();
    }

    public static final /* synthetic */ SmartRefreshLayout K(NSearchJiayuanTabPage r0) {
        return r0.d;
    }

    public static final /* synthetic */ String L(NSearchJiayuanTabPage r0) {
        return r0.g;
    }

    public static final /* synthetic */ CommonStatusLayout M(NSearchJiayuanTabPage r0) {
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
        getMSearchService().rg(NSearchType.JIAYUAN, new g(this));
    }

    private final void U() {
        this.c.showLoading();
        getMSearchService().rg(NSearchType.JIAYUAN, new h(this));
    }

    private static final void V(NSearchJiayuanTabPage r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.s();
    }

    private final com.yy.hiyo.search.base.b getMSearchService() {
        return (com.yy.hiyo.search.base.b) this.i.getValue();
    }

    public static /* synthetic */ void z(NSearchJiayuanTabPage r0, com.scwang.smartrefresh.layout.api.i r1) {
        E(r0, r1);
    }

    @Override // com.yy.hiyo.search.ui.newui.NSearchTabPage
    @NotNull
    public String getTabName() {
        String r0 = com.yy.base.utils.x0.k(R.string.title_search_tab_party);
        Intrinsics.checkNotNullExpressionValue(r0, "getString(string.title_search_tab_party)");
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
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "active_search_module_show").p("row_num", String.valueOf(r4.w())).p("business_type", "5"));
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
        getMSearchService().jC(NSearchType.JIAYUAN, r5, new i(this));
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
        com.yy.base.taskexecutor.u.X(new p0(this), 100);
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
