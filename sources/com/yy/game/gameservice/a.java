package com.yy.game.gameservice;

import com.yy.hiyo.game.service.t;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class a implements t {

    @NotNull
    private final com.yy.game.gamemodule.simplegame.b a;

    public a() {
        this.a = new com.yy.game.gamemodule.simplegame.b();
    }

    @Override // com.yy.hiyo.game.service.t
    public void Gv(@Nullable Object r2) {
        if ((r2 instanceof com.yy.hiyo.game.service.bean.indiegame.a) == false) goto L6;
        this.a.a((com.yy.hiyo.game.service.bean.indiegame.a) r2);
        return;
    }

    @Override // com.yy.hiyo.game.service.t
    public boolean dj(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "roomId");
        return this.a.b(r2);
    }
}
