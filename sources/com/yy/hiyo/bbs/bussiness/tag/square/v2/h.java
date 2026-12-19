package com.yy.hiyo.bbs.bussiness.tag.square.v2;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewParent;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.yy.appbase.common.l;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.appbase.ui.widget.tablayout.SlidingTabLayout;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.e0;
import com.yy.base.utils.r;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.v;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.bbs.base.bean.a1;
import com.yy.hiyo.bbs.base.n;
import com.yy.hiyo.bbs.base.p;
import com.yy.hiyo.bbs.bussiness.tag.bean.b0;
import com.yy.hiyo.bbs.bussiness.tag.bean.o;
import com.yy.hiyo.bbs.bussiness.tag.square.k1;
import com.yy.hiyo.bbs.bussiness.tag.square.l1;
import com.yy.hiyo.bbs.databinding.s1;
import com.yy.hiyo.channel.module.recommend.v3.widget.HomeNestedScrollView;
import com.yy.hiyo.videorecord.s;
import com.yy.weight.extensions.k;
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
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension
public final class h extends CommonStatusLayout implements n, HomeNestedScrollView.a {

    @NotNull
    public static final d r = null;

    @NotNull
    private final com.yy.hiyo.mvp.base.h a;

    @NotNull
    private final s1 b;

    @NotNull
    private final k1 c;

    @NotNull
    private final Map<a1, l1> d;

    @NotNull
    private final j f;

    @Nullable
    private a1 g;

    @Nullable
    private i h;
    private boolean i;

    @Nullable
    private b0 j;
    private boolean k;

    @Nullable
    private Runnable l;

    @Nullable
    private e m;

    @Nullable
    private String n;

    @NotNull
    private final List<TagBean> o;

    @Nullable
    private com.yy.hiyo.bbs.bussiness.tag.square.v2.b p;

    @NotNull
    private final p q;

    public static final class a implements ViewPager.OnPageChangeListener {
        final /* synthetic */ h a;

