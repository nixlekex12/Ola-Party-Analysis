package com.yy.hiyo.user.profile;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class p1 extends me.drakeet.multitype.d<com.yy.hiyo.user.profile.bean.b, o1> {

    @NotNull
    private final q0 b;

    public p1(@NotNull q0 r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.b = r2;
    }

    @Override // me.drakeet.multitype.d
    public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, com.yy.hiyo.user.profile.bean.b r2) {
        k((o1) r1, r2);
    }

    @Override // me.drakeet.multitype.d
    public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
        return l(r1, r2);
    }

    protected void k(@NotNull o1 r4, @NotNull com.yy.hiyo.user.profile.bean.b r5) {
        Intrinsics.checkNotNullParameter(r4, "p0");
        Intrinsics.checkNotNullParameter(r5, "p1");
        boolean r1 = true;
        if ((a().getItemCount() - 1) == c(r4)) goto L6;
        r1 = false;
    L6:
        r4.v(r5, r1);
    }

    @NotNull
    protected o1 l(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
        Intrinsics.checkNotNullParameter(r5, "inflater");
        Intrinsics.checkNotNullParameter(r6, "parent");
        q0 r1 = this.b;
        View r7 = r5.inflate(R.layout.item_profile_channel, r6, false);
        Intrinsics.checkNotNullExpressionValue(r7, "inflater.inflate(R.layou…e_channel, parent, false)");
        return new o1(r1, r7);
    }
}
