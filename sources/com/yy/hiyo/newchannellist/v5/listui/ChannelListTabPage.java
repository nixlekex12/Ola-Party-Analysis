package com.yy.hiyo.newchannellist.v5.listui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Rect;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.appbase.ui.widget.status.ErrorStatusLayout;
import com.yy.appbase.ui.widget.status.NoDataStatusLayout;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.w0;
import com.yy.hiyo.HGRecyclerView;
import com.yy.hiyo.newchannellist.ListTab;
import com.yy.hiyo.newchannellist.NewChannelListData;
import com.yy.hiyo.newchannellist.a0;
import com.yy.hiyo.newchannellist.databinding.x;
import com.yy.hiyo.newchannellist.v5.listui.cover.mediaguide.LiveMediaHandler;
import com.yy.hiyo.newchannellist.v5.listui.location.NearByAuthView;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension
public final class ChannelListTabPage extends YYFrameLayout implements o, n {

    @NotNull
    private final x a;

    @NotNull
    private final com.yy.base.event.kvo.helper.a b;

    @NotNull
    private final List<Object> c;

    @NotNull
    private final me.drakeet.multitype.f d;

    @NotNull
    private final kotlin.j f;
    private boolean g;
    private boolean h;
    private boolean i;
    private ListTab j;

    @Nullable
    private NearByAuthView k;

    @NotNull
    private final com.yy.hiyo.newchannellist.v5.listui.cover.svgaCover.a l;

    @Nullable
    private com.yy.hiyo.newchannellist.hiido.b m;

    @NotNull
    private final kotlin.j n;
    private long o;

    @NotNull
    private final SmartRefreshLayout p;

    @NotNull
    private final HGRecyclerView q;

    @NotNull
    private final CommonStatusLayout r;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ ChannelListTabPage a;