        a(h r1) {
            this.a = r1;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int r1) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int r1, float r2, int r3) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int r4) {
            h r0 = this.a;
            if (h.Ac(r0) == null) goto L5;
            boolean r1 = true;
        L6:
            h.Ec(r0, r4, r1);
            s r5 = (s) ServiceManagerProxy.getService(s.class);
            if (r5 == null) goto L10;
            r5.BH(true);
            return;
        L10:
            return;
        L5:
            r1 = false;
            goto L6
        }
    }

    public static final class b extends RecyclerView.l {
        b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r4, @NotNull View r5, @NotNull RecyclerView r6, @NotNull RecyclerView.x r7) {
            Intrinsics.checkNotNullParameter(r4, "outRect");
            Intrinsics.checkNotNullParameter(r5, "view");
            Intrinsics.checkNotNullParameter(r6, "parent");
            Intrinsics.checkNotNullParameter(r7, "state");
            super.getItemOffsets(r4, r5, r6, r7);
            int r8 = r6.getChildAdapterPosition(r5);
            boolean r9 = e0.i();
            int r2 = 0;
            RecyclerView.Adapter r10 = r6.getAdapter();
            if (r9 == false) goto L11;
            if (r10 == null) goto L7;
            r2 = r10.getItemCount();
        L7:
            if (r8 >= (r2 - 1)) goto L9;
            int r11 = w0.d(1.0f);
        L10:
            r4.left = r11;
            return;
        L9:
            r11 = w0.d(11.0f);
            goto L10
        L11:
            if (r10 == null) goto L14;
            r2 = r10.getItemCount();
        L14:
            if (r8 >= (r2 - 1)) goto L16;
            int r12 = w0.d(1.0f);
        L17:
            r4.right = r12;
            return;
        L16:
            r12 = w0.d(11.0f);
            goto L17
        }
    }

    public static final class c implements com.yy.hiyo.bbs.bussiness.tag.square.v2.b.a {
        final /* synthetic */ h a;

        c(h r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.bbs.bussiness.tag.square.v2.b.a
        public void a(@NotNull TagBean r2) {
            Intrinsics.checkNotNullParameter(r2, "bean");
            h.Cc(this.a, r2.getMId());
        }
    }

    public static final class d {
        private d() {
        }

        public /* synthetic */ d(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class e implements Runnable {

        @NotNull
        private final i a;

        public e(@NotNull i r2) {
            Intrinsics.checkNotNullParameter(r2, "tabPage");
            this.a = r2;
        }

        @NotNull
        public final i a() {
            return this.a;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.shown();
        }
    }

    public static final class f implements com.yy.appbase.common.c {
        final /* synthetic */ h a;

        f(h r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.common.c
        public void onFinish() {
            h.xc(this.a).c.w();
            this.a.hideAllStatus();
            h.Fc(this.a);
            h r0 = this.a;
            AbstractWindow r1 = h.wc(r0, r0);
            if (r1 == null) goto L5;
            String r2 = r1.getName();
        L7:
            if (Intrinsics.c("HomePageNew", r2) == false) goto L10;
            m.l("SquareTabView", "onFinish,toast 1", new Object[0]);
            h.Bc(this.a).d();
            return;
        L10:
            return;
        L5:
            r2 = null;
            goto L7
        }
    }

    @SourceDebugExtension
    public static final class g implements Runnable {
        final /* synthetic */ List a;

        public g(List r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            StringBuilder r0 = new StringBuilder();
            int r1 = this.a.size();
            int r2 = 0;
        L3:
            if (r2 >= r1) goto L9;
            if (r2 == (this.a.size() - 1)) goto L7;
            String r3 = ((TagBean) this.a.get(r2)).getMId() + '#';
        L8:
            r0.append(r3);
            r2 = r2 + 1;
            goto L3
        L7:
            r3 = ((TagBean) this.a.get(r2)).getMId();
            goto L8
        L9:
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "hot_tag_subject_model_show").p("tag_id", r0.toString()));
        }
    }

    static {
        r = new d(null);
    }

    public h(@NotNull com.yy.hiyo.mvp.base.h r8) {
        Intrinsics.checkNotNullParameter(r8, "mvpContext");
        super(r8.getContext());
        this.a = r8;
        Context r9 = getContext();
        Intrinsics.checkNotNullExpressionValue(r9, "context");
        LayoutInflater r2 = LayoutInflater.from(r9);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        s1 r10 = s1.b(r2, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r10, "bindingInflate(this, Lay…eTabViewBinding::inflate)");
        this.b = r10;
        this.c = new k1();
        this.d = new LinkedHashMap();
        j r0 = new j(this.a, this);
        this.f = r0;
        ArrayList r3 = new ArrayList();
        this.o = r3;
        p r4 = new p(false, 1, null);
        this.q = r4;
        r10.g.setAdapter(r0);
        r10.f.setViewPager(r10.g);
        r10.g.addOnPageChangeListener(new a(this));
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        this.p = new com.yy.hiyo.bbs.bussiness.tag.square.v2.b(r5, r3);
        r10.b.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        r10.b.setAdapter(this.p);
        r10.b.addItemDecoration(new b());
        com.yy.hiyo.bbs.bussiness.tag.square.v2.b r1 = this.p;
        if (r1 == null) goto L10;
        r1.w(new c(this));
    L10:
        r10.c.T(new com.yy.hiyo.bbs.bussiness.tag.square.v2.c(this));
        r10.d.setOuterCallback(this);
        setRequestCallback(new com.yy.hiyo.bbs.bussiness.tag.square.v2.d(this));
        setNoDataCallback(new com.yy.hiyo.bbs.bussiness.tag.square.v2.e(this));
        SlidingTabLayout r11 = r10.f;
        Intrinsics.checkNotNullExpressionValue(r11, "binding.topicSlidingTabs");
        k.V(r11, 0.0f, 0.0f, 3, null);
        r4.b(this);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r9, e);
        LayoutInflater r12 = LayoutInflater.from(r9);
        Intrinsics.checkNotNullExpressionValue(r12, "from(context)");
        r10 = s1.b(r12, this);
        goto L7
    }

    public static final /* synthetic */ a1 Ac(h r0) {
        return r0.g;
    }

    public static final /* synthetic */ p Bc(h r0) {
        return r0.q;
    }

    public static final /* synthetic */ void Cc(h r0, String r1) {
        r0.Sc(r1);
    }

    public static final /* synthetic */ void Ec(h r0, int r1, boolean r2) {
        r0.Yc(r1, r2);
    }

    public static final /* synthetic */ void Fc(h r0) {
        r0.ad();
    }

    private final void Ic(boolean r4) {
        e r0 = this.m;
        if (r0 != null) goto L5;
    L7:
        i r1 = this.h;
        if (r1 == null) goto L11;
        r1.jc(r4);
        return;
    L11:
        return;
    L5:
        if (Intrinsics.c(r0.a(), this.h) == false) goto L7;
        u.Y(r0);
        this.m = null;
        goto L7
    }

    static /* synthetic */ void Jc(h r0, boolean r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = true;
    L5:
        r0.Ic(r1);
    }

    private final void Kc(boolean r3, boolean r4) {
        i r0 = this.h;
        if (r0 == null) goto L5;
        r0.pc(r4);
    L5:
        e r5 = this.m;
        if (r5 == null) goto L8;
        u.Y(r5);
    L8:
        if (r3 == false) goto L12;
        i r6 = this.h;
        if (r6 == null) goto L12;
        Intrinsics.e(r6);
        e r7 = new e(r6);
        u.X(r7, 300);
        this.m = r7;
        return;
    L12:
        i r8 = this.h;
        if (r8 == null) goto L17;
        r8.shown();
        return;
    }

    static /* synthetic */ void Mc(h r0, boolean r1, boolean r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = true;
    L5:
        r0.Kc(r1, r2);
    }

    private final AbstractWindow Nc(View r3) {
        if ((r3 instanceof AbstractWindow) == true) goto L14;
        View r0 = null;
        if (r3 == null) goto L8;
        ViewParent r4 = r3.getParent();
    L10:
        if ((r4 instanceof View) == false) goto L13;
        r0 = (View) r4;
    L13:
        return Nc(r0);
    L8:
        r4 = null;
        goto L10
    L14:
        return (AbstractWindow) r3;
    }

    private final void Sc(String r10) {
        v.r().e(com.yy.appbase.a.s.a, new com.yy.hiyo.bbs.base.bean.w0(r10, 4, false, 4, null));
        cd(r10);
    }

    private final void Tc(boolean r4) {
        k1 r0 = this.c;
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        r0.d(r4, r1).j(this.a.G2(), new com.yy.hiyo.bbs.bussiness.tag.square.v2.g(this));
    }

    private static final void Uc(h r4, com.yy.appbase.common.m r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        if ((r5 instanceof com.yy.appbase.common.n) == false) goto L9;
        boolean r0 = r4.k;
        b0 r6 = (b0) ((com.yy.appbase.common.n) r5).a();
        if (r0 == false) goto L7;
        r4.gd(r6);
        return;
    L7:
        r4.j = r6;
        return;
    L9:
        if ((r5 instanceof l) == true) goto L11;
        return;
    L11:
        if (com.yy.base.g.f == false) goto L13;
        Context r1 = r4.getContext();
        StringBuilder r2 = new StringBuilder();
        r2.append("request topics error, code=");
        l r7 = (l) r5;
        r2.append(r7.a());
        r2.append(", msg=");
        r2.append(r7.b());
        ToastUtils.q(r1, r2.toString(), 1);
    L13:
        Runnable r8 = r4.l;
        if (r8 == null) goto L16;
        u.Y(r8);
        r4.l = null;
    L16:
        r4.hideAllStatus();
        r4.b.f.setVisibility(8);
        r4.showError();
    }

    private static final void Vc(h r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.showLoading();
    }

    private final void Yc(int r5, boolean r6) {
        if (r5 >= 0) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == true) goto L10;
        return;
    L10:
        a1 r3 = this.f.c(r5);
        if (Intrinsics.c(r3, this.g) == false) goto L13;
        return;
    L13:
        Jc(this, false, 1, null);
        this.g = r3;
        this.h = this.f.d(r5);
        if (this.i == false) goto L17;
        Mc(this, r6, false, 2, null);
        return;
    L17:
        return;
    L5:
        if (r5 >= this.f.getCount()) goto L7;
        r2 = true;
        goto L8
    }

    private final void ad() {
        hd(this.c.b());
    }

    private final void bd() {
        int r0 = this.b.f.getCurrentTab();
        if (this.d.isEmpty() == false) goto L5;
        showLoading();
    L5:
        i r1 = this.f.d(r0);
        if (r1 == null) goto L9;
        r1.a9(false, new f(this));
        return;
    }

    private final void cd(String r4) {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "hot_tag_subject_model_click").p("tag_id", r4));
    }

    private final void dd(List<TagBean> r5) {
        com.yy.weight.extensions.a.C2724a r0 = com.yy.weight.extensions.a.C2724a.b;
        u.T(new g(r5), 0, r0.a());
    }

    private final void ed(int r2, boolean r3) {
        if (r2 >= 0) goto L4;
        return;
    L4:
        if (r2 < this.f.getCount()) goto L6;
        return;
    L6:
        if (r2 == this.b.f.getCurrentTab()) goto L9;
        this.b.f.v(r2, r3);
    L9:
        if (this.g != null) goto L14;
        Yc(r2, false);
        return;
    }

    public static /* synthetic */ void gc(h r0, com.yy.appbase.common.m r1) {
        Uc(r0, r1);
    }

    private final void gd(b0 r2) {
        Runnable r0 = this.l;
        if (r0 == null) goto L5;
        u.Y(r0);
        this.l = null;
    L5:
        hideAllStatus();
        if (r2 != null) goto L8;
        showNoData();
        return;
    L8:
        if (r2.b().isEmpty() == true) goto L10;
    L12:
        id(r2.b());
        ad();
        return;
    L10:
        if (r2.a().c().isEmpty() == false) goto L12;
        showNoData();
        goto L12
    }

    public static /* synthetic */ void hc(h r0) {
        Vc(r0);
    }

    private final void hd(o r7) {
        this.o.clear();
        if (r7 != null) goto L5;
    L17:
        com.yy.hiyo.bbs.bussiness.tag.square.v2.b r8 = this.p;
        if (r8 == null) goto L20;
        r8.notifyDataSetChanged();
    L20:
        this.b.b.setVisibility(8);
        return;
    L5:
        if ((!r7.c().isEmpty()) == false) goto L17;
        int r1 = 0;
        this.b.b.setVisibility(0);
        Iterator<TagBean> r0 = r7.c().iterator();
    L8:
        if (r0.hasNext() == false) goto L13;
        int r2 = r1 + 1;
        TagBean r3 = r0.next();
        if (r1 >= r7.a().size()) goto L12;
        r3.setPostCount(r7.a().get(r1).longValue());
    L12:
        this.o.add(r3);
        r1 = r2;
        goto L8
    L13:
        com.yy.hiyo.bbs.bussiness.tag.square.v2.b r4 = this.p;
        if (r4 == null) goto L16;
        r4.notifyDataSetChanged();
    L16:
        dd(r7.c());
    }

    private final void id(List<a1> r2) {
        this.f.e(r2);
        this.b.f.r();
        if (r2.isEmpty() == false) goto L5;
        showNoData();
        this.b.f.setVisibility(8);
        return;
    L5:
        this.b.f.setVisibility(0);
        if (r.e(this.n) == true) goto L8;
        String r3 = this.n;
        Intrinsics.e(r3);
        setSquareToTargetTopicTab(r3);
        this.n = null;
        return;
    L8:
        ed(0, false);
    }

    public static /* synthetic */ void jc(h r0, int r1) {
        qc(r0, r1);
    }

    public static /* synthetic */ void lc(h r0, com.scwang.smartrefresh.layout.api.i r1) {
        pc(r0, r1);
    }

    public static /* synthetic */ void mc(h r0) {
        uc(r0);
    }

    private static final void pc(h r1, com.scwang.smartrefresh.layout.api.i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        r1.bd();
    }

    private static final void qc(h r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.appbase.recommend.base.a.C0758a.e(r2, false, 1, null);
    }

    private static final void uc(h r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        com.yy.appbase.recommend.base.a.C0758a.e(r3, false, 1, null);
    }

    public static final /* synthetic */ AbstractWindow wc(h r0, View r1) {
        return r0.Nc(r1);
    }

    public static final /* synthetic */ s1 xc(h r0) {
        return r0.b;
    }

    @Override // com.yy.hiyo.channel.module.recommend.v3.widget.HomeNestedScrollView.a
    public void Na(boolean r1) {
        HomeNestedScrollView.a.C1494a.a(this, r1);
    }

    @NotNull
    public final l1 Oc(@NotNull a1 r3) {
        Intrinsics.checkNotNullParameter(r3, "topic");
        l1 r0 = this.d.get(r3);
        if (r0 != null) goto L6;
        l1 r1 = new l1(r3);
        this.d.put(r3, r1);
        return r1;
    L6:
        return r0;
    }

    @Override // com.yy.hiyo.channel.module.recommend.v3.widget.HomeNestedScrollView.a
    public void c5(boolean r2) {
        this.b.c.L(r2);
    }

    @Override // com.yy.hiyo.bbs.base.n
    @Nullable
    public a1 getCurrTopic() {
        return this.g;
    }

    @NotNull
    public final com.yy.hiyo.mvp.base.h getMvpContext() {
        return this.a;
    }

    @NotNull
    public final k1 getTopicDataRepository() {
        return this.c;
    }

    @NotNull
    public final Map<a1, l1> getTopicPageDataRepositories() {
        return this.d;
    }

    @Override // com.yy.appbase.recommend.base.a
    @NotNull
    public View getView() {
        return this;
    }

    @Override // com.yy.appbase.ui.widget.status.CommonStatusLayout, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.appbase.recommend.base.a
    public void loadMore(int r1) {
    }

    @Override // com.yy.appbase.recommend.base.a
    public void onAttach(boolean r4) {
        m.l("SquareTabView", "onAttach isReAttach=" + r4, new Object[0]);
        if (r4 == true) goto L6;
        Runnable r5 = new com.yy.hiyo.bbs.bussiness.tag.square.v2.f(this);
        this.l = r5;
        u.W(r5);
        Tc(true);
        return;
    }

    @Override // com.yy.appbase.recommend.base.a
    public void onPageHide() {
        m.l("SquareTabView", "onPageHide", new Object[0]);
        this.i = false;
        Ic(false);
    }

    @Override // com.yy.appbase.recommend.base.a
    public void onPageShow() {
        m.l("SquareTabView", "onPageShow", new Object[0]);
        this.i = true;
        if (this.j != null) goto L6;
        Kc(false, false);
        return;
    }

    @Override // com.yy.appbase.recommend.base.a
    public void onPageShown() {
        m.l("SquareTabView", "onPageShown", new Object[0]);
        this.k = true;
        if (this.j == null) goto L6;
        m.l("SquareTabView", "show pending data", new Object[0]);
        gd(this.j);
        this.j = null;
        return;
    }

    @Override // com.yy.appbase.recommend.base.a
    public void publishPost(@Nullable Object r1) {
        n.a.d(this, r1);
    }

    @Override // com.yy.appbase.recommend.base.a
    public void refreshData(boolean r1) {
        id(kotlin.collections.r.m());
        hd(null);
        showLoading();
        Tc(false);
    }

    @Override // com.yy.appbase.recommend.base.a
    public void refreshTabPage() {
        bd();
    }

    @Override // com.yy.appbase.recommend.base.a
    public void scrollTopRefresh(@Nullable kotlin.jvm.functions.n<? super Boolean, ? super Boolean, ? super Boolean, Unit> r1, boolean r2) {
        i r3 = this.h;
        if (r3 == null) goto L6;
        r3.mc(r1);
        return;
    }

    @Override // com.yy.appbase.recommend.base.a
    public void setRefreshCallback(@NotNull com.yy.appbase.recommend.base.b r1) {
        n.a.f(this, r1);
    }

    @Override // com.yy.appbase.recommend.base.a
    public void setSource(int r1) {
        n.a.g(this, r1);
    }

    @Override // com.yy.hiyo.bbs.base.n
    public void setSquareToTargetTopicTab(@NotNull String r8) {
        Intrinsics.checkNotNullParameter(r8, "topicId");
        if (this.f.getCount() <= 0) goto L23;
        bd();
        m.l("SquareTabView", "setSquareToTargetTopicTab need refresh tab data!!", new Object[0]);
        a1 r0 = this.g;
        if (r0 == null) goto L7;
        String r1 = r0.a();
    L9:
        if (Intrinsics.c(r1, r8) == false) goto L12;
        m.l("SquareTabView", "setSquareToTargetTopicTab current tab is the topicId: %s", new Object[]{r8});
        return;
    L12:
        Iterator<a1> r2 = this.f.b().iterator();
        int r4 = 0;
    L14:
        if (r2.hasNext() == false) goto L20;
        int r5 = r4 + 1;
        if (Intrinsics.c(r2.next().a(), r8) == true) goto L17;
        r4 = r5;
        goto L14
    L17:
        ed(r4, false);
        m.l("SquareTabView", "setSquareToTargetTopicTab to index: %s  topicId: %s", new Object[]{Integer.valueOf(r4), r8});
        return;
    L20:
        m.l("SquareTabView", "setSquareToTargetTopicTab not find topicId: %s", new Object[]{r8});
        if (this.g != null) goto L27;
        ed(0, false);
        return;
    L27:
        return;
    L7:
        r1 = null;
        goto L9
    L23:
        m.l("SquareTabView", "setSquareToTargetTopicTab need wait page init, topicId: %s", new Object[]{r8});
        this.n = r8;
    }

    @Override // com.yy.appbase.recommend.base.a
    public void setUpdateText(@Nullable String r1) {
        n.a.h(this, r1);
    }
}
