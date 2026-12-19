package com.hago.android.discover.modules.square.page;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import com.hago.android.discover.DiscoverTabScene;
import com.hago.android.discover.data.DiscoverModuleData;
import com.hago.android.discover.data.DiscoverRankListType;
import com.hago.android.discover.databinding.t;
import com.hago.android.discover.modules.party.DiscoverPartyVH;
import com.hago.android.discover.o;
import com.hago.android.discover.q;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.event.kvo.list.KvoListHelper;
import com.yy.base.event.kvo.list.KvoPageList;
import com.yy.base.utils.x0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@SourceDebugExtension
public final class PartyMasterPage extends CommonStatusLayout implements e {

    @NotNull
    private final String a;

    @NotNull
    private final t b;

    @NotNull
    private final DiscoverModuleData c;

    @NotNull
    private final com.yy.base.event.kvo.list.a<com.hago.android.discover.data.g> d;

    @NotNull
    private final me.drakeet.multitype.f f;

    @NotNull
    private final com.yy.base.event.kvo.helper.a g;
    private long h;

    @NotNull
    private final DiscoverRankListType i;

    @NotNull
    private final PartyMasterPage j;

    @NotNull
    private final String k;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[KvoListHelper.KvoListChangeType.values().length];
            r0[KvoListHelper.KvoListChangeType.KvoEventArg_Type_Reload.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L9:
            r0[KvoListHelper.KvoListChangeType.KvoEventArg_Type_Insert.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L5:
            a = r0;
        }
    }

    public PartyMasterPage(@NotNull Context r4) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4);
        this.a = "PartyMasterPage";
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r1 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        t r6 = t.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r6, "bindingInflate(this, PageMasterBinding::inflate)");
        this.b = r6;
        DiscoverModuleData r7 = ((q) ServiceManagerProxy.getService(q.class)).M();
        this.c = r7;
        com.yy.base.event.kvo.list.a<com.hago.android.discover.data.g> r8 = r7.getPartyMasterList().datas;
        Intrinsics.checkNotNullExpressionValue(r8, "moduleData.partyMasterList.datas");
        this.d = r8;
        this.f = new me.drakeet.multitype.f();
        this.g = new com.yy.base.event.kvo.helper.a(this);
        setOnStatusClickListener(new k(this));
        Ac();
        this.i = DiscoverRankListType.PARTY;
        this.j = this;
        String r9 = x0.k(R.string.title_master_square_party);
        Intrinsics.checkNotNullExpressionValue(r9, "getString(R.string.title_master_square_party)");
        this.k = r9;
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r10 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r6 = t.b(r10, this);
        goto L7
    }

    private final void Ac() {
        this.b.c.T(new l(this));
        this.b.c.R(new m(this));
        this.b.c.L(true);
        this.b.c.K(false);
        this.b.c.J(true);
        this.b.b.setLayoutManager(new GridLayoutManager(getContext(), 2));
        this.b.b.addItemDecoration(new j());
        this.b.b.setAdapter(this.f);
        this.f.w(com.hago.android.discover.data.g.class, DiscoverPartyVH.k.a(DiscoverTabScene.MASTER_SQUARE));
        uc();
    }

    private static final void Bc(PartyMasterPage r1, com.scwang.smartrefresh.layout.api.i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        r1.i();
    }

    private static final void Cc(PartyMasterPage r1, com.scwang.smartrefresh.layout.api.i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        r1.h();
    }

    private final void Ec() {
        if (this.d.isEmpty() == true) goto L5;
        return;
    L5:
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == false) goto L7;
        showNoData(R.string.tips_master_square_no_data);
        return;
    L7:
        showNetworkError();
    }

    public static /* synthetic */ void gc(PartyMasterPage r0, com.scwang.smartrefresh.layout.api.i r1) {
        Cc(r0, r1);
    }

    public static /* synthetic */ void hc(PartyMasterPage r0) {
        wc(r0);
    }

    public static /* synthetic */ void jc(PartyMasterPage r0, View r1) {
        mc(r0, r1);
    }

    public static /* synthetic */ void lc(PartyMasterPage r0, com.scwang.smartrefresh.layout.api.i r1) {
        Bc(r0, r1);
    }

    private static final void mc(PartyMasterPage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.xc();
    }

    public static final /* synthetic */ t pc(PartyMasterPage r0) {
        return r0.b;
    }

    public static final /* synthetic */ void qc(PartyMasterPage r0) {
        r0.Ec();
    }

    private final boolean uc() {
        return post(new n(this));
    }

    private static final void wc(PartyMasterPage r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.xc();
        r2.f.y(r2.d);
        r2.g.d(r2.c.getPartyMasterList());
    }

    private final void xc() {
        showLoading();
        ((q) ServiceManagerProxy.getService(q.class)).z8(new PartyMasterPage$requestPartyMasters$1(this), new PartyMasterPage$requestPartyMasters$2(this));
    }

    @Override // com.hago.android.discover.modules.square.page.e
    public /* bridge */ /* synthetic */ View getPage() {
        return getPage();
    }

    @Override // com.hago.android.discover.modules.square.page.e
    @NotNull
    public PartyMasterPage getPage() {
        return this.j;
    }

    @Override // com.hago.android.discover.modules.square.page.e
    @NotNull
    public String getTitle() {
        return this.k;
    }

    @Override // com.hago.android.discover.modules.square.page.e
    @NotNull
    public DiscoverRankListType getType() {
        return this.i;
    }

    @Override // com.yy.appbase.ui.widget.status.CommonStatusLayout, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void h() {
        ((q) ServiceManagerProxy.getService(q.class)).Rd(new PartyMasterPage$onLoadMore$1(this), new PartyMasterPage$onLoadMore$2(this));
    }

    public void i() {
        ((q) ServiceManagerProxy.getService(q.class)).z8(new PartyMasterPage$onRefresh$1(this), new PartyMasterPage$onRefresh$2(this));
    }

    @Override // com.yy.appbase.ui.widget.status.CommonStatusLayout, com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.g.a();
    }

    @KvoMethodAnnotation(name = "hasMore", sourceClass = KvoPageList.class)
    public final void onHasMorePartyMasterUpdate(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "eventIntent");
        SmartRefreshLayout r0 = this.b.c;
        Object r4 = r3.n(Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(r4, "eventIntent.caseNewValue(false)");
        r0.K(((Boolean) r4).booleanValue());
    }

    @Override // com.hago.android.discover.modules.square.page.e
    public void onHide() {
        o.a.m(2, System.currentTimeMillis() - this.h);
        this.h = 0;
    }

    @KvoMethodAnnotation(name = "datas", sourceClass = KvoPageList.class)
    @SuppressLint({"NotifyDataSetChanged"})
    public final void onPartyMasterListUpdate(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "eventIntent");
        if (r3.i() == false) goto L5;
        return;
    L5:
        KvoListHelper.a r0 = KvoListHelper.a(r3);
        KvoListHelper.KvoListChangeType r4 = KvoListHelper.b(r3);
        int r5 = a.a[r4.ordinal()];
        if (r5 != 1) goto L8;
        this.f.notifyDataSetChanged();
        return;
    L8:
        if (r5 == 2) goto L10;
        com.yy.base.logger.m.d(this.a, "error notify type.", new Object[0]);
        return;
    L10:
        this.f.notifyItemRangeInserted(r0.a, r0.b);
    }

    @Override // com.hago.android.discover.modules.square.page.e
    public void onShow() {
        this.h = System.currentTimeMillis();
    }
}
