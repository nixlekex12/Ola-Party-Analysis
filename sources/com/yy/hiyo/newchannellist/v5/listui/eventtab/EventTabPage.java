package com.yy.hiyo.newchannellist.v5.listui.eventtab;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.utils.w0;
import com.yy.hiyo.HGRecyclerView;
import com.yy.hiyo.newchannellist.ListTab;
import com.yy.hiyo.newchannellist.v5.listui.ViewHolderHelper;
import com.yy.hiyo.newchannellist.x;
import com.yy.hiyo.x2c.X2CUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension
public final class EventTabPage extends YYConstraintLayout implements com.yy.hiyo.newchannellist.v5.listui.o, com.yy.hiyo.newchannellist.v5.listui.n {

    @NotNull
    private final com.yy.base.event.kvo.helper.a d;

    @NotNull
    private final List<Object> f;

    @NotNull
    private final me.drakeet.multitype.f g;
    private ListTab h;
    private boolean i;

    @NotNull
    private final SmartRefreshLayout j;

    @NotNull
    private final HGRecyclerView k;

    @NotNull
    private final CommonStatusLayout l;

    @SourceDebugExtension
    public static final class a extends RecyclerView.l {
        final /* synthetic */ EventTabPage a;

        a(EventTabPage r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            super.getItemOffsets(r2, r3, r4, r5);
            Object r6 = r.k0(EventTabPage.w3(this.a), r4.getChildLayoutPosition(r3));
            if (r6 != null) goto L6;
            return;
        L6:
            if ((r6 instanceof m) == false) goto L9;
        L7:
            ViewHolderHelper r7 = ViewHolderHelper.a;
            r2.set(r7.a(), 0, r7.a(), 0);
            return;
        L9:
            if ((r6 instanceof q) == true) goto L7;
            boolean r0 = true;
            if ((r6 instanceof p) == false) goto L14;
            boolean r8 = true;
        L15:
            if (r8 == false) goto L17;
            boolean r9 = true;
        L18:
            if (r9 == true) goto L21;
            r0 = r6 instanceof o;
        L21:
            if (r0 == false) goto L25;
            ViewHolderHelper r10 = ViewHolderHelper.a;
            r2.set(r10.a(), 0, r10.a(), w0.d(6));
            return;
        L25:
            return;
        L17:
            r9 = r6 instanceof com.yy.hiyo.newchannellist.a;
            goto L18
        L14:
            r8 = r6 instanceof n;
            goto L15
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ EventTabPage a;
        final /* synthetic */ Function1 b;

        public b(EventTabPage r1, Function1 r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            EventTabPage.B3(this.a, false, this.b);
        }
    }

    public static final class c extends GridLayoutManager.b {
        final /* synthetic */ EventTabPage a;

        c(EventTabPage r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.b
        public int getSpanSize(int r4) {
            Object r5 = r.k0(EventTabPage.w3(this.a), r4);
            if (r5 != null) goto L6;
            return 1;
        L6:
            if ((r5 instanceof m) == false) goto L9;
            return 2;
        L9:
            if ((r5 instanceof q) == false) goto L12;
            return 2;
        L12:
            if ((r5 instanceof p) == false) goto L15;
            return 1;
        L15:
            if ((r5 instanceof n) == false) goto L18;
            return 1;
        L18:
            if ((r5 instanceof o) == false) goto L21;
            return 2;
        L21:
            if ((r5 instanceof com.yy.hiyo.newchannellist.a) == false) goto L24;
            return 2;
        L24:
            if ((r5 instanceof com.yy.hiyo.newchannellist.b) == false) goto L27;
            return 2;
        L27:
            if ((r5 instanceof x) == false) goto L29;
            return 2;
        L29:
            return 1;
        }
    }

