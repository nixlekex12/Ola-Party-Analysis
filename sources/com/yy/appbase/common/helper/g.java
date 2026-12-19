package com.yy.appbase.common.helper;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class g extends RecyclerView.q {

    @NotNull
    public static final a g = null;

    @Nullable
    private RecyclerView a;
    private int b;
    private int c;

    @Nullable
    private b d;

    @Nullable
    private c f;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public interface b {
        void O2(int r1);

        void z3(int r1);
    }

    public interface c {
        void ha();
    }

    static {
        g = new a(null);
    }

    public g() {
        this.b = -1;
        this.c = -1;
    }

    private final void e(int r4, int r5) {
        if (this.d != null) goto L6;
        return;
    L6:
        if ((r5 - r4) <= 0) goto L39;
        int r0 = this.b;
        if (r0 != (-1)) goto L11;
        this.b = r4;
    L10:
        this.c = r5;
        return;
    L11:
        if (r4 == r0) goto L25;
        if (r4 <= r0) goto L18;
    L13:
        if (r0 >= r4) goto L24;
        b r1 = this.d;
        if (r1 == null) goto L17;
        r1.O2(r0);
    L17:
        r0 = r0 + 1;
    L24:
        this.b = r4;
        goto L25
    L18:
        int r2 = r4;
    L19:
        if (r2 >= r0) goto L24;
        b r3 = this.d;
        if (r3 == null) goto L23;
        r3.z3(r2);
    L23:
        r2 = r2 + 1;
    L25:
        int r6 = this.c;
        if (r5 == r6) goto L53;
        if (r5 <= r6) goto L33;
    L28:
        if (r6 >= r5) goto L10;
        b r7 = this.d;
        if (r7 == null) goto L32;
        r7.z3(r6 + 1);
    L32:
        r6 = r6 + 1;
        goto L28
    L33:
        int r8 = r5;
    L34:
        if (r8 >= r6) goto L10;
        b r9 = this.d;
        if (r9 == null) goto L38;
        r9.O2(r8 + 1);
    L38:
        r8 = r8 + 1;
        goto L34
    L53:
        return;
    }

    private final void f(LinearLayoutManager r1, int r2, int r3, int r4) {
        if (r2 > 0) goto L4;
        return;
    L4:
        if (((r1.getItemCount() - r3) - 1) > (r4 / 2)) goto L10;
        c r5 = this.f;
        if (r5 == null) goto L11;
        r5.ha();
        return;
    L11:
        return;
    }

    public final void d() {
        RecyclerView r0 = this.a;
        if (r0 == null) goto L5;
        r0.removeOnScrollListener(this);
    L5:
        this.a = null;
        this.d = null;
        this.f = null;
    }

    public final void g(@NotNull RecyclerView r2) {
        Intrinsics.checkNotNullParameter(r2, "recyclerView");
        this.a = r2;
        Intrinsics.e(r2);
        r2.addOnScrollListener(this);
    }

    public final void h(@Nullable b r1) {
        this.d = r1;
    }

    public final void i(@NotNull c r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.f = r2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void onScrolled(@NotNull RecyclerView r3, int r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "recyclerView");
        super.onScrolled(r3, r4, r5);
        RecyclerView.m r6 = r3.getLayoutManager();
        if ((r6 instanceof LinearLayoutManager) == false) goto L5;
        LinearLayoutManager r7 = (LinearLayoutManager) r6;
    L6:
        if (r7 == null) goto L14;
        int r8 = r7.findFirstVisibleItemPosition();
        int r0 = r7.findLastVisibleItemPosition();
        int r1 = (r0 - r8) + 1;
        if (r0 != 0) goto L10;
        r1 = 0;
    L10:
        if (r1 == 0) goto L12;
        e(r8, r0);
    L12:
        f(r7, r5, r0, r1);
        return;
    L14:
        return;
    L5:
        r7 = null;
        goto L6
    }
}
