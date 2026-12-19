package com.yy.hiyo.im.session.ui.gamehistory;

import androidx.recyclerview.widget.RecyclerView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.taskexecutor.u;
import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class g implements com.yy.weight.utils.a.InterfaceC2729a {

    @NotNull
    private final YYRecyclerView a;

    @NotNull
    private final me.drakeet.multitype.f b;

    @NotNull
    private final com.yy.weight.utils.a c;

    @NotNull
    private final Runnable d;

    public g(@NotNull YYRecyclerView r6) {
        Intrinsics.checkNotNullParameter(r6, "recycleView");
        this.a = r6;
        RecyclerView.Adapter r0 = r6.getAdapter();
        Intrinsics.f(r0, "null cannot be cast to non-null type me.drakeet.multitype.MultiTypeAdapter");
        this.b = (me.drakeet.multitype.f) r0;
        com.yy.weight.utils.a r1 = new com.yy.weight.utils.a(0, 1, null);
        this.c = r1;
        this.d = new f(this);
        r1.q(r6, this);
    }

    public static /* synthetic */ void a(g r0) {
        e(r0);
    }

    private final void d(com.yy.hiyo.im.session.base.data.e r4) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023781").e("list_avatar_show").p("user_status", String.valueOf(r4.d())).p("gid", r4.a()).p("act_id", String.valueOf(r4.e().uid)).p("room_id", r4.c()));
    }

    private static final void e(g r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.c.onScrollStateChanged(r2.a, 0);
    }

    @Override // com.yy.weight.utils.a.InterfaceC2729a
    public void T0(int r1, boolean r2, long r3) {
        boolean r4 = false;
        if (r1 >= 0) goto L5;
    L7:
        if (r4 == false) goto L12;
        Object r5 = this.b.s().get(r1);
        if ((r5 instanceof com.yy.hiyo.im.session.base.data.e) == false) goto L13;
        d((com.yy.hiyo.im.session.base.data.e) r5);
        return;
    L13:
        return;
    L12:
        return;
    L5:
        if (r1 >= this.b.s().size()) goto L7;
        r4 = true;
        goto L7
    }

    public final void b() {
        u.Z(this.d);
        u.X(this.d, 1500);
    }

    public final void c() {
        u.Z(this.d);
    }
}
