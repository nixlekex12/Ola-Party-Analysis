package com.yy.hiyo.newchannellist.hiido;

import androidx.recyclerview.widget.RecyclerView;
import com.yy.appbase.common.helper.c;
import com.yy.appbase.common.helper.i;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.hiyo.newchannellist.l;
import kotlin.jvm.internal.Intrinsics;
import me.drakeet.multitype.f;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements c {

    @NotNull
    private final YYRecyclerView a;
    private final long b;
    private final int c;

    @NotNull
    private final f d;

    @NotNull
    private final com.yy.appbase.common.helper.f f;

    public b(@NotNull YYRecyclerView r3, long r4, int r6) {
        Intrinsics.checkNotNullParameter(r3, "recycleView");
        this.a = r3;
        this.b = r4;
        this.c = r6;
        RecyclerView.Adapter r5 = r3.getAdapter();
        Intrinsics.f(r5, "null cannot be cast to non-null type me.drakeet.multitype.MultiTypeAdapter");
        this.d = (f) r5;
        com.yy.appbase.common.helper.f r7 = new com.yy.appbase.common.helper.f(0, 1, null);
        this.f = r7;
        r7.m(r3);
        r7.d(this);
        r7.t();
    }

    @Override // com.yy.appbase.common.helper.c
    public void E3(int r8, @NotNull i r9) {
        Intrinsics.checkNotNullParameter(r9, "info");
        boolean r10 = false;
        if (r8 >= 0) goto L5;
    L7:
        if (r10 == true) goto L9;
        return;
    L9:
        if ((this.d.s().get(r8) instanceof l) == false) goto L13;
        Object r11 = this.d.s().get(r8);
        Intrinsics.f(r11, "null cannot be cast to non-null type com.yy.hiyo.newchannellist.ListItem");
        a r1 = a.a;
        long r2 = this.b;
        int r4 = this.c;
        r1.n(r2, r4, r8, (l) r11);
        return;
    L13:
        return;
    L5:
        if (r8 >= this.d.s().size()) goto L7;
        r10 = true;
        goto L7
    }

    public final void a() {
        this.f.r();
    }
}
