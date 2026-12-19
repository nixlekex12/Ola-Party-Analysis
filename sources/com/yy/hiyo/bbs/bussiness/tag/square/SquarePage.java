package com.yy.hiyo.bbs.bussiness.tag.square;

import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.ToastUtils;
import com.yy.hiyo.bbs.bussiness.common.CommonPostListView;
import com.yy.hiyo.bbs.bussiness.tag.vh.w3;
import com.yy.hiyo.bbs.databinding.r1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class SquarePage extends com.yy.architecture.a implements com.yy.hiyo.bbs.base.m, com.yy.appbase.common.event.b {

    @NotNull
    public static final c m = null;

    @NotNull
    private final r1 a;

    @NotNull
    private final List<com.yy.hiyo.bbs.bussiness.tag.bean.x> b;

    @NotNull
    private final me.drakeet.multitype.f c;

    @Nullable
    private com.yy.hiyo.bbs.base.bean.a1 d;

    @Nullable
    private j1 f;
    private long g;
    private boolean h;

    @Nullable
    private List<com.yy.hiyo.bbs.base.bean.a1> i;

    @NotNull
    private final kotlin.j j;

    @NotNull
    private final k1 k;

    @NotNull
    private final Map<com.yy.hiyo.bbs.base.bean.a1, l1> l;

    public static final class a extends RecyclerView.l {
        private final int a;
        private final int b;
        final /* synthetic */ SquarePage c;

        a(SquarePage r1) {
            this.c = r1;
            this.b = com.yy.base.utils.w0.d(10.0f);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            int r6 = SquarePage.pc(this.c).c.getChildAdapterPosition(r3);
            if (r6 != 0) goto L6;
            r2.set(this.b, 0, this.a, 0);
            return;
        L6:
            if (r6 != kotlin.collections.r.o(SquarePage.qc(this.c))) goto L8;
            int r7 = this.b;
        L9:
            r2.set(0, 0, r7, 0);
            return;
        L8:
            r7 = this.a;
            goto L9
        }
    }

    public static final class b extends RecyclerView.q {
        final /* synthetic */ SquarePage a;

        b(SquarePage r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrollStateChanged(@NotNull RecyclerView r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "recyclerView");
            super.onScrollStateChanged(r2, r3);
            if (r2.canScrollVertically(-1) == false) goto L5;
            YYView r4 = SquarePage.pc(this.a).d;
            int r5 = 0;
        L6:
            r4.setVisibility(r5);
            return;
        L5:
            r4 = SquarePage.pc(this.a).d;
            r5 = 8;
            goto L6
        }
    }

    public static final class c {
        private c() {
        }

        public /* synthetic */ c(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        m = new c(null);
    }

    public SquarePage(@NotNull Context r6) {
        Intrinsics.checkNotNullParameter(r6, "context");
        super(r6);
        Context r2 = getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "context");
        LayoutInflater r3 = LayoutInflater.from(r2);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r3, "from(context)");     // Catch: Exception -> L5
        r1 r0 = r1.c(r3, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r0, "bindingInflate(this, Lay…uarePageBinding::inflate)");
        this.a = r0;
        ArrayList r1 = new ArrayList();
        this.b = r1;
        me.drakeet.multitype.f r4 = new me.drakeet.multitype.f(r1);
        this.c = r4;
        this.j = kotlin.k.b(new SquarePage$thisEventHandlerProvider$2(this));
        r4.w(com.yy.hiyo.bbs.bussiness.tag.bean.x.class, w3.f.a(getThisEventHandlerProvider()));
        RecyclerView.ItemAnimator r5 = r0.c.getItemAnimator();
        if (r5 == null) goto L11;
        r5.setChangeDuration(0);
    L11:
        r0.c.setLayoutManager(new LinearLayoutManager(r6, 0, false));
        r0.c.setAdapter(r4);
        r0.c.addItemDecoration(new a(this));
        r0.b.setEventHandlerProvider(getThisEventHandlerProvider());
        CommonPostListView r7 = r0.b;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.postListView");
        CommonPostListView.G0(r7, 5, null, 2, null);
        r0.b.h0(new b(this));
        setRequestCallback(new e1(this));
        setNoDataCallback(new f1(this));
        this.k = new k1();
        this.l = new LinkedHashMap();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r2, e);
        LayoutInflater r8 = LayoutInflater.from(r2);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r0 = r1.c(r8, this, true);
        goto L7
    }

    private static final void Ac(SquarePage r4, com.yy.appbase.common.m r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        if ((r5 instanceof com.yy.appbase.common.n) == false) goto L9;
        boolean r0 = r4.h;
        List<com.yy.hiyo.bbs.base.bean.a1> r6 = ((com.yy.hiyo.bbs.bussiness.tag.bean.b0) ((com.yy.appbase.common.n) r5).a()).b();
        if (r0 == false) goto L7;
        r4.Ec(r6);
        return;
    L7:
        r4.i = r6;
        return;
    L9:
        if ((r5 instanceof com.yy.appbase.common.l) == true) goto L11;
        return;
    L11:
        if (com.yy.base.g.f == false) goto L13;
        Context r1 = r4.getContext();
        StringBuilder r2 = new StringBuilder();
        r2.append("request topics error, code=");
        com.yy.appbase.common.l r7 = (com.yy.appbase.common.l) r5;
        r2.append(r7.a());
        r2.append(", msg=");
        r2.append(r7.b());
        ToastUtils.q(r1, r2.toString(), 1);
    L13:
        r4.hideAllStatus();
        r4.showError();
    }

    private final void Bc(com.yy.hiyo.bbs.base.bean.a1 r2) {
        Cc(r2, true);
    }

    private final void Cc(com.yy.hiyo.bbs.base.bean.a1 r5, boolean r6) {
        if (Intrinsics.c(this.d, r5) == false) goto L7;
        j1 r7 = this.f;
        if (r7 == null) goto L24;
        j1.l(r7, true, null, 2, null);
        return;
    L24:
        return;
    L7:
        if (r6 == false) goto L9;
        wc();
    L9:
        this.d = r5;
        l1 r0 = uc(r5);
        j1 r1 = this.f;
        if (r1 == null) goto L12;
        r1.e();
    L12:
        CommonPostListView r2 = this.a.b;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.postListView");
        this.f = new j1(r2, r0);
        this.a.b.setTopicId(r5.a());
        j1 r3 = this.f;
        if (r3 == null) goto L15;
        r3.m();
    L15:
        j1 r4 = this.f;
        if (r4 == null) goto L18;
        r4.n();
    L18:
        if (r6 == false) goto L20;
        this.g = System.currentTimeMillis();
    L20:
        com.yy.hiyo.bbs.base.service.d r8 = (com.yy.hiyo.bbs.base.service.d) ServiceManagerProxy.getService(com.yy.hiyo.bbs.base.service.d.class);
        if (r8 == null) goto L26;
        r8.Oi(new com.yy.hiyo.bbs.base.bean.h1(r5.a()));
        return;
    }

    private final void Ec(List<com.yy.hiyo.bbs.base.bean.a1> r8) {
        hideAllStatus();
        this.b.clear();
        ArrayList r0 = new ArrayList(kotlin.collections.r.w(r8, 10));
        Iterator<T> r1 = r8.iterator();
        int r3 = 0;
    L4:
        if (r1.hasNext() == false) goto L13;
        Object r4 = r1.next();
        int r5 = r3 + 1;
        if (r3 >= 0) goto L8;
        kotlin.collections.r.v();
    L8:
        com.yy.hiyo.bbs.base.bean.a1 r6 = (com.yy.hiyo.bbs.base.bean.a1) r4;
        if (r3 != 0) goto L11;
        boolean r7 = true;
    L12:
        r0.add(new com.yy.hiyo.bbs.bussiness.tag.bean.x(r6, r7));
        r3 = r5;
        goto L4
    L11:
        r7 = false;
        goto L12
    L13:
        this.b.addAll(r0);
        this.c.notifyDataSetChanged();
        if (r8.isEmpty() == false) goto L16;
        this.a.c.setVisibility(8);
        this.a.d.setVisibility(8);
        showNoData();
        return;
    L16:
        this.a.c.setVisibility(0);
        Cc((com.yy.hiyo.bbs.base.bean.a1) kotlin.collections.r.h0(r8), false);
    }

    public static /* synthetic */ void gc(SquarePage r0, int r1) {
        lc(r0, r1);
    }

    private final SquarePage$thisEventHandlerProvider$2.a getThisEventHandlerProvider() {
        return (SquarePage$thisEventHandlerProvider$2.a) this.j.getValue();
    }

    public static /* synthetic */ void hc(SquarePage r0) {
        mc(r0);
    }

    public static /* synthetic */ void jc(SquarePage r0, com.yy.appbase.common.m r1) {
        Ac(r0, r1);
    }

    private static final void lc(SquarePage r0, int r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.showLoading();
        r0.xc();
    }

    private static final void mc(SquarePage r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.showLoading();
        r1.xc();
    }

    public static final /* synthetic */ r1 pc(SquarePage r0) {
        return r0.a;
    }

    public static final /* synthetic */ List qc(SquarePage r0) {
        return r0.b;
    }

    private final void wc() {
        com.yy.hiyo.bbs.base.bean.a1 r0 = this.d;
        if (r0 == null) goto L6;
        com.yy.hiyo.bbs.b1.a.t1(r0.a(), System.currentTimeMillis() - this.g);
        return;
    }

    private final void xc() {
        k1 r0 = this.k;
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        r0.d(true, r1).j(getLifecycleOwner(), new d1(this));
    }

    @Override // com.yy.hiyo.bbs.base.m
    public void disableRefresh() {
        com.yy.hiyo.bbs.base.m.a.a(this);
    }

    @Override // com.yy.hiyo.bbs.base.m
    @Nullable
    public com.yy.hiyo.bbs.base.bean.a1 getCurrTopic() {
        return this.d;
    }

    @NotNull
    public final k1 getTopicDataRepository() {
        return this.k;
    }

    @NotNull
    public final Map<com.yy.hiyo.bbs.base.bean.a1, l1> getTopicPageDataRepositories() {
        return this.l;
    }

    @Override // com.yy.hiyo.bbs.base.m
    @NotNull
    public View getView() {
        return this;
    }

    @Override // com.yy.architecture.a, com.yy.appbase.ui.widget.status.CommonStatusLayout, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.bbs.base.m
    public void hide() {
        com.yy.base.logger.m.l("BbsSquareSquarePage", "hide", new Object[0]);
        this.a.b.hide();
        wc();
        ((com.yy.hiyo.videorecord.s) ServiceManagerProxy.getService(com.yy.hiyo.videorecord.s.class)).BH(true);
    }

    @Override // com.yy.hiyo.bbs.base.m
    public void init() {
        com.yy.base.logger.m.l("BbsSquareSquarePage", "init", new Object[0]);
        this.h = false;
        showLoading();
        xc();
    }

    @Override // com.yy.appbase.common.event.b
    public void ne(@NotNull com.yy.appbase.common.event.a r9, @Nullable Map<String, ? extends Object> r10) {
        Intrinsics.checkNotNullParameter(r9, "event");
        if ((r9 instanceof com.yy.hiyo.bbs.bussiness.tag.event.r) == false) goto L26;
        Iterator<T> r11 = this.b.iterator();
        Integer r1 = null;
        Integer r2 = null;
        int r3 = 0;
    L6:
        if (r11.hasNext() == false) goto L17;
        Object r4 = r11.next();
        int r5 = r3 + 1;
        if (r3 >= 0) goto L10;
        kotlin.collections.r.v();
    L10:
        com.yy.hiyo.bbs.bussiness.tag.bean.x r6 = (com.yy.hiyo.bbs.bussiness.tag.bean.x) r4;
        if (Intrinsics.c(r6.b(), this.d) == false) goto L14;
        r1 = Integer.valueOf(r3);
        r6.c(false);
    L14:
        if (Intrinsics.c(r6.b(), ((com.yy.hiyo.bbs.bussiness.tag.event.r) r9).a()) == false) goto L16;
        r2 = Integer.valueOf(r3);
        r6.c(true);
    L16:
        r3 = r5;
        goto L6
    L17:
        if (r1 == null) goto L19;
        this.c.notifyItemChanged(r1.intValue());
    L19:
        if (r2 == null) goto L21;
        this.c.notifyItemChanged(r2.intValue());
    L21:
        com.yy.hiyo.bbs.bussiness.tag.event.r r12 = (com.yy.hiyo.bbs.bussiness.tag.event.r) r9;
        Bc(r12.a());
        com.yy.hiyo.bbs.b1.a.h2(r12.a().a());
        return;
    }

    @Override // com.yy.hiyo.bbs.base.m
    public void refreshData() {
        com.yy.hiyo.bbs.base.m.a.b(this);
    }

    @Override // com.yy.hiyo.bbs.base.m
    public void scrollTopRefresh(@Nullable kotlin.jvm.functions.n<? super Boolean, ? super Boolean, ? super Boolean, Unit> r2, boolean r3) {
        CommonPostListView r0 = this.a.b;
        if (r0 == null) goto L6;
        r0.g1(r2, r3);
        return;
    }

    @Override // com.yy.hiyo.bbs.base.m
    public void show() {
        com.yy.base.logger.m.l("BbsSquareSquarePage", "show", new Object[0]);
        this.a.b.show();
        this.g = System.currentTimeMillis();
        com.yy.hiyo.bbs.b1.a.s1();
    }

    @Override // com.yy.hiyo.bbs.base.m
    public void shown() {
        com.yy.base.logger.m.l("BbsSquareSquarePage", "shown", new Object[0]);
        this.h = true;
        List<com.yy.hiyo.bbs.base.bean.a1> r0 = this.i;
        if (r0 == null) goto L6;
        Intrinsics.e(r0);
        Ec(r0);
        this.i = null;
        return;
    }

    @NotNull
    public final l1 uc(@NotNull com.yy.hiyo.bbs.base.bean.a1 r3) {
        Intrinsics.checkNotNullParameter(r3, "topic");
        l1 r0 = this.l.get(r3);
        if (r0 != null) goto L6;
        l1 r1 = new l1(r3);
        this.l.put(r3, r1);
        return r1;
    L6:
        return r0;
    }
}
