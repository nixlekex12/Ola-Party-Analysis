package com.yy.hiyo.emotion.base.gif.widget;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class GifRecyclerView extends YYRecyclerView {

    @NotNull
    public static final b l = null;

    @Nullable
    private c f;
    private int g;
    private boolean h;
    private int i;
    private boolean j;

    @Nullable
    private e.a k;

    public static final class a extends RecyclerView.q {
        final /* synthetic */ GifRecyclerView a;

        a(GifRecyclerView r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrolled(@NotNull RecyclerView r3, int r4, int r5) {
            Intrinsics.checkNotNullParameter(r3, "recyclerView");
            if (r5 > 0) goto L5;
            return;
        L5:
            if (this.a.g() == false) goto L7;
            return;
        L7:
            if (this.a.getLayoutManager() == null) goto L23;
            int r6 = r3.getChildCount();
            RecyclerView.m r7 = this.a.getLayoutManager();
            Intrinsics.e(r7);
            int r8 = r7.getItemCount();
            RecyclerView.m r9 = this.a.getLayoutManager();
            Intrinsics.f(r9, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
            int r10 = ((GridLayoutManager) r9).findFirstVisibleItemPosition();
            if (GifRecyclerView.b(this.a) == false) goto L14;
            if (r8 <= GifRecyclerView.c(this.a)) goto L14;
            GifRecyclerView.e(this.a, false);
            GifRecyclerView.f(this.a, r8);
        L14:
            if (GifRecyclerView.b(this.a) == false) goto L16;
            return;
        L16:
            if ((r8 - r6) > (r10 + GifRecyclerView.d(this.a))) goto L25;
            GifRecyclerView.e(this.a, true);
            c r11 = this.a.getOnLoadMoreListener();
            if (r11 == null) goto L26;
            r11.h();
            return;
        L26:
            return;
        L25:
            return;
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    public interface c {
        void h();
    }

    static {
        l = new b(null);
    }

    @JvmOverloads
    public GifRecyclerView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public GifRecyclerView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        this.g = 12;
        addItemDecoration(new d(3, 2));
        setHasFixedSize(true);
        addOnScrollListener(new a(this));
    }

    public /* synthetic */ GifRecyclerView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public static final /* synthetic */ boolean b(GifRecyclerView r0) {
        return r0.j;
    }

    public static final /* synthetic */ int c(GifRecyclerView r0) {
        return r0.i;
    }

    public static final /* synthetic */ int d(GifRecyclerView r0) {
        return r0.g;
    }

    public static final /* synthetic */ void e(GifRecyclerView r0, boolean r1) {
        r0.j = r1;
    }

    public static final /* synthetic */ void f(GifRecyclerView r0, int r1) {
        r0.i = r1;
    }

    public final boolean g() {
        return this.h;
    }

    @Nullable
    public final e.a getOnItemClickListener() {
        return this.k;
    }

    @Nullable
    public final c getOnLoadMoreListener() {
        return this.f;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRecyclerView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void h() {
        this.i = 0;
        this.j = false;
        this.h = false;
    }

    public final void setEnd(boolean r1) {
        this.h = r1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setLayoutManager(@Nullable RecyclerView.m r2) {
        if ((r2 instanceof GridLayoutManager) == false) goto L7;
        super.setLayoutManager(r2);
        return;
    L7:
        throw new ClassCastException("You should only use a GridLayoutManager with GifRecyclerView.");
    }

    public final void setOnItemClickListener(@Nullable e.a r4) {
        this.k = r4;
        if (r4 == null) goto L6;
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        addOnItemTouchListener(new e(r1, r4));
        return;
    }

    public final void setOnLoadMoreListener(@Nullable c r1) {
        this.f = r1;
    }

    public final void setVisibleThreshold(int r1) {
        this.g = r1;
    }
}
