package com.yy.hiyo.channel.plugins.audiopk.invite.ui.search.page;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.api.i;
import com.yy.appbase.ui.BallRecyclerHeader;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.appbase.ui.widget.status.NoDataStatusLayout;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.event.kvo.list.KvoListHelper;
import com.yy.base.event.kvo.list.KvoPageList;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.recyclerview.BaseAdapter;
import com.yy.hiyo.channel.plugins.audiopk.databinding.o;
import com.yy.hiyo.channel.plugins.audiopk.invite.data.k;
import com.yy.hiyo.channel.plugins.audiopk.invite.ui.l;
import com.yy.hiyo.channel.plugins.audiopk.invite.ui.search.viewholder.SearchUserItemVH;
import com.yy.hiyo.channel.plugins.audiopk.pk.AudioPkReportTrack;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.roompk.SearchUserRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class SearchUserTabPage extends SearchTabPage {

    @NotNull
    private final com.yy.hiyo.channel.plugins.audiopk.service.base.a d;

    @NotNull
    private final l f;

    @NotNull
    private final o g;

    @NotNull
    private final j h;

    @NotNull
    private final j i;

    @NotNull
    private final j j;

    @NotNull
    private final j k;

    @NotNull
    private String l;
    private boolean m;

    @NotNull
    private final j n;

    public static final class a implements com.yy.appbase.callback.b<SearchUserRes> {
        final /* synthetic */ SearchUserTabPage a;

        a(SearchUserTabPage r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(SearchUserRes r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            SearchUserTabPage.B3(this.a).r();
        }

        public void a(@Nullable SearchUserRes r1, @NotNull Object... r2) {
            Intrinsics.checkNotNullParameter(r2, "ext");
            SearchUserTabPage.B3(this.a).r();
        }
    }

    public static class b extends BaseAdapter<k> {

        @NotNull
        private final l l;

        public b(@NotNull l r3) {
            Intrinsics.checkNotNullParameter(r3, "listener");
            super(null, 1, null);
            this.l = r3;
        }

        @Override // com.yy.framework.core.ui.recyclerview.BaseAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
        public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(ViewGroup r1, int r2) {
            return u(r1, r2);
        }

        @Override // com.yy.framework.core.ui.recyclerview.BaseAdapter
        @NotNull
        public com.yy.framework.core.ui.recyclerview.a<k> u(@NotNull ViewGroup r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "parent");
            com.yy.framework.core.ui.recyclerview.a<k> r4 = super.u(r2, r3);
            if ((r4 instanceof SearchUserItemVH) == false) goto L5;
            ((SearchUserItemVH) r4).y(this.l);
        L5:
            return r4;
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

    public static final class d implements com.yy.appbase.callback.b<SearchUserRes> {
        final /* synthetic */ SearchUserTabPage a;

        d(SearchUserTabPage r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(SearchUserRes r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            SearchUserTabPage.B3(this.a).w();
        }

        public void a(@Nullable SearchUserRes r1, @NotNull Object... r2) {
            Intrinsics.checkNotNullParameter(r2, "ext");
            SearchUserTabPage.B3(this.a).w();
        }
    }

    public static final class e implements com.yy.appbase.callback.b<SearchUserRes> {
        final /* synthetic */ SearchUserTabPage a;
        final /* synthetic */ String b;

        e(SearchUserTabPage r1, String r2) {
            this.a = r1;
            this.b = r2;
        }

        public static /* synthetic */ void a(SearchUserTabPage r0, String r1, View r2) {
            b(r0, r1, r2);
        }

        private static final void b(SearchUserTabPage r0, String r1, View r2) {
            Intrinsics.checkNotNullParameter(r0, "this$0");
            Intrinsics.checkNotNullParameter(r1, "$content");
            r0.search(r1);
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(SearchUserRes r1, Object[] r2) {
            c(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r2, @Nullable String r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            SearchUserTabPage.z3(this.a).hideLoading();
            CommonStatusLayout r5 = SearchUserTabPage.z3(this.a);
            final SearchUserTabPage r6 = this.a;
            final String r7 = this.b;
            r5.showNetErrorTryAgain(new f(r6, r7));
        }

        public void c(@Nullable SearchUserRes r1, @NotNull Object... r2) {
            Intrinsics.checkNotNullParameter(r2, "ext");
            SearchUserTabPage.z3(this.a).hideLoading();
        }
    }

    public SearchUserTabPage(@NotNull Context r4, @NotNull com.yy.hiyo.channel.plugins.audiopk.service.base.a r5, @NotNull l r6) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "searchService");
        Intrinsics.checkNotNullParameter(r6, "listener");
        super(r4);
        this.d = r5;
        this.f = r6;
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r8 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");     // Catch: Exception -> L5
        o r9 = o.c(r8, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(this, Lay…tTabPageBinding::inflate)");
        this.g = r9;
        this.h = kotlin.k.b(new SearchUserTabPage$usersRecyclerView$2(this));
        this.i = kotlin.k.b(new SearchUserTabPage$mRefreshLayout$2(this));
        this.j = kotlin.k.b(new SearchUserTabPage$loadingStatus$2(this));
        j r10 = kotlin.k.b(new SearchUserTabPage$mAdapter$2(this));
        ((SearchUserTabPage$mAdapter$2.a) r10.getValue()).setHasStableIds(true);
        this.k = r10;
        this.l = "";
        this.n = kotlin.k.b(new SearchUserTabPage$mBinder$2(this));
        getMAdapter().y(0, R.layout.layout_pk_search_list_item_user, SearchUserItemVH.class);
        getUsersRecyclerView().setAdapter(getMAdapter());
        getMRefreshLayout().L(false);
        getMRefreshLayout().R(new com.yy.hiyo.channel.plugins.audiopk.invite.ui.search.page.d(this));
        getMRefreshLayout().T(new com.yy.hiyo.channel.plugins.audiopk.invite.ui.search.page.e(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r11 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r11, "from(context)");
        r9 = o.c(r11, this, true);
        goto L7
    }

    public static final /* synthetic */ SmartRefreshLayout B3(SearchUserTabPage r0) {
        return r0.getMRefreshLayout();
    }

    private final void C3() {
        com.yy.hiyo.channel.plugins.audiopk.service.base.a r0 = this.d;
        r0.Wh(1, r0.Nh().getCurSearchContent(), new d(this));
    }

    private final void D3() {
        if ((getMRefreshLayout().getRefreshHeader() instanceof BallRecyclerHeader) == false) goto L6;
        com.scwang.smartrefresh.layout.api.f r0 = getMRefreshLayout().getRefreshHeader();
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.appbase.ui.BallRecyclerHeader");
        ((BallRecyclerHeader) r0).getView().setBackgroundResource(R.color.transparent);
        return;
    }

    private final void H3() {
        if (this.m == false) goto L5;
        return;
    L5:
        this.m = true;
        NoDataStatusLayout r0 = getLoadingStatus().getNoDataStatusLayout();
        if (r0 == null) goto L12;
        View r1 = r0.getRootView();
        if (r1 == null) goto L10;
        r1.setBackgroundResource(R.color.transparent);
    L10:
        r0.setStatusIcon(R.drawable.default_no_data_black);
        r0.setStatusTextColor(R.color.color_40ffffff);
        return;
    }

    private final CommonStatusLayout getLoadingStatus() {
        return (CommonStatusLayout) this.j.getValue();
    }

    private final SearchUserTabPage$mAdapter$2.a getMAdapter() {
        return (SearchUserTabPage$mAdapter$2.a) this.k.getValue();
    }

    private final com.yy.base.event.kvo.helper.a getMBinder() {
        return (com.yy.base.event.kvo.helper.a) this.n.getValue();
    }

    private final SmartRefreshLayout getMRefreshLayout() {
        return (SmartRefreshLayout) this.i.getValue();
    }

    private final YYRecyclerView getUsersRecyclerView() {
        return (YYRecyclerView) this.h.getValue();
    }

    public static /* synthetic */ void s3(SearchUserTabPage r0, i r1) {
        u3(r0, r1);
    }

    public static /* synthetic */ void t3(SearchUserTabPage r0, i r1) {
        v3(r0, r1);
    }

    private static final void u3(SearchUserTabPage r1, i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        r1.d.Th(1, new a(r1));
    }

    private static final void v3(SearchUserTabPage r1, i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        r1.C3();
    }

    public static final /* synthetic */ o w3(SearchUserTabPage r0) {
        return r0.g;
    }

    public static final /* synthetic */ l y3(SearchUserTabPage r0) {
        return r0.f;
    }

    public static final /* synthetic */ CommonStatusLayout z3(SearchUserTabPage r0) {
        return r0.getLoadingStatus();
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.invite.ui.search.page.SearchTabPage
    @NotNull
    public String getTabName() {
        String r0 = x0.k(R.string.title_search_tab_user);
        Intrinsics.checkNotNullExpressionValue(r0, "getString(R.string.title_search_tab_user)");
        return r0;
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.invite.ui.search.page.SearchTabPage, com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        getMBinder().d(this.d.Nh().getUserSearchResultList());
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getMBinder().a();
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.invite.ui.search.page.SearchTabPage
    public void r3(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.CONTENT);
        if (Intrinsics.c(this.l, r4) == true) goto L5;
        search(r4);
    L5:
        AudioPkReportTrack.a.o(this.f.B0(), com.yy.appbase.account.b.n());
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.invite.ui.search.page.SearchTabPage
    public void search(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.CONTENT);
        this.l = r4;
        getMRefreshLayout().w();
        getMRefreshLayout().r();
        getLoadingStatus().showLoading();
        this.d.Wh(1, r4, new e(this, r4));
    }

    @KvoMethodAnnotation(name = "hasMore", sourceClass = KvoPageList.class)
    public final void updateHasMore(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "eventIntent");
        getMRefreshLayout().Q(!((Boolean) r3.n(Boolean.FALSE)).booleanValue());
    }

    @KvoMethodAnnotation(name = "datas", sourceClass = KvoPageList.class)
    public final void updateSearchUserResult(@NotNull com.yy.base.event.kvo.b r5) {
        Intrinsics.checkNotNullParameter(r5, "eventIntent");
        if (r5.i() == false) goto L5;
        return;
    L5:
        com.yy.base.event.kvo.list.a r0 = (com.yy.base.event.kvo.list.a) r5.o();
        if (r0 == null) goto L31;
        KvoListHelper.a r1 = KvoListHelper.a(r5);
        KvoListHelper.KvoListChangeType r6 = KvoListHelper.b(r5);
        int r7 = c.a[r6.ordinal()];
        if (r7 != 1) goto L10;
        getMAdapter().r(r0, r1.a, r1.b);
    L24:
        if (r0.size() != 0) goto L27;
        getLoadingStatus().showNoData(R.string.title_search_result_no_data);
        H3();
        return;
    L27:
        if (getMRefreshLayout().E() == true) goto L29;
        getMRefreshLayout().L(true);
        D3();
    L29:
        getLoadingStatus().hideNoData();
        return;
    L10:
        if (r7 != 2) goto L12;
        getMAdapter().B(r0, r1.a, r1.b);
        goto L24
    L12:
        if (r7 != 3) goto L14;
        getMAdapter().A(r0, r1.a, r1.b);
        goto L24
    L14:
        if (r7 != 4) goto L16;
        getMAdapter().z(r0);
        goto L24
    L16:
        if (r7 != 5) goto L24;
        SearchUserTabPage$mAdapter$2.a r8 = getMAdapter();
        int r2 = r1.a;
        r8.s(r0, r2, r2);
        goto L24
    }
}
