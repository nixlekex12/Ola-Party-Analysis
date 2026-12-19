package com.yy.hiyo.im.session.friend.base;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.appbase.data.UserOnlineDBBean;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public class b extends YYFrameLayout {

    @Nullable
    private final k a;

    @Nullable
    private final l b;

    @Nullable
    private com.yy.appbase.ui.adapter.d c;
    private final int d;

    @Nullable
    private FrameLayout f;

    @Nullable
    private YYTextView g;

    @Nullable
    private CommonStatusLayout h;

    @Nullable
    private SmartRefreshLayout i;

    @Nullable
    private YYRecyclerView j;

    public static final class a implements com.scwang.smartrefresh.layout.listener.e {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        @Override // com.scwang.smartrefresh.layout.listener.b
        public void d(@NotNull com.scwang.smartrefresh.layout.api.i r2) {
            Intrinsics.checkNotNullParameter(r2, "refreshLayout");
            this.a.Ec();
        }

        @Override // com.scwang.smartrefresh.layout.listener.d
        public void v0(@NotNull com.scwang.smartrefresh.layout.api.i r2) {
            Intrinsics.checkNotNullParameter(r2, "refreshLayout");
            this.a.Fc();
        }
    }

    public b(@Nullable k r1, @Nullable Context r2, int r3, @Nullable l r4) {
        super(r2);
        this.a = r1;
        this.b = r4;
        this.d = r3;
        Cc();
        jc();
    }

    public static /* synthetic */ void gc(b r0, View r1) {
        lc(r0, r1);
    }

    private final void jc() {
        LayoutInflater.from(getContext()).inflate(R.layout.layout_im_fans_follow_page, this, true);
        this.f = (FrameLayout) findViewById(R.id.container);
        this.g = (YYTextView) findViewById(R.id.titleCount);
        this.j = (YYRecyclerView) findViewById(R.id.listView);
        this.h = (CommonStatusLayout) findViewById(R.id.statusLayout);
        SmartRefreshLayout r0 = (SmartRefreshLayout) findViewById(R.id.refreshLayout);
        this.i = r0;
        if (r0 == null) goto L5;
        r0.U(new a(this));
    L5:
        CommonStatusLayout r1 = this.h;
        if (r1 == null) goto L8;
        r1.setOnStatusClickListener(new com.yy.hiyo.im.session.friend.base.a(this));
    L8:
        YYRecyclerView r2 = this.j;
        if (r2 == null) goto L13;
        r2.setLayoutManager(new LinearLayoutManager(getContext()));
    L13:
        if (getContainerLayoutId() == (-1)) goto L15;
        View.inflate(getContext(), getContainerLayoutId(), this.f);
    L15:
        Bc();
    }

    private static final void lc(b r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.Ic();
    }

    public final void Ac() {
        CommonStatusLayout r0 = this.h;
        if (r0 == null) goto L6;
        r0.showNetworkError();
        return;
    }

    public void Bc() {
    }

    public void Cc() {
    }

    public final void Ec() {
        k r0 = this.a;
        if (r0 == null) goto L6;
        r0.loadMore();
        return;
    }

    public final void Fc() {
        k r0 = this.a;
        if (r0 == null) goto L5;
        r0.d();
    L5:
        k r1 = this.a;
        if (r1 == null) goto L9;
        r1.request();
        return;
    }

    public final void Ic() {
        k r0 = this.a;
        if (r0 == null) goto L5;
        r0.d();
    L5:
        k r1 = this.a;
        if (r1 == null) goto L9;
        r1.request();
        return;
    }

    public final void Jc(@NotNull Map<Long, UserOnlineDBBean> r5) {
        Intrinsics.checkNotNullParameter(r5, "userOnlineStatus");
        com.yy.appbase.ui.adapter.d r0 = this.c;
        if (r0 == null) goto L28;
        List<?> r1 = r0.s();
        if (r1 == null) goto L30;
        Iterator<?> r2 = r1.iterator();
    L9:
        if (r2.hasNext() == false) goto L13;
        Object r3 = r2.next();
        if ((r3 instanceof com.yy.hiyo.im.session.friend.bean.a) == false) goto L9;
        com.yy.hiyo.im.session.friend.bean.a r4 = (com.yy.hiyo.im.session.friend.bean.a) r3;
        r4.m(r5.get(Long.valueOf(r4.i())));
        goto L9
    L13:
        com.yy.appbase.ui.adapter.d r6 = this.c;
        if (r6 != null) goto L16;
        return;
    L16:
        if (r6 == null) goto L20;
        List<?> r7 = r6.s();
        if (r7 == null) goto L20;
        int r8 = r7.size();
    L21:
        r6.notifyItemRangeChanged(0, r8);
        return;
    L20:
        r8 = 0;
        goto L21
    L30:
        return;
    }

    public final void O6() {
        CommonStatusLayout r0 = this.h;
        if (r0 == null) goto L6;
        r0.showLoading();
        return;
    }

    public int getContainerLayoutId() {
        return -1;
    }

    public final int getEntryType$im_session_release() {
        return this.d;
    }

    @Nullable
    public final l getListener() {
        return this.b;
    }

    @Nullable
    protected final FrameLayout getMContainer() {
        return this.f;
    }

    @Nullable
    protected final YYRecyclerView getMListView() {
        return this.j;
    }

    @Nullable
    protected final SmartRefreshLayout getMRefreshLayout() {
        return this.i;
    }

    @Nullable
    protected final CommonStatusLayout getMStatusLayout() {
        return this.h;
    }

    @Nullable
    public final YYTextView getMTitleCount$im_session_release() {
        return this.g;
    }

    @Nullable
    public final k getPresenter() {
        return this.a;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void hc(@NotNull List<com.yy.hiyo.im.session.friend.bean.a> r2) {
        Intrinsics.checkNotNullParameter(r2, "list");
        com.yy.appbase.ui.adapter.d r0 = this.c;
        if (r0 == null) goto L6;
        r0.z(r2);
        return;
    }

    public final void l5() {
        CommonStatusLayout r0 = this.h;
        if (r0 == null) goto L6;
        r0.showError();
        return;
    }

    public final void mc(boolean r2) {
        SmartRefreshLayout r0 = this.i;
        if (r0 == null) goto L7;
        r0.K(r2);
        return;
    }

    public final void pc(boolean r2) {
        SmartRefreshLayout r0 = this.i;
        if (r0 == null) goto L7;
        r0.L(r2);
        return;
    }

    public final void qc() {
        SmartRefreshLayout r0 = this.i;
        if (r0 == null) goto L6;
        r0.w();
        return;
    }

    public final void setCount(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "countText");
        YYTextView r0 = this.g;
        if (r0 == null) goto L7;
        r0.setText(r2);
        return;
    }

    public final void setCountVisible(int r2) {
        YYTextView r0 = this.g;
        if (r0 == null) goto L7;
        r0.setVisibility(r2);
        return;
    }

    public void setData(@NotNull List<com.yy.hiyo.im.session.friend.bean.a> r2) {
        Intrinsics.checkNotNullParameter(r2, "list");
        com.yy.appbase.ui.adapter.d r0 = this.c;
        if (r0 == null) goto L6;
        r0.A(r2);
        return;
    }

    public final void setListAdapter(@NotNull com.yy.appbase.ui.adapter.d r2) {
        Intrinsics.checkNotNullParameter(r2, "adapter");
        this.c = r2;
        YYRecyclerView r0 = this.j;
        if (r0 == null) goto L7;
        r0.setAdapter(r2);
        return;
    }

    protected final void setMContainer(@Nullable FrameLayout r1) {
        this.f = r1;
    }

    protected final void setMListView(@Nullable YYRecyclerView r1) {
        this.j = r1;
    }

    protected final void setMRefreshLayout(@Nullable SmartRefreshLayout r1) {
        this.i = r1;
    }

    protected final void setMStatusLayout(@Nullable CommonStatusLayout r1) {
        this.h = r1;
    }

    public final void setMTitleCount$im_session_release(@Nullable YYTextView r1) {
        this.g = r1;
    }

    public final void uc() {
        CommonStatusLayout r0 = this.h;
        if (r0 == null) goto L6;
        r0.hideAllStatus();
        return;
    }

    public final void wc() {
        SmartRefreshLayout r0 = this.i;
        if (r0 == null) goto L6;
        r0.r();
        return;
    }

    public final void xc() {
        CommonStatusLayout r0 = this.h;
        if (r0 == null) goto L6;
        r0.showNoData();
        return;
    }
}