    @JvmOverloads
    public EventTabPage(@NotNull Context r3, @NotNull RecyclerView.q r4, @Nullable AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, "scrollerListener");
        super(r3, r5);
        this.d = new com.yy.base.event.kvo.helper.a(this);
        ArrayList r6 = new ArrayList();
        this.f = r6;
        this.g = new me.drakeet.multitype.f(r6);
        X2CUtils.inflate(getContext(), R.layout.new_channel_list_tab_event, this, true);
        View r7 = findViewById(R.id.refreshLayout);
        Intrinsics.checkNotNullExpressionValue(r7, "findViewById(R.id.refreshLayout)");
        this.j = (SmartRefreshLayout) r7;
        View r8 = findViewById(R.id.recyclerView);
        Intrinsics.checkNotNullExpressionValue(r8, "findViewById(R.id.recyclerView)");
        HGRecyclerView r9 = (HGRecyclerView) r8;
        this.k = r9;
        View r0 = findViewById(R.id.statusLayout);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById(R.id.statusLayout)");
        this.l = (CommonStatusLayout) r0;
        r9.setLayoutManager(new GridLayoutManager(r3, 2));
        r9.setAnimation(null);
        r9.addOnScrollListener(r4);
        r9.addItemDecoration(new a(this));
    }

    public /* synthetic */ EventTabPage(Context r1, RecyclerView.q r2, AttributeSet r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = null;
    L5:
        this(r1, r2, r3);
    }

    public static final /* synthetic */ void B3(EventTabPage r0, boolean r1, Function1 r2) {
        r0.C3(r1, r2);
    }

    private final void C3(final boolean r4, final Function1<? super Boolean, Unit> r5) {
        if (r4 == false) goto L4;
        this.l.showLoading();
    L4:
        k r0 = (k) ServiceManagerProxy.getService(k.class);
        ListTab r1 = this.h;
        if (r1 != null) goto L7;
        Intrinsics.x("tab");
        r1 = null;
    L7:
        r0.IN(r1, new EventTabPage$refreshReq$1(this, r4, r5));
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void D3(EventTabPage r0, boolean r1, Function1 r2, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = false;
    L6:
        if ((r3 & 2) == 0) goto L8;
        r2 = null;
    L8:
        r0.C3(r1, r2);
    }

    private final void H3(final me.drakeet.multitype.f r3, final com.yy.hiyo.newchannellist.v5.listui.n r4) {
        com.yy.hiyo.newchannellist.internal.c.a(r3, z.b(m.class), new EventTabPage$registerHolder$1$1(r4));
        com.yy.hiyo.newchannellist.internal.c.a(r3, z.b(q.class), new EventTabPage$registerHolder$1$2(r4));
        com.yy.hiyo.newchannellist.internal.c.a(r3, z.b(p.class), new EventTabPage$registerHolder$1$3(r4));
        com.yy.hiyo.newchannellist.internal.c.a(r3, z.b(n.class), new EventTabPage$registerHolder$1$4(r4));
        com.yy.hiyo.newchannellist.internal.c.a(r3, z.b(o.class), new EventTabPage$registerHolder$1$5(r4));
        com.yy.hiyo.newchannellist.internal.c.a(r3, z.b(com.yy.hiyo.newchannellist.a.class), new EventTabPage$registerHolder$1$6(r4));
        com.yy.hiyo.newchannellist.internal.c.a(r3, z.b(com.yy.hiyo.newchannellist.b.class), new EventTabPage$registerHolder$1$7(r3, r4));
        com.yy.hiyo.newchannellist.internal.c.a(r3, z.b(x.class), new EventTabPage$registerHolder$1$8(r4));
    }

    private static final void J3(Function0 r1) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke();
    }

    private static final void K3(EventTabPage r2, com.scwang.smartrefresh.layout.api.i r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "it");
        D3(r2, false, null, 3, null);
    }

