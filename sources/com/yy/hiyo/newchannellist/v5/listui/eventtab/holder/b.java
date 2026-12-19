package com.yy.hiyo.newchannellist.v5.listui.eventtab.holder;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.Space;
import com.yy.hiyo.newchannellist.databinding.o;
import com.yy.hiyo.newchannellist.v5.listui.holder.m;
import com.yy.hiyo.newchannellist.v5.listui.n;
import com.yy.hiyo.newchannellist.x;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends m<x> {
    public b(@NotNull ViewGroup r2, @NotNull n r3, @NotNull o r4) {
        Intrinsics.checkNotNullParameter(r2, "parent");
        Intrinsics.checkNotNullParameter(r3, "callback");
        Intrinsics.checkNotNullParameter(r4, "binding");
        Space r5 = r4.b();
        Intrinsics.checkNotNullExpressionValue(r5, "binding.root");
        super(r5, r3);
    }

    public /* synthetic */ b(ViewGroup r1, n r2, o r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = o.c(LayoutInflater.from(r1.getContext()), r1, false);
        Intrinsics.checkNotNullExpressionValue(r3, "inflate(LayoutInflater.f….context), parent, false)");
    L5:
        this(r1, r2, r3);
    }
}
