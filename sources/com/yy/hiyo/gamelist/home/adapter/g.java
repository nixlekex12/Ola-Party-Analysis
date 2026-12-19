package com.yy.hiyo.gamelist.home.adapter;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.weight.extensions.l;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class g {
    public static final void a(@NotNull com.yy.hiyo.gamelist.home.adapter.module.e r3) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        RecyclerView r4 = r3.getRecyclerView();
        Intrinsics.checkNotNullExpressionValue(r4, "mRecyclerView");
        Iterator r0 = k.C(l.b(r4)).iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        RecyclerView.a0 r1 = r4.getChildViewHolder((View) r0.next());
        if ((r1 instanceof com.yy.hiyo.gamelist.home.adapter.item.b) == false) goto L4;
        ((com.yy.hiyo.gamelist.home.adapter.item.b) r1).e();
        goto L4
    }

    public static final void b(@NotNull com.yy.hiyo.gamelist.home.adapter.module.e r4) {
        Intrinsics.checkNotNullParameter(r4, "<this>");
        RecyclerView r5 = r4.getRecyclerView();
        RecyclerView.m r0 = r5.getLayoutManager();
        if ((r0 instanceof LinearLayoutManager) == false) goto L5;
        LinearLayoutManager r1 = (LinearLayoutManager) r0;
    L6:
        if (r1 != null) goto L8;
        return;
    L8:
        int r2 = r1.findFirstCompletelyVisibleItemPosition();
        int r3 = r1.findLastCompletelyVisibleItemPosition();
        if (r2 == (-1)) goto L18;
        if (r3 == (-1)) goto L21;
        if (r2 > r3) goto L20;
    L13:
        RecyclerView.a0 r6 = r5.findViewHolderForAdapterPosition(r2);
        if ((r6 instanceof com.yy.hiyo.gamelist.home.adapter.item.b) == false) goto L16;
        ((com.yy.hiyo.gamelist.home.adapter.item.b) r6).h();
    L16:
        if (r2 == r3) goto L22;
        r2 = r2 + 1;
        goto L13
    L22:
        return;
    L20:
        return;
    L21:
        return;
    L18:
        return;
    L5:
        r1 = null;
        goto L6
    }
}