        public a(ChannelListTabPage r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ChannelListTabPage r0 = this.a;
            ListTab r1 = ChannelListTabPage.Bc(r0);
            if (r1 != null) goto L5;
            Intrinsics.x("tab");
            r1 = null;
        L5:
            ChannelListTabPage.Ec(r0, r1);
        }
    }

    @SourceDebugExtension
    public static final class b<T> implements com.yy.base.callback.a {
        final /* synthetic */ Function1 a;

        @SourceDebugExtension
        public static final class a<T> implements com.yy.base.callback.a {
            final /* synthetic */ Function1 a;

            public a(Function1 r1) {
                this.a = r1;
            }

            /* JADX WARN: Incorrect types in method signature: (TT;)V */
            public final void a(com.hgrouter.service.b r3) {
                Function1 r0 = this.a;
                Intrinsics.checkNotNullExpressionValue(r3, "it");
                r0.invoke(r3);
            }

            @Override // com.yy.base.callback.a
            public /* bridge */ /* synthetic */ void onResponse(Object r1) {
                a((com.hgrouter.service.b) r1);
            }
        }

        public b(Function1 r1) {
            this.a = r1;
        }

        public final void a(c0 r4) {
            r4.d(com.yy.hiyo.newchannellist.h.class, new a(this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((c0) r1);
        }
    }

    @SourceDebugExtension
    public static final class c extends RecyclerView.l {
        final /* synthetic */ ListTab a;

        c(ListTab r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r3, @NotNull View r4, @NotNull RecyclerView r5, @NotNull RecyclerView.x r6) {
            Intrinsics.checkNotNullParameter(r3, "outRect");
            Intrinsics.checkNotNullParameter(r4, "view");
            Intrinsics.checkNotNullParameter(r5, "parent");
            Intrinsics.checkNotNullParameter(r6, "state");
            super.getItemOffsets(r3, r4, r5, r6);
            int r7 = r5.getChildLayoutPosition(r4);
            ViewHolderHelper r8 = ViewHolderHelper.a;
            int r9 = r8.a();
            if (r7 != 0) goto L5;
        L10:
            float r10 = 10;
        L11:
            r3.set(r9, w0.d(r10), r8.a(), w0.d(3));
            return;
        L5:
            if (r7 == 1) goto L7;
        L9:
            r10 = 3;
            goto L11
        L7:
            if ((r.k0(this.a.getTotalList(), 0) instanceof com.yy.hiyo.newchannellist.b) == true) goto L9;
            goto L9
        }
    }

    public static final class d extends GridLayoutManager.b {
        final /* synthetic */ ChannelListTabPage a;

        d(ChannelListTabPage r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.b
        public int getSpanSize(int r3) {
            Object r4 = r.k0(ChannelListTabPage.qc(this.a), r3);
            if ((r4 instanceof com.yy.hiyo.newchannellist.b) == false) goto L5;
            boolean r5 = true;
        L6:
            if (r5 == false) goto L9;
            return 2;
        L9:
            return 1;
        L5:
            r5 = r4 instanceof com.yy.hiyo.newchannellist.x;
            goto L6
        }
    }

    @JvmOverloads
    public ChannelListTabPage(@NotNull Context r4, @NotNull RecyclerView.q r5, @Nullable AttributeSet r6) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "scrollerListener");
        super(r4, r6);
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r1 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        x r8 = x.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, New…lListTabBinding::inflate)");
        this.a = r8;
        this.b = new com.yy.base.event.kvo.helper.a(this);
        ArrayList r9 = new ArrayList();
        this.c = r9;
        this.d = new me.drakeet.multitype.f(r9);
        this.f = kotlin.k.b(ChannelListTabPage$liveMediaHandler$2.INSTANCE);
        this.i = true;
        this.l = new com.yy.hiyo.newchannellist.v5.listui.cover.svgaCover.a();
        this.n = kotlin.k.b(new ChannelListTabPage$scrollerListener$2(this));
        View r10 = findViewById(R.id.refreshLayout);
        Intrinsics.checkNotNullExpressionValue(r10, "findViewById(R.id.refreshLayout)");
        this.p = (SmartRefreshLayout) r10;
        View r11 = findViewById(R.id.recyclerView);
        Intrinsics.checkNotNullExpressionValue(r11, "findViewById(R.id.recyclerView)");
        HGRecyclerView r12 = (HGRecyclerView) r11;
        this.q = r12;
        View r13 = findViewById(R.id.statusLayout);
        Intrinsics.checkNotNullExpressionValue(r13, "findViewById(R.id.statusLayout)");
        this.r = (CommonStatusLayout) r13;
        r12.setAnimation(null);
        r12.addOnScrollListener(r5);
        r12.setRecycledViewPool(ViewHolderHelper.a.b());
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r14 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r14, "from(context)");
        r8 = x.c(r14, this, true);
        goto L7
    }

    public /* synthetic */ ChannelListTabPage(Context r1, RecyclerView.q r2, AttributeSet r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = null;
    L5:
        this(r1, r2, r3);
    }

    public static final /* synthetic */ com.yy.hiyo.newchannellist.v5.listui.cover.svgaCover.a Ac(ChannelListTabPage r0) {
        return r0.l;
    }

    public static final /* synthetic */ ListTab Bc(ChannelListTabPage r0) {
        return r0.j;
    }

    public static final /* synthetic */ void Cc(ChannelListTabPage r0) {
        r0.refresh();
    }

    public static final /* synthetic */ void Ec(ChannelListTabPage r0, ListTab r1) {
        r0.setRefreshListener(r1);
    }

    public static final /* synthetic */ void Fc(ChannelListTabPage r0) {
        r0.showContent();
    }

    public static final /* synthetic */ void Ic(ChannelListTabPage r0) {
        r0.showNoData();
    }

    private static final void Jc(ChannelListTabPage r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.p.p();
    }

    private final void Kc() {
        boolean r1 = false;
        com.yy.base.logger.m.l("NewChannelList.ChannelListTabPage", "nearByStatusChanged " + getService().M().getNearbyStatus(), new Object[0]);
        ListTab r0 = this.j;
        if (r0 != null) goto L6;
        Intrinsics.x("tab");
        r0 = null;
    L6:
        if (r0.isNearByV5() == false) goto L18;
        com.yy.hiyo.newchannellist.d r2 = getService().M().getNearByCountry();
        if (r2 != null) goto L10;
    L12:
        if (r1 == false) goto L18;
        if (getService().M().getNearbyStatus().e() == false) goto L18;
        if (this.k != null) goto L35;
        Context r3 = getContext();
        Intrinsics.checkNotNullExpressionValue(r3, "context");
        NearByAuthView r4 = new NearByAuthView(r3, null, 2, null);
        addView(r4);
        bringChildToFront(r4);
        r4.setOnRefresh(new ChannelListTabPage$checkNearByAuth$1(this));
        this.k = r4;
        return;
    L35:
        return;
    L10:
        if (com.yy.hiyo.newchannellist.i.a(r2) != true) goto L12;
        r1 = true;
    L18:
        NearByAuthView r5 = this.k;
        if (r5 != null) goto L21;
    L31:
        this.k = null;
        return;
    L21:
        if (r5.getParent() == null) goto L31;
        if ((r5.getParent() instanceof ViewGroup) == false) goto L31;
        ViewParent r6 = r5.getParent();     // Catch: Exception -> L26
        Intrinsics.f(r6, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L26
        ((ViewGroup) r6).removeView(r5);     // Catch: Exception -> L26
    L26:
        e = move-exception;
        com.yy.base.logger.m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L31;
        throw e;
    }

    private final void Mc() {
        if (this.h == true) goto L5;
    L9:
        getLiveMediaHandler().z(8);
        return;
    L5:
        if (this.i == false) goto L9;
        getLiveMediaHandler().z(0);
        List<?> r0 = this.d.s();
        Intrinsics.checkNotNullExpressionValue(r0, "adapter.items");
        if ((!r0.isEmpty()) == false) goto L11;
        getScrollerListener().onScrollStateChanged(this.q, 0);
        return;
    }

    private static final void Nc(ChannelListTabPage r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.q.scrollToPosition(0);
    }

    private final void Oc() {
        this.p.w();
        ListTab r0 = this.j;
        if (r0 != null) goto L6;
        Intrinsics.x("tab");
        r0 = null;
    L6:
        if (r0.getTotalList().isEmpty() == false) goto L8;
        showError();
        return;
    L8:
        showContent();
    }

    private final void Sc() {
        if (this.p.getState() != RefreshState.Refreshing) goto L5;
    L12:
        this.r.hideAllStatus();
        return;
    L5:
        if (this.c.isEmpty() == false) goto L12;
        ListTab r0 = this.j;
        if (r0 != null) goto L10;
        Intrinsics.x("tab");
        r0 = null;
    L10:
        if (r0.getTotalList().isEmpty() == false) goto L12;
        com.yy.base.logger.m.l("NewChannelList.ChannelListTabPage", "onListUpdate show autoRefresh animate", new Object[0]);
        this.p.T(null);
        this.p.p();
        u.X(new a(this), 2000);
        goto L12
    }

    private static final void Tc(Function0 r1) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke();
    }

    private static final void Uc(ListTab r2, final ChannelListTabPage r3, com.scwang.smartrefresh.layout.api.i r4) {
        Intrinsics.checkNotNullParameter(r2, "$tab");
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "it");
        ((com.yy.hiyo.newchannellist.h) ServiceManagerProxy.getService(com.yy.hiyo.newchannellist.h.class)).Q9(r2.getTabId(), new ChannelListTabPage$setData$3$1(r3));
    }

    private static final void Vc(ListTab r2, ChannelListTabPage r3, com.scwang.smartrefresh.layout.api.i r4) {
        Intrinsics.checkNotNullParameter(r2, "$tab");
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "it");
        if (Intrinsics.c(r2.getRequestResult(), com.yy.architecture.c.b.a) == true) goto L6;
        r3.refresh();
        com.yy.hiyo.newchannellist.hiido.a.a.l(r2.getTabId());
        return;
    }

    public static /* synthetic */ void gc(Function0 r0) {
        Tc(r0);
    }

    private final LiveMediaHandler getLiveMediaHandler() {
        return (LiveMediaHandler) this.f.getValue();
    }

    private final com.yy.hiyo.newchannellist.v5.listui.cover.c getScrollerListener() {
        return (com.yy.hiyo.newchannellist.v5.listui.cover.c) this.n.getValue();
    }

    private final com.yy.hiyo.newchannellist.h getService() {
        return (com.yy.hiyo.newchannellist.h) ServiceManagerProxy.getService(com.yy.hiyo.newchannellist.h.class);
    }

    @KvoMethodAnnotation(name = "hasMore", sourceClass = ListTab.class, thread = 1)
    private final void hasMoreUpdate(com.yy.base.event.kvo.b r4) {
        boolean r5 = Intrinsics.c(r4.o(), Boolean.TRUE);
        com.yy.base.logger.m.l("NewChannelList.ChannelListTabPage", "hasMoreUpdate " + r5, new Object[0]);
        this.p.K(r5);
    }

    public static /* synthetic */ void hc(ListTab r0, ChannelListTabPage r1, com.scwang.smartrefresh.layout.api.i r2) {
        Uc(r0, r1, r2);
    }

    private final void hideAllStatus() {
        this.r.hideAllStatus();
    }

    private final void initView() {
        if (this.g == true) goto L5;
        return;
    L5:
        ListTab r0 = this.j;
        ListTab r1 = null;
        if (r0 != null) goto L9;
        Intrinsics.x("tab");
        r0 = null;
    L9:
        if (r0.getTotalList().isEmpty() == false) goto L16;
        ListTab r2 = this.j;
        if (r2 != null) goto L14;
        Intrinsics.x("tab");
        r2 = null;
    L14:
        if (r2.getRequestResult() != null) goto L16;
        com.yy.base.logger.m.l("NewChannelList.ChannelListTabPage", "initView auto refresh", new Object[0]);
        this.p.p();
    L16:
        com.yy.base.event.kvo.helper.a r3 = this.b;
        ListTab r4 = this.j;
        if (r4 != null) goto L19;
        Intrinsics.x("tab");
        r4 = null;
    L19:
        r3.d(r4);
        this.q.setAdapter(this.d);
        ListTab r5 = this.j;
        if (r5 != null) goto L23;
        Intrinsics.x("tab");
        r5 = null;
    L23:
        if (r5.isNearByV5() == false) goto L26;
        this.b.d(((com.yy.hiyo.newchannellist.h) ServiceManagerProxy.getService(com.yy.hiyo.newchannellist.h.class)).M());
    L26:
        if (this.m != null) goto L36;
        HGRecyclerView r6 = this.q;
        ListTab r7 = this.j;
        if (r7 != null) goto L30;
        Intrinsics.x("tab");
        r7 = null;
    L30:
        long r8 = r7.getTabId();
        ListTab r9 = this.j;
        if (r9 != null) goto L33;
        Intrinsics.x("tab");
    L34:
        this.m = new com.yy.hiyo.newchannellist.hiido.b(r6, r8, r1.getCatId());
        return;
    L33:
        r1 = r9;
        goto L34
    }

    public static /* synthetic */ void jc(ChannelListTabPage r0) {
        Jc(r0);
    }

    public static /* synthetic */ void lc(ListTab r0, ChannelListTabPage r1, com.scwang.smartrefresh.layout.api.i r2) {
        Vc(r0, r1, r2);
    }

    public static /* synthetic */ void mc(ChannelListTabPage r0) {
        setData$lambda$1(r0);
    }

    @KvoMethodAnnotation(name = "nearByCountry", sourceClass = NewChannelListData.class, thread = 1)
    private final void nearByCountryChanged(com.yy.base.event.kvo.b r1) {
        Kc();
    }

    @KvoMethodAnnotation(name = "nearByStatus", sourceClass = NewChannelListData.class, thread = 1)
    private final void nearByStatusChanged(com.yy.base.event.kvo.b r1) {
        Kc();
    }

    @KvoMethodAnnotation(name = "requestResult", sourceClass = ListTab.class, thread = 1)
    private final void onListUpdate(com.yy.base.event.kvo.b r10) {
        ListTab r11 = this.j;
        ListTab r1 = null;
        if (r11 != null) goto L5;
        Intrinsics.x("tab");
        r11 = null;
    L5:
        com.yy.architecture.c<com.yy.appbase.common.k<com.yy.hiyo.newchannellist.l>> r12 = r11.getRequestResult();
        StringBuilder r2 = new StringBuilder();
        r2.append("onListUpdate ");
        ListTab r3 = this.j;
        if (r3 != null) goto L8;
        Intrinsics.x("tab");
        r3 = null;
    L8:
        r2.append(l.b(r3));
        r2.append(", ");
        r2.append(l.a(r12));
        com.yy.base.logger.m.l("NewChannelList.ChannelListTabPage", r2.toString(), new Object[0]);
        if ((r12 instanceof com.yy.architecture.c.C0796c) == false) goto L45;
        ListTab r4 = this.j;
        if (r4 != null) goto L13;
        Intrinsics.x("tab");
        r4 = null;
    L13:
        boolean r5 = true;
        if ((!r4.getTotalList().isEmpty()) == false) goto L43;
        com.yy.architecture.c.C0796c r13 = (com.yy.architecture.c.C0796c) r12;
        com.yy.appbase.common.k r6 = (com.yy.appbase.common.k) r13.a();
        if ((r6 instanceof com.yy.appbase.common.j) == false) goto L34;
        this.c.clear();
        List<Object> r7 = this.c;
        ListTab r8 = this.j;
        if (r8 != null) goto L20;
        Intrinsics.x("tab");
        r8 = null;
    L20:
        r7.addAll(new ArrayList(r8.getTotalList()));
        this.d.notifyDataSetChanged();
        Object r14 = r13.a();
        if ((r14 instanceof a0) == false) goto L23;
        a0 r15 = (a0) r14;
    L24:
        if (r15 == null) goto L26;
        r5 = r15.c();
    L26:
        StringBuilder r16 = new StringBuilder();
        r16.append("onListUpdate adapter add, scrollTop = ");
        r16.append(r5);
        r16.append(", ");
        ListTab r9 = this.j;
        if (r9 != null) goto L29;
        Intrinsics.x("tab");
    L30:
        r16.append(l.b(r1));
        com.yy.base.logger.m.l("NewChannelList.ChannelListTabPage", r16.toString(), new Object[0]);
        if (r5 == false) goto L42;
        this.q.post(new g(this));
    L42:
        showContent();
        getScrollerListener().onScrollStateChanged(this.q, 0);
        return;
    L29:
        r1 = r9;
        goto L30
    L23:
        r15 = null;
        goto L24
    L34:
        if ((r6 instanceof com.yy.appbase.common.a) == false) goto L42;
        if ((!((com.yy.appbase.common.k) r13.a()).a().isEmpty()) == false) goto L42;
        StringBuilder r17 = new StringBuilder();
        r17.append("onListUpdate adapter append,");
        ListTab r18 = this.j;
        if (r18 != null) goto L40;
        Intrinsics.x("tab");
    L41:
        r17.append(r1);
        r17.append(',');
        r17.append(this.d.s().size());
        r17.append(", ");
        r17.append(((com.yy.appbase.common.k) r13.a()).a().size());
        com.yy.base.logger.m.l("NewChannelList.ChannelListTabPage", r17.toString(), new Object[0]);
        int r0 = this.d.s().size();
        this.c.addAll(((com.yy.appbase.common.k) r13.a()).a());
        this.d.notifyItemRangeInserted(r0, ((com.yy.appbase.common.k) r13.a()).a().size());
        goto L42
    L40:
        r1 = r18;
        goto L41
    L43:
        showNoData();
        return;
    L45:
        if ((r12 instanceof com.yy.architecture.c.b) == false) goto L48;
        Sc();
        return;
    L48:
        if ((r12 instanceof com.yy.architecture.c.a) == false) goto L50;
        Oc();
        return;
    L50:
        showContent();
    }

    public static /* synthetic */ void pc(ChannelListTabPage r0) {
        Nc(r0);
    }

    public static final /* synthetic */ List qc(ChannelListTabPage r0) {
        return r0.c;
    }

    private final void refresh() {
        com.yy.base.logger.m.l("NewChannelList.ChannelListTabPage", "refresh " + this, new Object[0]);
        com.yy.hiyo.newchannellist.hiido.b r0 = this.m;
        if (r0 == null) goto L5;
        r0.a();
    L5:
        ServiceManagerProxy.b(new b(new AnonymousClass1(this)));
    }

    private static final void setData$lambda$1(ChannelListTabPage r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.p.p() == false) goto L6;
        r1.hideAllStatus();
        return;
    }

    private final void setRefreshListener(final ListTab r3) {
        this.p.T(new k(r3, this));
    }

    private final void showContent() {
        this.r.showContent();
        this.p.w();
        com.yy.weight.extensions.k.Y(this.q);
        ListTab r0 = this.j;
        if (r0 != null) goto L6;
        Intrinsics.x("tab");
        r0 = null;
    L6:
        if (r0.getTotalList().isEmpty() == false) goto L8;
        int r1 = 0;
    L9:
        com.yy.appbase.useractionstat.a.f(r1);
        return;
    L8:
        com.yy.appbase.useractionstat.a.e();
        r1 = 1;
        goto L9
    }

    private final void showError() {
        this.r.showError();
        ErrorStatusLayout r0 = this.r.getErrorStatus();
        if (r0 == null) goto L5;
        r0.setBackgroundColor(0);
    L5:
        this.p.w();
        com.yy.weight.extensions.k.E(this.q);
    }

    private final void showNoData() {
        this.r.showNoData();
        NoDataStatusLayout r0 = this.r.getNoDataStatusLayout();
        if (r0 == null) goto L5;
        r0.setBackgroundColor(0);
    L5:
        this.p.w();
        com.yy.weight.extensions.k.E(this.q);
        com.yy.appbase.useractionstat.a.f(0);
    }

    public static final /* synthetic */ LiveMediaHandler uc(ChannelListTabPage r0) {
        return r0.getLiveMediaHandler();
    }

    public static final /* synthetic */ NearByAuthView wc(ChannelListTabPage r0) {
        return r0.k;
    }

    public static final /* synthetic */ SmartRefreshLayout xc(ChannelListTabPage r0) {
        return r0.p;
    }

    @Override // com.yy.hiyo.newchannellist.v5.listui.o
    public void B4(boolean r3, @Nullable Function1<? super Boolean, Unit> r4) {
        if (r3 == false) goto L4;
        this.q.postDelayed(new h(this), 100);
        return;
    L4:
        this.p.p();
    }

    @Override // com.yy.hiyo.newchannellist.v5.listui.o
    public void V7() {
        this.i = true;
        Mc();
    }

    @Override // com.yy.hiyo.newchannellist.v5.listui.o
    public void Yb(@NotNull final Function0<Unit> r4) {
        Intrinsics.checkNotNullParameter(r4, "next");
        this.q.scrollToPosition(0);
        this.p.scrollTo(0, 0);
        postDelayed(new f(r4), 100);
    }

    @Override // com.yy.hiyo.newchannellist.v5.listui.o
    public void Z3() {
        this.i = false;
        Mc();
    }

    @Override // com.yy.hiyo.newchannellist.v5.listui.n
    public void f2(@NotNull com.yy.hiyo.newchannellist.l r12, int r13, @NotNull Map<String, String> r14) {
        Intrinsics.checkNotNullParameter(r12, "item");
        Intrinsics.checkNotNullParameter(r14, "hiidoExtra");
        getLiveMediaHandler().w();
        com.yy.hiyo.newchannellist.h r1 = (com.yy.hiyo.newchannellist.h) ServiceManagerProxy.getService(com.yy.hiyo.newchannellist.h.class);
        ListTab r0 = this.j;
        ListTab r2 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("tab");
        r0 = null;
    L5:
        long r4 = r0.getTabId();
        ListTab r3 = this.j;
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
    public ChannelListTabPage getView() {
        return this;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.newchannellist.v5.listui.o
    public void setData(@NotNull final ListTab r6) {
        Intrinsics.checkNotNullParameter(r6, "tab");
        this.j = r6;
        this.q.addItemDecoration(new c(r6));
        this.q.addOnScrollListener(getScrollerListener());
        GridLayoutManager r0 = new GridLayoutManager(getContext(), 2, 1, false);
        r0.t(new d(this));
        this.q.setLayoutManager(r0);
        ViewHolderHelper.a.c(this.d, this);
        setRefreshListener(r6);
        this.p.R(new i(r6, this));
        this.r.setNoDataCallback(new j(this));
        if (d1.g("key_home_offscreen_page_limit", true) == true) goto L6;
        this.g = true;
        initView();
        return;
    }

    @Override // com.yy.hiyo.newchannellist.v5.listui.o
    public void x3() {
        if (this.h == true) goto L5;
        return;
    L5:
        StringBuilder r0 = new StringBuilder();
        r0.append("onTabHidden ");
        ListTab r1 = this.j;
        if (r1 != null) goto L8;
        Intrinsics.x("tab");
        r1 = null;
    L8:
        r0.append(r1);
        r0.append(", isInit ");
        r0.append(this.g);
        com.yy.base.logger.m.b("NewChannelList.ChannelListTabPage", r0.toString(), new Object[0]);
        this.o = SystemClock.uptimeMillis();
        this.h = false;
        Mc();
    }

    @Override // com.yy.hiyo.newchannellist.v5.listui.o
    public void z() {
        StringBuilder r0 = new StringBuilder();
        r0.append("onTabShow ");
        ListTab r1 = this.j;
        if (r1 != null) goto L5;
        Intrinsics.x("tab");
        r1 = null;
    L5:
        r0.append(r1);
        r0.append(" isInit ");
        r0.append(this.g);
        com.yy.base.logger.m.l("NewChannelList.ChannelListTabPage", r0.toString(), new Object[0]);
        if (this.g == true) goto L9;
        this.g = true;
        initView();
    L9:
        if (this.h == false) goto L11;
        return;
    L11:
        this.h = true;
        Mc();
        if (this.o > 0) goto L14;
        return;
    L14:
        if ((SystemClock.uptimeMillis() - this.o) <= 180000) goto L18;
        com.yy.base.logger.m.l("NewChannelList.ChannelListTabPage", "后台回来超过 3 min，自动刷新数据", new Object[0]);
        refresh();
        return;
    }
}
