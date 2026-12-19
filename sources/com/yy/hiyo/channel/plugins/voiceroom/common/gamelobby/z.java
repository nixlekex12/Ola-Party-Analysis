package com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class z extends me.drakeet.multitype.d<a0, w> {

    @NotNull
    private final y b;

    @Nullable
    private a0 c;

    public z(@NotNull y r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.b = r2;
    }

    @Override // me.drakeet.multitype.d
    public /* bridge */ /* synthetic */ long b(a0 r3) {
        return k(r3);
    }

    @Override // me.drakeet.multitype.d
    public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, a0 r2) {
        l((w) r1, r2);
    }

    @Override // me.drakeet.multitype.d
    public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
        return m(r1, r2);
    }

    protected long k(@NotNull a0 r3) {
        Intrinsics.checkNotNullParameter(r3, "item");
        return r3.a();
    }

    protected void l(@NotNull w r2, @NotNull a0 r3) {
        Intrinsics.checkNotNullParameter(r2, "p0");
        Intrinsics.checkNotNullParameter(r3, "p1");
        this.c = r3;
        r2.t(r3, this.b);
    }

    @NotNull
    protected w m(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
        Intrinsics.checkNotNullParameter(r3, "inflater");
        Intrinsics.checkNotNullParameter(r4, "parent");
        View r5 = r3.inflate(R.layout.item_game_mode, r4, false);
        Intrinsics.checkNotNullExpressionValue(r5, "inflate");
        return new w(r5);
    }
}
