package com.yy.hiyo.user.profile;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class q1 extends me.drakeet.multitype.d<a, m1> {
    public q1() {
    }

    @Override // me.drakeet.multitype.d
    public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, a r2) {
        k((m1) r1, r2);
    }

    @Override // me.drakeet.multitype.d
    public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
        return l(r1, r2);
    }

    protected void k(@NotNull m1 r2, @NotNull a r3) {
        Intrinsics.checkNotNullParameter(r2, "p0");
        Intrinsics.checkNotNullParameter(r3, "p1");
        r2.s(r3);
    }

    @NotNull
    protected m1 l(@NotNull LayoutInflater r4, @NotNull ViewGroup r5) {
        Intrinsics.checkNotNullParameter(r4, "inflater");
        Intrinsics.checkNotNullParameter(r5, "parent");
        View r6 = r4.inflate(R.layout.item_profile_channel_div, r5, false);
        Intrinsics.checkNotNullExpressionValue(r6, "inflater.inflate(R.layou…annel_div, parent, false)");
        return new m1(r6);
    }
}
