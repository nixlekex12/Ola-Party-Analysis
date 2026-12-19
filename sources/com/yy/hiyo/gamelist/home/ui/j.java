package com.yy.hiyo.gamelist.home.ui;

import android.content.Context;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.u;
import com.yy.base.utils.e0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class j {

    @Nullable
    private RecyclerView a;

    @Nullable
    private Scroller b;

    @Nullable
    private u c;

    @Nullable
    private u d;

    @NotNull
    private final a e;

    public static final class a extends RecyclerView.q {
        private boolean a;
        private int b;
        private boolean c;
        final /* synthetic */ j d;

        a(j r1) {
            this.d = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrollStateChanged(@NotNull RecyclerView r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "recyclerView");
            super.onScrollStateChanged(r2, r3);
            if (r3 != 0) goto L10;
            if (this.a == false) goto L10;
            if (this.c == false) goto L10;
            this.a = false;
            this.c = false;
            this.d.i(this.b);
            this.b = 0;
            return;
        L10:
            if (r3 != 1) goto L14;
            this.c = true;
            return;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrolled(@NotNull RecyclerView r2, int r3, int r4) {
            Intrinsics.checkNotNullParameter(r2, "recyclerView");
            if (r3 != 0) goto L5;
            if (r4 != 0) goto L5;
        L6:
            this.b += r3;
            return;
        L5:
            this.a = true;
            goto L6
        }
    }

    public j() {
        this.e = new a(this);
    }

    private final int[] b(RecyclerView.m r5, View r6, int r7) {
        int[] r0 = new int[2];
        if (r5 != null) goto L5;
    L7:
        boolean r3 = false;
    L8:
        if (r3 == false) goto L10;
        r0[0] = d(r5, r6, f(r5), r7);
    L11:
        if (r5 != null) goto L13;
    L15:
        boolean r4 = false;
    L16:
        if (r4 == false) goto L18;
        r0[1] = d(r5, r6, g(r5), r7);
    L19:
        return r0;
    L18:
        r0[1] = 0;
        goto L19
    L13:
        if (r5.canScrollVertically() != true) goto L15;
        r4 = true;
        goto L16
    L10:
        r0[0] = 0;
        goto L11
    L5:
        if (r5.canScrollHorizontally() != true) goto L7;
        r3 = true;
        goto L8
    }

    private final void c() {
        RecyclerView r0 = this.a;
        if (r0 == null) goto L5;
        r0.removeOnScrollListener(this.e);
    L5:
        RecyclerView r1 = this.a;
        if (r1 == null) goto L10;
        r1.setOnFlingListener(null);
        return;
    }

    private final int d(RecyclerView.m r4, View r5, u r6, int r7) {
        if (r6 != null) goto L5;
        return 0;
    L5:
        int r1 = r6.g(r5) + (r6.e(r5) / 2);
        if (r7 <= 0) goto L39;
        boolean r2 = true;
        if (r1 >= r6.h()) goto L24;
        if (r4 != null) goto L11;
    L13:
        boolean r8 = false;
    L14:
        if (r8 == false) goto L17;
        int r9 = r5.getLeft();
    L16:
        int r10 = r9 + r6.e(r5);
    L31:
        int r11 = r6.h();
    L46:
        return r10 - r11;
    L17:
        if (r4 != null) goto L19;
    L21:
        r2 = false;
    L22:
        if (r2 == false) goto L47;
        r9 = r5.getTop();
        goto L16
    L47:
        return 0;
    L19:
        if (r4.canScrollVertically() != true) goto L21;
    L11:
        if (r4.canScrollHorizontally() != true) goto L13;
        r8 = true;
        goto L14
    L24:
        if (r4 != null) goto L26;
    L28:
        boolean r12 = false;
    L29:
        if (r12 == false) goto L32;
        r10 = r5.getLeft();
        goto L31
    L32:
        if (r4 != null) goto L34;
    L36:
        r2 = false;
    L37:
        if (r2 == false) goto L48;
        r10 = r5.getTop();
        goto L31
    L48:
        return 0;
    L34:
        if (r4.canScrollVertically() != true) goto L36;
    L26:
        if (r4.canScrollHorizontally() != true) goto L28;
        r12 = true;
        goto L29
    L39:
        if (r7 < 0) goto L41;
        return 0;
    L41:
        if (r1 <= r6.n()) goto L43;
        r10 = r6.g(r5);
    L44:
        r11 = r6.n();
        goto L46
    L43:
        r10 = r6.g(r5) + r6.e(r5);
        goto L44
    }

    private final View e(RecyclerView r2, int r3) {
        if (r2 != null) goto L5;
        return null;
    L5:
        int r4 = 0;
        if (r3 > 0) goto L8;
        if (r3 < 0) goto L19;
        return null;
    L19:
        if (e0.f() == false) goto L23;
        RecyclerView r5 = this.a;
        if (r5 != null) goto L29;
        return null;
    L29:
        return r5.getChildAt(r4);
    L23:
        r5 = this.a;
        if (r5 == null) goto L32;
        if (r5 != null) goto L12;
    L13:
        r4 = r4 - 1;
    L12:
        r4 = r5.getChildCount();
        goto L13
    L32:
        return null;
    L8:
        if (e0.f() == false) goto L14;
        r5 = this.a;
        if (r5 == null) goto L27;
        if (r5 == null) goto L13;
    L27:
        return null;
    L14:
        r5 = this.a;
        if (r5 != null) goto L29;
        return null;
    }

    private final u f(RecyclerView.m r2) {
        u r0 = this.d;
        if (r0 == null) goto L9;
        if (r0 == null) goto L6;
        RecyclerView.m r1 = r0.k();
    L8:
        if (Intrinsics.c(r1, r2) == false) goto L9;
    L11:
        return this.d;
    L6:
        r1 = null;
    L9:
        this.d = u.a(r2);
        goto L11
    }

    private final u g(RecyclerView.m r2) {
        u r0 = this.c;
        if (r0 == null) goto L9;
        if (r0 == null) goto L6;
        RecyclerView.m r1 = r0.k();
    L8:
        if (Intrinsics.c(r1, r2) == false) goto L9;
    L11:
        return this.c;
    L6:
        r1 = null;
    L9:
        this.c = u.c(r2);
        goto L11
    }

    private final void h() throws IllegalStateException {
        RecyclerView r0 = this.a;
        if (r0 == null) goto L6;
        r0.addOnScrollListener(this.e);
        return;
    }

    public final void a(@Nullable RecyclerView r3) throws IllegalStateException {
        RecyclerView r0 = this.a;
        if (r0 != r3) goto L5;
        return;
    L5:
        if (r0 == null) goto L7;
        c();
    L7:
        this.a = r3;
        if (r3 == null) goto L15;
        h();
        RecyclerView r1 = this.a;
        if (r1 == null) goto L12;
        Context r2 = r1.getContext();
    L13:
        this.b = new Scroller(r2, new DecelerateInterpolator());
        return;
    L12:
        r2 = null;
        goto L13
    }

    public final void i(int r4) {
        RecyclerView r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0 == null) goto L22;
        RecyclerView.m r1 = r0.getLayoutManager();
        if (r1 == null) goto L26;
        View r2 = e(this.a, r4);
        if (r2 != null) goto L12;
        return;
    L12:
        int[] r5 = b(r1, r2, r4);
        if (r5 == null) goto L23;
        int r3 = r5[0];
        if (r3 == 0) goto L17;
    L18:
        RecyclerView r6 = this.a;
        if (r6 == null) goto L25;
        r6.smoothScrollBy(r3, r5[1]);
        return;
    L25:
        return;
    L17:
        if (r5[1] != 0) goto L18;
        return;
    L23:
        return;
    L26:
        return;
    }
}
