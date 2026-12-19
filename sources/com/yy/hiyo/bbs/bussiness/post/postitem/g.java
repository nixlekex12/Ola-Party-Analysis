package com.yy.hiyo.bbs.bussiness.post.postitem;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class g {

    @Nullable
    private RecyclerView a;

    @NotNull
    private final RecyclerView.q b;

    @NotNull
    private final RecyclerView.n c;

    @SourceDebugExtension
    public static final class a implements RecyclerView.n {

        @NotNull
        private final Handler a;
        final /* synthetic */ g b;

        a(g r2) {
            this.b = r2;
            this.a = new Handler(Looper.getMainLooper());
        }

        public static /* synthetic */ void b(g r0) {
            d(r0);
        }

        private static final void d(g r2) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            RecyclerView r0 = g.a(r2);
            if (r0 != null) goto L5;
            return;
        L5:
            if (r0.getTag(R.id.rv_primary_vh) != null) goto L9;
            g.b(r2);
            return;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.n
        public void a(@NotNull View r2) {
            Intrinsics.checkNotNullParameter(r2, "view");
            g.c(this.b, r2);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.n
        public void c(@NotNull View r5) {
            Intrinsics.checkNotNullParameter(r5, "view");
            Object r0 = null;
            this.a.removeCallbacksAndMessages(null);
            RecyclerView r6 = g.a(this.b);
            if (r6 == null) goto L5;
            r0 = r6.getTag(R.id.rv_primary_vh);
        L5:
            if (r0 == null) goto L7;
            return;
        L7:
            Handler r7 = this.a;
            final g r1 = this.b;
            r7.postDelayed(new f(r1), 50);
        }
    }

    public static final class b extends RecyclerView.q {
        final /* synthetic */ g a;

        b(g r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrollStateChanged(@NotNull RecyclerView r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "recyclerView");
            super.onScrollStateChanged(r2, r3);
            if (r3 != 0) goto L6;
            g.b(this.a);
            return;
        }
    }

    public g() {
        this.b = new b(this);
        this.c = new a(this);
    }

    public static final /* synthetic */ RecyclerView a(g r0) {
        return r0.a;
    }

    public static final /* synthetic */ void b(g r0) {
        r0.e();
    }

    public static final /* synthetic */ void c(g r0, View r1) {
        r0.f(r1);
    }

    private final void e() {
        RecyclerView r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        Integer r1 = Integer.valueOf(r0.getHeight());
        if (r1.intValue() <= 0) goto L8;
        boolean r2 = true;
    L9:
        d r5 = null;
        if (r2 == true) goto L13;
        r1 = null;
    L13:
        if (r1 == null) goto L53;
        int r3 = r1.intValue();
        RecyclerView.m r4 = r0.getLayoutManager();
        Intrinsics.f(r4, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        LinearLayoutManager r6 = (LinearLayoutManager) r4;
        int r7 = r6.getChildCount();
        d r9 = null;
        int r8 = 0;
        int r10 = 0;
    L15:
        if (r8 >= r7) goto L35;
        View r11 = r6.getChildAt(r8);
        if (r11 == null) goto L34;
        Object r12 = r0.getChildViewHolder(r11);
        if ((r12 instanceof d) == false) goto L22;
        d r13 = (d) r12;
    L23:
        if (r13 == null) goto L34;
        if (r13.c() == false) goto L34;
        int r14 = r6.getDecoratedBottom(r11);
        int r15 = r6.getDecoratedTop(r11);
        if (r14 > r3) goto L31;
        if (r15 < 0) goto L31;
        r9 = r13;
    L31:
        int r16 = l.i(r6.getDecoratedBottom(r11), 0, r3) - l.i(r6.getDecoratedTop(r11), 0, r3);
        if (r16 <= r10) goto L34;
        r9 = r13;
        r10 = r16;
        goto L34
    L22:
        r13 = null;
    L34:
        r8 = r8 + 1;
    L35:
        Object r17 = r0.getTag(R.id.rv_primary_vh);
        if ((r17 instanceof d) == false) goto L39;
        r5 = (d) r17;
    L39:
        if (Intrinsics.c(r9, r5) == true) goto L42;
        if (r5 == null) goto L42;
        r5.d(false);
    L42:
        if (r9 == null) goto L44;
        r9.d(true);
    L44:
        r0.setTag(R.id.rv_primary_vh, r9);
        return;
    L53:
        return;
    L8:
        r2 = false;
        goto L9
    }

    private final void f(View r6) {
        RecyclerView r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        Object r7 = r0.getChildViewHolder(r6);
        if ((r7 instanceof d) == false) goto L8;
        d r8 = (d) r7;
    L9:
        if (r8 != null) goto L11;
        return;
    L11:
        Object r3 = r0.getTag(R.id.rv_primary_vh);
        if ((r3 instanceof d) == false) goto L14;
        d r4 = (d) r3;
    L16:
        if (Intrinsics.c(r4, r8) == false) goto L19;
        r8.d(false);
        r0.setTag(R.id.rv_primary_vh, null);
        return;
    L19:
        return;
    L14:
        r4 = null;
        goto L16
    L8:
        r8 = null;
        goto L9
    }

    public final void d(@Nullable RecyclerView r6) {
        RecyclerView r0 = this.a;
        if (r0 == null) goto L11;
        Object r3 = r0.getTag(R.id.rv_primary_vh);
        if ((r3 instanceof d) == false) goto L7;
        d r4 = (d) r3;
    L8:
        if (r4 == null) goto L10;
        r4.d(false);
    L10:
        r0.setTag(R.id.rv_primary_vh, null);
        r0.removeOnScrollListener(this.b);
        r0.removeOnChildAttachStateChangeListener(this.c);
        goto L11
    L7:
        r4 = null;
    L11:
        if (r6 == null) goto L13;
        r6.addOnScrollListener(this.b);
        r6.addOnChildAttachStateChangeListener(this.c);
    L14:
        this.a = r6;
        return;
    L13:
        r6 = null;
        goto L14
    }
}
