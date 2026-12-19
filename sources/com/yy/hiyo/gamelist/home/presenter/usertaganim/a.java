package com.yy.hiyo.gamelist.home.presenter.usertaganim;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.hiyo.gamelist.base.bean.d;
import com.yy.hiyo.gamelist.home.adapter.module.e;
import com.yy.hiyo.gamelist.home.q;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements com.yy.hiyo.gamelist.home.presenter.usertaganim.b {

    @NotNull
    private static final C1917a d = null;

    @Nullable
    private RecyclerView a;
    private boolean b;
    private boolean c;

    /* JADX INFO: renamed from: com.yy.hiyo.gamelist.home.presenter.usertaganim.a$a, reason: collision with other inner class name */
    private static final class C1917a {
        private C1917a() {
        }

        public /* synthetic */ C1917a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements Function0<Unit> {
        final /* synthetic */ a a;

        b(a r1) {
            this.a = r1;
        }

        public void a() {
            a r0 = this.a;
            RecyclerView r1 = a.j(r0);
            Intrinsics.e(r1);
            a.l(r0, r1);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            a();
            return Unit.a;
        }
    }

    public static final class c extends RecyclerView.q {
        final /* synthetic */ a a;

        c(a r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrollStateChanged(@NotNull RecyclerView r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "recyclerView");
            super.onScrollStateChanged(r2, r3);
            if (r3 != 0) goto L6;
            a.k(this.a, false);
            a r4 = this.a;
            a.i(r4, a.j(r4));
            return;
        }
    }

    static {
        d = new C1917a(null);
    }

    public a() {
    }

    public static final /* synthetic */ void i(a r0, RecyclerView r1) {
        r0.m(r1);
    }

    public static final /* synthetic */ RecyclerView j(a r0) {
        return r0.a;
    }

    public static final /* synthetic */ void k(a r0, boolean r1) {
        r0.b = r1;
    }

    public static final /* synthetic */ void l(a r0, RecyclerView r1) {
        r0.n(r1);
    }

    private final void m(RecyclerView r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        if (this.b == false) goto L6;
        return;
    L6:
        if (this.c == true) goto L39;
        RecyclerView.m r0 = r5.getLayoutManager();
        if ((r0 instanceof LinearLayoutManager) == false) goto L35;
        LinearLayoutManager r1 = (LinearLayoutManager) r0;
        int r2 = r1.findFirstVisibleItemPosition();
        int r3 = r1.findLastVisibleItemPosition();
        if (r2 < 0) goto L36;
        if (r3 < 0) goto L37;
        if (r2 > r3) goto L40;
        if (r2 <= r3) goto L17;
        return;
    L17:
        if (this.b == true) goto L18;
        Object r4 = r5.findViewHolderForAdapterPosition(r2);
        if ((r4 instanceof e) == false) goto L23;
        m(((e) r4).getRecyclerView());
    L28:
        if (r2 == r3) goto L41;
        r2 = r2 + 1;
        goto L17
    L41:
        return;
    L23:
        if ((r4 instanceof com.yy.hiyo.gamelist.home.adapter.item.gamecard.e) == false) goto L28;
        com.yy.hiyo.gamelist.home.adapter.item.gamecard.e r6 = (com.yy.hiyo.gamelist.home.adapter.item.gamecard.e) r4;
        if (r6.r() == false) goto L28;
        this.b = true;
        this.c = com.yy.hiyo.gamelist.home.adapter.item.gamecard.e.a.a(r6, new b(this), false, 2, null);
        return;
    L18:
        return;
    L40:
        return;
    L37:
        return;
    L36:
        return;
    L35:
        return;
    }

    private final void n(RecyclerView r5) {
        RecyclerView.m r0 = r5.getLayoutManager();
        if ((r0 instanceof LinearLayoutManager) == false) goto L20;
        LinearLayoutManager r1 = (LinearLayoutManager) r0;
        int r2 = r1.findFirstVisibleItemPosition();
        int r3 = r1.findLastVisibleItemPosition();
        if (r2 < 0) goto L22;
        if (r3 < 0) goto L23;
        if (r2 > r3) goto L25;
        if (r2 > r3) goto L24;
    L10:
        Object r4 = r5.findViewHolderForAdapterPosition(r2);
        if ((r4 instanceof e) == false) goto L14;
        RecyclerView r6 = ((e) r4).getRecyclerView();
        Intrinsics.checkNotNullExpressionValue(r6, "holder.recyclerView");
        n(r6);
    L18:
        if (r2 == r3) goto L26;
        r2 = r2 + 1;
        goto L10
    L26:
        return;
    L14:
        if ((r4 instanceof com.yy.hiyo.gamelist.home.adapter.item.gamecard.e) == false) goto L18;
        com.yy.hiyo.gamelist.home.adapter.item.gamecard.e r7 = (com.yy.hiyo.gamelist.home.adapter.item.gamecard.e) r4;
        if (r7.r() == false) goto L18;
        r7.i();
        goto L18
    L24:
        return;
    L25:
        return;
    L23:
        return;
    L22:
        return;
    }

    private final void o(RecyclerView r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        RecyclerView.m r0 = r5.getLayoutManager();
        if ((r0 instanceof LinearLayoutManager) == false) goto L22;
        LinearLayoutManager r1 = (LinearLayoutManager) r0;
        int r2 = r1.findFirstVisibleItemPosition();
        int r3 = r1.findLastVisibleItemPosition();
        if (r2 < 0) goto L24;
        if (r3 < 0) goto L25;
        if (r2 > r3) goto L27;
        if (r2 > r3) goto L26;
    L12:
        Object r4 = r5.findViewHolderForAdapterPosition(r2);
        if ((r4 instanceof e) == false) goto L16;
        m(((e) r4).getRecyclerView());
    L20:
        if (r2 == r3) goto L28;
        r2 = r2 + 1;
        goto L12
    L28:
        return;
    L16:
        if ((r4 instanceof com.yy.hiyo.gamelist.home.adapter.item.gamecard.e) == false) goto L20;
        com.yy.hiyo.gamelist.home.adapter.item.gamecard.e r6 = (com.yy.hiyo.gamelist.home.adapter.item.gamecard.e) r4;
        if (r6.r() == false) goto L20;
        r6.q();
        goto L20
    L26:
        return;
    L27:
        return;
    L25:
        return;
    L24:
        return;
    }

    @Override // com.yy.hiyo.gamelist.home.r.a
    public /* synthetic */ void a(List r1) {
        q.d(this, r1);
    }

    @Override // com.yy.hiyo.gamelist.home.presenter.usertaganim.b
    public void b(@Nullable RecyclerView r2) {
        this.a = r2;
        if (r2 == null) goto L6;
        r2.addOnScrollListener(new c(this));
        return;
    }

    @Override // com.yy.hiyo.gamelist.home.presenter.usertaganim.b
    public void c() {
        this.b = false;
        m(this.a);
    }

    @Override // com.yy.hiyo.gamelist.home.r.a
    public /* synthetic */ void d() {
        q.f(this);
    }

    @Override // com.yy.hiyo.gamelist.home.presenter.usertaganim.b
    public void e() {
        this.b = false;
        m(this.a);
    }

    @Override // com.yy.hiyo.gamelist.home.r.a
    public void f(boolean r1) {
        this.b = false;
        m(this.a);
    }

    @Override // com.yy.hiyo.gamelist.home.r.a
    public /* synthetic */ void g(d r1) {
        q.c(this, r1);
    }

    @Override // com.yy.hiyo.gamelist.home.r.a
    public void h() {
        o(this.a);
    }

    @Override // com.yy.hiyo.gamelist.home.r.a
    public /* synthetic */ void onBindViewHolder(com.yy.hiyo.gamelist.home.adapter.c r1, int r2) {
        q.a(this, r1, r2);
    }

    @Override // com.yy.hiyo.gamelist.home.r.a
    public /* synthetic */ void onCreateViewHolder(com.yy.hiyo.gamelist.home.adapter.c r1) {
        q.b(this, r1);
    }
}
