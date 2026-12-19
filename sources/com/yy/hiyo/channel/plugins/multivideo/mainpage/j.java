package com.yy.hiyo.channel.plugins.multivideo.mainpage;

import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.e0;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.dyres.api.DyResLoader;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class j extends YYConstraintLayout implements com.yy.hiyo.channel.plugins.multivideo.mainpage.item.a {
    private static final int A = 0;

    @NotNull
    private static final String B = null;

    @NotNull
    private static final String C = null;

    @NotNull
    private static final String D = null;

    @NotNull
    public static final a w = null;

    @NotNull
    private static final String x = null;
    private static final long y = 0;
    private static final int z = 0;

    @NotNull
    private List<com.yy.hiyo.channel.plugins.multivideo.mainpage.data.c> d;
    private RecyclerView f;

    @NotNull
    private me.drakeet.multitype.f g;

    @NotNull
    private final Context h;

    @Nullable
    private final l i;
    private boolean j;

    @Nullable
    private String k;
    private int l;
    private long m;
    private BottomSheetBehavior<ConstraintLayout> n;
    private boolean o;
    private boolean p;

    @NotNull
    private final List<String> q;
    private boolean r;

    @NotNull
    private String s;

    @NotNull
    private final com.yy.hiyo.channel.plugins.multivideo.databinding.h t;

    @NotNull
    private final com.yy.hiyo.channel.plugins.multivideo.databinding.g u;

    @NotNull
    private final Runnable v;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements View.OnClickListener {
        final /* synthetic */ j a;

        b(j r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(@Nullable View r2) {
            this.a.w4();
            l r3 = j.H3(this.a);
            if (r3 == null) goto L5;
            r3.a8(2);
        L5:
            l r4 = j.H3(this.a);
            if (r4 == null) goto L9;
            r4.cC();
            return;
        }
    }

    public static final class c implements View.OnClickListener {
        final /* synthetic */ j a;

        c(j r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(@Nullable View r1) {
            this.a.v4();
            this.a.getMoreDataList();
        }
    }

    public static final class d extends BottomSheetBehavior.BottomSheetCallback {
        final /* synthetic */ j a;

        d(j r1) {
            this.a = r1;
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
        public void onSlide(@NotNull View r2, float r3) {
            Intrinsics.checkNotNullParameter(r2, "p0");
            if (j.D3(this.a) == false) goto L6;
            j.C3(this.a).l.setAlpha(r3);
            return;
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
        public void onStateChanged(@NotNull View r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "p0");
            if (r3 != 3) goto L6;
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20045047").p("function_id", "room_list_stretching_click"));
            return;
        }
    }

    public static final class e extends RecyclerView.l {
        private final int a;
        private final int b;
        private final int c;

        e() {
            this.a = w0.d(5.0f);
            this.b = w0.d(10.0f);
            this.c = w0.d(15.0f);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            ViewGroup.LayoutParams r6 = r3.getLayoutParams();
            Intrinsics.f(r6, "null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams");
            int r7 = ((StaggeredGridLayoutManager.LayoutParams) r6).c();
            boolean r8 = e0.i();
            if ((r7 % 2) != 0) goto L10;
            if (r8 == false) goto L6;
            int r9 = this.a;
        L7:
            if (r8 == false) goto L9;
        L8:
            int r10 = this.c;
        L15:
            r2.set(r9, 0, r10, this.b);
            return;
        L9:
            r10 = this.a;
            goto L15
        L6:
            r9 = this.c;
            goto L7
        L10:
            if (r8 == false) goto L12;
            r9 = this.c;
        L13:
            if (r8 == false) goto L8;
        L12:
            r9 = this.a;
            goto L13
        }
    }

    static {
        w = new a(null);
        x = "MultiVideoMainPage";
        y = 10000;
        int r0 = w0.j(com.yy.base.g.b);
        z = r0;
        int r1 = w0.g(com.yy.base.g.b) - com.yy.appbase.f.x;
        A = r1;
        String r2 = x1.v(r0 / 2, r1 / 2, true);
        Intrinsics.checkNotNullExpressionValue(r2, "getThumbnailPostfixPx(\n …H / 2, true\n            )");
        B = r2;
        String r3 = x1.v(r0, r1 / 2, true);
        Intrinsics.checkNotNullExpressionValue(r3, "getThumbnailPostfixPx(\n …H / 2, true\n            )");
        C = r3;
        String r4 = x1.v(r0, r1, true);
        Intrinsics.checkNotNullExpressionValue(r4, "getThumbnailPostfixPx(\n …HEIGH, true\n            )");
        D = r4;
    }

    public j(@NotNull Context r6, boolean r7, @NotNull l r8) {
        Intrinsics.checkNotNullParameter(r6, "context");
        Intrinsics.checkNotNullParameter(r8, "callback");
        super(r6);
        this.d = new ArrayList();
        this.j = true;
        this.q = new ArrayList();
        this.s = "";
        Context r3 = getContext();
        Intrinsics.checkNotNullExpressionValue(r3, "context");
        LayoutInflater r1 = LayoutInflater.from(r3);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.plugins.multivideo.databinding.h r0 = com.yy.hiyo.channel.plugins.multivideo.databinding.h.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r0, "bindingInflate(this, Lay…MainPageBinding::inflate)");
        this.t = r0;
        com.yy.hiyo.channel.plugins.multivideo.databinding.g r2 = com.yy.hiyo.channel.plugins.multivideo.databinding.g.a(r0.b());
        Intrinsics.checkNotNullExpressionValue(r2, "bind(binding.root)");
        this.u = r2;
        this.h = r6;
        this.i = r8;
        this.g = new me.drakeet.multitype.f(this.d);
        this.p = r7;
        K3();
        this.v = new com.yy.hiyo.channel.plugins.multivideo.mainpage.a(this);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r3, e);
        LayoutInflater r4 = LayoutInflater.from(r3);
        Intrinsics.checkNotNullExpressionValue(r4, "from(context)");
        r0 = com.yy.hiyo.channel.plugins.multivideo.databinding.h.c(r4, this, true);
        goto L7
    }

    public static /* synthetic */ void B3(j r0, View r1) {
        O3(r0, r1);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.plugins.multivideo.databinding.h C3(j r0) {
        return r0.t;
    }

    public static final /* synthetic */ boolean D3(j r0) {
        return r0.o;
    }

    public static final /* synthetic */ l H3(j r0) {
        return r0.i;
    }

    private final void K3() {
        m.l(x, "createView", new Object[0]);
        DyResLoader r0 = DyResLoader.a;
        YYSvgaImageView r2 = this.t.j;
        com.yy.hiyo.dyres.inner.d r3 = com.yy.hiyo.channel.plugins.multivideo.b.a;
        Intrinsics.checkNotNullExpressionValue(r3, "multi_video_main_page_loading");
        r0.m(r2, r3, true);
        YYSvgaImageView r4 = this.t.g.o;
        com.yy.hiyo.dyres.inner.d r5 = com.yy.hiyo.channel.plugins.multivideo.b.b;
        Intrinsics.checkNotNullExpressionValue(r5, "multi_video_main_page_video_tip");
        r0.m(r4, r5, false);
        this.t.f.setOnClickListener(new com.yy.hiyo.channel.plugins.multivideo.mainpage.c(this));
        this.t.k.setOnClickListener(new com.yy.hiyo.channel.plugins.multivideo.mainpage.d(this));
        this.t.g.o.setOnClickListener(new com.yy.hiyo.channel.plugins.multivideo.mainpage.e(this));
        this.u.h.setOnClickListener(new f(this));
        this.u.g.setText(p1.o("%d ", new Object[]{Integer.valueOf(this.l)}));
        a4();
        Y3();
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L15;
        CommonStatusLayout r1 = this.t.i;
        if (r1 == null) goto L8;
        r1.setVisibility(0);
    L8:
        CommonStatusLayout r6 = this.t.i;
        if (r6 == null) goto L11;
        r6.showNetworkError();
    L11:
        CommonStatusLayout r7 = this.u.b;
        if (r7 == null) goto L14;
        r7.showNetworkError();
    L14:
        X3();
    L24:
        this.t.i.setOnStatusClickListener(new b(this));
        this.u.b.setOnStatusClickListener(new c(this));
        this.u.i.setOnClickListener(new g(this));
        this.t.c.setOnClickListener(new h(this));
        return;
    L15:
        v4();
        w4();
        l r8 = this.i;
        if (r8 == null) goto L18;
        r8.a8(0);
    L18:
        l r9 = this.i;
        if (r9 == null) goto L21;
        r9.cC();
    L21:
        l r10 = this.i;
        if (r10 == null) goto L24;
        r10.lI(0);
        goto L24
    }

    private static final void L3(j r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        l r2 = r0.i;
        if (r2 == null) goto L6;
        r2.f();
        return;
    }

    private static final void M3(j r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.e4();
        if (r0.r == true) goto L5;
        r0.d4(r0.k);
        return;
    L5:
        r0.T3();
    }

    private static final void N3(j r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.e4();
        if (r0.r == true) goto L5;
        r0.d4(r0.k);
        return;
    L5:
        r0.T3();
    }

    private static final void O3(j r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.S3();
        r0.R3();
    }

    private static final void P3(j r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.v4();
        r2.m = 0;
        r2.j = true;
        l r4 = r2.i;
        if (r4 == null) goto L5;
        r4.lI(0);
    L5:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20045525").p("function_id", "preview_refresh_click").p("uid", String.valueOf(com.yy.appbase.account.b.n())));
    }

    private static final void Q3(j r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        l r4 = r2.i;
        if (r4 == null) goto L6;
        r4.m3();
    L6:
        if (r.e(r2.s) == true) goto L8;
        r2.d4(r2.s);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20045525").p("function_id", "multiple_video_distribution_creation_entry_click").p("uid", String.valueOf(com.yy.appbase.account.b.n())).p("room_id", r2.s));
        return;
    L8:
        l r5 = r2.i;
        if (r5 == null) goto L13;
        r5.Ns();
        return;
    }

    private static final void c4(j r1, com.scwang.smartrefresh.layout.api.i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        if (r.f(r1.d) == false) goto L9;
        SmartRefreshLayout r3 = r1.u.d;
        if (r3 == null) goto L7;
        r3.r();
    L7:
        m.l(x, "roomList为空 不允许加载更多", new Object[0]);
        return;
    L9:
        r1.getMoreDataList();
    }

    private static final void f4(j r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        CommonStatusLayout r2 = r1.u.b;
        if (r2 == null) goto L6;
        r2.showError();
        return;
    }

    private final void l4() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20045525").p("function_id", "multiple_video_distribution_creation_entry_click").p("uid", String.valueOf(com.yy.appbase.account.b.n())));
    }

    public static /* synthetic */ boolean r3(View r0, MotionEvent r1) {
        return u4(r0, r1);
    }

    public static /* synthetic */ void s3(j r0, View r1) {
        P3(r0, r1);
    }

    public static /* synthetic */ void t3(j r0) {
        f4(r0);
    }

    private final void t4() {
        X3();
        this.t.g.b.setVisibility(0);
        this.t.g.n.setVisibility(0);
        this.t.g.n.setOnTouchListener(new com.yy.hiyo.channel.plugins.multivideo.mainpage.b());
        this.t.g.o.setVisibility(0);
        if (this.t.g.o.m() == false) goto L5;
        return;
    L5:
        this.t.g.o.A();
    }

    public static /* synthetic */ void u3(j r0, View r1) {
        M3(r0, r1);
    }

    private static final boolean u4(View r0, MotionEvent r1) {
        return true;
    }

    public static /* synthetic */ void v3(j r0, View r1) {
        Q3(r0, r1);
    }

    public static /* synthetic */ void w3(j r0, com.scwang.smartrefresh.layout.api.i r1) {
        c4(r0, r1);
    }

    public static /* synthetic */ void y3(j r0, View r1) {
        L3(r0, r1);
    }

    public static /* synthetic */ void z3(j r0, View r1) {
        N3(r0, r1);
    }

    public final void A4(long r4) {
        m.d(x, "更新视频列表错误 code:" + r4, new Object[0]);
        W3();
        if (r.t(this.d) > 0) goto L8;
        CommonStatusLayout r5 = this.u.b;
        if (r5 == null) goto L9;
        r5.showError();
        return;
    L9:
        return;
    }

    public final void J3() {
        int r0 = this.q.size();
        RecycleImageView r1 = this.t.g.g;
        boolean r2 = true;
        int r3 = 8;
        if (r0 != 1) goto L5;
        int r5 = 0;
    L6:
        r1.setVisibility(r5);
        RecycleImageView r4 = this.t.g.h;
        if (r0 != 2) goto L9;
        int r6 = 0;
    L10:
        r4.setVisibility(r6);
        RecycleImageView r7 = this.t.g.i;
        if (2 > r0) goto L14;
        if (r0 >= 4) goto L14;
    L15:
        if (r2 == false) goto L17;
        int r8 = 0;
    L18:
        r7.setVisibility(r8);
        RecycleImageView r9 = this.t.g.k;
        if (r0 < 3) goto L21;
        int r10 = 0;
    L22:
        r9.setVisibility(r10);
        RecycleImageView r11 = this.t.g.m;
        if (r0 < 3) goto L25;
        int r12 = 0;
    L26:
        r11.setVisibility(r12);
        RecycleImageView r13 = this.t.g.l;
        if (r0 < 4) goto L29;
        int r14 = 0;
    L30:
        r13.setVisibility(r14);
        RecycleImageView r15 = this.t.g.j;
        if (r0 < 4) goto L33;
        r3 = 0;
    L33:
        r15.setVisibility(r3);
        return;
    L29:
        r14 = 8;
        goto L30
    L25:
        r12 = 8;
        goto L26
    L21:
        r10 = 8;
        goto L22
    L17:
        r8 = 8;
    L14:
        r2 = false;
        goto L15
    L9:
        r6 = 8;
        goto L10
    L5:
        r5 = 8;
        goto L6
    }

    public final void R3() {
        m.l(x, "enterRandomRoom", new Object[0]);
        l r0 = this.i;
        if (r0 == null) goto L6;
        r0.FC();
        return;
    }

    public final void S3() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20045047").p("function_id", "room_matching_button_click"));
    }

    public final void T3() {
        if (r.e(this.s) == true) goto L5;
        d4(this.s);
    L8:
        l4();
        return;
    L5:
        l r0 = this.i;
        if (r0 == null) goto L8;
        r0.Ns();
        goto L8
    }

    public final void V3() {
        this.t.i.setVisibility(8);
    }

    public final void W3() {
        m.l(x, "hideLoading", new Object[0]);
        u.Z(this.v);
        CommonStatusLayout r0 = this.u.b;
        if (r0 == null) goto L5;
        r0.hideLoading();
    L5:
        SmartRefreshLayout r1 = this.u.d;
        if (r1 == null) goto L9;
        r1.r();
        return;
    }

    public final void X3() {
        m.l(x, "stopLoadSvga", new Object[0]);
        this.t.d.setVisibility(8);
        YYView r0 = this.t.l;
        BottomSheetBehavior<ConstraintLayout> r2 = this.n;
        if (r2 != null) goto L6;
        Intrinsics.x("bottomSheetBehavior");
        r2 = null;
    L6:
        if (r2.getState() != 4) goto L8;
        float r3 = 0.0f;
    L9:
        r0.setAlpha(r3);
        this.o = true;
        if (this.t.j.m() == false) goto L12;
        this.t.j.I();
    L12:
        this.t.j.setVisibility(8);
        return;
    L8:
        r3 = 1.0f;
        goto L9
    }

    public final void Y3() {
        m.l(x, "initBottomSheet", new Object[0]);
        BottomSheetBehavior<ConstraintLayout> r0 = BottomSheetBehavior.from(this.t.b);
        Intrinsics.checkNotNullExpressionValue(r0, "from(binding.clListPage)");
        this.n = r0;
        BottomSheetBehavior<ConstraintLayout> r1 = null;
        if (r0 != null) goto L6;
        Intrinsics.x("bottomSheetBehavior");
        r0 = null;
    L6:
        if (this.p == false) goto L8;
        int r3 = 3;
    L9:
        r0.setState(r3);
        BottomSheetBehavior<ConstraintLayout> r2 = this.n;
        if (r2 != null) goto L12;
        Intrinsics.x("bottomSheetBehavior");
    L13:
        r1.setBottomSheetCallback(new d(this));
        return;
    L12:
        r1 = r2;
        goto L13
    L8:
        r3 = 4;
        goto L9
    }

    public final void a4() {
        m.l(x, "initListView", new Object[0]);
        YYRecyclerView r0 = new YYRecyclerView(this.h, "MultiVideoMainPage");
        this.f = r0;
        r0.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        CommonStatusLayout r1 = this.u.b;
        RecyclerView r2 = null;
        if (r1 == null) goto L8;
        RecyclerView r3 = this.f;
        if (r3 != null) goto L7;
        Intrinsics.x("mListView");
        r3 = null;
    L7:
        r1.addView(r3);
    L8:
        RecyclerView r4 = this.f;
        if (r4 != null) goto L11;
        Intrinsics.x("mListView");
        r4 = null;
    L11:
        r4.setLayoutManager(new StaggeredGridLayoutManager(2, 1));
        this.g.w(com.yy.hiyo.channel.plugins.multivideo.mainpage.data.d.class, com.yy.hiyo.channel.plugins.multivideo.mainpage.item.c.g.a(this));
        this.g.w(com.yy.hiyo.channel.plugins.multivideo.mainpage.data.e.class, com.yy.hiyo.channel.plugins.multivideo.mainpage.item.e.g.a(this));
        RecyclerView r5 = this.f;
        if (r5 != null) goto L14;
        Intrinsics.x("mListView");
        r5 = null;
    L14:
        r5.setAdapter(this.g);
        RecyclerView r6 = this.f;
        if (r6 != null) goto L17;
        Intrinsics.x("mListView");
    L18:
        r2.addItemDecoration(new e());
        this.u.d.R(new i(this));
        return;
    L17:
        r2 = r6;
        goto L18
    }

    public final void d4(@Nullable String r2) {
        if (r2 == null) goto L7;
        l r0 = this.i;
        if (r0 == null) goto L8;
        r0.b8(r2);
        return;
    L8:
        return;
    }

    public final void e4() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20045047").p("function_id", "add_room_button_click").p("uid", String.valueOf(com.yy.appbase.account.b.n())));
    }

    public final void getMoreDataList() {
        m.l(x, "getMoreDataList", new Object[0]);
        if (this.j == true) goto L6;
        W3();
        ToastUtils.q(getContext(), x0.k(R.string.no_more_multi_video_list_data), 0);
        return;
    L6:
        l r0 = this.i;
        if (r0 == null) goto L10;
        r0.lI(this.m);
        return;
    }

    @NotNull
    public final YYFrameLayout getVideoPreviewContainer() {
        YYFrameLayout r0 = this.t.g.c;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.layoutMultiVideo…inAvatarBg.flVideoPreview");
        return r0;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void i4() {
        t4();
        this.r = true;
        this.t.k.setText(x0.k(R.string.multi_video_main_page_create_room_btn));
    }

    public final void j4() {
        BottomSheetBehavior<ConstraintLayout> r0 = this.n;
        if (r0 != null) goto L5;
        Intrinsics.x("bottomSheetBehavior");
        r0 = null;
    L5:
        r0.setState(3);
        t4();
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20045525").p("function_id", "automatically_distribution_show").p("uid", String.valueOf(com.yy.appbase.account.b.n())));
    }

    @Override // com.yy.hiyo.channel.plugins.multivideo.mainpage.item.a
    public void k(@Nullable com.yy.hiyo.channel.plugins.multivideo.mainpage.data.c r2) {
        if (r2 == null) goto L7;
        l r0 = this.i;
        if (r0 == null) goto L8;
        r0.cy(r2.a());
        return;
    L8:
        return;
    }

    public final void n4() {
        if (this.q.size() != 1) goto L6;
        com.yy.base.imageloader.g.Q(this.t.g.g, this.q.get(0) + D);
    L6:
        if (this.q.size() != 2) goto L9;
        RecycleImageView r0 = this.t.g.h;
        StringBuilder r4 = new StringBuilder();
        r4.append(this.q.get(0));
        String r5 = C;
        r4.append(r5);
        com.yy.base.imageloader.g.Q(r0, r4.toString());
        com.yy.base.imageloader.g.Q(this.t.g.i, this.q.get(1) + r5);
    L9:
        if (this.q.size() < 3) goto L12;
        RecycleImageView r1 = this.t.g.k;
        StringBuilder r6 = new StringBuilder();
        r6.append(this.q.get(0));
        String r2 = B;
        r6.append(r2);
        com.yy.base.imageloader.g.Q(r1, r6.toString());
        com.yy.base.imageloader.g.Q(this.t.g.m, this.q.get(1) + r2);
    L12:
        if (this.q.size() != 3) goto L15;
        com.yy.base.imageloader.g.Q(this.t.g.i, this.q.get(2) + C);
    L15:
        if (this.q.size() < 4) goto L18;
        RecycleImageView r3 = this.t.g.l;
        StringBuilder r7 = new StringBuilder();
        r7.append(this.q.get(2));
        String r8 = B;
        r7.append(r8);
        com.yy.base.imageloader.g.Q(r3, r7.toString());
        com.yy.base.imageloader.g.Q(this.t.g.j, this.q.get(3) + r8);
        return;
    }

    public final void o4() {
        X3();
        if ((!this.q.isEmpty()) == false) goto L8;
        V3();
        this.t.g.b.setVisibility(0);
        J3();
        n4();
        this.t.g.o.setVisibility(0);
        if (this.t.g.o.m() == false) goto L7;
        return;
    L7:
        this.t.g.o.A();
        return;
    L8:
        this.t.g.b.setVisibility(8);
        this.t.l.setVisibility(8);
        p4();
        if (this.t.g.o.m() == false) goto L11;
        this.t.g.o.I();
    L11:
        this.t.g.o.setVisibility(8);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.t.g.o.m() == false) goto L6;
        this.t.g.o.I();
        return;
    }

    public final void p4() {
        this.t.i.setVisibility(0);
        this.t.i.showError();
    }

    public final void v4() {
        m.l(x, "showLoading", new Object[0]);
        CommonStatusLayout r0 = this.u.b;
        if (r0 == null) goto L5;
        r0.showLoading();
    L5:
        u.Z(this.v);
        u.X(this.v, y);
    }

    public final void w4() {
        m.l(x, "startLoadSvga", new Object[0]);
        V3();
        this.t.d.setVisibility(0);
        this.t.l.setVisibility(0);
        this.o = false;
        this.t.j.setVisibility(0);
        if (this.t.j.m() == false) goto L5;
        return;
    L5:
        this.t.j.A();
    }

    public final void x4(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        if (r.e(r2) == false) goto L5;
        RecycleImageView r3 = this.t.c;
        int r0 = R.drawable.icon_create_party;
    L6:
        com.yy.base.imageloader.g.P(r3, r0);
        return;
    L5:
        this.s = r2;
        r3 = this.t.c;
        r0 = R.drawable.icon_enter_party;
        goto L6
    }

    public final void y4(int r4, @Nullable String r5, @Nullable String r6, @NotNull List<String> r7) {
        Intrinsics.checkNotNullParameter(r7, "avatarList");
        m.l(x, "updateMainPage", new Object[0]);
        V3();
        this.l = r4;
        this.k = r5;
        this.u.g.setText(p1.o("%d ", new Object[]{Integer.valueOf(r4)}));
        this.q.clear();
        this.q.addAll(r7);
        o4();
    }

    public final void z4(@NotNull List<? extends com.yy.hiyo.channel.plugins.multivideo.mainpage.data.c> r4, long r5, boolean r7, long r8) {
        Intrinsics.checkNotNullParameter(r4, "list");
        m.l(x, "updateMultiVideoDataList", new Object[0]);
        W3();
        this.m = r5;
        this.j = r7;
        if (r8 != 0) goto L5;
        this.d.clear();
    L5:
        this.d.addAll(r4);
        if (r.f(this.d) == true) goto L8;
        this.u.d.K(true);
    L8:
        this.g.notifyDataSetChanged();
    }
}
