package com.yy.hiyo.channel.plugins.audiopk.invite.ui.search.page;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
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
import com.yy.hiyo.channel.plugins.audiopk.databinding.o;
import com.yy.hiyo.channel.plugins.audiopk.invite.ui.l;
import com.yy.hiyo.channel.plugins.audiopk.invite.ui.search.viewholder.SearchRoomItemVH;
import com.yy.hiyo.channel.plugins.audiopk.pk.AudioPkReportTrack;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import net.ihago.channel.srv.roompk.SearchChannelRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class SearchRoomsTabPage extends SearchTabPage {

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

    public static final class a implements com.yy.appbase.callback.b<SearchChannelRes> {
        final /* synthetic */ SearchRoomsTabPage a;

        a(SearchRoomsTabPage r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(SearchChannelRes r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            SearchRoomsTabPage.z3(this.a).r();
        }

        public void a(@Nullable SearchChannelRes r1, @NotNull Object... r2) {
            Intrinsics.checkNotNullParameter(r2, "ext");
            SearchRoomsTabPage.z3(this.a).r();
        }
    }

    public /* synthetic */ class b {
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

    public static final class c implements com.yy.appbase.callback.b<SearchChannelRes> {
        final /* synthetic */ SearchRoomsTabPage a;

        c(SearchRoomsTabPage r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(SearchChannelRes r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            SearchRoomsTabPage.z3(this.a).w();
        }

        public void a(@Nullable SearchChannelRes r1, @NotNull Object... r2) {
            Intrinsics.checkNotNullParameter(r2, "ext");
            SearchRoomsTabPage.z3(this.a).w();
        }
    }

    public static final class d implements com.yy.appbase.callback.b<SearchChannelRes> {
        final /* synthetic */ SearchRoomsTabPage a;
        final /* synthetic */ String b;

        d(SearchRoomsTabPage r1, String r2) {
            this.a = r1;
            this.b = r2;
        }

        public static /* synthetic */ void a(SearchRoomsTabPage r0, String r1, View r2) {
            b(r0, r1, r2);
        }

        private static final void b(SearchRoomsTabPage r0, String r1, View r2) {
            Intrinsics.checkNotNullParameter(r0, "this$0");
            Intrinsics.checkNotNullParameter(r1, "$content");
            r0.search(r1);
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(SearchChannelRes r1, Object[] r2) {
            c(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r2, @Nullable String r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            SearchRoomsTabPage.y3(this.a).hideLoading();
            CommonStatusLayout r5 = SearchRoomsTabPage.y3(this.a);
            final SearchRoomsTabPage r6 = this.a;
            final String r7 = this.b;
            r5.showNetErrorTryAgain(new com.yy.hiyo.channel.plugins.audiopk.invite.ui.search.page.c(r6, r7));
        }

        public void c(@Nullable SearchChannelRes r1, @NotNull Object... r2) {
            Intrinsics.checkNotNullParameter(r2, "ext");
            SearchRoomsTabPage.y3(this.a).hideLoading();
        }
    }

    public SearchRoomsTabPage(@NotNull Context r4, @NotNull com.yy.hiyo.channel.plugins.audiopk.service.base.a r5, @NotNull l r6) {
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
        this.h = k.b(new SearchRoomsTabPage$loadingStatus$2(this));
        this.i = k.b(new SearchRoomsTabPage$channelRecyclerView$2(this));
        this.j = k.b(new SearchRoomsTabPage$mRefreshLayout$2(this));
        this.k = k.b(SearchRoomsTabPage$mAdapter$2.INSTANCE);
        this.l = "";
        this.n = k.b(new SearchRoomsTabPage$mBinder$2(this));
        getMAdapter().w(com.yy.hiyo.channel.plugins.audiopk.invite.data.j.class, SearchRoomItemVH.d.a(this.f));
        getChannelRecyclerView().setAdapter(getMAdapter());
        getMRefreshLayout().L(false);
        getMRefreshLayout().R(new com.yy.hiyo.channel.plugins.audiopk.invite.ui.search.page.a(this));
        getMRefreshLayout().T(new com.yy.hiyo.channel.plugins.audiopk.invite.ui.search.page.b(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r10 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r9 = o.c(r10, this, true);
        goto L7
    }

    private final void B3() {
        com.yy.hiyo.channel.plugins.audiopk.service.base.a r0 = this.d;
        r0.Wh(2, r0.Nh().getCurSearchContent(), new c(this));
    }

    private final void C3() {
        if ((getMRefreshLayout().getRefreshHeader() instanceof BallRecyclerHeader) == false) goto L6;
        com.scwang.smartrefresh.layout.api.f r0 = getMRefreshLayout().getRefreshHeader();
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.appbase.ui.BallRecyclerHeader");
        ((BallRecyclerHeader) r0).getView().setBackgroundResource(R.color.transparent);
        return;
    }

    private final void D3() {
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

    private final YYRecyclerView getChannelRecyclerView() {
        return (YYRecyclerView) this.i.getValue();
    }

    private final CommonStatusLayout getLoadingStatus() {
        return (CommonStatusLayout) this.h.getValue();
    }

    private final me.drakeet.multitype.f getMAdapter() {
        return (me.drakeet.multitype.f) this.k.getValue();
    }

    private final com.yy.base.event.kvo.helper.a getMBinder() {
        return (com.yy.base.event.kvo.helper.a) this.n.getValue();
    }

    private final SmartRefreshLayout getMRefreshLayout() {
        return (SmartRefreshLayout) this.j.getValue();
    }

    public static /* synthetic */ void s3(SearchRoomsTabPage r0, i r1) {
        v3(r0, r1);
    }

    public static /* synthetic */ void t3(SearchRoomsTabPage r0, i r1) {
        u3(r0, r1);
    }

    private static final void u3(SearchRoomsTabPage r1, i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        r1.d.Th(2, new a(r1));
    }

    private static final void v3(SearchRoomsTabPage r1, i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        r1.B3();
    }

    public static final /* synthetic */ o w3(SearchRoomsTabPage r0) {
        return r0.g;
    }

    public static final /* synthetic */ CommonStatusLayout y3(SearchRoomsTabPage r0) {
        return r0.getLoadingStatus();
    }

    public static final /* synthetic */ SmartRefreshLayout z3(SearchRoomsTabPage r0) {
        return r0.getMRefreshLayout();
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.invite.ui.search.page.SearchTabPage
    @NotNull
    public String getTabName() {
        String r0 = x0.k(R.string.btn_room);
        Intrinsics.checkNotNullExpressionValue(r0, "getString(R.string.btn_room)");
        return r0;
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.invite.ui.search.page.SearchTabPage, com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        getMBinder().d(this.d.Nh().getRoomSearchResultList());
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
        AudioPkReportTrack.a.j(this.f.B0(), com.yy.appbase.account.b.n());
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.invite.ui.search.page.SearchTabPage
    public void search(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.CONTENT);
        this.l = r4;
        getMRefreshLayout().w();
        getMRefreshLayout().r();
        getLoadingStatus().showLoading();
        this.d.Wh(2, r4, new d(this, r4));
    }

    @KvoMethodAnnotation(name = "hasMore", sourceClass = KvoPageList.class)
    public final void updateHasMore(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "eventIntent");
        getMRefreshLayout().Q(!((Boolean) r3.n(Boolean.FALSE)).booleanValue());
    }

    @KvoMethodAnnotation(name = "datas", sourceClass = KvoPageList.class)
    public final void updateSearchRoomResult(@NotNull com.yy.base.event.kvo.b r5) {
        Intrinsics.checkNotNullParameter(r5, "eventIntent");
        if (r5.i() == false) goto L5;
        return;
    L5:
        com.yy.base.event.kvo.list.a r0 = (com.yy.base.event.kvo.list.a) r5.o();
        if (r0 == null) goto L31;
        getMAdapter().y(r0);
        KvoListHelper.a r1 = KvoListHelper.a(r5);
        KvoListHelper.KvoListChangeType r6 = KvoListHelper.b(r5);
        int r7 = b.a[r6.ordinal()];
        if (r7 != 1) goto L10;
        getMAdapter().notifyItemRangeInserted(r1.a, r1.b);
    L24:
        if (r0.size() != 0) goto L27;
        getLoadingStatus().showNoData(R.string.title_search_result_no_data);
        D3();
        return;
    L27:
        if (getMRefreshLayout().E() == true) goto L29;
        getMRefreshLayout().L(true);
        C3();
    L29:
        getLoadingStatus().hideNoData();
        return;
    L10:
        if (r7 != 2) goto L12;
        getMAdapter().notifyItemRangeChanged(r1.a, r1.b);
        goto L24
    L12:
        if (r7 != 3) goto L14;
        getMAdapter().notifyItemRangeRemoved(r1.a, r1.b);
        goto L24
    L14:
        if (r7 != 4) goto L16;
        getMAdapter().notifyDataSetChanged();
        goto L24
    L16:
        if (r7 != 5) goto L24;
        me.drakeet.multitype.f r8 = getMAdapter();
        int r3 = r1.a;
        r8.notifyItemMoved(r3, r1.b + r3);
        goto L24
    }
}
