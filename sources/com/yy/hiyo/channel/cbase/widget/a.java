package com.yy.hiyo.channel.cbase.widget;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.t;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements d {

    @NotNull
    private final LiveData<Integer> a;

    public a() {
        this.a = new t();
    }

    @Override // com.yy.hiyo.channel.cbase.widget.d
    public void Jb() {
    }

    @Override // com.yy.hiyo.channel.cbase.widget.d
    @NotNull
    public LiveData<Integer> P2() {
        return this.a;
    }

    @Override // com.yy.hiyo.channel.cbase.widget.d
    public void Te(@NotNull com.yy.base.callback.a<Integer> r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
    }

    @Override // com.yy.hiyo.channel.cbase.widget.d
    public void W1(@NotNull com.yy.base.callback.a<Integer> r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
    }

    @Override // com.yy.hiyo.channel.cbase.widget.d
    public void Z3() {
    }

    @Override // com.yy.hiyo.channel.cbase.widget.d
    public void j5(boolean r1) {
    }

    @Override // com.yy.hiyo.channel.cbase.widget.d
    public void z7(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "bannerIds");
    }
}