    private static final void L3(ListTab r1, final EventTabPage r2, com.scwang.smartrefresh.layout.api.i r3) {
        Intrinsics.checkNotNullParameter(r1, "$tab");
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "it");
        ((k) ServiceManagerProxy.getService(k.class)).Dk(r1, new EventTabPage$setData$3$1(r2));
    }

    private static final void M3(EventTabPage r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (com.yy.base.env.a.e() == false) goto L5;
        D3(r2, true, null, 2, null);
        return;
    L5:
        r2.j.p();
    }

    @KvoMethodAnnotation(name = "hasMore", sourceClass = ListTab.class, thread = 1)
    private final void hasMoreUpdate(com.yy.base.event.kvo.b r4) {
        boolean r5 = Intrinsics.c(r4.o(), Boolean.TRUE);
        com.yy.base.logger.m.l("EventTabPage", "hasMoreUpdate " + r5, new Object[0]);
        this.j.K(r5);
    }

    @KvoMethodAnnotation(name = "requestResult", sourceClass = ListTab.class, thread = 1)
    private final void onListUpdate(com.yy.base.event.kvo.b r9) {
        StringBuilder r0 = new StringBuilder();
        r0.append("onListUpdate ");
        ListTab r1 = this.h;
        ListTab r2 = null;
        if (r1 != null) goto L5;
        Intrinsics.x("tab");
        r1 = null;
    L5:
        r0.append(r1);
        boolean r3 = false;
        com.yy.base.logger.m.l("EventTabPage", r0.toString(), new Object[0]);
        ListTab r4 = this.h;
        if (r4 != null) goto L8;
        Intrinsics.x("tab");
        r4 = null;
    L8:
        com.yy.architecture.c<com.yy.appbase.common.k<com.yy.hiyo.newchannellist.l>> r5 = r4.getRequestResult();
        if (Intrinsics.c(r5, com.yy.architecture.c.b.a) == false) goto L12;
        this.l.showLoading();
        return;
    L12:
        if ((r5 instanceof com.yy.architecture.c.C0796c) == false) goto L37;
        com.yy.architecture.c.C0796c r6 = (com.yy.architecture.c.C0796c) r5;
        com.yy.appbase.common.k r7 = (com.yy.appbase.common.k) r6.a();
        if ((r7 instanceof com.yy.appbase.common.j) == false) goto L21;
        this.f.clear();
        List<Object> r8 = this.f;
        ListTab r10 = this.h;
        if (r10 != null) goto L18;
        Intrinsics.x("tab");
    L19:
        r8.addAll(r2.getTotalList());
        this.g.notifyDataSetChanged();
    L30:
        if ((!this.f.isEmpty()) == false) goto L33;
        this.l.showContent();
    L46:
        this.j.w();
        return;
    L33:
        if (r9.i() == true) goto L44;
        this.l.showNoData();
    L44:
        this.l.showLoading();
        goto L46
    L18:
        r2 = r10;
        goto L19
    L21:
        if ((r7 instanceof com.yy.appbase.common.a) == false) goto L30;
        if ((!((com.yy.appbase.common.k) r6.a()).a().isEmpty()) == false) goto L30;
        StringBuilder r11 = new StringBuilder();
        r11.append("onListUpdate adapter append,");
        ListTab r12 = this.h;
        if (r12 != null) goto L27;
        Intrinsics.x("tab");
    L28:
        r11.append(r2);
        r11.append(',');
        r11.append(this.g.s().size());
        r11.append(", ");
        r11.append(((com.yy.appbase.common.k) r6.a()).a().size());
        com.yy.base.logger.m.l("EventTabPage", r11.toString(), new Object[0]);
        int r13 = this.g.s().size();
        this.f.addAll(((com.yy.appbase.common.k) r6.a()).a());
        this.g.notifyItemRangeInserted(r13, ((com.yy.appbase.common.k) r6.a()).a().size());
        goto L30
    L27:
        r2 = r12;
        goto L28
    L37:
        if ((r5 instanceof com.yy.architecture.c.a) == false) goto L39;
    L38:
        r3 = true;
    L41:
        if (r3 == true) goto L43;
        return;
    L43:
        if (r9.i() == true) goto L44;
        this.l.showError();
        goto L46
    L39:
        if (r5 != null) goto L41;
        goto L41
    }

    public static /* synthetic */ void r3(EventTabPage r0, com.scwang.smartrefresh.layout.api.i r1) {
        K3(r0, r1);
    }

    public static /* synthetic */ void s3(EventTabPage r0) {
        setData$lambda$3(r0);
    }

    private static final void setData$lambda$3(EventTabPage r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        r3.l.showContent();
        if (com.yy.base.env.a.e() == false) goto L5;
        D3(r3, true, null, 2, null);
        return;
    L5:
        r3.j.p();
    }

    public static /* synthetic */ void t3(ListTab r0, EventTabPage r1, com.scwang.smartrefresh.layout.api.i r2) {
        L3(r0, r1, r2);
    }

    public static /* synthetic */ void u3(Function0 r0) {
        J3(r0);
    }

    public static /* synthetic */ void v3(EventTabPage r0, int r1) {
        M3(r0, r1);
    }

    public static final /* synthetic */ List w3(EventTabPage r0) {
        return r0.f;
    }

    public static final /* synthetic */ SmartRefreshLayout y3(EventTabPage r0) {
        return r0.j;
    }

    public static final /* synthetic */ CommonStatusLayout z3(EventTabPage r0) {
        return r0.l;
    }

    @Override // com.yy.hiyo.newchannellist.v5.listui.o
    public void B4(boolean r3, @Nullable Function1<? super Boolean, Unit> r4) {
        com.yy.base.logger.m.l("EventTabPage", "autoRefresh", new Object[0]);
        postDelayed(new b(this, r4), 100);
    }

    @Override // com.yy.hiyo.newchannellist.v5.listui.o
    public void V7() {
        com.yy.base.logger.m.l("EventTabPage", "onSubTabShow", new Object[0]);
    }

    @Override // com.yy.hiyo.newchannellist.v5.listui.o
    public void Yb(@NotNull final Function0<Unit> r3) {
        Intrinsics.checkNotNullParameter(r3, "next");
        this.k.scrollToPosition(0);
        this.j.scrollTo(0, 0);
        post(new i(r3));
    }

    @Override // com.yy.hiyo.newchannellist.v5.listui.o
    public void Z3() {
        com.yy.base.logger.m.l("EventTabPage", "onSubTabHidden", new Object[0]);
    }

    @Override // com.yy.hiyo.newchannellist.v5.listui.n
    public void f2(@NotNull com.yy.hiyo.newchannellist.l r12, int r13, @NotNull Map<String, String> r14) {
        Intrinsics.checkNotNullParameter(r12, "item");
        Intrinsics.checkNotNullParameter(r14, "hiidoExtra");
        com.yy.hiyo.newchannellist.h r1 = (com.yy.hiyo.newchannellist.h) ServiceManagerProxy.getService(com.yy.hiyo.newchannellist.h.class);
        ListTab r0 = this.h;
        ListTab r2 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("tab");
        r0 = null;
    L5:
        long r4 = r0.getTabId();
        ListTab r3 = this.h;
        if (r3 != null) goto L8;
        Intrinsics.x("tab");
    L9:
        com.yy.hiyo.newchannellist.h.a.a(r1, r12, r13, r4, r2.getCatId(), null, r14, 16, null);
        return;
    L8:
        r2 = r3;
        goto L9
    }

    @Override // com.yy.hiyo.newchannellist.v5.listui.o
    public /* bridge */ /* synthetic */ View getView() {
        return getView();
    }

    @Override // com.yy.hiyo.newchannellist.v5.listui.o
    @NotNull
    public EventTabPage getView() {
        return this;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.newchannellist.v5.listui.o
    public void setData(@NotNull final ListTab r4) {
        Intrinsics.checkNotNullParameter(r4, "tab");
        com.yy.base.logger.m.l("EventTabPage", "setData " + r4, new Object[0]);
        this.h = r4;
        this.j.L(r4.getPullToRefreshEnable());
        H3(this.g, this);
        this.k.setAdapter(this.g);
        RecyclerView.m r0 = this.k.getLayoutManager();
        Intrinsics.f(r0, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
        ((GridLayoutManager) r0).t(new c(this));
        this.j.T(new e(this));
        this.j.R(new f(r4, this));
        this.l.setRequestCallback(new g(this));
        this.l.setNoDataCallback(new h(this));
        this.d.d(r4);
    }

    @Override // com.yy.hiyo.newchannellist.v5.listui.o
    public void x3() {
        com.yy.base.logger.m.l("EventTabPage", "onTabHidden", new Object[0]);
    }

    @Override // com.yy.hiyo.newchannellist.v5.listui.o
    public void z() {
        com.yy.base.logger.m.l("EventTabPage", "onTabShow", new Object[0]);
        if (this.i == true) goto L17;
        this.i = true;
        ListTab r2 = null;
        if (com.yy.base.env.a.e() == false) goto L7;
        D3(this, true, null, 2, null);
    L8:
        this.l.showContent();
        HGRecyclerView r1 = this.k;
        ListTab r3 = this.h;
        if (r3 != null) goto L11;
        Intrinsics.x("tab");
        r3 = null;
    L11:
        long r5 = r3.getTabId();
        ListTab r4 = this.h;
        if (r4 != null) goto L14;
        Intrinsics.x("tab");
    L15:
        new com.yy.hiyo.newchannellist.hiido.b(r1, r5, r2.getCatId());
        return;
    L14:
        r2 = r4;
        goto L15
    L7:
        this.j.p();
        goto L8
    }
}
