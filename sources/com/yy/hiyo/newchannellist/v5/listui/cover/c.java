package com.yy.hiyo.newchannellist.v5.listui.cover;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import me.drakeet.multitype.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class c extends RecyclerView.q {

    @NotNull
    private static final a d = null;

    @NotNull
    private final Function0<Boolean> a;

    @Nullable
    private Runnable b;

    @NotNull
    private final List<com.yy.hiyo.newchannellist.v5.listui.cover.a> c;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        d = new a(null);
    }

    public c(@NotNull Function0<Boolean> r2) {
        Intrinsics.checkNotNullParameter(r2, "isRefreshing");
        this.a = r2;
        this.c = new ArrayList();
    }

    public static /* synthetic */ void d(c r0, RecyclerView r1) {
        f(r0, r1);
    }

    private static final void f(c r1, RecyclerView r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$recyclerView");
        r1.g(r2);
    }

    private final void g(RecyclerView r7) {
        m.l("ScrollerListener", "showGuide", new Object[0]);
        if ((r7.getLayoutManager() instanceof GridLayoutManager) == false) goto L12;
        RecyclerView.m r1 = r7.getLayoutManager();
        Intrinsics.f(r1, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
        GridLayoutManager r2 = (GridLayoutManager) r1;
        int r3 = r2.findFirstCompletelyVisibleItemPosition();
        int r4 = r2.findLastCompletelyVisibleItemPosition();
        m.l("ScrollerListener", "showGuide firstChild:" + r3 + " lastChild:" + r4, new Object[0]);
        f r0 = (f) r7.getAdapter();
        if (r0 != null) goto L7;
        return;
    L7:
        if (r.f(r0.s()) == true) goto L15;
        Iterator<T> r5 = this.c.iterator();
    L10:
        if (r5.hasNext() == false) goto L16;
        ((com.yy.hiyo.newchannellist.v5.listui.cover.a) r5.next()).c(r3, r4, r0, r7);
        goto L10
    L16:
        return;
    L15:
        return;
    }

    public final void e(@NotNull com.yy.hiyo.newchannellist.v5.listui.cover.a r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.c.add(r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void onScrollStateChanged(@NotNull final RecyclerView r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "recyclerView");
        super.onScrollStateChanged(r3, r4);
        if (r4 != 0) goto L5;
        Iterator<T> r5 = this.c.iterator();
    L13:
        if (r5.hasNext() == false) goto L15;
        ((com.yy.hiyo.newchannellist.v5.listui.cover.a) r5.next()).b();
        goto L13
    L15:
        u.Z(this.b);
        if (this.b != null) goto L18;
        this.b = new b(this, r3);
    L18:
        Runnable r6 = this.b;
        if (g.q == true) goto L22;
        long r0 = 4000;
    L25:
        u.X(r6, r0);
        return;
    L22:
        if (this.a.invoke().booleanValue() == false) goto L24;
        r0 = 3000;
        goto L25
    L24:
        r0 = 1000;
        goto L25
    L5:
        if (r4 != 1) goto L29;
        Iterator<T> r7 = this.c.iterator();
    L9:
        if (r7.hasNext() == false) goto L30;
        ((com.yy.hiyo.newchannellist.v5.listui.cover.a) r7.next()).a();
        goto L9
    L30:
        return;
    }
}
