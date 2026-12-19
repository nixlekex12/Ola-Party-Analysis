package com.yy.hiyo.channel.component.invite.online.viewholder;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends b<d> {
    public c() {
    }

    @Override // com.yy.hiyo.channel.component.invite.online.viewholder.b, com.yy.hiyo.channel.component.seat.holder.n
    public /* bridge */ /* synthetic */ View q(LayoutInflater r1, ViewGroup r2) {
        return v(r1, r2);
    }

    @Override // com.yy.hiyo.channel.component.invite.online.viewholder.b
    public /* bridge */ /* synthetic */ b.C1316b u(LayoutInflater r1, ViewGroup r2) {
        return v(r1, r2);
    }

    @NotNull
    public d v(@NotNull LayoutInflater r2, @NotNull ViewGroup r3) {
        Intrinsics.checkNotNullParameter(r2, "inflater");
        Intrinsics.checkNotNullParameter(r3, "parent");
        Context r4 = r3.getContext();
        Intrinsics.checkNotNullExpressionValue(r4, "parent.context");
        return new d(r4);
    }
}
