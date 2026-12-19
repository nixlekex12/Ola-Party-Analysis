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
import com.yy.hiyo.user.base.data.MyLikeListRes;
import com.yy.hiyo.user.base.data.MyLikeUserInfo;
import com.yy.hiyo.user.base.data.UserModuleData;
import com.yy.hiyo.user.base.profilesource.ProfileReportBean;
import com.yy.weight.image.CircleImageView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class MyLikeListView extends YYRelativeLayout {

    @NotNull
    private final YYRecyclerView a;

    @NotNull
    private final BaseAdapter<MyLikeUserInfo> b;

    @NotNull
    private final CommonStatusLayout c;

    @NotNull
    private final SmartRefreshLayout d;

    @NotNull
    private final com.yy.base.event.kvo.helper.a f;

    public static final class MyLikeListItemHolder extends com.yy.framework.core.ui.recyclerview.a<MyLikeUserInfo> {
        private final YYTextView b;
        private final CircleImageView c;
        private final YYTextView d;
        private final YYTextView f;
        private final YYTextView g;
        private final YYImageView h;

        @Nullable
        private MyLikeUserInfo i;

        public MyLikeListItemHolder(@NotNull View r2) {
            Intrinsics.checkNotNullParameter(r2, "itemView");
            super(r2);
            this.b = (YYTextView) r2.findViewById(R.id.lmlli_name);
            this.c = (CircleImageView) r2.findViewById(R.id.lmlli_logo);
            this.d = (YYTextView) r2.findViewById(R.id.lmlli_age);
            this.f = (YYTextView) r2.findViewById(R.id.lmlli_city);
            this.g = (YYTextView) r2.findViewById(R.id.lmlli_time);
            this.h = (YYImageView) r2.findViewById(R.id.lmlli_sex);
            r2.setOnClickListener(new e(this));
        }

        public static /* synthetic */ void w(MyLikeListItemHolder r0, View r1) {
            x(r0, r1);
        }

        private static final void x(MyLikeListItemHolder r4, View r5) {
            Intrinsics.checkNotNullParameter(r4, "this$0");
            MyLikeUserInfo r6 = r4.i;
            if (r6 != null) goto L5;
            return;
        L5:
            if (r6.uid == com.yy.appbase.account.b.n()) goto L9;
            ProfileReportBean r7 = new ProfileReportBean();
            r7.setUid(Long.valueOf(r6.uid));
            r7.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.C()));
            r7.setSource(0);
            v.r().d(com.yy.hiyo.user.base.e.z, -1, -1, r7);
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "watchme_liked_click").p("opposite_uid", "" + r6.uid));
            return;
        }

        @Override // com.yy.framework.core.ui.recyclerview.a
        public /* bridge */ /* synthetic */ void v(int r1, MyLikeUserInfo r2) {
            y(r1, r2);
        }

        public void y(int r10, @NotNull MyLikeUserInfo r11) {
            Intrinsics.checkNotNullParameter(r11, RemoteMessageConst.DATA);
            this.i = r11;
            View r12 = this.itemView;
            if (r11.time < r11.lastRequestTime) goto L5;
            int r0 = -1563;
        L6:
            r12.setBackgroundColor(r0);
            this.b.setText(r11.nick);
            this.d.setText("" + r11.age);
            YYTextView r13 = this.f;
            if (TextUtils.isEmpty(r11.city) == false) goto L9;
            String r1 = x0.k(y1.b(r11.birthday));
        L10:
            r13.setText(r1);
            com.yy.base.imageloader.g.Q(this.c, r11.avatar);
            YYImageView r14 = this.h;
            if (r11.sex != 1) goto L13;
            int r2 = R.drawable.icon_male_full;
        L14:
            r14.setBackgroundResource(r2);
            long r3 = (System.currentTimeMillis() - r11.time) / ((long) 1000);
            if (r3 > 60) goto L19;
            YYTextView r15 = this.g;
            String r16 = x0.k(R.string.now);
        L17:
            r15.setText(r16);
            return;
        L19:
            if (r3 > 3600) goto L26;
            long r4 = r3 / ((long) 60);
            r15 = this.g;
            if (r4 != 1) goto L23;
            int r17 = R.string.x_min;
        L24:
            r16 = x0.l(r17, new Object[]{Long.valueOf(r4)});
            goto L17
        L23:
            r17 = R.string.x_mins;
            goto L24
        L26:
            if (r3 > 86400) goto L33;
            long r18 = 60;
            long r5 = (r3 / r18) / r18;
            r15 = this.g;
            if (r5 != 1) goto L30;
            int r19 = R.string.x_hour;
        L31:
            r16 = x0.l(r19, new Object[]{Long.valueOf(r5)});
            goto L17
        L30:
            r19 = R.string.x_hours;
            goto L31
        L33:
            if (r3 > 2592000) goto L39;
            long r110 = 60;
            long r6 = ((r3 / ((long) 24)) / r110) / r110;
            r15 = this.g;
            if (r6 != 1) goto L37;
            int r111 = R.string.x_day;
        L38:
            r16 = x0.l(r111, new Object[]{Long.valueOf(r6)});
            goto L17
        L37:
            r111 = R.string.x_days;
            goto L38
        L39:
            long r112 = 60;
            long r7 = (((r3 / ((long) 30)) / ((long) 24)) / r112) / r112;
            r15 = this.g;
            r16 = x0.l(R.string.x_month, new Object[]{Long.valueOf(r7)});
            goto L17
        L13:
            r2 = R.drawable.icon_female_full;
            goto L14
        L9:
            r1 = r11.city;
            goto L10
        L5:
            r0 = -1;
            goto L6
        }
    }

    public static final class a extends BaseAdapter<MyLikeUserInfo> {
        a() {
            super(null, 1, null);
        }

        @Override // com.yy.framework.core.ui.recyclerview.BaseAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
        public long getItemId(int r3) {
            return getItem(r3).uid;
        }
    }

    public static final class b implements com.yy.appbase.callback.b<MyLikeListRes> {
        final /* synthetic */ MyLikeListView a;

        b(MyLikeListView r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(MyLikeListRes r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            MyLikeListView.W(this.a).r();
        }

        public void a(@Nullable MyLikeListRes r1, @NotNull Object... r2) {
            Intrinsics.checkNotNullParameter(r2, "ext");
            MyLikeListView.W(this.a).r();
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

    public static final class d implements com.yy.appbase.callback.b<MyLikeListRes> {
        final /* synthetic */ MyLikeListView a;

        d(MyLikeListView r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(MyLikeListRes r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            MyLikeListView.X(this.a).hideLoading();
            com.yy.base.event.kvo.e r4 = ((g0) ServiceManagerProxy.getService(g0.class)).a();
            Intrinsics.f(r4, "null cannot be cast to non-null type com.yy.hiyo.user.base.data.UserModuleData");
            if (((UserModuleData) r4).myLikeUserList.datas.isEmpty() == false) goto L6;
            MyLikeListView.X(this.a).showError();
            return;
        }

        public void a(@Nullable MyLikeListRes r1, @NotNull Object... r2) {
            Intrinsics.checkNotNullParameter(r2, "ext");
            MyLikeListView.X(this.a).hideLoading();
            com.yy.base.event.kvo.e r3 = ((g0) ServiceManagerProxy.getService(g0.class)).a();
            Intrinsics.f(r3, "null cannot be cast to non-null type com.yy.hiyo.user.base.data.UserModuleData");
            if (((UserModuleData) r3).myLikeUserList.datas.isEmpty() == false) goto L6;
            MyLikeListView.X(this.a).showNoData();
            return;
        }
    }

    public MyLikeListView(@Nullable Context r6) {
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
        r3.y(0, R.layout.layout_my_like_list_item, MyLikeListItemHolder.class);
        r8.setAdapter(r3);
        r2.R(new com.yy.hiyo.im.session.whohasseenme.c(this));
    }

    public MyLikeListView(@Nullable Context r5, @Nullable AttributeSet r6) {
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
        r1.y(0, R.layout.layout_my_like_list_item, MyLikeListItemHolder.class);
        r8.setAdapter(r1);
        r11.R(new com.yy.hiyo.im.session.whohasseenme.c(this));
    }

    public MyLikeListView(@Nullable Context r4, @Nullable AttributeSet r5, int r6) {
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
        r0.y(0, R.layout.layout_my_like_list_item, MyLikeListItemHolder.class);
        r8.setAdapter(r0);
        r11.R(new com.yy.hiyo.im.session.whohasseenme.c(this));
    }

    public static /* synthetic */ void S(MyLikeListView r0) {
        Z(r0);
    }

    public static /* synthetic */ void T(MyLikeListView r0, com.scwang.smartrefresh.layout.api.i r1) {
        V(r0, r1);
    }

    public static /* synthetic */ void U(MyLikeListView r0) {
        c0(r0);
    }

    private static final void V(MyLikeListView r1, com.scwang.smartrefresh.layout.api.i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        ((g0) ServiceManagerProxy.getService(g0.class)).vM(new b(r1));
    }

    public static final /* synthetic */ SmartRefreshLayout W(MyLikeListView r0) {
        return r0.d;
    }

    public static final /* synthetic */ CommonStatusLayout X(MyLikeListView r0) {
        return r0.c;
    }

    private final void Y() {
        com.yy.base.thread.c.f(1, new com.yy.hiyo.im.session.whohasseenme.d(this), 350);
    }

    private static final void Z(MyLikeListView r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        com.yy.base.event.kvo.helper.a r0 = r3.f;
        com.yy.base.event.kvo.e r1 = ((g0) ServiceManagerProxy.getService(g0.class)).a();
        Intrinsics.f(r1, "null cannot be cast to non-null type com.yy.hiyo.user.base.data.UserModuleData");
        r0.d(((UserModuleData) r1).myLikeUserList);
        r3.b0();
    }

    private final void b0() {
        this.c.showLoading();
        ((g0) ServiceManagerProxy.getService(g0.class)).YM(new d(this));
    }

    private static final void c0(MyLikeListView r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.f.a();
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
        com.yy.base.thread.c.f(1, new com.yy.hiyo.im.session.whohasseenme.b(this), 350);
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
        BaseAdapter<MyLikeUserInfo> r7 = this.b;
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
