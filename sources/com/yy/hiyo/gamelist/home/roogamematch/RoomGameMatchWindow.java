package com.yy.hiyo.gamelist.home.roogamematch;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.architecture.LifecycleWindow2;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.hiyo.gamelist.databinding.f0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class RoomGameMatchWindow extends LifecycleWindow2 {

    @NotNull
    private final com.yy.hiyo.mvp.base.h f;

    @NotNull
    private final String g;
    private final g h;
    private boolean i;
    private int j;
    private boolean k;
    private boolean l;

    @NotNull
    private final f0 m;

    private final class Adapter extends RecyclerView.Adapter<w> {

        @NotNull
        private final a i;

        @NotNull
        private final List<com.yy.hiyo.gamelist.home.roogamematch.bean.c> j;
        final /* synthetic */ RoomGameMatchWindow k;

        private final class a extends androidx.recyclerview.widget.h.b {

            @NotNull
            private List<com.yy.hiyo.gamelist.home.roogamematch.bean.c> a;
            final /* synthetic */ Adapter b;

            public a(Adapter r1) {
                this.b = r1;
                this.a = kotlin.collections.r.m();
            }

            public final void a(@NotNull List<com.yy.hiyo.gamelist.home.roogamematch.bean.c> r3) {
                Intrinsics.checkNotNullParameter(r3, "newData");
                this.a = r3;
                androidx.recyclerview.widget.h.e r4 = androidx.recyclerview.widget.h.c(this, false);
                Intrinsics.checkNotNullExpressionValue(r4, "calculateDiff(this, false)");
                Adapter.r(this.b).clear();
                Adapter.r(this.b).addAll(this.a);
                r4.c(this.b);
            }

            @Override // androidx.recyclerview.widget.h.b
            public boolean areContentsTheSame(int r2, int r3) {
                return Intrinsics.c(Adapter.r(this.b).get(r2), this.a.get(r3));
            }

            @Override // androidx.recyclerview.widget.h.b
            public boolean areItemsTheSame(int r2, int r3) {
                if (Adapter.r(this.b).get(r2) != this.a.get(r3)) goto L5;
                return true;
            L5:
                return false;
            }

            @Override // androidx.recyclerview.widget.h.b
            public int getNewListSize() {
                return this.a.size();
            }

            @Override // androidx.recyclerview.widget.h.b
            public int getOldListSize() {
                return Adapter.r(this.b).size();
            }
        }

        public Adapter(RoomGameMatchWindow r1) {
            this.k = r1;
            this.i = new a(this);
            this.j = new ArrayList();
        }

        public static final /* synthetic */ List r(Adapter r0) {
            return r0.j;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.j.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.a0 r1, int r2) {
            s((w) r1, r2);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(ViewGroup r1, int r2) {
            return t(r1, r2);
        }

        public void s(@NotNull w r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "holder");
            r2.A(this.j.get(r3));
        }

        @NotNull
        public w t(@NotNull ViewGroup r4, int r5) {
            Intrinsics.checkNotNullParameter(r4, "parent");
            View r6 = LayoutInflater.from(r4.getContext()).inflate(R.layout.item_room_game_match, r4, false);
            Intrinsics.checkNotNullExpressionValue(r6, "from(parent.context).inf…  false\n                )");
            w r7 = new w(r6);
            final RoomGameMatchWindow r8 = this.k;
            r7.C(new RoomGameMatchWindow$Adapter$onCreateViewHolder$1$1(this, r8));
            r7.B(new RoomGameMatchWindow$Adapter$onCreateViewHolder$1$2(this, r8));
            return r7;
        }

        public final void u(@NotNull List<com.yy.hiyo.gamelist.home.roogamematch.bean.c> r2) {
            Intrinsics.checkNotNullParameter(r2, "newData");
            this.i.a(r2);
        }
    }

    public static abstract class a {

        /* JADX INFO: renamed from: com.yy.hiyo.gamelist.home.roogamematch.RoomGameMatchWindow$a$a, reason: collision with other inner class name */
        public static final class C1919a extends a {

            @NotNull
            public static final C1919a a = null;

            static {
                a = new C1919a();
            }

            private C1919a() {
                super(null);
            }
        }

        public static final class b extends a {

            @NotNull
            public static final b a = null;

            static {
                a = new b();
            }

            private b() {
                super(null);
            }
        }

        public static final class c extends a {

            @NotNull
            public static final c a = null;

            static {
                a = new c();
            }

            private c() {
                super(null);
            }
        }

        public static final class d extends a {

            @NotNull
            public static final d a = null;

            static {
                a = new d();
            }

            private d() {
                super(null);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends RecyclerView.q {
        final /* synthetic */ Function0<Unit> a;

        b(Function0<Unit> r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrollStateChanged(@NotNull RecyclerView r1, int r2) {
            Intrinsics.checkNotNullParameter(r1, "recyclerView");
            this.a.invoke();
        }
    }

    public RoomGameMatchWindow(@NotNull com.yy.hiyo.mvp.base.h r5, @NotNull f r6, @NotNull f.a r7) {
        Intrinsics.checkNotNullParameter(r5, "mvpContext");
        Intrinsics.checkNotNullParameter(r6, "controller");
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.MessageBody.PARAM);
        super(r5, r6, "RoomGameMatchWindow");
        this.f = r5;
        this.g = "RoomGameMatchWindow";
        this.h = (g) wc(g.class);
        boolean r8 = true;
        this.i = true;
        ViewGroup r9 = getBaseLayer();
        Context r10 = getContext();
        Intrinsics.checkNotNullExpressionValue(r10, "context");
        LayoutInflater r2 = LayoutInflater.from(r10);     // Catch: Exception -> L9
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L9
        if (r9 == null) goto L6;
        boolean r3 = true;
    L7:
        f0 r11 = f0.c(r2, r9, r3);     // Catch: Exception -> L9
    L15:
        Intrinsics.checkNotNullExpressionValue(r11, "bindingInflate(baseLayer…ameMatchBinding::inflate)");
        this.m = r11;
        return;
    L6:
        r3 = false;
    L9:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r10, e);
        LayoutInflater r12 = LayoutInflater.from(r10);
        Intrinsics.checkNotNullExpressionValue(r12, "from(context)");
        if (r9 != null) goto L14;
        r8 = false;
    L14:
        r11 = f0.c(r12, r9, r8);
        goto L15
    }

    public static /* synthetic */ void Ac(RoomGameMatchWindow r0, Boolean r1) {
        gd(r0, r1);
    }

    public static /* synthetic */ void Bc(RoomGameMatchWindow r0, com.scwang.smartrefresh.layout.api.i r1) {
        dd(r0, r1);
    }

    public static /* synthetic */ void Cc(RoomGameMatchWindow r0, a r1) {
        pd(r0, r1);
    }

    public static /* synthetic */ void Ec(RoomGameMatchWindow r0, ViewGroup r1, View r2) {
        id(r0, r1, r2);
    }

    public static /* synthetic */ void Fc(RoomGameMatchWindow r0, int r1) {
        kd(r0, r1);
    }

    public static /* synthetic */ void Ic(RoomGameMatchWindow r0) {
        od(r0);
    }

    public static /* synthetic */ void Jc(RoomGameMatchWindow r0, Function0 r1, Integer r2) {
        rd(r0, r1, r2);
    }

    public static /* synthetic */ void Kc(ViewGroup r0, View r1) {
        cd(r0, r1);
    }

    public static /* synthetic */ void Mc(RoomGameMatchWindow r0, View r1) {
        hd(r0, r1);
    }

    public static /* synthetic */ void Nc(RoomGameMatchWindow r0, com.scwang.smartrefresh.layout.api.i r1) {
        ed(r0, r1);
    }

    public static final /* synthetic */ f0 Oc(RoomGameMatchWindow r0) {
        return r0.m;
    }

    public static final /* synthetic */ int Sc(RoomGameMatchWindow r0) {
        return r0.j;
    }

    public static final /* synthetic */ boolean Tc(RoomGameMatchWindow r0) {
        return r0.l;
    }

    public static final /* synthetic */ g Uc(RoomGameMatchWindow r0) {
        return r0.h;
    }

    public static final /* synthetic */ boolean Vc(RoomGameMatchWindow r0) {
        return r0.k;
    }

    public static final /* synthetic */ void Yc(RoomGameMatchWindow r0, boolean r1) {
        r0.k = r1;
    }

    public static final /* synthetic */ void ad(RoomGameMatchWindow r0, boolean r1) {
        r0.l = r1;
    }

    public static final /* synthetic */ void bd(RoomGameMatchWindow r0, boolean r1) {
        r0.i = r1;
    }

    private static final void cd(ViewGroup r0, View r1) {
        Intrinsics.checkNotNullExpressionValue(r0, "onCreate$lambda$15$lambda$0");
        Activity r2 = com.yy.weight.extensions.k.n(r0);
        if (r2 == null) goto L6;
        r2.onBackPressed();
        return;
    }

    private static final void dd(RoomGameMatchWindow r2, com.scwang.smartrefresh.layout.api.i r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "it");
        g r4 = r2.h;
        Intrinsics.checkNotNullExpressionValue(r4, "vm");
        g.nf(r4, false, false, 3, null);
    }

    private static final void ed(RoomGameMatchWindow r1, com.scwang.smartrefresh.layout.api.i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        r1.h.loadMore();
    }

    private static final void gd(RoomGameMatchWindow r1, Boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.m.f.K(Intrinsics.c(r2, Boolean.TRUE));
    }

    private static final void hd(RoomGameMatchWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.h.lf();
    }

    private static final void id(final RoomGameMatchWindow r4, ViewGroup r5, View r6) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        FilterDialog r7 = new FilterDialog(r4.f.getContext());
        Intrinsics.checkNotNullExpressionValue(r5, "onCreate$lambda$15$lambda$3");
        Activity r8 = com.yy.weight.extensions.k.n(r5);
        Intrinsics.e(r8);
        r7.setOwnerActivity(r8);
        if (r4.i == false) goto L7;
        com.yy.hiyo.gamelist.home.roogamematch.bean.b r9 = r4.h.gf().f();
        if (r9 == null) goto L10;
        r7.o(new com.yy.hiyo.gamelist.home.roogamematch.bean.b(new com.yy.hiyo.gamelist.home.roogamematch.bean.a.b(kotlin.collections.r.m()), r9.a(), r9.c(), r9.d()));
    L10:
        r7.n(new RoomGameMatchWindow$onCreate$1$2$3(r4));
        r7.show();
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "screen_click"));
        return;
    L7:
        com.yy.hiyo.gamelist.home.roogamematch.bean.b r10 = r4.h.gf().f();
        if (r10 == null) goto L10;
        r7.o(r10);
        goto L10
    }

    private static final void kd(RoomGameMatchWindow r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (r4 != 1) goto L6;
        g r5 = r3.h;
        Intrinsics.checkNotNullExpressionValue(r5, "vm");
        g.nf(r5, true, false, 2, null);
        return;
    }

    private static final void od(RoomGameMatchWindow r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        g r5 = r4.h;
        Intrinsics.checkNotNullExpressionValue(r5, "vm");
        g.nf(r5, true, false, 2, null);
    }

    private static final void pd(RoomGameMatchWindow r1, a r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (Intrinsics.c(r2, a.d.a) == false) goto L6;
        r1.m.g.showLoadingWithBG(-1);
        return;
    L6:
        if (Intrinsics.c(r2, a.c.a) == false) goto L9;
        r1.m.g.showError();
        return;
    L9:
        if (Intrinsics.c(r2, a.b.a) == false) goto L12;
        r1.m.g.showNoData(R.string.tip_nobody_play_game_decrease_filter_option);
        return;
    L12:
        if (Intrinsics.c(r2, a.C1919a.a) == false) goto L18;
        r1.m.g.showContent();
        return;
    }

    private static final void qd(Adapter r1, RoomGameMatchWindow r2, List r3) {
        Intrinsics.checkNotNullParameter(r1, "$roomGamePlayerAdapter");
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullExpressionValue(r3, "it");
        r1.u(r3);
        r2.m.f.r().w();
    }

    private static final void rd(RoomGameMatchWindow r1, Function0 r2, Integer r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$checkAndShowQuickJoin");
        Intrinsics.checkNotNullExpressionValue(r3, "it");
        r1.j = r3.intValue();
        if (Intrinsics.c(r1.h.hf().f(), a.C1919a.a) == false) goto L6;
        r2.invoke();
        return;
    }

    public static /* synthetic */ void xc(Adapter r0, RoomGameMatchWindow r1, List r2) {
        qd(r0, r1, r2);
    }

    @Override // com.yy.architecture.LifecycleWindow2
    protected void onCreate() {
        final ViewGroup r0 = getBaseLayer();
        this.m.h.setNavigationOnClickListener(new h(r0));
        this.m.b.setOnClickListener(new k(this, r0));
        this.m.g.setRequestCallback(new l(this));
        this.m.g.setNoDataCallback(new m(this));
        this.h.hf().j(this, new n(this));
        final Adapter r1 = new Adapter(this);
        final LinearLayoutManager r2 = new LinearLayoutManager(r0.getContext(), 1, false);
        this.m.c.setTranslationY(1000.0f);
        com.yy.weight.press.d.c(this.m.c);
        this.k = false;
        final Function0<Unit> r3 = new RoomGameMatchWindow$onCreate$1$checkAndShowQuickJoin$1(r2, this);
        YYRecyclerView r4 = this.m.d;
        r4.setAdapter(r1);
        r4.setLayoutManager(r2);
        r4.addOnScrollListener(new b(r3));
        this.h.m776if().j(this, new o(r1, this));
        this.h.ef().j(this, new p(this, r3));
        SmartRefreshLayout r5 = this.m.f;
        r5.T(new q(this));
        r5.R(new r(this));
        this.h.ff().j(this, new i(this));
        this.m.c.setOnClickListener(new j(this));
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "group_hall_show"));
    }

    @Override // com.yy.architecture.LifecycleWindow2
    protected void onDestroy() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "exit_lobby_click"));
    }
}
