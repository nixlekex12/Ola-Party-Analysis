package com.yy.base.memoryrecycle.views;

import androidx.recyclerview.widget.RecyclerView;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class s {

    public static final class a extends i {
        final /* synthetic */ RecyclerView.Adapter<?> b;

        a(RecyclerView.Adapter<?> r1) {
            this.b = r1;
            super("notifyDataSetChangedSafe");
        }

        @Override // java.lang.Runnable
        public void run() {
            this.b.notifyDataSetChanged();
        }
    }

    public static final class b extends i {
        final /* synthetic */ RecyclerView.Adapter<?> b;
        final /* synthetic */ int c;

        b(RecyclerView.Adapter<?> r1, int r2, String r3) {
            this.b = r1;
            this.c = r2;
            super(r3);
        }

        @Override // java.lang.Runnable
        public void run() {
            this.b.notifyItemChanged(this.c);
        }
    }

    public static final class c extends i {
        final /* synthetic */ RecyclerView.Adapter<?> b;
        final /* synthetic */ int c;
        final /* synthetic */ int d;

        c(RecyclerView.Adapter<?> r1, int r2, int r3, String r4) {
            this.b = r1;
            this.c = r2;
            this.d = r3;
            super(r4);
        }

        @Override // java.lang.Runnable
        public void run() {
            this.b.notifyItemRangeChanged(this.c, this.d);
        }
    }

    public static final class d extends i {
        final /* synthetic */ RecyclerView.Adapter<?> b;
        final /* synthetic */ int c;
        final /* synthetic */ int d;

        d(RecyclerView.Adapter<?> r1, int r2, int r3, String r4) {
            this.b = r1;
            this.c = r2;
            this.d = r3;
            super(r4);
        }

        @Override // java.lang.Runnable
        public void run() {
            this.b.notifyItemRangeInserted(this.c, this.d);
        }
    }

    public static final class e extends i {
        final /* synthetic */ RecyclerView.Adapter<?> b;
        final /* synthetic */ int c;

        e(RecyclerView.Adapter<?> r1, int r2, String r3) {
            this.b = r1;
            this.c = r2;
            super(r3);
        }

        @Override // java.lang.Runnable
        public void run() {
            this.b.notifyItemRemoved(this.c);
        }
    }

    public static /* synthetic */ void a(i r0) {
        c(r0);
    }

    private static final void b(RecyclerView r3, final i r4) {
        boolean r0 = true;
        if (r3 != null) goto L5;
    L7:
        r0 = false;
    L8:
        if (r0 == false) goto L10;
        com.yy.base.a.c("lyyRv", "isComputingLayout!!! " + r4.a(), new Object[0]);
        r3.post(new r(r4));
        return;
    L10:
        r4.run();
        return;
    L5:
        if (r3.isComputingLayout() != true) goto L7;
        goto L7
    }

    private static final void c(i r1) {
        Intrinsics.checkNotNullParameter(r1, "$runnable");
        r1.run();
    }

    @Deprecated
    public static final void d(@NotNull RecyclerView.Adapter<?> r1, @Nullable RecyclerView r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        b(r2, new a(r1));
    }

    @Deprecated
    public static final void e(@NotNull RecyclerView.Adapter<?> r2, @Nullable RecyclerView r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        b(r3, new b(r2, r4, "notifyItemChangedSafe p:" + r4));
    }

    @Deprecated
    public static final void f(@NotNull RecyclerView.Adapter<?> r2, @Nullable RecyclerView r3, int r4, int r5) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        b(r3, new c(r2, r4, r5, "notifyItemRangeChangedSafe p:" + r4 + ", p1:" + r5));
    }

    @Deprecated
    public static final void g(@NotNull RecyclerView.Adapter<?> r2, @Nullable RecyclerView r3, int r4, int r5) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        b(r3, new d(r2, r4, r5, "notifyItemRangeInsertedSafe p:" + r4 + ", p1:" + r5));
    }

    @Deprecated
    public static final void h(@NotNull RecyclerView.Adapter<?> r2, @Nullable RecyclerView r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        b(r3, new e(r2, r4, "notifyItemRemovedSafe p:" + r4));
    }
}
