package com.yy.hiyo.im.session.whohasseenme;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.event.kvo.list.KvoListHelper;
import com.yy.base.event.kvo.list.KvoPageList;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.base.utils.y1;
import com.yy.framework.core.ui.recyclerview.BaseAdapter;
import com.yy.framework.core.v;
import com.yy.hiyo.user.base.data.UserModuleData;
import com.yy.hiyo.user.base.profilesource.ProfileReportBean;
import com.yy.weight.image.CircleImageView;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.base.api.accessrecords.AccessInfo;
import net.ihago.base.api.accessrecords.EPage;
import net.ihago.base.api.accessrecords.GetUserHomePageAccessRecordsRsp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class MyVisitListView extends YYRelativeLayout {

    @NotNull
    private final YYRecyclerView a;

    @NotNull
    private final BaseAdapter<AccessInfo> b;

    @NotNull
    private final CommonStatusLayout c;

    @NotNull
    private final SmartRefreshLayout d;

    @NotNull
    private final com.yy.base.event.kvo.helper.a f;

    public static final class MyVisitListItemHolder extends com.yy.framework.core.ui.recyclerview.a<AccessInfo> {
        private final YYTextView b;
        private final CircleImageView c;
        private final YYTextView d;
        private final YYTextView f;
        private final YYTextView g;
        private final YYTextView h;
        private final YYImageView i;

        @Nullable
        private AccessInfo j;
        private int k;

        @NotNull
        private final com.yy.base.event.kvo.helper.a l;

        @NotNull
        private final UserModuleData m;

        public MyVisitListItemHolder(@NotNull View r2) {
            Intrinsics.checkNotNullParameter(r2, "itemView");
            super(r2);
            this.b = (YYTextView) r2.findViewById(R.id.lmlli_name);
            this.c = (CircleImageView) r2.findViewById(R.id.lmlli_logo);
            this.d = (YYTextView) r2.findViewById(R.id.lmlli_age);
            this.f = (YYTextView) r2.findViewById(R.id.lmlli_city);
            this.g = (YYTextView) r2.findViewById(R.id.lmlli_time);
            this.h = (YYTextView) r2.findViewById(R.id.lmlli_from);
            this.i = (YYImageView) r2.findViewById(R.id.lmlli_sex);
            this.k = -1;
            r2.setOnClickListener(new i(this));
            this.l = new com.yy.base.event.kvo.helper.a(this);
            com.yy.base.event.kvo.e r3 = ((g0) ServiceManagerProxy.getService(g0.class)).a();
            Intrinsics.f(r3, "null cannot be cast to non-null type com.yy.hiyo.user.base.data.UserModuleData");
            this.m = (UserModuleData) r3;
        }

        private final String A(int r2) {
            if (r2 != EPage.kEPageSocial.getValue()) goto L6;
            int r3 = R.string.tips_who_has_seen_me_access_from_social;
        L18:
            String r4 = x0.k(r3);
            Intrinsics.checkNotNullExpressionValue(r4, "getString(resId)");
            return r4;
        L6:
            if (r2 != EPage.kEPageAddress.getValue()) goto L9;
            r3 = R.string.tips_who_has_seen_me_access_from_address;
            goto L18
        L9:
            if (r2 != EPage.kEPageGame.getValue()) goto L12;
            r3 = R.string.tips_who_has_seen_me_access_from_game;
            goto L18
        L12:
            if (r2 != EPage.kEPageSearch.getValue()) goto L15;
            r3 = R.string.tips_who_has_seen_me_access_from_search;
            goto L18
        L15:
            if (r2 != EPage.kEPageChannel.getValue()) goto L17;
            r3 = R.string.tips_who_has_seen_me_access_from_channel;
            goto L18
        L17:
            r3 = R.string.tips_who_has_seen_me_access_from_other;
            goto L18
        }

        private final void B() {
            com.yy.base.thread.c.e(2, new k(this));
        }

        private static final void C(MyVisitListItemHolder r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            r1.l.d(r1.m);
        }

        private static final void D(MyVisitListItemHolder r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            r1.l.a();
        }

        public static /* synthetic */ void w(MyVisitListItemHolder r0) {
            D(r0);
        }

        public static /* synthetic */ void x(MyVisitListItemHolder r0, View r1) {
            z(r0, r1);
        }

        public static /* synthetic */ void y(MyVisitListItemHolder r0) {
            C(r0);
        }

        private static final void z(MyVisitListItemHolder r4, View r5) {
            Intrinsics.checkNotNullParameter(r4, "this$0");
            AccessInfo r6 = r4.j;
            if (r6 == null) goto L11;
            Long r7 = r6.user.uid;
            long r0 = com.yy.appbase.account.b.n();
            if (r7 != null) goto L8;
        L9:
            ProfileReportBean r8 = new ProfileReportBean();
            r8.setUid(r6.user.uid);
            r8.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.C()));
            r8.setSource(0);
            v.r().d(com.yy.hiyo.user.base.e.z, -1, -1, r8);
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "watchme_visited_click").p("opposite_uid", "" + r6.user.uid));
            return;
        L8:
            if (r7.longValue() != r0) goto L9;
            return;
        }

        public void E(int r11, @NotNull AccessInfo r12) {
            Intrinsics.checkNotNullParameter(r12, RemoteMessageConst.DATA);
            this.j = r12;
            this.k = r11;
            this.b.setText(r12.user.nick);
            this.d.setText("" + com.yy.base.utils.m.e(r12.user.birthday));
            YYTextView r13 = this.f;
            if (TextUtils.isEmpty(r12.user.hometown) == false) goto L5;
            String r0 = x0.k(y1.b(r12.user.birthday));
        L6:
            r13.setText(r0);
            com.yy.base.imageloader.g.Q(this.c, r12.user.avatar);
            YYImageView r14 = this.i;
            Long r1 = r12.user.sex;
            if (r1 != null) goto L10;
        L12:
            int r2 = R.drawable.icon_female_full;
        L13:
            r14.setBackgroundResource(r2);
            long r3 = System.currentTimeMillis() / ((long) 1000);
            Long r15 = r12.access_time;
            Intrinsics.checkNotNullExpressionValue(r15, "data.access_time");
            long r4 = r3 - r15.longValue();
            if (r4 > 60) goto L17;
            this.g.setText(x0.k(R.string.now));
        L39:
            this.h.setText(A(r12.getPageValue()));
            B();
            return;
        L17:
            if (r4 > 3600) goto L25;
            long r5 = r4 / ((long) 60);
            YYTextView r6 = this.g;
            if (r5 != 1) goto L21;
            int r7 = R.string.x_min;
        L22:
            String r16 = x0.l(r7, new Object[]{Long.valueOf(r5)});
        L23:
            r6.setText(r16);
            goto L39
        L21:
            r7 = R.string.x_mins;
            goto L22
        L25:
            if (r4 > 86400) goto L32;
            long r8 = 60;
            long r9 = (r4 / r8) / r8;
            r6 = this.g;
            if (r9 != 1) goto L29;
            int r10 = R.string.x_hour;
        L30:
            r16 = x0.l(r10, new Object[]{Long.valueOf(r9)});
            goto L23
        L29:
            r10 = R.string.x_hours;
            goto L30
        L32:
            if (r4 > 2592000) goto L38;
            long r17 = 60;
            long r18 = ((r4 / ((long) 24)) / r17) / r17;
            r6 = this.g;
            if (r18 != 1) goto L36;
            int r19 = R.string.x_day;
        L37:
            r16 = x0.l(r19, new Object[]{Long.valueOf(r18)});
            goto L23
        L36:
            r19 = R.string.x_days;
            goto L37
        L38:
            long r20 = 60;
            this.g.setText(x0.l(R.string.x_month, new Object[]{Long.valueOf((((r4 / ((long) 30)) / ((long) 24)) / r20) / r20)}));
            goto L39
        L10:
            if (r1.longValue() != 1) goto L12;
            r2 = R.drawable.icon_male_full;
            goto L13
        L5:
            r0 = r12.user.hometown;
            goto L6
        }

        @KvoMethodAnnotation(name = "unreadCount", sourceClass = UserModuleData.class, thread = 1)
        public final void onLastRequestTime(@NotNull com.yy.base.event.kvo.b r4) {
            Intrinsics.checkNotNullParameter(r4, "eventIntent");
            if (this.j == null) goto L10;
            View r0 = this.itemView;
            if (this.k > (((Number) r4.n(0)).intValue() - 1)) goto L7;
            int r5 = -1563;
        L8:
            r0.setBackgroundColor(r5);
            return;
        L7:
            r5 = -1;
            goto L8
        }

        @Override // com.yy.framework.core.ui.recyclerview.a
        public void u() {
            com.yy.base.thread.c.e(2, new j(this));
        }

        @Override // com.yy.framework.core.ui.recyclerview.a
        public /* bridge */ /* synthetic */ void v(int r1, AccessInfo r2) {
            E(r1, r2);
        }
    }

    public static final class a extends BaseAdapter<AccessInfo> {
        a() {
            super(null, 1, null);
        }

        @Override // com.yy.framework.core.ui.recyclerview.BaseAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
        public long getItemId(int r3) {
            Long r4 = getItem(r3).user.uid;
            Intrinsics.checkNotNullExpressionValue(r4, "getItem(position).user.uid");
            return r4.longValue();
        }
    }

    public static final class b implements com.yy.appbase.callback.b<GetUserHomePageAccessRecordsRsp> {
        final /* synthetic */ MyVisitListView a;

        b(MyVisitListView r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(GetUserHomePageAccessRecordsRsp r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            MyVisitListView.W(this.a).r();
        }

        public void a(@Nullable GetUserHomePageAccessRecordsRsp r1, @NotNull Object... r2) {
            Intrinsics.checkNotNullParameter(r2, "ext");
            MyVisitListView.W(this.a).r();
        }
    }

    public /* synthetic */ class c {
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

    public static final class d implements com.yy.appbase.callback.b<GetUserHomePageAccessRecordsRsp> {
        final /* synthetic */ MyVisitListView a;

        d(MyVisitListView r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(GetUserHomePageAccessRecordsRsp r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            com.yy.base.event.kvo.e r4 = ((g0) ServiceManagerProxy.getService(g0.class)).a();
            Intrinsics.f(r4, "null cannot be cast to non-null type com.yy.hiyo.user.base.data.UserModuleData");
            if (((UserModuleData) r4).myVisitUserList.datas.isEmpty() == false) goto L6;
            MyVisitListView.X(this.a).showError();
            return;
        }

        public void a(@Nullable GetUserHomePageAccessRecordsRsp r1, @NotNull Object... r2) {
            Intrinsics.checkNotNullParameter(r2, "ext");
            com.yy.base.event.kvo.e r3 = ((g0) ServiceManagerProxy.getService(g0.class)).a();
            Intrinsics.f(r3, "null cannot be cast to non-null type com.yy.hiyo.user.base.data.UserModuleData");
            if (((UserModuleData) r3).myVisitUserList.datas.isEmpty() == false) goto L6;
            MyVisitListView.X(this.a).showNoData();
            return;
        }
    }

    public MyVisitListView(@Nullable Context r6) {
        super(r6);
        this.f = new com.yy.base.event.kvo.helper.a(this);
        View.inflate(getContext(), R.layout.layout_my_like_list, this);
        View r7 = findViewById(R.id.lmll_list);
        Intrinsics.checkNotNullExpressionValue(r7, "findViewById(R.id.lmll_list)");
        YYRecyclerView r8 = (YYRecyclerView) r7;
        this.a = r8;
        View r0 = findViewById(R.id.lmll_status);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById(R.id.lmll_status)");
        this.c = (CommonStatusLayout) r0;
        View r1 = findViewById(R.id.lmll_refresh_layout);
        Intrinsics.checkNotNullExpressionValue(r1, "findViewById(R.id.lmll_refresh_layout)");
        SmartRefreshLayout r2 = (SmartRefreshLayout) r1;
        this.d = r2;
        r2.L(false);
        a r3 = new a();
        this.b = r3;
        r3.setHasStableIds(true);
        r3.y(0, R.layout.layout_my_visit_list_item, MyVisitListItemHolder.class);
        r8.setAdapter(r3);
        r2.R(new g(this));
    }

    public MyVisitListView(@Nullable Context r5, @Nullable AttributeSet r6) {
        super(r5, r6);
        this.f = new com.yy.base.event.kvo.helper.a(this);
        View.inflate(getContext(), R.layout.layout_my_like_list, this);
        View r7 = findViewById(R.id.lmll_list);
        Intrinsics.checkNotNullExpressionValue(r7, "findViewById(R.id.lmll_list)");
        YYRecyclerView r8 = (YYRecyclerView) r7;
        this.a = r8;
        View r9 = findViewById(R.id.lmll_status);
        Intrinsics.checkNotNullExpressionValue(r9, "findViewById(R.id.lmll_status)");
        this.c = (CommonStatusLayout) r9;
        View r10 = findViewById(R.id.lmll_refresh_layout);
        Intrinsics.checkNotNullExpressionValue(r10, "findViewById(R.id.lmll_refresh_layout)");
        SmartRefreshLayout r11 = (SmartRefreshLayout) r10;
        this.d = r11;
        r11.L(false);
        a r1 = new a();
        this.b = r1;
        r1.setHasStableIds(true);
        r1.y(0, R.layout.layout_my_visit_list_item, MyVisitListItemHolder.class);
        r8.setAdapter(r1);
        r11.R(new g(this));
    }

    public MyVisitListView(@Nullable Context r4, @Nullable AttributeSet r5, int r6) {
        super(r4, r5, r6);
        this.f = new com.yy.base.event.kvo.helper.a(this);
        View.inflate(getContext(), R.layout.layout_my_like_list, this);
        View r7 = findViewById(R.id.lmll_list);
        Intrinsics.checkNotNullExpressionValue(r7, "findViewById(R.id.lmll_list)");
        YYRecyclerView r8 = (YYRecyclerView) r7;
        this.a = r8;
        View r9 = findViewById(R.id.lmll_status);
        Intrinsics.checkNotNullExpressionValue(r9, "findViewById(R.id.lmll_status)");
        this.c = (CommonStatusLayout) r9;
        View r10 = findViewById(R.id.lmll_refresh_layout);
        Intrinsics.checkNotNullExpressionValue(r10, "findViewById(R.id.lmll_refresh_layout)");
        SmartRefreshLayout r11 = (SmartRefreshLayout) r10;
        this.d = r11;
        r11.L(false);
        a r0 = new a();
        this.b = r0;
        r0.setHasStableIds(true);
        r0.y(0, R.layout.layout_my_visit_list_item, MyVisitListItemHolder.class);
        r8.setAdapter(r0);
        r11.R(new g(this));
    }

    public static /* synthetic */ void S(MyVisitListView r0, com.scwang.smartrefresh.layout.api.i r1) {
        V(r0, r1);
    }

    public static /* synthetic */ void T(MyVisitListView r0) {
        Z(r0);
    }

    public static /* synthetic */ void U(MyVisitListView r0) {
        c0(r0);
    }

    private static final void V(MyVisitListView r1, com.scwang.smartrefresh.layout.api.i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        ((g0) ServiceManagerProxy.getService(g0.class)).kp(new b(r1));
    }

    public static final /* synthetic */ SmartRefreshLayout W(MyVisitListView r0) {
        return r0.d;
    }

    public static final /* synthetic */ CommonStatusLayout X(MyVisitListView r0) {
        return r0.c;
    }

    private final void Y() {
        com.yy.base.thread.c.f(1, new h(this), 350);
    }

    private static final void Z(MyVisitListView r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        com.yy.base.event.kvo.helper.a r0 = r3.f;
        com.yy.base.event.kvo.e r1 = ((g0) ServiceManagerProxy.getService(g0.class)).a();
        Intrinsics.f(r1, "null cannot be cast to non-null type com.yy.hiyo.user.base.data.UserModuleData");
        r0.d(((UserModuleData) r1).myVisitUserList);
        r3.b0();
    }

    private final void b0() {
        this.c.showLoading();
        ((g0) ServiceManagerProxy.getService(g0.class)).gH(new d(this));
    }

    private static final void c0(MyVisitListView r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.f.a();
        ((g0) ServiceManagerProxy.getService(g0.class)).q4();
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        Y();
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.yy.base.thread.c.f(1, new f(this), 350);
    }

    @KvoMethodAnnotation(name = "datas", sourceClass = KvoPageList.class)
    public final void onList(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "eventIntent");
        com.yy.base.event.kvo.list.a r0 = (com.yy.base.event.kvo.list.a) r4.o();
        if (r0 == null) goto L24;
        KvoListHelper.a r1 = KvoListHelper.a(r4);
        KvoListHelper.KvoListChangeType r5 = KvoListHelper.b(r4);
        int r6 = c.a[r5.ordinal()];
        if (r6 != 1) goto L7;
        this.b.r(r0, r1.a, r1.b);
    L21:
        if (r0.isEmpty() == true) goto L25;
        this.c.hideLoading();
        this.c.hideNoData();
        this.c.hideError();
        return;
    L25:
        return;
    L7:
        if (r6 != 2) goto L9;
        this.b.B(r0, r1.a, r1.b);
        goto L21
    L9:
        if (r6 != 3) goto L11;
        this.b.A(r0, r1.a, r1.b);
        goto L21
    L11:
        if (r6 != 4) goto L13;
        this.b.z(r0);
        goto L21
    L13:
        if (r6 != 5) goto L21;
        BaseAdapter<AccessInfo> r7 = this.b;
        int r2 = r1.a;
        r7.s(r0, r2, r2);
        goto L21
    }

    @KvoMethodAnnotation(name = "hasMore", sourceClass = KvoPageList.class)
    public final void updateHasMore(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "eventIntent");
        this.d.Q(!((Boolean) r3.n(Boolean.FALSE)).booleanValue());
    }
}
