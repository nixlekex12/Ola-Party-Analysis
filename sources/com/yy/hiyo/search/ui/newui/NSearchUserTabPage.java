package com.yy.hiyo.search.ui.newui;

import android.content.Context;
import android.graphics.Rect;
import android.os.Message;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import biz.ESexType;
import biz.UserInfo;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.data.relation.Relation;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.event.kvo.list.KvoListHelper;
import com.yy.base.event.kvo.list.KvoPageList;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.search.base.NSearchType;
import com.yy.hiyo.user.base.profilesource.ProfileReportBean;
import com.yy.weight.image.RoundImageView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import net.ihago.base.srv.elastic.SearchUser;
import net.ihago.base.srv.elastic.SearchUserStatus;
import net.ihago.base.srv.elastic.SearchUsersRes;
import net.ihago.room.srv.follow.EPath;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class NSearchUserTabPage extends NSearchTabPage {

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
        final /* synthetic */ KvoPageList<SearchUser> i;
        final /* synthetic */ NSearchUserTabPage j;

        a(KvoPageList<SearchUser> r1, NSearchUserTabPage r2) {
            this.i = r1;
            this.j = r2;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.i.datas.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public long getItemId(int r3) {
            Long r4 = this.i.datas.get(r3).uinfo.uid;
            Intrinsics.checkNotNullExpressionValue(r4, "listData.datas[position].uinfo.uid");
            return r4.longValue();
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
            SearchUser r0 = this.i.datas.get(r5);
            Intrinsics.checkNotNullExpressionValue(r0, "listData.datas[position]");
            r4.B(r5, r0, NSearchUserTabPage.L(this.j), false);
        }

        @NotNull
        public e s(@NotNull ViewGroup r5, int r6) {
            Intrinsics.checkNotNullParameter(r5, "parent");
            com.yy.hiyo.aab.b r0 = com.yy.hiyo.aab.b.a;
            Context r1 = r5.getContext();
            Intrinsics.checkNotNullExpressionValue(r1, "parent.context");
            return new e(r0.b(r1, R.layout.n_search_user_item, r5, false));
        }
    }

    public static final class b extends com.yy.hiyo.proto.callback.k<SearchUsersRes> {
        final /* synthetic */ NSearchUserTabPage g;

        b(NSearchUserTabPage r1) {
            this.g = r1;
        }

        private static final void B(NSearchUserTabPage r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            NSearchUserTabPage.K(r1).r();
        }

        public static /* synthetic */ void x(NSearchUserTabPage r0) {
            z(r0);
        }

        public static /* synthetic */ void y(NSearchUserTabPage r0) {
            B(r0);
        }

        private static final void z(NSearchUserTabPage r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            NSearchUserTabPage.K(r1).r();
        }

        public void A(@NotNull SearchUsersRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, "res");
            super.w(r2, r3, r5);
            final NSearchUserTabPage r4 = this.g;
            com.yy.base.thread.c.b(1, new w2(r4));
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            A((SearchUsersRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r1, int r2) {
            super.u(r1, r2);
            final NSearchUserTabPage r3 = this.g;
            com.yy.base.thread.c.b(1, new v2(r3));
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            A((SearchUsersRes) r1, r2, r4);
        }
    }

    public static final class c extends RecyclerView.q {
        final /* synthetic */ NSearchUserTabPage a;

        c(NSearchUserTabPage r1) {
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
        private final YYTextView b;
        private final RoundImageView c;
        private final YYTextView d;
        private final View f;
        private final View g;
        private final YYSvgaImageView h;
        private final View i;
        private final View j;

        @Nullable
        private SearchUser k;
        private int l;
        private boolean m;

        @NotNull
        private final com.yy.base.event.kvo.helper.a n;

        public static final class a implements com.yy.framework.core.ui.svga.a {
            final /* synthetic */ e a;

            a(e r1) {
                this.a = r1;
            }

            @Override // com.yy.framework.core.ui.svga.a
            public void onFailed(@NotNull Exception r2) {
                Intrinsics.checkNotNullParameter(r2, "e");
            }

            @Override // com.yy.framework.core.ui.svga.a
            public void onFinished(@NotNull com.opensource.svgaplayer.z r2) {
                Intrinsics.checkNotNullParameter(r2, "svgaVideoEntity");
                if (Intrinsics.c(e.y(this.a).getTag(), this.a.z()) == false) goto L5;
                e.y(this.a).setVisibility(0);
                e.y(this.a).A();
                return;
            L5:
                e.y(this.a).setVisibility(8);
            }
        }

        public static final class b implements com.yy.framework.core.ui.svga.a {
            final /* synthetic */ e a;

            b(e r1) {
                this.a = r1;
            }

            @Override // com.yy.framework.core.ui.svga.a
            public void onFailed(@NotNull Exception r2) {
                Intrinsics.checkNotNullParameter(r2, "e");
            }

            @Override // com.yy.framework.core.ui.svga.a
            public void onFinished(@NotNull com.opensource.svgaplayer.z r2) {
                Intrinsics.checkNotNullParameter(r2, "svgaVideoEntity");
                if (Intrinsics.c(e.y(this.a).getTag(), this.a.z()) == false) goto L5;
                e.y(this.a).setVisibility(0);
                e.y(this.a).A();
                return;
            L5:
                e.y(this.a).setVisibility(8);
            }
        }

        public e(@NotNull View r4) {
            Intrinsics.checkNotNullParameter(r4, "itemView");
            super(r4);
            this.b = (YYTextView) r4.findViewById(R.id.nsui_name);
            RoundImageView r0 = (RoundImageView) r4.findViewById(R.id.nsui_logo);
            this.c = r0;
            this.d = (YYTextView) r4.findViewById(R.id.nsui_vid);
            View r1 = r4.findViewById(R.id.nsui_follow);
            this.f = r1;
            this.g = r4.findViewById(R.id.nsui_followed);
            this.h = (YYSvgaImageView) r4.findViewById(R.id.nsui_logo_svga);
            this.i = r4.findViewById(R.id.nsui_online);
            this.j = r4.findViewById(R.id.nsui_sex);
            this.n = new com.yy.base.event.kvo.helper.a(this);
            r4.setOnClickListener(new x2(this));
            r1.setOnClickListener(new y2(this));
            r0.setOnClickListener(new z2(this));
        }

        public static /* synthetic */ void s(e r0, View r1) {
            x(r0, r1);
        }

        public static /* synthetic */ void t(e r0, View r1) {
            v(r0, r1);
        }

        public static /* synthetic */ void u(e r0, View r1) {
            w(r0, r1);
        }

        private static final void v(e r8, View r9) {
            Intrinsics.checkNotNullParameter(r8, "this$0");
            SearchUser r10 = r8.k;
            if (r10 == null) goto L5;
            ProfileReportBean r0 = new ProfileReportBean();
            r0.setUid(r10.uinfo.uid);
            r0.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.A()));
            r0.setSource(0);
            com.yy.framework.core.v.r().d(com.yy.hiyo.user.base.e.z, -1, -1, r0);
        L5:
            Long r1 = null;
            if (r8.m == false) goto L12;
            com.yy.yylite.commonbase.hiido.a r11 = com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "active_search_module_click").p("business_type", "1").p("all_business_type", "2").p("row_num", String.valueOf(r8.l));
            SearchUser r12 = r8.k;
            if (r12 == null) goto L17;
            UserInfo r13 = r12.uinfo;
            if (r13 == null) goto L17;
        L16:
            r1 = r13.uid;
        L17:
            com.yy.yylite.commonbase.hiido.i.O(r11.p("clicked_uid", String.valueOf(r1)));
            return;
        L12:
            r11 = com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "active_search_module_click").p("business_type", "2").p("row_num", String.valueOf(r8.l));
            SearchUser r14 = r8.k;
            if (r14 == null) goto L17;
            r13 = r14.uinfo;
            if (r13 == null) goto L17;
            goto L16
        }

        private static final void w(e r10, View r11) {
            Intrinsics.checkNotNullParameter(r10, "this$0");
            SearchUser r12 = r10.k;
            if (r12 == null) goto L5;
            com.hgrouter.service.b r0 = ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class);
            Intrinsics.checkNotNullExpressionValue(r0, "getService(IRelationService::class.java)");
            Long r13 = r12.uinfo.uid;
            Intrinsics.checkNotNullExpressionValue(r13, "it.uinfo.uid");
            com.yy.hiyo.relation.base.a.C2277a.b((com.yy.hiyo.relation.base.a) r0, r13.longValue(), EPath.PATH_FROM_SEARCH.getValue(), null, null, 12, null);
        L5:
            String r3 = "business_type";
            if (r10.m == false) goto L8;
            com.yy.yylite.commonbase.hiido.a r14 = com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "active_search_module_button_click").p("business_type", "1");
            r3 = "all_business_type";
        L9:
            com.yy.yylite.commonbase.hiido.i.O(r14.p(r3, "2").p("button_type", "1").p("row_num", String.valueOf(r10.l)));
            return;
        L8:
            r14 = com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "active_search_module_button_click");
            goto L9
        }

        private static final void x(e r4, View r5) {
            Intrinsics.checkNotNullParameter(r4, "this$0");
            SearchUser r6 = r4.k;
            if (r6 == null) goto L18;
            Integer r7 = r6.status;
            int r0 = SearchUserStatus.SUS_ROOM_NOT_RADIO.getValue();
            if (r7 != null) goto L8;
        L9:
            Integer r8 = r6.status;
            int r1 = SearchUserStatus.SUS_ROOM_RADIO.getValue();
            if (r8 != null) goto L13;
        L15:
            ProfileReportBean r9 = new ProfileReportBean();
            r9.setUid(r6.uinfo.uid);
            r9.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.A()));
            r9.setSource(0);
            com.yy.framework.core.v.r().d(com.yy.hiyo.user.base.e.z, -1, -1, r9);
            return;
        L13:
            if (r8.intValue() != r1) goto L15;
        L16:
            EntryInfo r10 = new EntryInfo(FirstEntType.SEARCH, "4", "1");
            Message r2 = Message.obtain();
            r2.what = com.yy.appbase.a.d.f;
            EnterParam r11 = EnterParam.obtain(r6.cid, 59);
            r11.joinChannel = false;
            r11.joinMemberFrom = "74";
            r11.entryInfo = r10;
            r2.obj = r11;
            com.yy.framework.core.v.r().v(r2);
            return;
        L8:
            if (r7.intValue() == r0) goto L16;
        }

        public static final /* synthetic */ YYSvgaImageView y(e r0) {
            return r0.h;
        }

        public final int A() {
            return this.l;
        }

        public final void B(int r5, @NotNull SearchUser r6, @NotNull String r7, boolean r8) {
            Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
            Intrinsics.checkNotNullParameter(r7, "searchKeyWords");
            this.k = r6;
            this.l = r5;
            this.m = r8;
            com.yy.base.imageloader.g.R(this.c, r6.uinfo.avatar + com.yy.base.utils.x1.s(75), R.drawable.icon_avatar_default_female);
            YYTextView r9 = this.b;
            com.yy.hiyo.search.base.d r10 = com.yy.hiyo.search.base.d.a;
            String r0 = r6.uinfo.nick;
            Intrinsics.checkNotNullExpressionValue(r0, "data.uinfo.nick");
            r9.setText(r10.d(r0, r7, -16055035, com.yy.base.utils.x0.b(R.color.color_ffc102)));
            this.d.setText(r10.d(String.valueOf(r6.uinfo.vid), r7, -6710887, com.yy.base.utils.x0.b(R.color.color_ffc102)));
            if (((int) r6.uinfo.sex.longValue()) != ESexType.ESTMale.getValue()) goto L5;
            View r11 = this.j;
            int r12 = R.drawable.icon_search_user_male;
        L6:
            r11.setBackgroundResource(r12);
            Integer r13 = r6.status;
            int r14 = SearchUserStatus.SUS_ONLINE.getValue();
            if (r13 != null) goto L10;
        L13:
            int r15 = SearchUserStatus.SUS_OFFLINE.getValue();
            if (r13 != null) goto L17;
        L19:
            int r16 = SearchUserStatus.SUS_ROOM_RADIO.getValue();
            if (r13 != null) goto L23;
        L26:
            int r17 = SearchUserStatus.SUS_ROOM_NOT_RADIO.getValue();
            if (r13 != null) goto L30;
        L18:
            this.i.setVisibility(8);
        L12:
            this.h.setVisibility(8);
            this.h.setTag(null);
        L32:
            com.yy.base.event.kvo.helper.a r18 = this.n;
            com.yy.hiyo.relation.base.a r19 = (com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class);
            Long r20 = r6.uinfo.uid;
            Intrinsics.checkNotNullExpressionValue(r20, "data.uinfo.uid");
            r18.d(r19.zE(r20.longValue()));
            return;
        L30:
            if (r13.intValue() != r17) goto L18;
            this.i.setVisibility(8);
            this.h.setTag(r6);
            DyResLoader r21 = DyResLoader.a;
            YYSvgaImageView r22 = this.h;
            com.yy.hiyo.dyres.inner.d r23 = com.yy.hiyo.channel.base.h.c;
            Intrinsics.checkNotNullExpressionValue(r23, "follow_avatar_in_channel_wave");
            com.yy.framework.core.ui.svga.a r1 = new b(this);
        L25:
            r21.k(r22, r23, r1);
            goto L32
        L23:
            if (r13.intValue() != r16) goto L26;
            this.i.setVisibility(8);
            this.h.setTag(r6);
            r21 = DyResLoader.a;
            r22 = this.h;
            r23 = com.yy.hiyo.channel.base.h.d;
            Intrinsics.checkNotNullExpressionValue(r23, "follow_avatar_in_video_wave");
            r1 = new a(this);
            goto L25
        L17:
            if (r13.intValue() != r15) goto L19;
        L10:
            if (r13.intValue() != r14) goto L13;
            this.i.setVisibility(0);
            goto L12
        L5:
            r11 = this.j;
            r12 = R.drawable.icon_search_user_female;
            goto L6
        }

        @KvoMethodAnnotation(name = "relation", sourceClass = RelationInfo.class, thread = 1)
        public final void onRelation(@NotNull com.yy.base.event.kvo.b r7) {
            Intrinsics.checkNotNullParameter(r7, "eventIntent");
            Relation r0 = (Relation) r7.o();
            if (((RelationInfo) r7.t()).getUid() != com.yy.appbase.account.b.n()) goto L13;
            View r1 = this.f;
            if (r1 == null) goto L8;
            r1.setVisibility(8);
        L8:
            View r2 = this.g;
            if (r2 == null) goto L34;
        L11:
            r2.setVisibility(8);
            return;
        L34:
            return;
        L13:
            if (r0 != Relation.FOLLOW) goto L15;
        L24:
            View r3 = this.f;
            if (r3 == null) goto L28;
            r3.setVisibility(8);
        L28:
            View r8 = this.g;
            if (r8 == null) goto L36;
            r8.setVisibility(0);
            return;
        L36:
            return;
        L15:
            if (r0 == Relation.FRIEND) goto L24;
            View r4 = this.f;
            if (r4 == null) goto L21;
            r4.setVisibility(0);
        L21:
            r2 = this.g;
            if (r2 != null) goto L11;
        }

        @Nullable
        public final SearchUser z() {
            return this.k;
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

    public static final class g extends com.yy.hiyo.proto.callback.k<SearchUsersRes> {
        final /* synthetic */ NSearchUserTabPage g;

        g(NSearchUserTabPage r1) {
            this.g = r1;
        }

        private static final void B(NSearchUserTabPage r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            NSearchUserTabPage.K(r1).w();
        }

        public static /* synthetic */ void x(NSearchUserTabPage r0) {
            z(r0);
        }

        public static /* synthetic */ void y(NSearchUserTabPage r0) {
            B(r0);
        }

        private static final void z(NSearchUserTabPage r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            NSearchUserTabPage.K(r1).w();
        }

        public void A(@NotNull SearchUsersRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, "res");
            super.w(r2, r3, r5);
            final NSearchUserTabPage r4 = this.g;
            com.yy.base.thread.c.b(1, new a3(r4));
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            A((SearchUsersRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r1, int r2) {
            super.u(r1, r2);
            final NSearchUserTabPage r3 = this.g;
            com.yy.base.thread.c.b(1, new b3(r3));
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            A((SearchUsersRes) r1, r2, r4);
        }
    }

    public static final class h extends com.yy.hiyo.proto.callback.k<SearchUsersRes> {
        final /* synthetic */ NSearchUserTabPage g;

        h(NSearchUserTabPage r1) {
            this.g = r1;
        }

        private static final void B(NSearchUserTabPage r1, SearchUsersRes r2) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            Intrinsics.checkNotNullParameter(r2, "$res");
            NSearchUserTabPage.M(r1).hideLoading();
            int r3 = r2.list.size();
            CommonStatusLayout r4 = NSearchUserTabPage.M(r1);
            if (r3 != 0) goto L5;
            r4.showNoData(R.string.tips_new_search_no_data);
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "no_result_show").p("business_type", "2"));
            return;
        L5:
            r4.hideNoData();
        }

        public static /* synthetic */ void x(NSearchUserTabPage r0, SearchUsersRes r1) {
            B(r0, r1);
        }

        public static /* synthetic */ void y(NSearchUserTabPage r0) {
            z(r0);
        }

        private static final void z(NSearchUserTabPage r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            NSearchUserTabPage.M(r1).showError();
        }

        public void A(@NotNull final SearchUsersRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, "res");
            super.w(r2, r3, r5);
            final NSearchUserTabPage r4 = this.g;
            com.yy.base.thread.c.b(1, new c3(r4, r2));
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            A((SearchUsersRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r1, int r2) {
            super.u(r1, r2);
            final NSearchUserTabPage r3 = this.g;
            com.yy.base.thread.c.b(1, new d3(r3));
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            A((SearchUsersRes) r1, r2, r4);
        }
    }

    public static final class i extends com.yy.hiyo.proto.callback.k<SearchUsersRes> {
        final /* synthetic */ NSearchUserTabPage g;

        i(NSearchUserTabPage r1) {
            this.g = r1;
        }

        private static final void B(NSearchUserTabPage r1, SearchUsersRes r2) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            Intrinsics.checkNotNullParameter(r2, "$res");
            NSearchUserTabPage.M(r1).hideLoading();
            int r3 = r2.list.size();
            CommonStatusLayout r4 = NSearchUserTabPage.M(r1);
            if (r3 != 0) goto L5;
            r4.showNoData(R.string.tips_new_search_no_data);
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "no_result_show").p("business_type", "2"));
            return;
        L5:
            r4.hideNoData();
        }

        public static /* synthetic */ void x(NSearchUserTabPage r0) {
            z(r0);
        }

        public static /* synthetic */ void y(NSearchUserTabPage r0, SearchUsersRes r1) {
            B(r0, r1);
        }

        private static final void z(NSearchUserTabPage r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            NSearchUserTabPage.M(r1).showError();
        }

        public void A(@NotNull final SearchUsersRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, "res");
            super.w(r2, r3, r5);
            final NSearchUserTabPage r4 = this.g;
            com.yy.base.thread.c.b(1, new e3(r4, r2));
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            A((SearchUsersRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r1, int r2) {
            super.u(r1, r2);
            final NSearchUserTabPage r3 = this.g;
            com.yy.base.thread.c.b(1, new f3(r3));
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            A((SearchUsersRes) r1, r2, r4);
        }
    }

    static {
        j = new d(null);
    }

    public NSearchUserTabPage(@Nullable Context r7) {
        super(r7);
        this.g = "";
        com.yy.base.event.kvo.helper.a r8 = new com.yy.base.event.kvo.helper.a(this);
        this.h = r8;
        this.i = kotlin.k.b(NSearchUserTabPage$mSearchService$2.INSTANCE);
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
        KvoPageList<SearchUser> r10 = ((com.yy.hiyo.search.base.b) ServiceManagerProxy.getService(com.yy.hiyo.search.base.b.class)).a().getNUserResultList();
        a r11 = new a(r10, this);
        r11.setHasStableIds(true);
        this.f = r11;
        r3.setAdapter(r11);
        r9.L(true);
        r9.K(true);
        r9.R(new q2(this));
        r9.T(new r2(this));
        r5.setNoDataCallback(new s2(this));
        r5.setRequestCallback(new t2(this));
        r3.addOnScrollListener(new c(this));
        r8.d(r10);
    }

    public NSearchUserTabPage(@Nullable Context r6, @Nullable AttributeSet r7) {
        super(r6, r7);
        this.g = "";
        com.yy.base.event.kvo.helper.a r8 = new com.yy.base.event.kvo.helper.a(this);
        this.h = r8;
        this.i = kotlin.k.b(NSearchUserTabPage$mSearchService$2.INSTANCE);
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
        KvoPageList<SearchUser> r5 = ((com.yy.hiyo.search.base.b) ServiceManagerProxy.getService(com.yy.hiyo.search.base.b.class)).a().getNUserResultList();
        a r12 = new a(r5, this);
        r12.setHasStableIds(true);
        this.f = r12;
        r11.setAdapter(r12);
        r4.L(true);
        r4.K(true);
        r4.R(new q2(this));
        r4.T(new r2(this));
        r2.setNoDataCallback(new s2(this));
        r2.setRequestCallback(new t2(this));
        r11.addOnScrollListener(new c(this));
        r8.d(r5);
    }

    public NSearchUserTabPage(@Nullable Context r5, @Nullable AttributeSet r6, int r7) {
        super(r5, r6, r7);
        this.g = "";
        com.yy.base.event.kvo.helper.a r8 = new com.yy.base.event.kvo.helper.a(this);
        this.h = r8;
        this.i = kotlin.k.b(NSearchUserTabPage$mSearchService$2.INSTANCE);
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
        KvoPageList<SearchUser> r2 = ((com.yy.hiyo.search.base.b) ServiceManagerProxy.getService(com.yy.hiyo.search.base.b.class)).a().getNUserResultList();
        a r3 = new a(r2, this);
        r3.setHasStableIds(true);
        this.f = r3;
        r12.setAdapter(r3);
        r1.L(true);
        r1.K(true);
        r1.R(new q2(this));
        r1.T(new r2(this));
        r14.setNoDataCallback(new s2(this));
        r14.setRequestCallback(new t2(this));
        r12.addOnScrollListener(new c(this));
        r8.d(r2);
    }

    public static /* synthetic */ void A(NSearchUserTabPage r0) {
        H(r0);
    }

    public static /* synthetic */ void B(NSearchUserTabPage r0, int r1) {
        J(r0, r1);
    }

    public static /* synthetic */ void C(NSearchUserTabPage r0, com.scwang.smartrefresh.layout.api.i r1) {
        F(r0, r1);
    }

    public static /* synthetic */ void D(NSearchUserTabPage r0, com.scwang.smartrefresh.layout.api.i r1) {
        E(r0, r1);
    }

    private static final void E(NSearchUserTabPage r2, com.scwang.smartrefresh.layout.api.i r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "it");
        r2.getMSearchService().P5(NSearchType.USER, new b(r2));
    }

    private static final void F(NSearchUserTabPage r1, com.scwang.smartrefresh.layout.api.i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        r1.T();
    }

    private static final void H(NSearchUserTabPage r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.U();
    }

    private static final void J(NSearchUserTabPage r0, int r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.U();
    }

    public static final /* synthetic */ SmartRefreshLayout K(NSearchUserTabPage r0) {
        return r0.d;
    }

    public static final /* synthetic */ String L(NSearchUserTabPage r0) {
        return r0.g;
    }

    public static final /* synthetic */ CommonStatusLayout M(NSearchUserTabPage r0) {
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
        getMSearchService().rg(NSearchType.USER, new g(this));
    }

    private final void U() {
        this.c.showLoading();
        getMSearchService().rg(NSearchType.USER, new h(this));
    }

    private static final void V(NSearchUserTabPage r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.s();
    }

    private final com.yy.hiyo.search.base.b getMSearchService() {
        return (com.yy.hiyo.search.base.b) this.i.getValue();
    }

    public static /* synthetic */ void z(NSearchUserTabPage r0) {
        V(r0);
    }

    @Override // com.yy.hiyo.search.ui.newui.NSearchTabPage
    @NotNull
    public String getTabName() {
        String r0 = com.yy.base.utils.x0.k(R.string.title_search_tab_user);
        Intrinsics.checkNotNullExpressionValue(r0, "getString(R.string.title_search_tab_user)");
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
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "active_search_module_show").p("row_num", String.valueOf(r4.A())).p("business_type", "2"));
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
        getMSearchService().jC(NSearchType.USER, r5, new i(this));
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
        com.yy.base.taskexecutor.u.X(new u2(this), 100);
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
